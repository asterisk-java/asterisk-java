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

/**
 * Handlers of events of several classes, subscribed together with {@link AmiEvents#subscribe(AmiEventHandlers)}.
 * Immutable: the same handlers can be subscribed to several clients.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiEventHandlers {
    private final List<EventHandler<?>> handlers;

    private AmiEventHandlers(List<EventHandler<?>> handlers) {
        this.handlers = List.copyOf(handlers);
    }

    public static Builder builder() {
        return new Builder();
    }

    List<EventHandler<?>> handlers() {
        return handlers;
    }

    @Override
    public String toString() {
        return "AmiEventHandlers%s".formatted(handlers.stream().map(handler -> handler.eventType().getSimpleName())
                .toList());
    }

    public static final class Builder {
        private final List<EventHandler<?>> handlers = new ArrayList<>();

        private Builder() {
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
         * Creates the handlers.
         *
         * @throws IllegalStateException when no handler was added
         */
        public AmiEventHandlers build() {
            if (handlers.isEmpty()) {
                throw new IllegalStateException("at least one handler is required");
            }
            return new AmiEventHandlers(handlers);
        }
    }
}
