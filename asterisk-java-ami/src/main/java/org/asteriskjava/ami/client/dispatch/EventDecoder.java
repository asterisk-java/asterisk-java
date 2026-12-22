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
import org.jspecify.annotations.Nullable;

/**
 * Reads the received events of an {@link EventDispatcher}: the class of each one, to find the subscriptions that take
 * it, and the decoded event, only for those.
 *
 * @param <T> the received event, before it is decoded
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public interface EventDecoder<T> {
    /**
     * The class the event decodes to.
     */
    Class<? extends ManagerEvent> type(T event);

    /**
     * Decodes the event; {@code null} when it cannot, then no handler gets it.
     */
    @Nullable ManagerEvent decode(T event);
}
