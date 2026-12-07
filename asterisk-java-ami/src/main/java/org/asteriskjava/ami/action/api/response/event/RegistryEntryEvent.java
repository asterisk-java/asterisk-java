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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.IaxRegistryAction;
import org.asteriskjava.ami.action.api.SipShowRegistryAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.time.Instant;

/**
 * Event {@code RegistryEntry}, sent in response to {@link IaxRegistryAction}, {@link SipShowRegistryAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class RegistryEntryEvent extends ManagerEvent {
    private @Nullable String host;
    @AsteriskName("DNSmanager")
    private @Nullable Boolean dnsManager;
    private @Nullable String username;
    private @Nullable String perceived;
    @AsteriskDuration
    private @Nullable Duration refresh;
    private @Nullable String state;
    private @Nullable Integer port;
    private @Nullable String domain;
    private @Nullable Integer domainPort;
    private @Nullable Instant registrationTime;

    public @Nullable String getHost() {
        return host;
    }

    public RegistryEntryEvent setHost(@Nullable String host) {
        this.host = host;
        return this;
    }

    public @Nullable Boolean getDnsManager() {
        return dnsManager;
    }

    public RegistryEntryEvent setDnsManager(@Nullable Boolean dnsManager) {
        this.dnsManager = dnsManager;
        return this;
    }

    public @Nullable String getUsername() {
        return username;
    }

    public RegistryEntryEvent setUsername(@Nullable String username) {
        this.username = username;
        return this;
    }

    public @Nullable String getPerceived() {
        return perceived;
    }

    public RegistryEntryEvent setPerceived(@Nullable String perceived) {
        this.perceived = perceived;
        return this;
    }

    public @Nullable Duration getRefresh() {
        return refresh;
    }

    public RegistryEntryEvent setRefresh(@Nullable Duration refresh) {
        this.refresh = refresh;
        return this;
    }

    public @Nullable String getState() {
        return state;
    }

    public RegistryEntryEvent setState(@Nullable String state) {
        this.state = state;
        return this;
    }

    public @Nullable Integer getPort() {
        return port;
    }

    public RegistryEntryEvent setPort(@Nullable Integer port) {
        this.port = port;
        return this;
    }

    public @Nullable String getDomain() {
        return domain;
    }

    public RegistryEntryEvent setDomain(@Nullable String domain) {
        this.domain = domain;
        return this;
    }

    public @Nullable Integer getDomainPort() {
        return domainPort;
    }

    public RegistryEntryEvent setDomainPort(@Nullable Integer domainPort) {
        this.domainPort = domainPort;
        return this;
    }

    public @Nullable Instant getRegistrationTime() {
        return registrationTime;
    }

    public RegistryEntryEvent setRegistrationTime(@Nullable Instant registrationTime) {
        this.registrationTime = registrationTime;
        return this;
    }
}
