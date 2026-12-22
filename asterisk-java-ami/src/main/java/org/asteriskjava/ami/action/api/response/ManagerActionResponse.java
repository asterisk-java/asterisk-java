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

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.List;

/**
 * Represents a response received from the Asterisk server as the result of a previously sent {@link ManagerAction}.
 * <p>
 * The response can be linked with the action that caused it by looking at the {@code ActionID} attribute, which will
 * match the action id of the corresponding action.
 * <p>
 * Some actions are answered with events after the response, e.g. the list of {@code CoreShowChannels}; the client
 * collects them in {@link #events()}.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 1.0.0
 */
public class ManagerActionResponse {
    private @Nullable ResponseType response;
    private @Nullable Instant dateReceived;
    @AsteriskName("ActionID")
    private @Nullable String actionId;
    private @Nullable String message;
    private ResponseEvents actionEvents = DecodedEvents.NONE;

    public @Nullable ResponseType getResponse() {
        return response;
    }

    public ManagerActionResponse setResponse(@Nullable ResponseType response) {
        this.response = response;
        return this;
    }

    public @Nullable Instant getDateReceived() {
        return dateReceived;
    }

    public ManagerActionResponse setDateReceived(@Nullable Instant dateReceived) {
        this.dateReceived = dateReceived;
        return this;
    }

    public @Nullable String getActionId() {
        return actionId;
    }

    public ManagerActionResponse setActionId(@Nullable String actionId) {
        this.actionId = actionId;
        return this;
    }

    public @Nullable String getMessage() {
        return message;
    }

    public ManagerActionResponse setMessage(@Nullable String message) {
        this.message = message;
        return this;
    }

    /**
     * The events Asterisk sent with the {@code ActionID} of the action after this response, in the order they came,
     * including the one that ends a list (e.g. {@code CoreShowChannelsComplete}); empty when the action has none.
     * <p>
     * In a response from the client each event is decoded when it is read for the first time, on the thread that reads
     * it. Reading throws {@link org.asteriskjava.ami.client.AmiException} when an event cannot be decoded.
     */
    public List<ManagerEvent> events() {
        return actionEvents.all();
    }

    /**
     * The events of {@link #events()} that are instances of the given class, in the same order; the others are
     * not decoded.
     */
    public <E extends ManagerEvent> List<E> events(Class<E> type) {
        return actionEvents.ofType(type);
    }

    /**
     * Sets {@link #events()}, e.g. for a response made in a test.
     */
    public ManagerActionResponse withEvents(List<? extends ManagerEvent> events) {
        return withEvents(new DecodedEvents(List.copyOf(events)));
    }

    /**
     * Sets {@link #events()}; the client calls it when the exchange of the action is complete.
     */
    public ManagerActionResponse withEvents(ResponseEvents events) {
        this.actionEvents = events;
        return this;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("response", response)
                .append("dateReceived", dateReceived)
                .append("actionId", actionId)
                .append("message", message)
                .toString();
    }
}
