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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String objectType;
    private @Nullable String objectName;
    @AsteriskName("ViaAddr")
    private @Nullable String viaAddress;
    @AsteriskDuration
    private @Nullable Duration qualifyTimeout;
    private @Nullable Boolean qualify2xxOnly;
    private @Nullable String callId;
    private @Nullable String regServer;
    private @Nullable Boolean pruneOnBoot;
    private @Nullable String path;
    private @Nullable String endpoint;
    private @Nullable Integer viaPort;
    private @Nullable Boolean authenticateQualify;
    private @Nullable String uri;
    @AsteriskDuration
    private @Nullable Duration qualifyFrequency;
    private @Nullable String userAgent;
    private @Nullable Instant expirationTime;
    private @Nullable String outboundProxy;
    private @Nullable ContactStatus status;
    @AsteriskDuration(MICROS)
    private @Nullable Duration roundtripUsec;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public ContactListEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public ContactListEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * IP address of the last Via header in REGISTER request.
     */
    public @Nullable String getViaAddress() {
        return viaAddress;
    }

    public ContactListEvent setViaAddress(@Nullable String viaAddress) {
        this.viaAddress = viaAddress;
        return this;
    }

    /**
     * The elapsed time in decimal seconds after which an OPTIONS message is sent before the contact is considered
     * unavailable.
     */
    public @Nullable Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public ContactListEvent setQualifyTimeout(@Nullable Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * A boolean indicating whether to only consider a contact available if the OPTIONS response has a 2xx status code.
     */
    public @Nullable Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public ContactListEvent setQualify2xxOnly(@Nullable Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }

    /**
     * Content of the Call-ID header in REGISTER request.
     */
    public @Nullable String getCallId() {
        return callId;
    }

    public ContactListEvent setCallId(@Nullable String callId) {
        this.callId = callId;
        return this;
    }

    /**
     * Asterisk Server name.
     */
    public @Nullable String getRegServer() {
        return regServer;
    }

    public ContactListEvent setRegServer(@Nullable String regServer) {
        this.regServer = regServer;
        return this;
    }

    /**
     * If true delete the contact on Asterisk restart/boot.
     */
    public @Nullable Boolean getPruneOnBoot() {
        return pruneOnBoot;
    }

    public ContactListEvent setPruneOnBoot(@Nullable Boolean pruneOnBoot) {
        this.pruneOnBoot = pruneOnBoot;
        return this;
    }

    /**
     * The Path header received on the REGISTER.
     */
    public @Nullable String getPath() {
        return path;
    }

    public ContactListEvent setPath(@Nullable String path) {
        this.path = path;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public @Nullable String getEndpoint() {
        return endpoint;
    }

    public ContactListEvent setEndpoint(@Nullable String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Port number of the last Via header in REGISTER request.
     */
    public @Nullable Integer getViaPort() {
        return viaPort;
    }

    public ContactListEvent setViaPort(@Nullable Integer viaPort) {
        this.viaPort = viaPort;
        return this;
    }

    /**
     * A boolean indicating whether a qualify should be authenticated.
     */
    public @Nullable Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public ContactListEvent setAuthenticateQualify(@Nullable Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * This contact's URI.
     */
    public @Nullable String getUri() {
        return uri;
    }

    public ContactListEvent setUri(@Nullable String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * The interval in seconds at which the contact will be qualified.
     */
    public @Nullable Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public ContactListEvent setQualifyFrequency(@Nullable Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * Content of the User-Agent header in REGISTER request.
     */
    public @Nullable String getUserAgent() {
        return userAgent;
    }

    public ContactListEvent setUserAgent(@Nullable String userAgent) {
        this.userAgent = userAgent;
        return this;
    }

    /**
     * Absolute time that this contact is no longer valid after.
     */
    public @Nullable Instant getExpirationTime() {
        return expirationTime;
    }

    public ContactListEvent setExpirationTime(@Nullable Instant expirationTime) {
        this.expirationTime = expirationTime;
        return this;
    }

    /**
     * The contact's outbound proxy.
     */
    public @Nullable String getOutboundProxy() {
        return outboundProxy;
    }

    public ContactListEvent setOutboundProxy(@Nullable String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * This contact's status.
     */
    public @Nullable ContactStatus getStatus() {
        return status;
    }

    public ContactListEvent setStatus(@Nullable ContactStatus status) {
        this.status = status;
        return this;
    }

    /**
     * The round trip time in microseconds.
     */
    public @Nullable Duration getRoundtripUsec() {
        return roundtripUsec;
    }

    public ContactListEvent setRoundtripUsec(@Nullable Duration roundtripUsec) {
        this.roundtripUsec = roundtripUsec;
        return this;
    }
}
