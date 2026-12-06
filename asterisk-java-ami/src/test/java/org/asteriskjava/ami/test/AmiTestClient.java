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
package org.asteriskjava.ami.test;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.nio.NioIoHandler;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.LineBasedFrameDecoder;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.ChallengeAction;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.response.ChallengeActionResponse;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.asteriskjava.ami.databind.utils.AsteriskBoolean;
import org.asteriskjava.ami.event.ManagerEventTypes;
import org.asteriskjava.ami.test.AmiFrame.Direction;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.stream.Collectors.joining;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;
import static org.asteriskjava.ami.action.api.AuthType.MD5;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * Minimal AMI client for integration tests, independent of the library's own client.
 * <p>
 * {@link #send(ManagerAction)} writes one action and blocks until its exchange is finished: the response, or, when
 * events follow it (an event list, or the trigger declared in {@code @GeneratedEvents}), the event that completes
 * them ({@code complete = true} in {@code @GeneratedEvents}, or {@code EventList: Complete}). Every frame in both directions is recorded as it went
 * over the wire, see {@link #traffic()} and {@link #writeTraffic(Path)}. Events that do not belong to a pending
 * action are kept for {@link #awaitEvent(String)}.
 * <p>
 * Not thread-safe: use one client from one test thread.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiTestClient implements AutoCloseable {
    public static final String USERNAME = "asterisk-java-it-tests";
    public static final String SECRET = "123qwe";
    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private static final int MAX_LINE_LENGTH = 1024 * 1024;
    private static final AmiFrame CONNECTION_CLOSED = new AmiFrame(Direction.INCOMING, "", Clock.systemUTC().instant());

    private static final AsteriskEncoder asteriskEncoder = new AsteriskEncoder();
    private static final AsteriskDecoder asteriskDecoder = new AsteriskDecoder();

    private final EventLoopGroup group;
    private final Channel channel;
    private final BlockingQueue<AmiFrame> incoming = new LinkedBlockingQueue<>();
    private final List<AmiFrame> traffic = new CopyOnWriteArrayList<>();
    private final Deque<AmiFrame> unsolicitedEvents = new ArrayDeque<>();
    private final AtomicInteger actionIdSequence = new AtomicInteger();
    private final AmiFrame banner;

    private volatile Clock clock = Clock.systemUTC();
    private Duration timeout = DEFAULT_TIMEOUT;
    private boolean closed;

    private AmiTestClient(String host, int port) {
        group = new MultiThreadIoEventLoopGroup(1, NioIoHandler.newFactory());
        try {
            channel = new Bootstrap()
                    .group(group)
                    .channel(NioSocketChannel.class)
                    .handler(new ChannelInitializer<SocketChannel>() {
                        @Override
                        protected void initChannel(SocketChannel ch) {
                            ch.pipeline()
                                    .addLast(new LineBasedFrameDecoder(MAX_LINE_LENGTH, false, false))
                                    .addLast(new StringDecoder(UTF_8))
                                    .addLast(new StringEncoder(UTF_8))
                                    .addLast(new FrameHandler());
                        }
                    })
                    .connect(host, port)
                    .syncUninterruptibly()
                    .channel();
            banner = next(deadline(), "the AMI banner");
            if (!banner.isBanner()) {
                throw new AssertionError("Expected the AMI banner, got:%n%s".formatted(banner.raw()));
            }
        } catch (RuntimeException | Error e) {
            group.shutdownGracefully(0, 1, TimeUnit.SECONDS);
            throw e;
        }
    }

    public static AmiTestClient connect(AsteriskContainer asterisk) {
        return new AmiTestClient(asterisk.getHost(), asterisk.amiPort());
    }

    /**
     * Clock used for {@code dateReceived} of decoded responses and for frame timestamps.
     */
    public AmiTestClient withClock(Clock clock) {
        this.clock = clock;
        return this;
    }

    /**
     * How long {@link #send(ManagerAction)} and {@link #awaitEvent(String)} wait; {@link #DEFAULT_TIMEOUT} by default.
     */
    public AmiTestClient withTimeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }

    public AmiFrame banner() {
        return banner;
    }

    /**
     * AMI version from the banner, e.g. {@code 9.0.0}.
     */
    public String amiVersion() {
        return banner.raw().substring(banner.raw().indexOf('/') + 1).trim();
    }

    /**
     * Logs in with the test user from {@code manager.conf} using the MD5 challenge.
     */
    public AmiExchange login() {
        ChallengeAction challengeAction = new ChallengeAction()
                .setAuthType(MD5);
        ChallengeActionResponse challengeActionResponse = send(challengeAction).response(ChallengeActionResponse.class);

        String key = md5Hex(challengeActionResponse.getChallenge() + SECRET);
        LoginAction loginAction = new LoginAction(USERNAME, MD5, key);
        AmiExchange login = send(loginAction);
        if (login.response(ManagerActionResponse.class).getResponse() != SUCCESS) {
            throw new AssertionError("Login failed:%n%s".formatted(login.responseFrame().raw()));
        }
        return login;
    }

    /**
     * Sends the action and waits until its exchange is finished. An action without {@code ActionID} gets one.
     */
    public AmiExchange send(ManagerAction action) {
        Class<? extends ManagerAction> actionClass = action.getClass();
        ExpectedResponse expectedResponse = actionClass.getAnnotation(ExpectedResponse.class);
        if (expectedResponse == null) {
            throw new IllegalArgumentException("%s has no @ExpectedResponse".formatted(actionClass.getName()));
        }
        GeneratedEvents generatedEvents = actionClass.getAnnotation(GeneratedEvents.class);

        if (action.getActionId() == null) {
            action.setActionId("it-%d".formatted(actionIdSequence.incrementAndGet()));
        }
        String actionId = action.getActionId();

        String encoded = asteriskEncoder.encode(action);
        AmiFrame request = new AmiFrame(Direction.OUTGOING, encoded, clock.instant());
        traffic.add(request);
        ChannelFuture write = channel.writeAndFlush(encoded).awaitUninterruptibly();
        if (!write.isSuccess()) {
            throw new AssertionError("Could not send %s (ActionID %s): %s. Traffic so far:%n%s"
                    .formatted(actionClass.getSimpleName(), actionId, write.cause(), trafficDump()), write.cause());
        }

        long deadline = deadline();
        String waitingFor = "the response to %s (ActionID %s)".formatted(actionClass.getSimpleName(), actionId);
        AmiFrame responseFrame = null;
        List<AmiFrame> eventFrames = new ArrayList<>();
        while (true) {
            AmiFrame frame = next(deadline, waitingFor);
            if (!actionId.equals(frame.actionId())) {
                keepIfEvent(frame);
                continue;
            }
            if (responseFrame == null) {
                if (frame.isResponse()) {
                    responseFrame = frame;
                    if (!isFollowedByEvents(frame, request, generatedEvents)) {
                        break;
                    }
                    waitingFor = "the event completing the list of %s (ActionID %s)"
                            .formatted(actionClass.getSimpleName(), actionId);
                } else {
                    keepIfEvent(frame);
                }
                continue;
            }
            if (frame.isEvent()) {
                eventFrames.add(frame);
                if (isListComplete(frame, generatedEvents)) {
                    break;
                }
            }
        }

        ManagerActionResponse response = asteriskDecoder.decode(responseFrame.fields(), expectedResponse.value())
                .setDateReceived(responseFrame.timestamp());
        List<Object> events = new ArrayList<>();
        for (AmiFrame eventFrame : eventFrames) {
            Class<?> eventClass = eventClass(eventFrame.eventName(), generatedEvents);
            if (eventClass != null) {
                events.add(asteriskDecoder.decode(eventFrame.fields(), eventClass));
            }
        }
        return new AmiExchange(action, request, responseFrame, response, eventFrames, events);
    }

    /**
     * Waits for an event with the given name that does not belong to an action sent with {@link #send}.
     */
    public AmiFrame awaitEvent(String eventName) {
        return awaitEvent(frame -> eventName.equalsIgnoreCase(frame.eventName()), "event %s".formatted(eventName));
    }

    public AmiFrame awaitEvent(Predicate<AmiFrame> predicate, String description) {
        for (Iterator<AmiFrame> iterator = unsolicitedEvents.iterator(); iterator.hasNext(); ) {
            AmiFrame frame = iterator.next();
            if (predicate.test(frame)) {
                iterator.remove();
                return frame;
            }
        }
        long deadline = deadline();
        while (true) {
            AmiFrame frame = next(deadline, description);
            if (frame.isEvent() && predicate.test(frame)) {
                return frame;
            }
            keepIfEvent(frame);
        }
    }

    /**
     * Every frame in both directions, in order.
     */
    public List<AmiFrame> traffic() {
        return List.copyOf(traffic);
    }

    /**
     * Writes {@link #traffic()} to a file: each frame is preceded by a {@code >>>} (sent) or {@code <<<} (received)
     * line with its timestamp and keeps its original line endings.
     */
    public void writeTraffic(Path file) {
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, traffic.stream().map(AmiFrame::toString).collect(joining()), UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        try {
            channel.close().syncUninterruptibly();
        } finally {
            group.shutdownGracefully(0, 1, TimeUnit.SECONDS).syncUninterruptibly();
        }
    }

    private long deadline() {
        return System.nanoTime() + timeout.toNanos();
    }

    private AmiFrame next(long deadline, String waitingFor) {
        AmiFrame frame;
        try {
            frame = incoming.poll(Math.max(0, deadline - System.nanoTime()), TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for %s".formatted(waitingFor), e);
        }
        if (frame == null) {
            throw new AssertionError("Timed out after %s waiting for %s. Traffic so far:%n%s"
                    .formatted(timeout, waitingFor, trafficDump()));
        }
        if (frame == CONNECTION_CLOSED) {
            incoming.add(CONNECTION_CLOSED);
            throw new AssertionError("Connection closed while waiting for %s. Traffic so far:%n%s"
                    .formatted(waitingFor, trafficDump()));
        }
        return frame;
    }

    private void keepIfEvent(AmiFrame frame) {
        if (frame.isEvent()) {
            unsolicitedEvents.add(frame);
        }
    }

    private String trafficDump() {
        return traffic.stream().map(AmiFrame::toString).collect(joining());
    }

    private static boolean isFollowedByEvents(AmiFrame response, AmiFrame request, GeneratedEvents generatedEvents) {
        if ("start".equalsIgnoreCase(response.get("EventList"))) {
            return true;
        }
        if (generatedEvents == null || !"success".equalsIgnoreCase(response.get("Response"))) {
            return false;
        }
        return switch (generatedEvents.trigger()) {
            case EVENT_LIST -> false;
            case SUCCESS -> true;
            case ACTION_FIELD -> AsteriskBoolean.toBoolean(request.get(generatedEvents.field()));
        };
    }

    private static boolean isListComplete(AmiFrame event, GeneratedEvents generatedEvents) {
        if ("complete".equalsIgnoreCase(event.get("EventList"))) {
            return true;
        }
        if (generatedEvents != null) {
            Class<?> eventClass = ManagerEventTypes.forName(event.eventName());
            for (GeneratedEvents.Event declared : generatedEvents.value()) {
                if (declared.complete() && declared.value() == eventClass) {
                    return true;
                }
            }
        }
        return false;
    }

    private static Class<?> eventClass(String eventName, GeneratedEvents generatedEvents) {
        if (generatedEvents != null) {
            Class<?> eventClass = ManagerEventTypes.forName(eventName);
            for (GeneratedEvents.Event declared : generatedEvents.value()) {
                if (declared.value() == eventClass) {
                    return eventClass;
                }
            }
        }
        return null;
    }

    private final class FrameHandler extends SimpleChannelInboundHandler<String> {
        private final StringBuilder frame = new StringBuilder();

        @Override
        protected void channelRead0(ChannelHandlerContext ctx, String line) {
            if (frame.isEmpty() && AmiFrame.isBanner(line)) {
                receive(line);
            } else if (line.equals("\r\n") || line.equals("\n")) {
                if (!frame.isEmpty()) {
                    frame.append(line);
                    receive(frame.toString());
                    frame.setLength(0);
                }
            } else {
                frame.append(line);
            }
        }

        @Override
        public void channelInactive(ChannelHandlerContext ctx) {
            incoming.add(CONNECTION_CLOSED);
        }

        private void receive(String raw) {
            AmiFrame amiFrame = new AmiFrame(Direction.INCOMING, raw, clock.instant());
            traffic.add(amiFrame);
            incoming.add(amiFrame);
        }
    }
}
