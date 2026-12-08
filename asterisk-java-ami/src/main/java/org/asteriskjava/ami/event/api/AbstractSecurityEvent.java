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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;

import java.time.Instant;

/**
 * Base class for security events: the fields Asterisk sends with every security event ({@code struct
 * ast_security_event_common}).
 *
 * @author Piotr Olaszewski
 * @author Jefferson Alves Reis
 * @author Sean Bright
 * @author kantv
 * @since 4.0.0
 */
public abstract class AbstractSecurityEvent extends ManagerEvent {
    @AsteriskName("EventTV")
    private Instant eventTime;
    private SecurityEventSeverity severity;
    private String service;
    private Integer eventVersion;
    @AsteriskName("AccountID")
    private String accountId;
    @AsteriskName("SessionID")
    private String sessionId;
    private String localAddress;
    private String remoteAddress;
    private String module;
    @AsteriskName("SessionTV")
    private Instant sessionTime;

    /**
     * The time the event was detected.
     */
    public Instant getEventTime() {
        return eventTime;
    }

    public AbstractSecurityEvent setEventTime(Instant eventTime) {
        this.eventTime = eventTime;
        return this;
    }

    /**
     * A relative severity of the security event.
     */
    public SecurityEventSeverity getSeverity() {
        return severity;
    }

    public AbstractSecurityEvent setSeverity(SecurityEventSeverity severity) {
        this.severity = severity;
        return this;
    }

    /**
     * The Asterisk service that raised the security event.
     */
    public String getService() {
        return service;
    }

    public AbstractSecurityEvent setService(String service) {
        this.service = service;
        return this;
    }

    /**
     * The version of this event.
     */
    public Integer getEventVersion() {
        return eventVersion;
    }

    public AbstractSecurityEvent setEventVersion(Integer eventVersion) {
        this.eventVersion = eventVersion;
        return this;
    }

    /**
     * The Service account associated with the security event notification.
     */
    public String getAccountId() {
        return accountId;
    }

    public AbstractSecurityEvent setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    /**
     * A unique identifier for the session in the service that raised the event.
     */
    public String getSessionId() {
        return sessionId;
    }

    public AbstractSecurityEvent setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * The address of the Asterisk service that raised the security event.
     */
    public String getLocalAddress() {
        return localAddress;
    }

    public AbstractSecurityEvent setLocalAddress(String localAddress) {
        this.localAddress = localAddress;
        return this;
    }

    /**
     * The remote address of the entity that caused the security event to be raised.
     */
    public String getRemoteAddress() {
        return remoteAddress;
    }

    public AbstractSecurityEvent setRemoteAddress(String remoteAddress) {
        this.remoteAddress = remoteAddress;
        return this;
    }

    /**
     * If available, the name of the module that raised the event.
     */
    public String getModule() {
        return module;
    }

    public AbstractSecurityEvent setModule(String module) {
        this.module = module;
        return this;
    }

    /**
     * The timestamp reported by the session.
     */
    public Instant getSessionTime() {
        return sessionTime;
    }

    public AbstractSecurityEvent setSessionTime(Instant sessionTime) {
        this.sessionTime = sessionTime;
        return this;
    }
}
