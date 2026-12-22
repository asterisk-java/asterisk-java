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
import org.asteriskjava.ami.client.retry.Backoff;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.DoubleSupplier;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/**
 * The event subscriptions of one {@link EventDispatcher}. Thread-safe: {@link #accepts(Class)} and
 * {@link #markLost(Class)} are called on the I/O thread, {@link #deliver}, {@link #handleGaps()},
 * {@link #markConnected()}, {@link #markDisconnected()} and {@link #catchUp()} on the thread of the dispatcher,
 * subscriptions are added and closed on any thread.
 * <p>
 * A subscription with an action on connect gets no event until the action ran for the current connection: in
 * {@link #markConnected()} for the subscriptions it finds, in {@link #catchUp()} for one added later while connected.
 * <p>
 * A subscription with an action on connect that lost events because they were dropped ({@link #markLost(Class)})
 * skips the events it gets until {@link #handleGaps()} runs, which the dispatcher queues behind them when the loss
 * starts, and runs its action again there: the state the action loads covers the events it skipped and lost. A
 * subscription without such an action only gets a warning in the log (see {@link LossReport}).
 * <p>
 * When the action on connect throws, the subscription gets the events anyway, and the action runs again before its
 * first event after a delay that doubles from 1 s up to 30 s, each randomized between half and all of its value, until
 * it succeeds or the client connects again.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class EventSubscriptions {
    static final DoubleSupplier RANDOM_JITTER = () -> ThreadLocalRandom.current().nextDouble();

    private static final Logger logger = LoggerFactory.getLogger(EventSubscriptions.class);
    private static final Backoff LOAD_RETRIES = new Backoff(Duration.ofSeconds(1), Duration.ofSeconds(30));

    private final List<Subscription> subscriptions = new CopyOnWriteArrayList<>();
    private final LongSupplier clock;
    private final DoubleSupplier jitter;

    private boolean connected;
    private long currentConnection;

    public EventSubscriptions() {
        this(System::nanoTime, RANDOM_JITTER);
    }

    /**
     * @param clock  the current time in nanoseconds, like {@link System#nanoTime()}
     * @param jitter a random number from {@code [0, 1)} for the delays of the actions on connect that failed
     */
    EventSubscriptions(LongSupplier clock, DoubleSupplier jitter) {
        this.clock = clock;
        this.jitter = jitter;
    }

    /**
     * Adds a subscription with the given handlers, in their order.
     *
     * @param onConnected run before the first event of every connection that the subscription gets, and again after
     *                    it lost events; {@code null} when the subscription gets the events at once
     * @throws IllegalArgumentException when there are no handlers
     */
    public AmiSubscription add(List<EventHandler<?>> handlers, @Nullable Runnable onConnected) {
        if (handlers.isEmpty()) {
            throw new IllegalArgumentException("handlers must not be empty");
        }
        StateLoader loader = onConnected == null ? null : new StateLoader(onConnected, LOAD_RETRIES, clock, jitter);
        Subscription subscription = new Subscription(List.copyOf(handlers), loader);
        subscriptions.add(subscription);
        return subscription;
    }

    /**
     * Whether a handler of an open subscription takes events of the given class.
     */
    public boolean accepts(Class<? extends ManagerEvent> type) {
        for (Subscription subscription : subscriptions) {
            if (subscription.takes(type)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Records that an event of the given class was dropped, for every subscription that takes it.
     *
     * @return whether a subscription started to lose events, so that {@link #handleGaps()} has to run after the
     * events received so far
     */
    public boolean markLost(Class<? extends ManagerEvent> type) {
        boolean gapStarted = false;
        for (Subscription subscription : subscriptions) {
            if (subscription.takes(type) && subscription.lost.getAndIncrement() == 0) {
                gapStarted = true;
            }
        }
        return gapStarted;
    }

    /**
     * Gives the event to every handler that takes it, in the order of the subscriptions and of the handlers in each.
     */
    public void deliver(ManagerEvent event) {
        deliver(event.getClass(), () -> event);
    }

    /**
     * Gives the event to every handler that takes it, in the order of the subscriptions and of the handlers in each.
     * A handler that throws is logged and the others still get the event; a subscription closed meanwhile gets nothing
     * more.
     *
     * @param event decodes the event, at most once and only when a handler takes it; {@code null} when it cannot be
     *              decoded, then no handler gets it
     */
    public void deliver(Class<? extends ManagerEvent> type, Supplier<? extends @Nullable ManagerEvent> event) {
        // PERF: two loops, one up to the first subscription that takes the event and one that gives the decoded event
        // to the rest, instead of one loop that decodes the event at the first handler that takes it
        // (EventSubscriptionsBenchmark.deliver: 51.0 -> 32.8 ns for 10 subscriptions, 521 -> 266 ns for 100, 6.7 ->
        // 6.9 ns for 1). Traded: the loop is split in two, and the handlers of the first subscription that takes the
        // event are checked twice.
        boolean clientConnected = connected;
        Iterator<Subscription> remaining = subscriptions.iterator();
        while (remaining.hasNext()) {
            Subscription first = remaining.next();
            if (first.getsEvents(clientConnected) && first.takes(type)) {
                ManagerEvent decoded = event.get();
                if (decoded != null) {
                    first.deliver(type, decoded);
                    while (remaining.hasNext()) {
                        Subscription next = remaining.next();
                        if (next.getsEvents(clientConnected)) {
                            next.deliver(type, decoded);
                        }
                    }
                }
                return;
            }
        }
    }

    /**
     * Runs the action on connect of the subscriptions that lost events since it last ran, and warns about the others
     * that lost events.
     */
    public void handleGaps() {
        for (Subscription subscription : subscriptions) {
            subscription.handleGap();
        }
    }

    /**
     * Marks the client connected and runs the action on connect of every open subscription that has one.
     */
    public void markConnected() {
        connected = true;
        currentConnection++;
        catchUp();
    }

    /**
     * Marks the client no longer connected.
     */
    public void markDisconnected() {
        connected = false;
    }

    /**
     * Runs the action on connect of the open subscriptions that have one and have not run it for the current
     * connection, when the client is connected. A subscription gets events once its action ran, also when it threw.
     */
    public void catchUp() {
        if (!connected) {
            return;
        }
        for (Subscription subscription : subscriptions) {
            subscription.catchUp();
        }
    }

    private static void handle(EventHandler<?> handler, ManagerEvent event) {
        try {
            handler.handle(event);
        } catch (RuntimeException e) {
            logger.warn("Handler of {} failed on {} event", handler.eventType().getSimpleName(), event.getEvent(), e);
        }
    }

    private final class Subscription implements AmiSubscription {
        private final List<EventHandler<?>> handlers;
        private final @Nullable StateLoader loader;
        private final AtomicLong lost = new AtomicLong();
        private final LossReport lossReport = new LossReport();

        private volatile boolean open = true;
        private boolean ready;
        private long lastConnection;

        private Subscription(List<EventHandler<?>> handlers, @Nullable StateLoader loader) {
            this.handlers = handlers;
            this.loader = loader;
            ready = loader == null;
        }

        private boolean takes(Class<? extends ManagerEvent> type) {
            for (EventHandler<?> handler : handlers) {
                if (handler.accepts(type)) {
                    return true;
                }
            }
            return false;
        }

        private void deliver(Class<? extends ManagerEvent> type, ManagerEvent event) {
            for (EventHandler<?> handler : handlers) {
                if (!open) {
                    return;
                }
                if (handler.accepts(type)) {
                    handle(handler, event);
                }
            }
        }

        /**
         * Whether the subscription gets the event being delivered: not before its state is loaded, nor while it
         * waits to load it again after a loss.
         */
        private boolean getsEvents(boolean clientConnected) {
            if (!ready) {
                return false;
            }
            StateLoader stateLoader = loader;
            if (lost.get() != 0) {
                if (stateLoader != null && clientConnected) {
                    return false;
                }
                handleGap();
            }
            if (stateLoader != null && clientConnected) {
                stateLoader.retryIfDue(this);
            }
            return true;
        }

        private void handleGap() {
            if (!ready) {
                return;
            }
            long lostEvents = lost.getAndSet(0);
            if (lostEvents == 0 || !open) {
                return;
            }
            lossReport.lost(lostEvents);
            StateLoader stateLoader = loader;
            if (stateLoader != null && connected) {
                long started = clock.getAsLong();
                stateLoader.load(this);
                lossReport.loaded(lost.get() != 0, clock.getAsLong() - started);
            }
            lossReport.warnIfDue(this, clock.getAsLong());
        }

        private void catchUp() {
            StateLoader stateLoader = loader;
            if (stateLoader == null || !open || lastConnection == currentConnection) {
                return;
            }
            lastConnection = currentConnection;
            lost.set(0);
            stateLoader.loadForConnection(this);
            ready = true;
        }

        @Override
        public void close() {
            open = false;
            subscriptions.remove(this);
        }

        @Override
        public String toString() {
            return "AmiSubscription%s".formatted(handlers.stream().map(handler -> handler.eventType().getSimpleName())
                    .toList());
        }
    }
}
