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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.event.api.ManagerEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Events that are decoded already.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
record DecodedEvents(List<ManagerEvent> all) implements ResponseEvents {
    static final DecodedEvents NONE = new DecodedEvents(List.of());

    @Override
    public <E extends ManagerEvent> List<E> ofType(Class<E> type) {
        List<E> matching = new ArrayList<>();
        for (ManagerEvent event : all) {
            if (type.isInstance(event)) {
                matching.add(type.cast(event));
            }
        }
        return matching;
    }
}
