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

import org.asteriskjava.ami.client.dispatch.EventHandler;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static java.util.Objects.requireNonNull;

/**
 * Handlers of events of several classes, subscribed together with {@link AmiEvents#subscribe(AmiEventHandlers)}, and
 * what they do when events start to come after a time in which they could not get them ({@link AmiReconnects}).
 * Immutable: the same handlers can be subscribed to several clients.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiEventHandlers {
    private final AmiReconnects reconnects;
    private final List<EventHandler<?>> handlers;
    private final boolean ownThread;

    private AmiEventHandlers(AmiReconnects reconnects, List<EventHandler<?>> handlers, boolean ownThread) {
        this.reconnects = reconnects;
        this.handlers = List.copyOf(handlers);
        this.ownThread = ownThread;
    }

    /**
     * Starts handlers that do what {@code reconnects} says when events start to come after a time in which they could
     * not get them: {@link AmiReconnects#onConnected(Runnable)} for handlers that keep state built from events,
     * {@link AmiReconnects#ignore()} for the others.
     */
    public static Builder builder(AmiReconnects reconnects) {
        return new Builder(requireNonNull(reconnects, "reconnects"));
    }

    AmiReconnects reconnects() {
        return reconnects;
    }

    List<EventHandler<?>> handlers() {
        return handlers;
    }

    boolean ownThread() {
        return ownThread;
    }

    @Override
    public String toString() {
        return "AmiEventHandlers%s%s".formatted(handlers.stream().map(handler -> handler.eventType().getSimpleName())
                .toList(), ownThread ? "[own thread]" : "");
    }

    public static final class Builder {
        private final AmiReconnects reconnects;
        private final List<EventHandler<?>> handlers = new ArrayList<>();
        private boolean ownThread;

        private Builder(AmiReconnects reconnects) {
            this.reconnects = reconnects;
        }

        /**
         * Adds a handler of the events of the given class and its subclasses. Handlers get an event in the order they
         * were added.
         */
        public <E extends ManagerEvent> Builder on(Class<E> eventType, Consumer<? super E> handler) {
            handlers.add(new EventHandler<>(eventType, handler));
            return this;
        }

        /**
         * Runs the handlers on a callback thread of their own, with a queue of their own, instead of the callback
         * thread of the client: they still get the events one at a time and in order, but beside the other handlers,
         * the state listeners and the completions of {@code sendAsync}, so a slow handler, e.g. one that blocks on a
         * database, holds up only this subscription and fills up only its own queue. The thread is a virtual thread on
         * Java 21 and later, a platform thread of the subscription on older Java.
         * <p>
         * The handlers then run at the same time as the other callbacks of the client and the handlers of other such
         * subscriptions, in no order with them: an event can come before the completion of the action that caused it,
         * e.g. {@code Newchannel} before the response to an {@code Originate} sent with {@code sendAsync}. State that
         * they share with other callbacks has to be thread-safe.
         * <p>
         * On Java 21 to 23, a virtual thread that blocks inside a {@code synchronized} block or method, e.g. in an older
         * JDBC driver, keeps the platform thread that carries it. When as many handlers block that way as there are
         * processors, all virtual threads of the application wait, the callback thread of the client included. From
         * Java 24 on, a virtual thread releases its carrier there as well.
         * <p>
         * Each such subscription decodes the events it takes on its own thread, so an event that many of them take is
         * decoded many times; handlers that keep up stay on the thread of the client.
         */
        public Builder ownThread() {
            ownThread = true;
            return this;
        }

        /**
         * Creates the handlers.
         *
         * @throws IllegalStateException when no handler was added
         */
        public AmiEventHandlers build() {
            if (handlers.isEmpty()) {
                throw new IllegalStateException("at least one handler is required");
            }
            return new AmiEventHandlers(reconnects, handlers, ownThread);
        }
    }
}
