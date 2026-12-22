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

import org.asteriskjava.ami.action.api.response.ResponseEvents;
import org.asteriskjava.ami.client.AmiException;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * The events of an exchange, each decoded when it is read for the first time, on the thread that reads it. The received
 * lines of an event are kept until then.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class ExchangeEvents implements ResponseEvents {
    private final AsteriskDecoder decoder;
    private final @Nullable String actionId;
    private final List<Entry> entries;

    private @Nullable List<ManagerEvent> all;

    ExchangeEvents(AsteriskDecoder decoder, @Nullable String actionId, List<AmiFrame> frames) {
        this.decoder = decoder;
        this.actionId = actionId;
        entries = new ArrayList<>(frames.size());
        for (AmiFrame frame : frames) {
            entries.add(new Entry(new ReceivedEvent(frame)));
        }
    }

    @Override
    public synchronized List<ManagerEvent> all() {
        List<ManagerEvent> events = all;
        if (events == null) {
            List<ManagerEvent> decoded = new ArrayList<>(entries.size());
            for (Entry entry : entries) {
                decoded.add(entry.event());
            }
            events = List.copyOf(decoded);
            all = events;
        }
        return events;
    }

    @Override
    public synchronized <E extends ManagerEvent> List<E> ofType(Class<E> type) {
        List<E> matching = new ArrayList<>();
        for (Entry entry : entries) {
            if (type.isAssignableFrom(entry.type)) {
                matching.add(type.cast(entry.event()));
            }
        }
        return matching;
    }

    private final class Entry {
        private final Class<? extends ManagerEvent> type;
        private @Nullable ReceivedEvent received;
        private @Nullable ManagerEvent decoded;

        private Entry(ReceivedEvent received) {
            this.type = received.type();
            this.received = received;
        }

        private ManagerEvent event() {
            ReceivedEvent undecoded = received;
            if (undecoded != null) {
                decoded = decode(undecoded);
                received = null;
            }
            return requireNonNull(decoded, "decoded");
        }

        private ManagerEvent decode(ReceivedEvent undecoded) {
            try {
                return undecoded.decode(decoder);
            } catch (RuntimeException e) {
                throw new AmiException("Could not decode %s of the answer with ActionID %s".formatted(
                        type.getSimpleName(), actionId), e);
            }
        }
    }
}
