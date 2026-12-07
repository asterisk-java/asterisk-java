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
package org.asteriskjava.ami.test;

import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;

import java.util.List;

/**
 * Result of sending one action: the raw frames and their decoded form.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiExchange {
    private final ManagerAction<?> action;
    private final AmiFrame request;
    private final AmiFrame responseFrame;
    private final ManagerActionResponse response;
    private final List<AmiFrame> eventFrames;
    private final List<Object> events;

    AmiExchange(
            ManagerAction<?> action,
            AmiFrame request,
            AmiFrame responseFrame,
            ManagerActionResponse response,
            List<AmiFrame> eventFrames,
            List<Object> events
    ) {
        this.action = action;
        this.request = request;
        this.responseFrame = responseFrame;
        this.response = response;
        this.eventFrames = List.copyOf(eventFrames);
        this.events = List.copyOf(events);
    }

    public ManagerAction<?> action() {
        return action;
    }

    public AmiFrame request() {
        return request;
    }

    public AmiFrame responseFrame() {
        return responseFrame;
    }

    public <T extends ManagerActionResponse> T response(Class<T> type) {
        return type.cast(response);
    }

    /**
     * Response events (frames with the action's {@code ActionID}) in the order they arrived.
     */
    public List<AmiFrame> eventFrames() {
        return eventFrames;
    }

    /**
     * Decoded response events of the given type; events not declared in {@code @GeneratedEvents} are only available
     * as {@link #eventFrames()}.
     */
    public <T> List<T> events(Class<T> type) {
        return events.stream()
                .filter(type::isInstance)
                .map(type::cast)
                .toList();
    }
}
