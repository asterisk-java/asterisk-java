/*
 * Copyright 2004-2026 Asterisk Java contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.asteriskjava.ami;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * An AMI server on the loopback interface for the end-to-end benchmarks. It serves one connection on a thread of its
 * own: accepts every login, answers every action with {@code Response: Success} and sends the events given to
 * {@link #send(byte[])}. Answers to actions that came together leave in one write.
 *
 * @author Piotr Olaszewski
 */
public final class FakeAsterisk implements AutoCloseable {
    private static final String BANNER = "Asterisk Call Manager/13.0.0\r\n";
    private static final byte[] ANSWER_START = "Response: Success\r\nActionID: ".getBytes(UTF_8);
    private static final byte[] ANSWER_END = "\r\nMessage: Accepted\r\n\r\n".getBytes(UTF_8);
    private static final byte[] CHALLENGE_END = "\r\nChallenge: 123456789\r\n\r\n".getBytes(UTF_8);
    private static final byte[] PING_END = "\r\nPing: Pong\r\nTimestamp: 1766400000.000000\r\n\r\n".getBytes(UTF_8);

    private final ServerSocket server;
    private volatile Socket connection;
    private volatile OutputStream out;

    public FakeAsterisk() {
        try {
            server = new ServerSocket(0, 1, InetAddress.getLoopbackAddress());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        Thread thread = new Thread(this::serve, "fake-asterisk");
        thread.setDaemon(true);
        thread.start();
    }

    public String host() {
        return server.getInetAddress().getHostAddress();
    }

    public int port() {
        return server.getLocalPort();
    }

    /**
     * Sends whole frames to the connected client; blocks while the client reads slower than that.
     */
    public void send(byte[] frames) {
        try {
            synchronized (this) {
                out.write(frames);
                out.flush();
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void close() throws IOException {
        server.close();
        Socket connected = connection;
        if (connected != null) {
            connected.close();
        }
    }

    private void serve() {
        try (Socket socket = server.accept()) {
            socket.setTcpNoDelay(true);
            connection = socket;
            out = new BufferedOutputStream(socket.getOutputStream(), 64 * 1024);
            send(BANNER.getBytes(UTF_8));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), UTF_8));
            String action = "";
            String actionId = "";
            for (String line = in.readLine(); line != null; line = in.readLine()) {
                if (line.isEmpty()) {
                    answer(action, actionId, !in.ready());
                } else if (line.regionMatches(true, 0, "Action: ", 0, 8)) {
                    action = line.substring(8);
                } else if (line.regionMatches(true, 0, "ActionID: ", 0, 10)) {
                    actionId = line.substring(10);
                }
            }
        } catch (IOException e) {
            if (!server.isClosed()) {
                throw new UncheckedIOException(e);
            }
        }
    }

    private void answer(String action, String actionId, boolean flush) throws IOException {
        byte[] end = switch (action) {
            case "Challenge" -> CHALLENGE_END;
            case "Ping" -> PING_END;
            default -> ANSWER_END;
        };
        synchronized (this) {
            out.write(ANSWER_START);
            out.write(actionId.getBytes(UTF_8));
            out.write(end);
            if (flush) {
                out.flush();
            }
        }
    }
}
