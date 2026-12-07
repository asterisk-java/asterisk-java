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

import org.asteriskjava.ami.action.api.PjsipShowEndpointAction;
import org.asteriskjava.ami.action.api.PjsipShowRegistrationInboundContactStatusesAction;
import org.asteriskjava.ami.action.api.response.ContactStatus;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.time.Instant;

import static java.time.temporal.ChronoUnit.MICROS;

/**
 * Event {@code ContactStatusDetail}, sent in response to {@link PjsipShowEndpointAction},
 * {@link PjsipShowRegistrationInboundContactStatusesAction}.
 *
 * @author Piotr Olaszewski
 * @author Steve Sether
 * @author Guillaume Millet
 * @since 4.0.0
 */
public class ContactStatusDetailEvent extends ManagerEvent {
    @AsteriskName("AOR")
    private @Nullable String aor;
    @AsteriskName("URI")
    private @Nullable String uri;
    private @Nullable String userAgent;
    private @Nullable Instant regExpire;
    private @Nullable String viaAddress;
    @AsteriskName("CallID")
    private @Nullable String callId;
    private @Nullable ContactStatus status;
    @AsteriskDuration(MICROS)
    private @Nullable Duration roundtripUsec;
    private @Nullable String endpointName;
    @AsteriskName("ID")
    private @Nullable String id;
    private @Nullable Boolean authenticateQualify;
    private @Nullable String outboundProxy;
    private @Nullable String path;
    @AsteriskDuration
    private @Nullable Duration qualifyFrequency;
    @AsteriskDuration
    private @Nullable Duration qualifyTimeout;
    private @Nullable Boolean qualify2xxOnly;

    /**
     * The AoR that owns this contact.
     */
    public @Nullable String getAor() {
        return aor;
    }

    public ContactStatusDetailEvent setAor(@Nullable String aor) {
        this.aor = aor;
        return this;
    }

    /**
     * This contact's URI.
     */
    public @Nullable String getUri() {
        return uri;
    }

    public ContactStatusDetailEvent setUri(@Nullable String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * Content of the User-Agent header in REGISTER request.
     */
    public @Nullable String getUserAgent() {
        return userAgent;
    }

    public ContactStatusDetailEvent setUserAgent(@Nullable String userAgent) {
        this.userAgent = userAgent;
        return this;
    }

    /**
     * Absolute time that this contact is no longer valid after.
     */
    public @Nullable Instant getRegExpire() {
        return regExpire;
    }

    public ContactStatusDetailEvent setRegExpire(@Nullable Instant regExpire) {
        this.regExpire = regExpire;
        return this;
    }

    /**
     * IP address:port of the last Via header in REGISTER request.
     */
    public @Nullable String getViaAddress() {
        return viaAddress;
    }

    public ContactStatusDetailEvent setViaAddress(@Nullable String viaAddress) {
        this.viaAddress = viaAddress;
        return this;
    }

    /**
     * Content of the Call-ID header in REGISTER request.
     */
    public @Nullable String getCallId() {
        return callId;
    }

    public ContactStatusDetailEvent setCallId(@Nullable String callId) {
        this.callId = callId;
        return this;
    }

    /**
     * This contact's status.
     */
    public @Nullable ContactStatus getStatus() {
        return status;
    }

    public ContactStatusDetailEvent setStatus(@Nullable ContactStatus status) {
        this.status = status;
        return this;
    }

    /**
     * The round trip time in microseconds.
     */
    public @Nullable Duration getRoundtripUsec() {
        return roundtripUsec;
    }

    public ContactStatusDetailEvent setRoundtripUsec(@Nullable Duration roundtripUsec) {
        this.roundtripUsec = roundtripUsec;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public @Nullable String getEndpointName() {
        return endpointName;
    }

    public ContactStatusDetailEvent setEndpointName(@Nullable String endpointName) {
        this.endpointName = endpointName;
        return this;
    }

    /**
     * The sorcery ID of the contact.
     */
    public @Nullable String getId() {
        return id;
    }

    public ContactStatusDetailEvent setId(@Nullable String id) {
        this.id = id;
        return this;
    }

    /**
     * A boolean indicating whether a qualify should be authenticated.
     */
    public @Nullable Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public ContactStatusDetailEvent setAuthenticateQualify(@Nullable Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * The contact's outbound proxy.
     */
    public @Nullable String getOutboundProxy() {
        return outboundProxy;
    }

    public ContactStatusDetailEvent setOutboundProxy(@Nullable String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * The Path header received on the REGISTER.
     */
    public @Nullable String getPath() {
        return path;
    }

    public ContactStatusDetailEvent setPath(@Nullable String path) {
        this.path = path;
        return this;
    }

    /**
     * The interval in seconds at which the contact will be qualified.
     */
    public @Nullable Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public ContactStatusDetailEvent setQualifyFrequency(@Nullable Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * The elapsed time in decimal seconds after which an OPTIONS message is sent before the contact is considered
     * unavailable.
     */
    public @Nullable Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public ContactStatusDetailEvent setQualifyTimeout(@Nullable Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * Only consider a contact available if the OPTIONS response has a 2xx status code.
     */
    public @Nullable Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public ContactStatusDetailEvent setQualify2xxOnly(@Nullable Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }
}
