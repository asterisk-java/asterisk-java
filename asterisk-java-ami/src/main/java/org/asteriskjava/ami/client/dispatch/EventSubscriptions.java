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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * The event subscriptions of one client. Thread-safe: {@link #accepts(Class)} is called on the I/O thread,
 * {@link #deliver(ManagerEvent)} on the callback thread, subscriptions are added and closed on any thread.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class EventSubscriptions {
    private static final Logger logger = LoggerFactory.getLogger(EventSubscriptions.class);

    private final List<Subscription> subscriptions = new CopyOnWriteArrayList<>();

    /**
     * Adds a subscription with the given handlers, in their order.
     *
     * @throws IllegalArgumentException when there are no handlers
     */
    public AmiSubscription add(List<EventHandler<?>> handlers) {
        if (handlers.isEmpty()) {
            throw new IllegalArgumentException("handlers must not be empty");
        }
        Subscription subscription = new Subscription(List.copyOf(handlers));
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

    private final class Subscription implements AmiSubscription {
        private final List<EventHandler<?>> handlers;

        private volatile boolean open = true;

        private Subscription(List<EventHandler<?>> handlers) {
            this.handlers = handlers;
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
