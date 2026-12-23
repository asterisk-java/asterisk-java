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

import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.client.transport.AmiSessionSettings;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.time.ZoneId;
import java.util.Set;

/**
 * Settings of an {@link AmiClient}, built by {@link AmiClient.Builder}. A {@code null} auth type means login with the
 * secret in clear text, a {@code null} keepalive interval disables keepalive, a {@code null} reconnect delay disables
 * reconnect.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
record AmiClientConfig(
        String host,
        int port,
        String username,
        String secret,
        @Nullable AuthType authType,
        Set<EventMask> eventMask,
        ZoneId asteriskZone,
        Duration connectTimeout,
        Duration actionTimeout,
        Duration shutdownTimeout,
        @Nullable Duration keepAliveInterval,
        @Nullable Duration keepAliveTimeout,
        @Nullable Duration reconnectInitialDelay,
        @Nullable Duration reconnectMaxDelay,
        int maxPendingEvents
) {
    String address() {
        return "%s:%d".formatted(host, port);
    }

    AmiSessionSettings sessionSettings() {
        return new AmiSessionSettings(address(), username, secret, authType, eventMask, keepAliveInterval,
                keepAliveTimeout);
    }

    @Override
    public String toString() {
        return """
                AmiClientConfig[host=%s, port=%d, username=%s, secret=***, authType=%s, eventMask=%s, \
                asteriskZone=%s, connectTimeout=%s, actionTimeout=%s, shutdownTimeout=%s, keepAliveInterval=%s, \
                keepAliveTimeout=%s, reconnectInitialDelay=%s, reconnectMaxDelay=%s, maxPendingEvents=%d]"""
                .formatted(host, port, username, authType == null ? "plain" : authType, eventMask, asteriskZone,
                        connectTimeout, actionTimeout, shutdownTimeout, keepAliveInterval, keepAliveTimeout,
                        reconnectInitialDelay, reconnectMaxDelay, maxPendingEvents);
    }
}
