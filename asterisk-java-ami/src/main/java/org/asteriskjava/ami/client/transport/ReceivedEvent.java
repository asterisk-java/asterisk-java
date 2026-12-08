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

import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.ManagerEventTypes;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * An event that belongs to no pending action, as received: its class is known, the event is not decoded yet.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ReceivedEvent {
    private final AmiFrame frame;
    private final Class<? extends ManagerEvent> type;

    ReceivedEvent(AmiFrame frame) {
        this.frame = frame;
        this.type = ManagerEventTypes.forName(frame.get("Event"));
    }

    /**
     * The class the event decodes to, {@link org.asteriskjava.ami.event.api.UnknownEvent} for a name without a class.
     */
    public Class<? extends ManagerEvent> type() {
        return type;
    }

    public ManagerEvent decode(AsteriskDecoder decoder) {
        return decoder.decodeEvent(frame.fields());
    }

    @Override
    public String toString() {
        return frame.toString();
    }
}
