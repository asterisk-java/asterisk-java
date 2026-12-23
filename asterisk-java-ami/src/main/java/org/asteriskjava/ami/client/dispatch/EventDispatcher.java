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
package org.asteriskjava.ami.client.dispatch;

import org.asteriskjava.ami.client.AmiSubscription;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;

/**
 * Delivers received events to the handlers of some subscriptions, one at a time and in the order they came, on a
 * {@link CallbackExecutor}: the one of the client, shared with its other callbacks, or one of its own
 * ({@link #onOwnThread}).
 * <p>
 * At most {@code limit} events wait for the handlers; an event that comes when that many wait is dropped and the
 * subscriptions that take it lose it (see {@link EventSubscriptions}). Only events count: the other callbacks of the
 * executor are never dropped. An event that waited longer than 1 s for its handlers is logged, at most once every
 * 10 s.
 * <p>
 * {@link #whenDrained()} tells when the handlers are done with the events queued so far. After {@link #close()} it
 * drops the events still waiting and the ones that come, and runs no action on connect.
 * <p>
 * {@link #offer} is called on the I/O thread only, the other methods on any thread.
 *
 * @param <T> the received event, before it is decoded
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class EventDispatcher<T> {
    private static final Logger logger = LoggerFactory.getLogger(EventDispatcher.class);
    private static final long LAG_WARNING = SECONDS.toNanos(1);
    private static final long LAG_WARNING_INTERVAL = SECONDS.toNanos(10);

    private final String name;
    private final CallbackExecutor executor;
    private final boolean ownsExecutor;
    private final int limit;
    private final EventDecoder<T> decoder;
    private final LongSupplier clock;
    private final EventSubscriptions subscriptions;
    private final AtomicInteger pending = new AtomicInteger();

    private volatile boolean closed;

    // Used only by the callbacks of the executor, which run one at a time.
    private boolean lagWarned;
    private long lastLagWarning;

    /**
     * A dispatcher on an executor that it shares with other callbacks and does not stop.
     *
     * @param name  the dispatcher in the log
     * @param limit how many events may wait
     */
    public EventDispatcher(String name, CallbackExecutor executor, int limit, EventDecoder<T> decoder) {
        this(name, executor, false, limit, decoder, System::nanoTime);
    }

    /**
     * @param ownsExecutor whether {@link #close()} stops the executor
     * @param clock        the current time in nanoseconds, like {@link System#nanoTime()}
     */
    EventDispatcher(String name, CallbackExecutor executor, boolean ownsExecutor, int limit, EventDecoder<T> decoder,
            LongSupplier clock) {
        if (limit < 1) {
            throw new IllegalArgumentException("limit must be positive, was %d".formatted(limit));
        }
        this.name = requireNonNull(name, "name");
        this.executor = requireNonNull(executor, "executor");
        this.ownsExecutor = ownsExecutor;
        this.limit = limit;
        this.decoder = requireNonNull(decoder, "decoder");
        this.clock = clock;
        subscriptions = new EventSubscriptions(clock, EventSubscriptions.RANDOM_JITTER);
    }

    /**
     * A dispatcher on a callback thread of its own ({@link CallbackExecutor#create()}), which {@link #close()} stops
     * after the callbacks queued before.
     *
     * @param name  the dispatcher in the log
     * @param limit how many events may wait
     */
    public static <T> EventDispatcher<T> onOwnThread(String name, int limit, EventDecoder<T> decoder) {
        return new EventDispatcher<>(name, CallbackExecutor.create(), true, limit, decoder, System::nanoTime);
    }

    /**
     * Adds a subscription with the given handlers, see {@link EventSubscriptions#add(List, Runnable)}. Its action on
     * connect runs on the executor, at once when the client is connected.
     */
    public AmiSubscription add(List<EventHandler<?>> handlers, @Nullable Runnable onConnected) {
        AmiSubscription subscription = subscriptions.add(handlers, onConnected);
        if (onConnected != null) {
            run(subscriptions::catchUp);
        }
        return subscription;
    }

    /**
     * Hands a received event to the executor when a subscription takes it, or drops it when {@code limit} events
     * wait.
     */
    public void offer(T event) {
        if (closed) {
            return;
        }
        Class<? extends ManagerEvent> type = decoder.type(event);
        if (!subscriptions.accepts(type)) {
            return;
        }
        if (pending.get() >= limit) {
            if (subscriptions.markLost(type)) {
                run(subscriptions::handleGaps);
            }
            return;
        }
        pending.incrementAndGet();
        try {
            executor.execute(new Entry(event, type, clock.getAsLong()));
        } catch (RejectedExecutionException e) {
            pending.decrementAndGet();
            if (!closed) {
                logger.warn("Callback executor of {} rejected an event", name, e);
            }
        }
    }

    /**
     * Marks the client connected, after the events queued so far.
     */
    public void markConnected() {
        run(subscriptions::markConnected);
    }

    /**
     * Marks the client no longer connected, after the events queued so far.
     */
    public void markDisconnected() {
        run(subscriptions::markDisconnected);
    }

    /**
     * Drops the events still waiting for the handlers and the ones that come later; the actions on connect no longer
     * run. Stops the executor when the dispatcher owns it. Calling it again does nothing more.
     *
     * @return how many events waited and are dropped
     */
    public int close() {
        closed = true;
        if (ownsExecutor) {
            executor.shutdown();
        }
        return pending.get();
    }

    /**
     * Completes once the executor ran the callbacks queued so far, the handlers of the waiting events among them; at
     * once when called on the thread of the executor, which cannot wait for itself.
     */
    public CompletableFuture<@Nullable Void> whenDrained() {
        CompletableFuture<@Nullable Void> drained = new CompletableFuture<>();
        if (executor.isCallbackThread()) {
            drained.complete(null);
            return drained;
        }
        try {
            executor.execute(() -> drained.complete(null));
        } catch (RejectedExecutionException e) {
            drained.complete(null);
        }
        return drained;
    }

    @Override
    public String toString() {
        return name;
    }

    private void run(Runnable task) {
        if (closed) {
            return;
        }
        try {
            executor.execute(() -> {
                if (!closed) {
                    task.run();
                }
            });
        } catch (RejectedExecutionException e) {
            if (!closed) {
                logger.warn("Callback executor of {} rejected a callback", name, e);
            }
        }
    }

    private final class Entry implements Runnable, Supplier<@Nullable ManagerEvent> {
        private final T event;
        private final Class<? extends ManagerEvent> type;
        private final long receivedAt;

        private Entry(T event, Class<? extends ManagerEvent> type, long receivedAt) {
            this.event = event;
            this.type = type;
            this.receivedAt = receivedAt;
        }

        @Override
        public void run() {
            int waiting = pending.decrementAndGet();
            if (closed) {
                return;
            }
            warnIfLagging(waiting);
            subscriptions.deliver(type, this);
        }

        @Override
        public @Nullable ManagerEvent get() {
            return decoder.decode(event);
        }

        private void warnIfLagging(int waiting) {
            long now = clock.getAsLong();
            long age = now - receivedAt;
            if (age > LAG_WARNING && (!lagWarned || now - lastLagWarning >= LAG_WARNING_INTERVAL)) {
                lagWarned = true;
                lastLagWarning = now;
                logger.warn("""
                        Events of {} wait {} ms for their handlers, {} more are waiting (at most {}); events that \
                        come when {} wait are dropped""", name, NANOSECONDS.toMillis(age), waiting, limit, limit);
            }
        }
    }
}
