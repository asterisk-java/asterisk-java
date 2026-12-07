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
import org.jspecify.annotations.Nullable;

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
    private @Nullable Instant eventTime;
    private @Nullable SecurityEventSeverity severity;
    private @Nullable String service;
    private @Nullable Integer eventVersion;
    @AsteriskName("AccountID")
    private @Nullable String accountId;
    @AsteriskName("SessionID")
    private @Nullable String sessionId;
    private @Nullable String localAddress;
    private @Nullable String remoteAddress;
    private @Nullable String module;
    @AsteriskName("SessionTV")
    private @Nullable Instant sessionTime;

    /**
     * The time the event was detected.
     */
    public @Nullable Instant getEventTime() {
        return eventTime;
    }

    public AbstractSecurityEvent setEventTime(@Nullable Instant eventTime) {
        this.eventTime = eventTime;
        return this;
    }

    /**
     * A relative severity of the security event.
     */
    public @Nullable SecurityEventSeverity getSeverity() {
        return severity;
    }

    public AbstractSecurityEvent setSeverity(@Nullable SecurityEventSeverity severity) {
        this.severity = severity;
        return this;
    }

    /**
     * The Asterisk service that raised the security event.
     */
    public @Nullable String getService() {
        return service;
    }

    public AbstractSecurityEvent setService(@Nullable String service) {
        this.service = service;
        return this;
    }

    /**
     * The version of this event.
     */
    public @Nullable Integer getEventVersion() {
        return eventVersion;
    }

    public AbstractSecurityEvent setEventVersion(@Nullable Integer eventVersion) {
        this.eventVersion = eventVersion;
        return this;
    }

    /**
     * The Service account associated with the security event notification.
     */
    public @Nullable String getAccountId() {
        return accountId;
    }

    public AbstractSecurityEvent setAccountId(@Nullable String accountId) {
        this.accountId = accountId;
        return this;
    }

    /**
     * A unique identifier for the session in the service that raised the event.
     */
    public @Nullable String getSessionId() {
        return sessionId;
    }

    public AbstractSecurityEvent setSessionId(@Nullable String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * The address of the Asterisk service that raised the security event.
     */
    public @Nullable String getLocalAddress() {
        return localAddress;
    }

    public AbstractSecurityEvent setLocalAddress(@Nullable String localAddress) {
        this.localAddress = localAddress;
        return this;
    }

    /**
     * The remote address of the entity that caused the security event to be raised.
     */
    public @Nullable String getRemoteAddress() {
        return remoteAddress;
    }

    public AbstractSecurityEvent setRemoteAddress(@Nullable String remoteAddress) {
        this.remoteAddress = remoteAddress;
        return this;
    }

    /**
     * If available, the name of the module that raised the event.
     */
    public @Nullable String getModule() {
        return module;
    }

    public AbstractSecurityEvent setModule(@Nullable String module) {
        this.module = module;
        return this;
    }

    /**
     * The timestamp reported by the session.
     */
    public @Nullable Instant getSessionTime() {
        return sessionTime;
    }

    public AbstractSecurityEvent setSessionTime(@Nullable Instant sessionTime) {
        this.sessionTime = sessionTime;
        return this;
    }
}
