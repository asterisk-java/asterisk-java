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

import org.asteriskjava.ami.action.api.PjsipShowContactsAction;
import org.asteriskjava.ami.action.api.response.ContactStatus;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;
import java.time.Instant;

import static java.time.temporal.ChronoUnit.MICROS;

/**
 * Event {@code ContactList}, sent in response to {@link PjsipShowContactsAction}.
 *
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 4.0.0
 */
public class ContactListEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    @AsteriskName("ViaAddr")
    private String viaAddress;
    @AsteriskDuration
    private Duration qualifyTimeout;
    private Boolean qualify2xxOnly;
    private String callId;
    private String regServer;
    private Boolean pruneOnBoot;
    private String path;
    private String endpoint;
    private Integer viaPort;
    private Boolean authenticateQualify;
    private String uri;
    @AsteriskDuration
    private Duration qualifyFrequency;
    private String userAgent;
    private Instant expirationTime;
    private String outboundProxy;
    private ContactStatus status;
    @AsteriskDuration(MICROS)
    private Duration roundtripUsec;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public ContactListEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public ContactListEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * IP address of the last Via header in REGISTER request.
     */
    public String getViaAddress() {
        return viaAddress;
    }

    public ContactListEvent setViaAddress(String viaAddress) {
        this.viaAddress = viaAddress;
        return this;
    }

    /**
     * The elapsed time in decimal seconds after which an OPTIONS message is sent before the contact is considered
     * unavailable.
     */
    public Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public ContactListEvent setQualifyTimeout(Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * A boolean indicating whether to only consider a contact available if the OPTIONS response has a 2xx status code.
     */
    public Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public ContactListEvent setQualify2xxOnly(Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }

    /**
     * Content of the Call-ID header in REGISTER request.
     */
    public String getCallId() {
        return callId;
    }

    public ContactListEvent setCallId(String callId) {
        this.callId = callId;
        return this;
    }

    /**
     * Asterisk Server name.
     */
    public String getRegServer() {
        return regServer;
    }

    public ContactListEvent setRegServer(String regServer) {
        this.regServer = regServer;
        return this;
    }

    /**
     * If true delete the contact on Asterisk restart/boot.
     */
    public Boolean getPruneOnBoot() {
        return pruneOnBoot;
    }

    public ContactListEvent setPruneOnBoot(Boolean pruneOnBoot) {
        this.pruneOnBoot = pruneOnBoot;
        return this;
    }

    /**
     * The Path header received on the REGISTER.
     */
    public String getPath() {
        return path;
    }

    public ContactListEvent setPath(String path) {
        this.path = path;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public String getEndpoint() {
        return endpoint;
    }

    public ContactListEvent setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Port number of the last Via header in REGISTER request.
     */
    public Integer getViaPort() {
        return viaPort;
    }

    public ContactListEvent setViaPort(Integer viaPort) {
        this.viaPort = viaPort;
        return this;
    }

    /**
     * A boolean indicating whether a qualify should be authenticated.
     */
    public Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public ContactListEvent setAuthenticateQualify(Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * This contact's URI.
     */
    public String getUri() {
        return uri;
    }

    public ContactListEvent setUri(String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * The interval in seconds at which the contact will be qualified.
     */
    public Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public ContactListEvent setQualifyFrequency(Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * Content of the User-Agent header in REGISTER request.
     */
    public String getUserAgent() {
        return userAgent;
    }

    public ContactListEvent setUserAgent(String userAgent) {
        this.userAgent = userAgent;
        return this;
    }

    /**
     * Absolute time that this contact is no longer valid after.
     */
    public Instant getExpirationTime() {
        return expirationTime;
    }

    public ContactListEvent setExpirationTime(Instant expirationTime) {
        this.expirationTime = expirationTime;
        return this;
    }

    /**
     * The contact's outbound proxy.
     */
    public String getOutboundProxy() {
        return outboundProxy;
    }

    public ContactListEvent setOutboundProxy(String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * This contact's status.
     */
    public ContactStatus getStatus() {
        return status;
    }

    public ContactListEvent setStatus(ContactStatus status) {
        this.status = status;
        return this;
    }

    /**
     * The round trip time in microseconds.
     */
    public Duration getRoundtripUsec() {
        return roundtripUsec;
    }

    public ContactListEvent setRoundtripUsec(Duration roundtripUsec) {
        this.roundtripUsec = roundtripUsec;
        return this;
    }
}
