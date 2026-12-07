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

import io.netty.buffer.ByteBufUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.handler.timeout.IdleStateHandler;
import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.ChallengeAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.LogoffAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.client.AmiAuthenticationException;
import org.asteriskjava.ami.client.AmiConnectException;
import org.asteriskjava.ami.client.AmiConnectionLostException;
import org.asteriskjava.ami.client.AmiException;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeoutException;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;

/**
 * One AMI session: the last handler of the pipeline of one TCP connection. It logs in after the banner, matches
 * responses with the actions it sent, pings Asterisk when it has been silent and logs off.
 * <p>
 * Confined to the event loop of its channel: every method runs on it, and so do the completions of the futures it
 * returns.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiConnection extends ChannelInboundHandlerAdapter {
    private static final Logger logger = LoggerFactory.getLogger(AmiConnection.class);
    private static final Logger wireLogger = LoggerFactory.getLogger("org.asteriskjava.ami.wire");
    private static final String ACTION_ID_PREFIX = "ami-";
    private static final String KEEP_ALIVE_HANDLER = "keepAlive";
    private static final String SECRET_LINE = "\r\nSecret: ";

    public interface Listener {
        /**
         * The channel was closed, at any stage.
         */
        void closed(AmiConnection connection, Throwable cause);
    }

    private record Pending(CompletableFuture<AmiFrame> response, ScheduledFuture<?> timeout) {
        void cancelTimeout() {
            if (timeout != null) {
                timeout.cancel(false);
            }
        }
    }

    private final AmiSessionSettings settings;
    private final AsteriskEncoder encoder;
    private final Listener listener;
    private final CompletableFuture<Void> loggedIn = new CompletableFuture<>();
    private final CompletableFuture<Void> closed = new CompletableFuture<>();
    private final Map<String, Pending> pending = new LinkedHashMap<>();

    private ChannelHandlerContext ctx;
    private long actionIdSequence;
    private boolean closeRequested;
    private boolean pingPending;
    private boolean loggingOff;
    private Throwable closeCause;

    public AmiConnection(AmiSessionSettings settings, AsteriskEncoder encoder, Listener listener) {
        this.settings = settings;
        this.encoder = encoder;
        this.listener = listener;
    }

    /**
     * Adds the handlers of an AMI session to a new channel.
     */
    public void initChannel(Channel channel) {
        channel.pipeline().addLast(new AmiFrameDecoder(), this);
    }

    /**
     * Completes when Asterisk accepted the login; fails with {@link AmiAuthenticationException} when it rejected it and
     * with {@link AmiConnectException} when the connection ended before.
     */
    public CompletableFuture<Void> loggedIn() {
        return loggedIn;
    }

    /**
     * Sends {@code Logoff} and closes the channel on the answer or after the timeout.
     *
     * @return completes when the channel is closed
     */
    public CompletableFuture<Void> logoff(Duration timeout) {
        if (ctx == null || !ctx.channel().isActive()) {
            close();
            return CompletableFuture.completedFuture(null);
        }
        loggingOff = true;
        send(new LogoffAction(), timeout).whenComplete((frame, error) -> ctx.close());
        return closed;
    }

    public void close() {
        if (closeCause == null) {
            closeCause = new AmiConnectionLostException("Connection to %s closed by the client"
                    .formatted(settings.address()));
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
        if (settings.authType() == null) {
            login(plainLogin());
        } else {
            challenge(settings.authType());
        }
    }

    private void onFrame(AmiFrame frame) {
        if (!frame.isResponse()) {
            return;
        }
        String actionId = frame.actionId();
        Pending match = actionId == null ? removeOldestPending() : pending.remove(actionId);
        if (match == null) {
            logger.debug("Ignoring a response from {} to no pending action:\n{}", settings.address(), frame);
            return;
        }
        match.cancelTimeout();
        match.response().complete(frame);
    }

    private void challenge(AuthType authType) {
        send(new ChallengeAction().setAuthType(authType), null).whenComplete((frame, error) -> {
            if (error != null) {
                failLogin(error);
            } else if (!isSuccess(frame)) {
                failLogin(rejected(frame));
            } else {
                String key = key(authType, frame.get("Challenge"));
                login(new LoginAction(settings.username(), authType, key));
            }
        });
    }

    private String key(AuthType authType, String challenge) {
        return switch (authType) {
            case MD5 -> md5Hex(challenge + settings.secret());
        };
    }

    @SuppressWarnings("deprecation")
    private LoginAction plainLogin() {
        return new LoginAction(settings.username(), settings.secret());
    }

    private void login(LoginAction loginAction) {
        loginAction.setEvents(EnumSet.of(EventMask.OFF));
        send(loginAction, null).whenComplete((frame, error) -> {
            if (error != null) {
                failLogin(error);
            } else if (!isSuccess(frame)) {
                failLogin(rejected(frame));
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
        if (settings.keepAlive()) {
            IdleStateHandler idleStateHandler = new IdleStateHandler(settings.keepAliveInterval().toNanos(), 0, 0,
                    NANOSECONDS);
            ctx.pipeline().addBefore(ctx.name(), KEEP_ALIVE_HANDLER, idleStateHandler);
        }
    }

    private void ping() {
        if (pingPending || loggingOff) {
            return;
        }
        pingPending = true;
        send(new PingAction(), settings.keepAliveTimeout()).whenComplete((frame, error) -> {
            pingPending = false;
            if (error instanceof TimeoutException) {
                closeWith(new AmiConnectionLostException("Asterisk at %s did not answer Ping within %s"
                        .formatted(settings.address(), settings.keepAliveTimeout())));
            }
        });
    }

    private CompletableFuture<AmiFrame> send(ManagerAction<?> action, Duration timeout) {
        String actionId = ACTION_ID_PREFIX + ++actionIdSequence;
        action.setActionId(actionId);
        String encoded = encoder.encode(action);

        CompletableFuture<AmiFrame> response = new CompletableFuture<>();
        ScheduledFuture<?> timeoutTask = timeout == null ? null
                : ctx.executor().schedule(() -> timeOut(action, timeout), timeout.toNanos(), NANOSECONDS);
        pending.put(actionId, new Pending(response, timeoutTask));

        if (wireLogger.isTraceEnabled()) {
            wireLogger.trace(">>> {}\n{}", settings.address(), masked(encoded));
        }
        ctx.writeAndFlush(ByteBufUtil.writeUtf8(ctx.alloc(), encoded)).addListener(write -> {
            if (!write.isSuccess()) {
                fail(actionId, write.cause());
            }
        });
        return response;
    }

    private void timeOut(ManagerAction<?> action, Duration timeout) {
        Pending timedOut = pending.remove(action.getActionId());
        if (timedOut != null) {
            timedOut.response().completeExceptionally(new TimeoutException("No response to %s (ActionID %s) within %s"
                    .formatted(action.getAction(), action.getActionId(), timeout)));
        }
    }

    private void fail(String actionId, Throwable cause) {
        Pending failed = pending.remove(actionId);
        if (failed != null) {
            failed.cancelTimeout();
            failed.response().completeExceptionally(cause);
        }
    }

    private Pending removeOldestPending() {
        Iterator<Pending> iterator = pending.values().iterator();
        if (!iterator.hasNext()) {
            return null;
        }
        Pending oldest = iterator.next();
        iterator.remove();
        return oldest;
    }

    private void closeWith(Throwable cause) {
        if (closeCause == null) {
            closeCause = cause;
        }
        ctx.close();
    }

    private void channelClosed() {
        Throwable cause = closeCause != null ? closeCause
                : new AmiConnectionLostException("Asterisk at %s closed the connection".formatted(settings.address()));
        loggedIn.completeExceptionally(new AmiConnectException(
                "Connection to %s closed before the login completed".formatted(settings.address()), cause));
        for (Pending closedPending : pending.values()) {
            closedPending.cancelTimeout();
            closedPending.response().completeExceptionally(cause);
        }
        pending.clear();
        closed.complete(null);
        listener.closed(this, cause);
    }

    private static boolean isSuccess(AmiFrame frame) {
        return "Success".equalsIgnoreCase(frame.get("Response"));
    }

    private static String masked(String encoded) {
        int secretLine = encoded.indexOf(SECRET_LINE);
        if (secretLine < 0) {
            return encoded;
        }
        int valueStart = secretLine + SECRET_LINE.length();
        int valueEnd = encoded.indexOf('\r', valueStart);
        return encoded.substring(0, valueStart) + "***" + (valueEnd < 0 ? "" : encoded.substring(valueEnd));
    }
}
