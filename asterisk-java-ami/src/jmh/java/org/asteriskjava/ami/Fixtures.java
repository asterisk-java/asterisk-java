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

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * AMI traffic recorded by the integration tests, the input of the benchmarks.
 *
 * @author Piotr Olaszewski
 */
public final class Fixtures {
    private Fixtures() {
    }

    /**
     * The events Asterisk 24 sends while a call is set up (an {@code Originate} of a {@code Local} channel that dials
     * another one): 43 frames, mostly {@code VarSet}, {@code Newexten} and {@code Newchannel}.
     */
    public static List<List<String>> callSetup() {
        return frames("call-setup.txt");
    }

    /**
     * The first frame of {@link #callSetup()} with the given {@code Event}.
     */
    public static List<String> callSetupEvent(String name) {
        String eventLine = "Event: " + name;
        return callSetup().stream()
                .filter(frame -> frame.get(0).equals(eventLine))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No %s event in the call setup".formatted(name)));
    }

    /**
     * The exchange of a {@code CoreShowChannels} action with the given number of channels: the response, a
     * {@code CoreShowChannel} event per channel and {@code CoreShowChannelsComplete}. Recorded from Asterisk 24 with one
     * channel, whose event is repeated.
     */
    public static List<List<String>> coreShowChannels(int channels) {
        List<List<String>> recorded = frames("core-show-channels.txt");
        List<List<String>> exchange = new ArrayList<>(channels + 2);
        exchange.add(recorded.get(0));
        for (int i = 0; i < channels; i++) {
            exchange.add(recorded.get(1));
        }
        exchange.add(recorded.get(2).stream()
                .map(line -> line.startsWith("ListItems: ") ? "ListItems: " + channels : line)
                .toList());
        return exchange;
    }

    /**
     * The frames as Asterisk sends them: every line ends with CRLF and an empty line ends a frame.
     */
    public static byte[] wire(List<List<String>> frames) {
        StringBuilder wire = new StringBuilder();
        for (List<String> frame : frames) {
            for (String line : frame) {
                wire.append(line).append("\r\n");
            }
            wire.append("\r\n");
        }
        return wire.toString().getBytes(UTF_8);
    }

    private static List<List<String>> frames(String resource) {
        try (InputStream in = Fixtures.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("No resource " + resource);
            }
            List<List<String>> frames = new ArrayList<>();
            List<String> frame = new ArrayList<>();
            for (String line : new String(in.readAllBytes(), UTF_8).split("\n", -1)) {
                if (!line.isEmpty()) {
                    frame.add(line);
                } else if (!frame.isEmpty()) {
                    frames.add(List.copyOf(frame));
                    frame = new ArrayList<>();
                }
            }
            return List.copyOf(frames);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
