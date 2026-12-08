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

import org.asteriskjava.ami.event.api.ManagerEvent;

import java.util.function.Consumer;

import static java.util.Objects.requireNonNull;

/**
 * A handler of the events of one class and its subclasses.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public record EventHandler<E extends ManagerEvent>(Class<E> eventType, Consumer<? super E> consumer) {
    public EventHandler {
        requireNonNull(eventType, "eventType");
        requireNonNull(consumer, "consumer");
    }

    boolean accepts(Class<? extends ManagerEvent> type) {
        return eventType.isAssignableFrom(type);
    }

    void handle(ManagerEvent event) {
        consumer.accept(eventType.cast(event));
    }
}
