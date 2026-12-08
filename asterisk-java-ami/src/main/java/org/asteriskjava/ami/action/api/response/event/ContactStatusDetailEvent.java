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
    private String aor;
    @AsteriskName("URI")
    private String uri;
    private String userAgent;
    private Instant regExpire;
    private String viaAddress;
    @AsteriskName("CallID")
    private String callId;
    private ContactStatus status;
    @AsteriskDuration(MICROS)
    private Duration roundtripUsec;
    private String endpointName;
    @AsteriskName("ID")
    private String id;
    private Boolean authenticateQualify;
    private String outboundProxy;
    private String path;
    @AsteriskDuration
    private Duration qualifyFrequency;
    @AsteriskDuration
    private Duration qualifyTimeout;
    private Boolean qualify2xxOnly;

    /**
     * The AoR that owns this contact.
     */
    public String getAor() {
        return aor;
    }

    public ContactStatusDetailEvent setAor(String aor) {
        this.aor = aor;
        return this;
    }

    /**
     * This contact's URI.
     */
    public String getUri() {
        return uri;
    }

    public ContactStatusDetailEvent setUri(String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * Content of the User-Agent header in REGISTER request.
     */
    public String getUserAgent() {
        return userAgent;
    }

    public ContactStatusDetailEvent setUserAgent(String userAgent) {
        this.userAgent = userAgent;
        return this;
    }

    /**
     * Absolute time that this contact is no longer valid after.
     */
    public Instant getRegExpire() {
        return regExpire;
    }

    public ContactStatusDetailEvent setRegExpire(Instant regExpire) {
        this.regExpire = regExpire;
        return this;
    }

    /**
     * IP address:port of the last Via header in REGISTER request.
     */
    public String getViaAddress() {
        return viaAddress;
    }

    public ContactStatusDetailEvent setViaAddress(String viaAddress) {
        this.viaAddress = viaAddress;
        return this;
    }

    /**
     * Content of the Call-ID header in REGISTER request.
     */
    public String getCallId() {
        return callId;
    }

    public ContactStatusDetailEvent setCallId(String callId) {
        this.callId = callId;
        return this;
    }

    /**
     * This contact's status.
     */
    public ContactStatus getStatus() {
        return status;
    }

    public ContactStatusDetailEvent setStatus(ContactStatus status) {
        this.status = status;
        return this;
    }

    /**
     * The round trip time in microseconds.
     */
    public Duration getRoundtripUsec() {
        return roundtripUsec;
    }

    public ContactStatusDetailEvent setRoundtripUsec(Duration roundtripUsec) {
        this.roundtripUsec = roundtripUsec;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public String getEndpointName() {
        return endpointName;
    }

    public ContactStatusDetailEvent setEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }

    /**
     * The sorcery ID of the contact.
     */
    public String getId() {
        return id;
    }

    public ContactStatusDetailEvent setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * A boolean indicating whether a qualify should be authenticated.
     */
    public Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public ContactStatusDetailEvent setAuthenticateQualify(Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * The contact's outbound proxy.
     */
    public String getOutboundProxy() {
        return outboundProxy;
    }

    public ContactStatusDetailEvent setOutboundProxy(String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * The Path header received on the REGISTER.
     */
    public String getPath() {
        return path;
    }

    public ContactStatusDetailEvent setPath(String path) {
        this.path = path;
        return this;
    }

    /**
     * The interval in seconds at which the contact will be qualified.
     */
    public Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public ContactStatusDetailEvent setQualifyFrequency(Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * The elapsed time in decimal seconds after which an OPTIONS message is sent before the contact is considered
     * unavailable.
     */
    public Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public ContactStatusDetailEvent setQualifyTimeout(Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * Only consider a contact available if the OPTIONS response has a 2xx status code.
     */
    public Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public ContactStatusDetailEvent setQualify2xxOnly(Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }
}
