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

import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.EventMask;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

import static java.util.Objects.requireNonNull;
import static org.asteriskjava.ami.action.api.EventMask.ALL;
import static org.asteriskjava.ami.action.api.EventMask.CALL;
import static org.asteriskjava.ami.action.api.EventMask.ON;

/**
 * What one AMI session needs to log in and keep the connection alive.
 *
 * @param address           {@code host:port} of Asterisk, for messages
 * @param username          user of {@code manager.conf}
 * @param secret            secret of the user
 * @param authType          digest of the challenge login; {@code null} logs in with the secret in clear text
 * @param events            event mask sent with the login ({@code Events}), not empty
 * @param keepAliveInterval silence after which {@code Ping} is sent; {@code null} turns keepalive off
 * @param keepAliveTimeout  how long to wait for the answer to {@code Ping}
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public record AmiSessionSettings(
        String address,
        String username,
        String secret,
        @Nullable AuthType authType,
        Set<EventMask> events,
        @Nullable Duration keepAliveInterval,
        @Nullable Duration keepAliveTimeout
) {
    public AmiSessionSettings {
        requireNonNull(events, "events");
        if (events.isEmpty()) {
            throw new IllegalArgumentException("events must not be empty");
        }
        events = Collections.unmodifiableSet(EnumSet.copyOf(events));
    }

    /**
     * Whether the event mask lets call events through, e.g. {@code OriginateResponse}.
     */
    public boolean receivesCallEvents() {
        return events.contains(ON) || events.contains(ALL) || events.contains(CALL);
    }

    @Override
    public String toString() {
        return """
                AmiSessionSettings[address=%s, username=%s, secret=***, authType=%s, events=%s, \
                keepAliveInterval=%s, keepAliveTimeout=%s]"""
                .formatted(address, username, authType == null ? "plain" : authType, events, keepAliveInterval,
                        keepAliveTimeout);
    }
}
