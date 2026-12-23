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
package org.asteriskjava.ami.client.transport;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.flush.FlushConsolidationHandler;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.handler.timeout.IdleStateHandler;
import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.ChallengeAction;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.LogoffAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.client.AmiAuthenticationException;
import org.asteriskjava.ami.client.AmiConnectException;
import org.asteriskjava.ami.client.AmiConnectionLostException;
import org.asteriskjava.ami.client.AmiException;
import org.asteriskjava.ami.client.AmiTimeoutException;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.function.BiConsumer;

import static io.netty.handler.flush.FlushConsolidationHandler.DEFAULT_EXPLICIT_FLUSH_AFTER_FLUSHES;
import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;

/**
 * One AMI session: the last handler of the pipeline of one TCP connection. It logs in after the banner, sends actions
 * and collects their exchanges (the response and the events with the same {@code ActionID}), passes the other events
 * to its owner, pings Asterisk when it has been silent and logs off.
 * <p>
 * Confined to the event loop of its channel: every method runs on it, and so do the completions of the futures it
 * returns or is given. {@link #send(ActionRequest, CompletableFuture)}, {@link #whenIdle()},
 * {@link #logoff(Duration)} and {@link #close()} throw {@link IllegalStateException} on another thread.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiConnection extends ChannelInboundHandlerAdapter {
    private static final Logger logger = LoggerFactory.getLogger(AmiConnection.class);
    private static final Logger wireLogger = LoggerFactory.getLogger("org.asteriskjava.ami.wire");
    private static final String KEEP_ALIVE_HANDLER = "keepAlive";

    /**
     * An action sent and not completed yet.
     */
    private static final class Pending {
        private final ActionRequest request;
        private final CompletableFuture<ActionExchange> result;
        private @Nullable ScheduledFuture<?> timeout;
        private @Nullable AmiFrame response;
        private @Nullable Instant received;
        private @Nullable List<AmiFrame> events;
        private boolean lastEventReceived;

        private Pending(ActionRequest request, CompletableFuture<ActionExchange> result) {
            this.request = request;
            this.result = result;
        }

        private void addEvent(AmiFrame event) {
            if (events == null) {
                events = new ArrayList<>();
            }
            events.add(event);
        }

        private void cancelTimeout() {
            if (timeout != null) {
                timeout.cancel(false);
            }
        }

        private ActionExchange exchange() {
            return new ActionExchange(requireNonNull(response, "response"), requireNonNull(received, "received"),
                    events == null ? List.of() : events);
        }
    }

    private final AmiSessionSettings settings;
    private final AsteriskEncoder encoder;
    private final ActionIds actionIds;
    private final BiConsumer<AmiConnection, ReceivedEvent> onEvent;
    private final BiConsumer<AmiConnection, Throwable> onClose;
    private final CompletableFuture<@Nullable Void> loggedIn = new CompletableFuture<>();
    private final CompletableFuture<@Nullable Void> closed = new CompletableFuture<>();
    private final Map<String, Pending> pending = new LinkedHashMap<>();

    private @Nullable ChannelHandlerContext ctx;
    private @Nullable CompletableFuture<@Nullable Void> idle;
    private boolean closeRequested;
    private boolean pingPending;
    private boolean loggingOff;
    private @Nullable Throwable closeCause;

    /**
     * Creates the session; both callbacks run on the event loop of its channel.
     *
     * @param onEvent gets the events that belong to no pending action
     * @param onClose is told that the channel was closed, at any stage, and why
     */
    public AmiConnection(AmiSessionSettings settings, AsteriskEncoder encoder, ActionIds actionIds,
            BiConsumer<AmiConnection, ReceivedEvent> onEvent, BiConsumer<AmiConnection, Throwable> onClose) {
        this.settings = settings;
        this.encoder = encoder;
        this.actionIds = actionIds;
        this.onEvent = onEvent;
        this.onClose = onClose;
    }

    /**
     * Adds the handlers of an AMI session to a new channel.
     */
    public void initChannel(Channel channel) {
        channel.pipeline().addLast(new FlushConsolidationHandler(DEFAULT_EXPLICIT_FLUSH_AFTER_FLUSHES, true),
                new AmiFrameDecoder(), this);
    }

    /**
     * Completes when Asterisk accepted the login; fails with {@link AmiAuthenticationException} when it rejected it and
     * with {@link AmiConnectException} when the connection ended before.
     */
    public CompletableFuture<@Nullable Void> loggedIn() {
        return loggedIn;
    }

    /**
     * Sends an action and completes {@code result} with its exchange when the response and the events that belong to
     * it have come. Fails {@code result} with {@link AmiTimeoutException} when they do not come within the timeout of
     * the request, with {@link AmiConnectionLostException} when the connection ends first and with
     * {@link IllegalArgumentException} when a pending action has the same {@code ActionID}. Cancelling
     * {@code result} forgets the action; a {@code result} that is already done is not sent.
     */
    public void send(ActionRequest request, CompletableFuture<ActionExchange> result) {
        checkInEventLoop();
        if (result.isDone()) {
            return;
        }
        ChannelHandlerContext context = ctx;
        if (context == null || !context.channel().isActive()) {
            result.completeExceptionally(new AmiConnectionLostException("Connection to %s is closed, %s was not sent"
                    .formatted(settings.address(), request)));
            return;
        }
        if (pending.containsKey(request.actionId())) {
            result.completeExceptionally(new IllegalArgumentException("ActionID %s is used by another pending action"
                    .formatted(request.actionId())));
            return;
        }
        Pending sent = new Pending(request, result);
        Duration timeout = request.timeout();
        if (timeout != null) {
            sent.timeout = context.executor().schedule(() -> timeOut(sent), NANOSECONDS.convert(timeout), NANOSECONDS);
        }
        pending.put(request.actionId(), sent);
        result.whenComplete((exchange, error) -> {
            if (result.isCancelled()) {
                context.executor().execute(() -> forget(sent));
            }
        });

        byte[] encoded = request.encoded();
        if (wireLogger.isTraceEnabled()) {
            wireLogger.trace(">>> {}\n{}", settings.address(), request.loggableText());
        }
        context.writeAndFlush(context.alloc().buffer(encoded.length).writeBytes(encoded)).addListener(write -> {
            if (!write.isSuccess()) {
                fail(sent, new AmiConnectionLostException("Could not send %s to %s"
                        .formatted(request, settings.address()), write.cause()));
            }
        });
    }

    /**
     * Completes when no action is pending or the channel is closed; at once when none is pending now.
     */
    public CompletableFuture<@Nullable Void> whenIdle() {
        checkInEventLoop();
        CompletableFuture<@Nullable Void> waiting = idle;
        if (waiting == null) {
            waiting = new CompletableFuture<>();
            idle = waiting;
        }
        completeWhenIdle();
        return waiting;
    }

    /**
     * Sends {@code Logoff} and closes the channel on the answer or after the timeout.
     *
     * @return completes when the channel is closed
     */
    public CompletableFuture<@Nullable Void> logoff(Duration timeout) {
        checkInEventLoop();
        ChannelHandlerContext context = ctx;
        if (context == null || !context.channel().isActive()) {
            close();
            return CompletableFuture.completedFuture(null);
        }
        loggingOff = true;
        if (closeCause == null) {
            closeCause = closedByClient();
        }
        send(new LogoffAction(), timeout).whenComplete((exchange, error) -> {
            context.close();
        });
        return closed;
    }

    public void close() {
        checkInEventLoop();
        if (closeCause == null) {
            closeCause = closedByClient();
        }
        if (ctx == null) {
            closeRequested = true;
        } else {
            ctx.close();
        }
    }

    @Override
    public void handlerAdded(ChannelHandlerContext ctx) {
        this.ctx = ctx;
        ctx.channel().closeFuture().addListener(future -> channelClosed());
        if (closeRequested) {
            ctx.close();
        }
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object message) {
        if (wireLogger.isTraceEnabled()) {
            wireLogger.trace("<<< {}\n{}", settings.address(), message);
        }
        if (message instanceof AmiFrame frame) {
            onFrame(frame);
        } else if (message instanceof AmiBanner banner) {
            onBanner(banner);
        }
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object event) {
        if (event instanceof IdleStateEvent) {
            ping();
        } else {
            ctx.fireUserEventTriggered(event);
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        closeWith(new AmiConnectionLostException("Connection to %s failed".formatted(settings.address()), cause));
    }

    private void onBanner(AmiBanner banner) {
        if (!banner.isAsterisk()) {
            failLogin(new AmiConnectException("%s is not the Asterisk Manager Interface, it greeted with: %s"
                    .formatted(settings.address(), banner.text())));
            return;
        }
        logger.debug("Connected to {}, AMI {}", settings.address(), banner.version());
        AuthType authType = settings.authType();
        if (authType == null) {
            login(plainLogin());
        } else {
            challenge(authType);
        }
    }

    private void onFrame(AmiFrame frame) {
        if (frame.isResponse()) {
            onResponse(frame);
        } else if (frame.isEvent()) {
            onEvent(frame);
        }
    }

    private void onResponse(AmiFrame frame) {
        String actionId = frame.actionId();
        Pending match = actionId == null ? oldestAwaitingResponse() : pending.get(actionId);
        if (match == null || match.response != null) {
            logger.debug("Ignoring a response from {} to no pending action:\n{}", settings.address(), frame);
            return;
        }
        match.response = frame;
        match.received = Instant.now();
        if (match.lastEventReceived || !match.request.followedByEvents(frame, settings.receivesCallEvents())) {
            complete(match);
        }
    }

    private void onEvent(AmiFrame frame) {
        String actionId = frame.actionId();
        Pending match = actionId == null ? null : pending.get(actionId);
        if (match == null) {
            onEvent.accept(this, new ReceivedEvent(frame));
            return;
        }
        match.addEvent(frame);
        if (match.request.rules().isLast(frame)) {
            match.lastEventReceived = true;
            if (match.response != null) {
                complete(match);
            }
        }
    }

    private void challenge(AuthType authType) {
        send(new ChallengeAction().setAuthType(authType), null).whenComplete((exchange, error) -> {
            if (error != null) {
                failLogin(error);
                return;
            }
            ActionExchange answered = requireNonNull(exchange, "exchange");
            AmiFrame response = answered.response();
            if (isNotSuccess(response)) {
                failLogin(rejected(response));
            } else {
                String key = key(authType, response.get("Challenge"));
                login(new LoginAction(settings.username(), authType, key));
            }
        });
    }

    private String key(AuthType authType, @Nullable String challenge) {
        return switch (authType) {
            case MD5 -> md5Hex(challenge + settings.secret());
        };
    }

    @SuppressWarnings("deprecation")
    private LoginAction plainLogin() {
        return new LoginAction(settings.username(), settings.secret());
    }

    private void login(LoginAction loginAction) {
        loginAction.setEvents(EnumSet.copyOf(settings.events()));
        send(loginAction, null).whenComplete((exchange, error) -> {
            if (error != null) {
                failLogin(error);
                return;
            }
            ActionExchange answered = requireNonNull(exchange, "exchange");
            AmiFrame response = answered.response();
            if (isNotSuccess(response)) {
                failLogin(rejected(response));
            } else {
                startKeepAlive();
                loggedIn.complete(null);
            }
        });
    }

    private AmiAuthenticationException rejected(AmiFrame frame) {
        return new AmiAuthenticationException("Asterisk at %s rejected the login of %s: %s"
                .formatted(settings.address(), settings.username(), frame.get("Message")));
    }

    private void failLogin(Throwable cause) {
        Throwable failure = cause instanceof AmiException ? cause
                : new AmiConnectException("Could not log in to %s".formatted(settings.address()), cause);
        if (loggedIn.completeExceptionally(failure)) {
            closeWith(failure);
        }
    }

    private void startKeepAlive() {
        Duration interval = settings.keepAliveInterval();
        if (interval != null) {
            IdleStateHandler idleStateHandler = new IdleStateHandler(NANOSECONDS.convert(interval), 0, 0, NANOSECONDS);
            ChannelHandlerContext context = context();
            context.pipeline().addBefore(context.name(), KEEP_ALIVE_HANDLER, idleStateHandler);
        }
    }

    private void ping() {
        if (pingPending || loggingOff) {
            return;
        }
        pingPending = true;
        send(new PingAction(), settings.keepAliveTimeout()).whenComplete((exchange, error) -> {
            pingPending = false;
            if (error instanceof AmiTimeoutException) {
                closeWith(new AmiConnectionLostException("Asterisk at %s did not answer Ping within %s"
                        .formatted(settings.address(), settings.keepAliveTimeout())));
            }
        });
    }

    private CompletableFuture<ActionExchange> send(ManagerAction<?> action, @Nullable Duration timeout) {
        CompletableFuture<ActionExchange> result = new CompletableFuture<>();
        send(ActionRequest.of(action, actionIds.next(), encoder, timeout), result);
        return result;
    }

    private void complete(Pending completed) {
        if (pending.remove(completed.request.actionId(), completed)) {
            completed.cancelTimeout();
            completed.result.complete(completed.exchange());
            completeWhenIdle();
        }
    }

    private void timeOut(Pending timedOut) {
        if (pending.remove(timedOut.request.actionId(), timedOut)) {
            timedOut.result.completeExceptionally(new AmiTimeoutException("No complete answer to %s from %s within %s"
                    .formatted(timedOut.request, settings.address(), timedOut.request.timeout())));
            completeWhenIdle();
        }
    }

    private void fail(Pending failed, Throwable cause) {
        if (pending.remove(failed.request.actionId(), failed)) {
            failed.cancelTimeout();
            failed.result.completeExceptionally(cause);
            completeWhenIdle();
        }
    }

    private void forget(Pending cancelled) {
        if (pending.remove(cancelled.request.actionId(), cancelled)) {
            cancelled.cancelTimeout();
            completeWhenIdle();
        }
    }

    private void completeWhenIdle() {
        CompletableFuture<@Nullable Void> waiting = idle;
        if (waiting != null && pending.isEmpty()) {
            idle = null;
            waiting.complete(null);
        }
    }

    private void checkInEventLoop() {
        if (ctx != null && !ctx.executor().inEventLoop()) {
            throw new IllegalStateException("AmiConnection to %s used outside of the event loop of its channel"
                    .formatted(settings.address()));
        }
    }

    private @Nullable Pending oldestAwaitingResponse() {
        for (Pending candidate : pending.values()) {
            if (candidate.response == null) {
                return candidate;
            }
        }
        return null;
    }

    private void closeWith(Throwable cause) {
        if (closeCause == null) {
            closeCause = cause;
        }
        context().close();
    }

    private ChannelHandlerContext context() {
        return requireNonNull(ctx, "ctx");
    }

    private void channelClosed() {
        Throwable cause = closeCause != null ? closeCause
                : new AmiConnectionLostException("Asterisk at %s closed the connection".formatted(settings.address()));
        loggedIn.completeExceptionally(new AmiConnectException(
                "Connection to %s closed before the login completed".formatted(settings.address()), cause));
        List<Pending> unfinished = new ArrayList<>(pending.values());
        pending.clear();
        for (Pending closedPending : unfinished) {
            closedPending.cancelTimeout();
            closedPending.result.completeExceptionally(cause);
        }
        completeWhenIdle();
        closed.complete(null);
        onClose.accept(this, cause);
    }

    private AmiConnectionLostException closedByClient() {
        return new AmiConnectionLostException("Connection to %s closed by the client".formatted(settings.address()));
    }

    private static boolean isNotSuccess(AmiFrame frame) {
        return !"Success".equalsIgnoreCase(frame.get("Response"));
    }
}
