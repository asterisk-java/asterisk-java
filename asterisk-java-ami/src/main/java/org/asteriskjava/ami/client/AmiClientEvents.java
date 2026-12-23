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

import org.asteriskjava.ami.client.dispatch.CallbackExecutor;
import org.asteriskjava.ami.client.dispatch.EventDecoder;
import org.asteriskjava.ami.client.dispatch.EventDispatcher;
import org.asteriskjava.ami.client.transport.ReceivedEvent;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BooleanSupplier;

import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTED;

/**
 * The {@link AmiEvents} of an {@link AmiClient}: offers the events of its connection, on the I/O thread, to its
 * dispatchers, which decode and deliver those that their subscriptions take: the dispatcher of the client, on its
 * callback thread, and one per subscription with a thread of its own. The client passes the changes of its state to
 * every dispatcher, before the events of a new connection, so that the actions on connect of the subscriptions run
 * before them.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class AmiClientEvents implements AmiEvents {
    private static final Logger logger = LoggerFactory.getLogger(AmiClientEvents.class);

    private final AmiClientConfig config;
    private final BooleanSupplier closed;
    private final EventDecoder<ReceivedEvent> receivedEvents;
    private final EventDispatcher<ReceivedEvent> clientDispatcher;
    private final List<EventDispatcher<ReceivedEvent>> dispatchers = new CopyOnWriteArrayList<>();
    private final Lock lock = new ReentrantLock();

    // Guarded by lock.
    private boolean connected;

    /**
     * @param closed whether {@link AmiClient#close()} was called
     */
    AmiClientEvents(AmiClientConfig config, AsteriskDecoder decoder, CallbackExecutor callbackExecutor,
            BooleanSupplier closed) {
        this.config = config;
        this.closed = closed;
        receivedEvents = new ReceivedEvents(decoder);
        clientDispatcher = new EventDispatcher<>("AmiEvents[%s@%s]".formatted(config.username(), config.address()),
                callbackExecutor, config.maxPendingEvents(), receivedEvents);
        dispatchers.add(clientDispatcher);
    }

    @Override
    public AmiSubscription subscribe(AmiEventHandlers handlers) {
        AmiEventHandlers subscribed = requireNonNull(handlers, "handlers");
        if (closed.getAsBoolean()) {
            throw closedException();
        }
        Runnable onConnected = subscribed.reconnects().connectedAction();
        if (subscribed.ownThread()) {
            return subscribeOnOwnThread(subscribed, onConnected);
        }
        return clientDispatcher.add(subscribed.handlers(), onConnected);
    }

    @Override
    public String toString() {
        return clientDispatcher.toString();
    }

    /**
     * Takes an event of the current connection of the client; called on the I/O thread.
     */
    void received(ReceivedEvent received) {
        for (EventDispatcher<ReceivedEvent> dispatcher : dispatchers) {
            dispatcher.offer(received);
        }
    }

    /**
     * Takes a change of the state of the client, on the thread that changed it, after the events of the connection
     * so far and before the events of the next one.
     */
    void stateChanged(AmiConnectionState state) {
        lock.lock();
        try {
            connected = state == CONNECTED;
            for (EventDispatcher<ReceivedEvent> dispatcher : dispatchers) {
                markState(dispatcher);
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Waits at most the timeout until the callbacks queued so far ran, the handlers of the waiting events among them,
     * except those of the callback thread it is called on. Then drops the events that still wait and stops the threads
     * of the subscriptions with a thread of their own.
     */
    void close(Duration timeout) {
        boolean drained = awaitDrained(timeout);
        int dropped = 0;
        lock.lock();
        try {
            for (EventDispatcher<ReceivedEvent> dispatcher : dispatchers) {
                dropped += dispatcher.close();
            }
        } finally {
            lock.unlock();
        }
        if (dropped > 0) {
            logger.warn("{} closed before its handlers were done, dropped {} waiting events", this, dropped);
        } else if (!drained) {
            logger.warn("{} closed while its callbacks still run", this);
        }
    }

    private boolean awaitDrained(Duration timeout) {
        List<CompletableFuture<?>> drained = new ArrayList<>();
        lock.lock();
        try {
            for (EventDispatcher<ReceivedEvent> dispatcher : dispatchers) {
                drained.add(dispatcher.whenDrained());
            }
        } finally {
            lock.unlock();
        }
        try {
            CompletableFuture.allOf(drained.toArray(new CompletableFuture<?>[0]))
                    .get(NANOSECONDS.convert(timeout), NANOSECONDS);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (ExecutionException | TimeoutException e) {
            return false;
        }
    }

    private AmiSubscription subscribeOnOwnThread(AmiEventHandlers handlers, @Nullable Runnable onConnected) {
        EventDispatcher<ReceivedEvent> dispatcher = EventDispatcher.onOwnThread("%s %s".formatted(this, handlers),
                config.maxPendingEvents(), receivedEvents);
        AmiSubscription subscription = dispatcher.add(handlers.handlers(), onConnected);
        lock.lock();
        try {
            if (closed.getAsBoolean()) {
                dispatcher.close();
                throw closedException();
            }
            markState(dispatcher);
            dispatchers.add(dispatcher);
        } finally {
            lock.unlock();
        }
        return new OwnThreadSubscription(dispatcher, subscription);
    }

    private void markState(EventDispatcher<ReceivedEvent> dispatcher) {
        if (connected) {
            dispatcher.markConnected();
        } else {
            dispatcher.markDisconnected();
        }
    }

    private IllegalStateException closedException() {
        return new IllegalStateException("%s is closed".formatted(this));
    }

    private final class ReceivedEvents implements EventDecoder<ReceivedEvent> {
        private final AsteriskDecoder decoder;

        private ReceivedEvents(AsteriskDecoder decoder) {
            this.decoder = decoder;
        }

        @Override
        public Class<? extends ManagerEvent> type(ReceivedEvent event) {
            return event.type();
        }

        @Override
        public @Nullable ManagerEvent decode(ReceivedEvent event) {
            try {
                return event.decode(decoder);
            } catch (RuntimeException e) {
                logger.warn("Could not decode an event from {}:\n{}", config.address(), event, e);
                return null;
            }
        }
    }

    private final class OwnThreadSubscription implements AmiSubscription {
        private final EventDispatcher<ReceivedEvent> dispatcher;
        private final AmiSubscription subscription;

        private OwnThreadSubscription(EventDispatcher<ReceivedEvent> dispatcher, AmiSubscription subscription) {
            this.dispatcher = dispatcher;
            this.subscription = subscription;
        }

        @Override
        public void close() {
            lock.lock();
            try {
                subscription.close();
                dispatchers.remove(dispatcher);
                dispatcher.close();
            } finally {
                lock.unlock();
            }
        }

        @Override
        public String toString() {
            return subscription.toString();
        }
    }
}
