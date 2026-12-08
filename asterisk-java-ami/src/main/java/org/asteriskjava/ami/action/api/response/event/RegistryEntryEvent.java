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
    private String host;
    @AsteriskName("DNSmanager")
    private Boolean dnsManager;
    private String username;
    private String perceived;
    @AsteriskDuration
    private Duration refresh;
    private String state;
    private Integer port;
    private String domain;
    private Integer domainPort;
    private Instant registrationTime;

    public String getHost() {
        return host;
    }

    public RegistryEntryEvent setHost(String host) {
        this.host = host;
        return this;
    }

    public Boolean getDnsManager() {
        return dnsManager;
    }

    public RegistryEntryEvent setDnsManager(Boolean dnsManager) {
        this.dnsManager = dnsManager;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public RegistryEntryEvent setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getPerceived() {
        return perceived;
    }

    public RegistryEntryEvent setPerceived(String perceived) {
        this.perceived = perceived;
        return this;
    }

    public Duration getRefresh() {
        return refresh;
    }

    public RegistryEntryEvent setRefresh(Duration refresh) {
        this.refresh = refresh;
        return this;
    }

    public String getState() {
        return state;
    }

    public RegistryEntryEvent setState(String state) {
        this.state = state;
        return this;
    }

    public Integer getPort() {
        return port;
    }

    public RegistryEntryEvent setPort(Integer port) {
        this.port = port;
        return this;
    }

    public String getDomain() {
        return domain;
    }

    public RegistryEntryEvent setDomain(String domain) {
        this.domain = domain;
        return this;
    }

    public Integer getDomainPort() {
        return domainPort;
    }

    public RegistryEntryEvent setDomainPort(Integer domainPort) {
        this.domainPort = domainPort;
        return this;
    }

    public Instant getRegistrationTime() {
        return registrationTime;
    }

    public RegistryEntryEvent setRegistrationTime(Instant registrationTime) {
        this.registrationTime = registrationTime;
        return this;
    }
}
