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
package org.asteriskjava.ami.client;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.nio.NioIoHandler;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.util.concurrent.DefaultThreadFactory;
import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.client.dispatch.CallbackExecutor;
import org.asteriskjava.ami.client.transport.AmiConnection;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSED;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSING;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTED;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTING;
import static org.asteriskjava.ami.client.AmiConnectionState.DISCONNECTED;
import static org.asteriskjava.ami.client.AmiConnectionState.RECONNECTING;

/**
 * Client of the Asterisk Manager Interface (AMI): one TCP connection to one Asterisk, logged in as one user of its
 * {@code manager.conf}.
 * <pre>{@code
 * try (AmiClient client = AmiClient.builder()
 *         .host("pbx.example.com")
 *         .credentials("admin", "secret")
 *         .build()) {
 *     client.addStateListener(change -> System.out.println("AMI " + change.current()));
 *     client.start();
 *     client.awaitConnected(Duration.ofSeconds(10));
 *     // ...
 * }
 * }</pre>
 * {@link #start()} returns at once; the client connects and logs in in the background and repeats failed attempts.
 * {@link #awaitConnected(Duration)} waits for the connection when the caller needs it, e.g. a command line tool;
 * a server application may just start the client and follow its state. Once connected, the client keeps the
 * connection alive: it sends {@code Ping} when Asterisk has been silent for the keepalive interval and treats a missing
 * answer as a lost connection, and it connects and logs in again when the connection is lost. {@link #close()} logs off
 * and stops the threads of the client.
 * <p>
 * The client is thread-safe. Its network I/O runs on one Netty event loop thread of its own. State listeners run one at
 * a time and in order on a callback thread, never on the I/O thread: a virtual thread on Java 21 and later, one
 * platform thread of the client on older Java.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiClient implements AutoCloseable {
    public static final int DEFAULT_PORT = 5038;
    public static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);
    public static final Duration DEFAULT_KEEP_ALIVE_INTERVAL = Duration.ofSeconds(20);
    public static final Duration DEFAULT_KEEP_ALIVE_TIMEOUT = Duration.ofSeconds(10);
    public static final Duration DEFAULT_RECONNECT_INITIAL_DELAY = Duration.ofSeconds(1);
    public static final Duration DEFAULT_RECONNECT_MAX_DELAY = Duration.ofSeconds(30);

    private static final Logger logger = LoggerFactory.getLogger(AmiClient.class);
    private static final Duration LOGOFF_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration SHUTDOWN_TIMEOUT = Duration.ofSeconds(2);

    private final AmiClientConfig config;
    private final AsteriskEncoder encoder = new AsteriskEncoder();
    private final EventLoopGroup group;
    private final EventLoop eventLoop;
    private final Bootstrap bootstrap;
    private final CallbackExecutor callbackExecutor;
    private final Backoff backoff;
    private final ConnectionEvents connectionEvents = new ConnectionEvents();
    private final List<AmiConnectionStateListener> stateListeners = new CopyOnWriteArrayList<>();
    private final AtomicBoolean closeStarted = new AtomicBoolean();
    private final CompletableFuture<Void> terminated = new CompletableFuture<>();
    private final Lock stateLock = new ReentrantLock();
    private final Condition stateChanged = stateLock.newCondition();

    private volatile AmiConnectionState state = DISCONNECTED;
    private volatile Throwable lastFailure;
    private volatile boolean started;

    private AmiConnection connection;
    private AmiConnection opening;
    private ScheduledFuture<?> retryTask;
    private int failedAttempts;

    private AmiClient(AmiClientConfig config) {
        this.config = config;
        callbackExecutor = CallbackExecutor.create();
        backoff = config.reconnect() ? new Backoff(config.reconnectInitialDelay(), config.reconnectMaxDelay()) : null;
        group = new MultiThreadIoEventLoopGroup(1, new DefaultThreadFactory("asterisk-java-ami-io"),
                NioIoHandler.newFactory());
        eventLoop = group.next();
        bootstrap = new Bootstrap()
                .group(eventLoop)
                .channel(NioSocketChannel.class)
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (int) Math.min(Integer.MAX_VALUE,
                        config.connectTimeout().toMillis()))
                .option(ChannelOption.TCP_NODELAY, true)
                .option(ChannelOption.SO_KEEPALIVE, true);
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * Starts connecting and logging in, in the background, and returns at once. A failed attempt is repeated with the
     * reconnect delays until one succeeds or the client is closed; with reconnect off the client makes one attempt.
     * Does nothing when the client is already connecting or connected.
     *
     * @throws IllegalStateException when the client is closed
     */
    public void start() {
        if (closeStarted.get()) {
            throw new IllegalStateException("%s is closed".formatted(this));
        }
        if (state == DISCONNECTED) {
            lastFailure = null;
        }
        started = true;
        try {
            eventLoop.execute(this::startConnecting);
        } catch (RejectedExecutionException e) {
            throw new IllegalStateException("%s is closed".formatted(this), e);
        }
    }

    /**
     * Waits until the client is connected. The client goes on trying in the background when this method throws.
     *
     * @throws AmiAuthenticationException when Asterisk rejected the last login
     * @throws AmiConnectException        when the client is not connected within the timeout, or stopped trying
     *                                    because reconnect is off; the last failure is the cause
     * @throws IllegalStateException      when the client is not started or is closed
     */
    public void awaitConnected(Duration timeout) {
        long deadline = System.nanoTime() + requireNonNull(timeout, "timeout").toNanos();
        stateLock.lock();
        try {
            while (true) {
                AmiConnectionState current = state;
                Throwable failure = lastFailure;
                if (current == CONNECTED) {
                    return;
                }
                if (current == CLOSING || current == CLOSED) {
                    throw new IllegalStateException("%s is closed".formatted(this));
                }
                if (failure instanceof AmiAuthenticationException) {
                    throw new AmiAuthenticationException(failure.getMessage(), failure);
                }
                if (current == DISCONNECTED && !started) {
                    throw new IllegalStateException("%s is not started".formatted(this));
                }
                if (current == DISCONNECTED && failure != null) {
                    throw new AmiConnectException("Not connected to %s".formatted(config.address()), failure);
                }
                long remaining = deadline - System.nanoTime();
                if (remaining <= 0) {
                    throw new AmiConnectException("Not connected to %s within %s".formatted(config.address(), timeout),
                            failure);
                }
                stateChanged.awaitNanos(remaining);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AmiConnectException("Interrupted while waiting for the connection to %s"
                    .formatted(config.address()), e);
        } finally {
            stateLock.unlock();
        }
    }

    public AmiConnectionState state() {
        return state;
    }

    /**
     * Adds a listener of the state of the connection; it receives the changes that happen after it was added.
     */
    public void addStateListener(AmiConnectionStateListener listener) {
        stateListeners.add(requireNonNull(listener, "listener"));
    }

    public void removeStateListener(AmiConnectionStateListener listener) {
        stateListeners.remove(listener);
    }

    /**
     * Logs off when connected, stops reconnecting and stops the threads of the client. Waits for the logoff at most a
     * few seconds. The client cannot be connected again. Calling it again does nothing.
     */
    @Override
    public void close() {
        if (closeStarted.compareAndSet(false, true)) {
            try {
                CompletableFuture<Void> disconnected = new CompletableFuture<>();
                try {
                    eventLoop.execute(() -> beginClose(disconnected));
                } catch (RejectedExecutionException e) {
                    disconnected.complete(null);
                }
                disconnected.join();
            } finally {
                group.shutdownGracefully(0, SHUTDOWN_TIMEOUT.toMillis(), MILLISECONDS).awaitUninterruptibly();
                changeState(CLOSED, null);
                callbackExecutor.shutdown();
                terminated.complete(null);
            }
        }
        terminated.join();
    }

    @Override
    public String toString() {
        return "AmiClient[%s@%s, %s]".formatted(config.username(), config.address(), state);
    }

    private void startConnecting() {
        if (state != DISCONNECTED) {
            return;
        }
        failedAttempts = 0;
        changeState(CONNECTING, null);
        connectAttempt();
    }

    private void connectAttempt() {
        retryTask = null;
        if (!isConnecting()) {
            return;
        }
        openConnection().whenComplete((opened, error) -> {
            if (!isConnecting()) {
                if (opened != null) {
                    opened.close();
                }
            } else if (error != null) {
                attemptFailed(error);
            } else {
                connection = opened;
                lastFailure = null;
                logger.info("{} to {} as {}", state == RECONNECTING ? "Reconnected" : "Connected", config.address(),
                        config.username());
                changeState(CONNECTED, null);
            }
        });
    }

    private void attemptFailed(Throwable error) {
        recordFailure(error);
        if (backoff == null) {
            logger.warn("Could not connect to {}: {}", config.address(), describe(error));
            changeState(DISCONNECTED, error);
            return;
        }
        Duration delay = backoff.delay(failedAttempts++, ThreadLocalRandom.current().nextDouble());
        logger.warn("Could not connect to {} (attempt {}), next attempt in {}: {}", config.address(), failedAttempts,
                delay, describe(error));
        scheduleAttempt(delay);
    }

    private void scheduleAttempt(Duration delay) {
        retryTask = eventLoop.schedule(this::connectAttempt, delay.toNanos(), NANOSECONDS);
    }

    private boolean isConnecting() {
        return state == CONNECTING || state == RECONNECTING;
    }

    private CompletableFuture<AmiConnection> openConnection() {
        AmiConnection attempt = new AmiConnection(config.sessionSettings(), encoder, connectionEvents);
        opening = attempt;
        CompletableFuture<AmiConnection> result = new CompletableFuture<>();
        AmiConnectException timedOut = new AmiConnectException("Could not connect to %s and log in within %s"
                .formatted(config.address(), config.connectTimeout()));
        ScheduledFuture<?> deadline = eventLoop.schedule(() -> result.completeExceptionally(timedOut),
                config.connectTimeout().toNanos(), NANOSECONDS);
        bootstrap.clone()
                .handler(new ChannelInitializer<>() {
                    @Override
                    protected void initChannel(Channel channel) {
                        attempt.initChannel(channel);
                    }
                })
                .connect(config.host(), config.port())
                .addListener((ChannelFutureListener) future -> {
                    if (!future.isSuccess()) {
                        result.completeExceptionally(new AmiConnectException(
                                "Could not connect to %s".formatted(config.address()), future.cause()));
                        return;
                    }
                    attempt.loggedIn().whenComplete((ignored, error) -> {
                        if (error == null) {
                            result.complete(attempt);
                        } else {
                            result.completeExceptionally(error);
                        }
                    });
                });
        CompletableFuture<AmiConnection> opened = new CompletableFuture<>();
        result.whenComplete((connected, error) -> {
            deadline.cancel(false);
            if (opening == attempt) {
                opening = null;
            }
            if (error == null) {
                opened.complete(connected);
            } else {
                attempt.close();
                opened.completeExceptionally(error);
            }
        });
        return opened;
    }

    private void connectionClosed(AmiConnection closed, Throwable cause) {
        if (closed != connection) {
            return;
        }
        connection = null;
        if (state != CONNECTED) {
            return;
        }
        recordFailure(cause);
        if (backoff == null) {
            logger.warn("Connection to {} lost: {}", config.address(), describe(cause));
            changeState(DISCONNECTED, cause);
            return;
        }
        logger.warn("Connection to {} lost, reconnecting: {}", config.address(), describe(cause));
        changeState(RECONNECTING, cause);
        failedAttempts = 0;
        scheduleAttempt(backoff.delay(failedAttempts++, ThreadLocalRandom.current().nextDouble()));
    }

    private void beginClose(CompletableFuture<Void> disconnected) {
        try {
            changeState(CLOSING, null);
            if (retryTask != null) {
                retryTask.cancel(false);
                retryTask = null;
            }
            if (opening != null) {
                opening.close();
            }
            AmiConnection current = connection;
            connection = null;
            if (current == null) {
                disconnected.complete(null);
            } else {
                current.logoff(LOGOFF_TIMEOUT).whenComplete((ignored, error) -> disconnected.complete(null));
            }
        } catch (RuntimeException e) {
            disconnected.complete(null);
            throw e;
        }
    }

    private void changeState(AmiConnectionState newState, Throwable cause) {
        AmiConnectionState previous = state;
        if (previous == newState) {
            return;
        }
        state = newState;
        signalStateChanged();
        logger.debug("{}: {} -> {}", config.address(), previous, newState);
        AmiConnectionStateChange change = new AmiConnectionStateChange(previous, newState, cause);
        runLater(() -> {
            for (AmiConnectionStateListener listener : stateListeners) {
                try {
                    listener.stateChanged(change);
                } catch (RuntimeException e) {
                    logger.warn("State listener {} failed on {}", listener, change, e);
                }
            }
        });
    }

    private void recordFailure(Throwable failure) {
        lastFailure = failure;
        signalStateChanged();
    }

    private void signalStateChanged() {
        stateLock.lock();
        try {
            stateChanged.signalAll();
        } finally {
            stateLock.unlock();
        }
    }

    private void runLater(Runnable task) {
        try {
            callbackExecutor.execute(task);
        } catch (RejectedExecutionException e) {
            logger.warn("Callback executor of {} rejected a callback", this, e);
        }
    }

    private static String describe(Throwable cause) {
        return cause.getMessage() != null ? cause.getMessage() : cause.toString();
    }

    private final class ConnectionEvents implements AmiConnection.Listener {
        @Override
        public void closed(AmiConnection source, Throwable cause) {
            connectionClosed(source, cause);
        }
    }

    /**
     * Settings of an {@link AmiClient}. Only {@link #host(String)} and {@link #credentials(String, String)} are
     * required.
     */
    public static final class Builder {
        private String host;
        private int port = DEFAULT_PORT;
        private String username;
        private String secret;
        private AuthType authType = AuthType.MD5;
        private Duration connectTimeout = DEFAULT_CONNECT_TIMEOUT;
        private Duration keepAliveInterval = DEFAULT_KEEP_ALIVE_INTERVAL;
        private Duration keepAliveTimeout = DEFAULT_KEEP_ALIVE_TIMEOUT;
        private Duration reconnectInitialDelay = DEFAULT_RECONNECT_INITIAL_DELAY;
        private Duration reconnectMaxDelay = DEFAULT_RECONNECT_MAX_DELAY;

        private Builder() {
        }

        /**
         * Host name or address of Asterisk.
         */
        public Builder host(String host) {
            this.host = requireNonNull(host, "host");
            return this;
        }

        /**
         * AMI port; {@value AmiClient#DEFAULT_PORT} by default.
         */
        public Builder port(int port) {
            if (port < 1 || port > 65535) {
                throw new IllegalArgumentException("port must be between 1 and 65535, was %d".formatted(port));
            }
            this.port = port;
            return this;
        }

        /**
         * A user of {@code manager.conf} and its secret. The client logs in with the MD5 challenge, so the secret is
         * never sent, unless {@link #plainLogin()} is set.
         */
        public Builder credentials(String username, String secret) {
            this.username = requireNonNull(username, "username");
            this.secret = requireNonNull(secret, "secret");
            return this;
        }

        /**
         * Logs in with the secret in clear text instead of the MD5 challenge.
         *
         * @deprecated the secret goes over the network in clear text; the default MD5 challenge never sends it
         */
        @Deprecated
        public Builder plainLogin() {
            authType = null;
            return this;
        }

        /**
         * How long opening the connection and logging in may take together in one attempt;
         * {@link AmiClient#DEFAULT_CONNECT_TIMEOUT} by default.
         */
        public Builder connectTimeout(Duration connectTimeout) {
            this.connectTimeout = positive(connectTimeout, "connectTimeout");
            return this;
        }

        /**
         * Sends {@code Ping} when nothing has come from Asterisk for {@code interval} and treats the connection as lost
         * when the answer does not come within {@code timeout}; {@link AmiClient#DEFAULT_KEEP_ALIVE_INTERVAL} and
         * {@link AmiClient#DEFAULT_KEEP_ALIVE_TIMEOUT} by default.
         */
        public Builder keepAlive(Duration interval, Duration timeout) {
            keepAliveInterval = positive(interval, "interval");
            keepAliveTimeout = positive(timeout, "timeout");
            return this;
        }

        /**
         * Turns keepalive off: a connection that stopped passing data without being closed stays unnoticed.
         */
        public Builder noKeepAlive() {
            keepAliveInterval = null;
            keepAliveTimeout = null;
            return this;
        }

        /**
         * Repeats failed connect attempts after {@link AmiClient#start()} and connects again when the connection is
         * lost: the first repeated attempt after {@code initialDelay}, each next one after twice the previous delay, at
         * most {@code maxDelay}; every delay is randomized between half and all of its value. Attempts go on until one
         * succeeds or the client is closed. {@link AmiClient#DEFAULT_RECONNECT_INITIAL_DELAY} and
         * {@link AmiClient#DEFAULT_RECONNECT_MAX_DELAY} by default.
         */
        public Builder reconnect(Duration initialDelay, Duration maxDelay) {
            positive(initialDelay, "initialDelay");
            positive(maxDelay, "maxDelay");
            if (maxDelay.compareTo(initialDelay) < 0) {
                throw new IllegalArgumentException("maxDelay %s is shorter than initialDelay %s"
                        .formatted(maxDelay, initialDelay));
            }
            reconnectInitialDelay = initialDelay;
            reconnectMaxDelay = maxDelay;
            return this;
        }

        /**
         * Turns reconnect off: the client makes one connect attempt after {@link AmiClient#start()}, and a failed
         * attempt or a lost connection makes it {@link AmiConnectionState#DISCONNECTED}.
         */
        public Builder noReconnect() {
            reconnectInitialDelay = null;
            reconnectMaxDelay = null;
            return this;
        }

        /**
         * @throws IllegalStateException when the host or the credentials are missing
         */
        public AmiClient build() {
            if (host == null) {
                throw new IllegalStateException("host is required");
            }
            if (username == null) {
                throw new IllegalStateException("credentials are required");
            }
            AmiClientConfig config = new AmiClientConfig(host, port, username, secret, authType, connectTimeout,
                    keepAliveInterval, keepAliveTimeout, reconnectInitialDelay, reconnectMaxDelay);
            return new AmiClient(config);
        }

        private static Duration positive(Duration duration, String name) {
            requireNonNull(duration, name);
            if (duration.isNegative() || duration.isZero()) {
                throw new IllegalArgumentException("%s must be positive, was %s".formatted(name, duration));
            }
            return duration;
        }
    }
}
