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
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * The event subscriptions of one client. Thread-safe: {@link #accepts(Class)} is called on the I/O thread,
 * {@link #deliver(ManagerEvent)}, {@link #connected()}, {@link #disconnected()} and {@link #catchUp()} on the callback
 * thread, subscriptions are added and closed on any thread.
 * <p>
 * A subscription with an action on connect gets no event until the action ran for the current connection: in
 * {@link #connected()} for the subscriptions it finds, in {@link #catchUp()} for one added later while connected.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class EventSubscriptions {
    private static final Logger logger = LoggerFactory.getLogger(EventSubscriptions.class);

    private final List<Subscription> subscriptions = new CopyOnWriteArrayList<>();

    private boolean connected;
    private long currentConnection;

    /**
     * Adds a subscription with the given handlers, in their order.
     *
     * @param onConnected run before the first event of every connection that the subscription gets; {@code null} when
     *                    the subscription gets the events at once
     * @throws IllegalArgumentException when there are no handlers
     */
    public AmiSubscription add(List<EventHandler<?>> handlers, @Nullable Runnable onConnected) {
        if (handlers.isEmpty()) {
            throw new IllegalArgumentException("handlers must not be empty");
        }
        Subscription subscription = new Subscription(List.copyOf(handlers), onConnected);
        subscriptions.add(subscription);
        return subscription;
    }

    /**
     * Whether a handler of an open subscription takes events of the given class.
     */
    public boolean accepts(Class<? extends ManagerEvent> type) {
        for (Subscription subscription : subscriptions) {
            for (EventHandler<?> handler : subscription.handlers) {
                if (handler.accepts(type)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Gives the event to every handler that takes it, in the order of the subscriptions and of the handlers in each.
     * A handler that throws is logged and the others still get the event; a subscription closed meanwhile gets nothing
     * more.
     */
    public void deliver(ManagerEvent event) {
        Class<? extends ManagerEvent> type = event.getClass();
        for (Subscription subscription : subscriptions) {
            if (!subscription.ready) {
                continue;
            }
            for (EventHandler<?> handler : subscription.handlers) {
                if (!subscription.open) {
                    break;
                }
                if (handler.accepts(type)) {
                    try {
                        handler.handle(event);
                    } catch (RuntimeException e) {
                        logger.warn("Handler of {} failed on {} event", handler.eventType().getSimpleName(),
                                event.getEvent(), e);
                    }
                }
            }
        }
    }

    /**
     * The client is connected: runs the action on connect of every open subscription that has one.
     */
    public void connected() {
        connected = true;
        currentConnection++;
        catchUp();
    }

    /**
     * The client is no longer connected.
     */
    public void disconnected() {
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
            Runnable onConnected = subscription.onConnected;
            if (onConnected == null || !subscription.open || subscription.lastConnection == currentConnection) {
                continue;
            }
            subscription.lastConnection = currentConnection;
            try {
                onConnected.run();
            } catch (RuntimeException e) {
                logger.warn("Action on connect of {} failed", subscription, e);
            }
            subscription.ready = true;
        }
    }

    private final class Subscription implements AmiSubscription {
        private final List<EventHandler<?>> handlers;
        private final @Nullable Runnable onConnected;

        private volatile boolean open = true;
        private boolean ready;
        private long lastConnection;

        private Subscription(List<EventHandler<?>> handlers, @Nullable Runnable onConnected) {
            this.handlers = handlers;
            this.onConnected = onConnected;
            ready = onConnected == null;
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
