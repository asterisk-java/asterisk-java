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
package org.asteriskjava.ami.client.transport;

import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * A completed exchange of one action as received: its response and the events that belong to it, not decoded yet.
 * Immutable.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ActionExchange {
    private final AmiFrame response;
    private final Instant received;
    private final List<AmiFrame> events;

    ActionExchange(AmiFrame response, Instant received, List<AmiFrame> events) {
        this.response = response;
        this.received = received;
        this.events = List.copyOf(events);
    }

    /**
     * Decodes the response into the given class, with the time it was received and the decoded events in
     * {@link ManagerActionResponse#events()}.
     */
    public <R extends ManagerActionResponse> R decode(AsteriskDecoder decoder, Class<R> responseType) {
        R decoded = decoder.decode(response.fields(), responseType);
        decoded.setDateReceived(received);
        if (!events.isEmpty()) {
            List<ManagerEvent> decodedEvents = new ArrayList<>(events.size());
            for (AmiFrame event : events) {
                decodedEvents.add(decoder.decodeEvent(event.fields()));
            }
            decoded.withEvents(decodedEvents);
        }
        return decoded;
    }

    AmiFrame response() {
        return response;
    }

    List<AmiFrame> events() {
        return events;
    }
}
