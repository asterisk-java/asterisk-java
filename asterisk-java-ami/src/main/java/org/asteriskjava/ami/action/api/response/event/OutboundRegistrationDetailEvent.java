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

import org.asteriskjava.ami.action.api.PjsipShowRegistrationsOutboundAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code OutboundRegistrationDetail}, sent in response to {@link PjsipShowRegistrationsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class OutboundRegistrationDetailEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable Integer maxRetries;
    private @Nullable String clientUri;
    private @Nullable String securityNegotiation;
    private @Nullable Boolean authRejectionPermanent;
    private @Nullable String serverUri;
    @AsteriskDuration
    private @Nullable Duration maxRandomInitialDelay;
    private @Nullable Boolean supportPath;
    @AsteriskDuration
    private @Nullable Duration retryInterval;
    private @Nullable String contactHeaderParams;
    @AsteriskDuration
    private @Nullable Duration expiration;
    private @Nullable String transport;
    @AsteriskName("Line")
    private @Nullable Boolean lineParameter;
    private @Nullable String contactUser;
    private @Nullable String endpoint;
    @AsteriskDuration
    private @Nullable Duration forbiddenRetryInterval;
    private @Nullable String outboundAuth;
    private @Nullable String outboundProxy;
    @AsteriskDuration
    private @Nullable Duration fatalRetryInterval;
    private @Nullable Boolean supportOutbound;
    private @Nullable RegistrationStatus status;
    @AsteriskDuration
    private @Nullable Duration nextReg;
    private @Nullable String userAgent;

    public enum RegistrationStatus {
        @AsteriskName("Unregistered")
        UNREGISTERED,
        @AsteriskName("Registered")
        REGISTERED,
        @AsteriskName("Rejected")
        REJECTED,
        UNKNOWN,
    }

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public OutboundRegistrationDetailEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public OutboundRegistrationDetailEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Maximum number of registration attempts.
     */
    public @Nullable Integer getMaxRetries() {
        return maxRetries;
    }

    public OutboundRegistrationDetailEvent setMaxRetries(@Nullable Integer maxRetries) {
        this.maxRetries = maxRetries;
        return this;
    }

    /**
     * Client SIP URI used when attemping outbound registration.
     */
    public @Nullable String getClientUri() {
        return clientUri;
    }

    public OutboundRegistrationDetailEvent setClientUri(@Nullable String clientUri) {
        this.clientUri = clientUri;
        return this;
    }

    /**
     * The kind of security agreement negotiation to use.
     */
    public @Nullable String getSecurityNegotiation() {
        return securityNegotiation;
    }

    public OutboundRegistrationDetailEvent setSecurityNegotiation(@Nullable String securityNegotiation) {
        this.securityNegotiation = securityNegotiation;
        return this;
    }

    /**
     * Determines whether failed authentication challenges are treated as permanent failures.
     */
    public @Nullable Boolean getAuthRejectionPermanent() {
        return authRejectionPermanent;
    }

    public OutboundRegistrationDetailEvent setAuthRejectionPermanent(@Nullable Boolean authRejectionPermanent) {
        this.authRejectionPermanent = authRejectionPermanent;
        return this;
    }

    /**
     * SIP URI of the server to register against.
     */
    public @Nullable String getServerUri() {
        return serverUri;
    }

    public OutboundRegistrationDetailEvent setServerUri(@Nullable String serverUri) {
        this.serverUri = serverUri;
        return this;
    }

    /**
     * Maximum interval in seconds for which an initial registration may be randomly delayed.
     */
    public @Nullable Duration getMaxRandomInitialDelay() {
        return maxRandomInitialDelay;
    }

    public OutboundRegistrationDetailEvent setMaxRandomInitialDelay(@Nullable Duration maxRandomInitialDelay) {
        this.maxRandomInitialDelay = maxRandomInitialDelay;
        return this;
    }

    /**
     * Enables advertising SIP Path support for outbound REGISTER requests.
     */
    public @Nullable Boolean getSupportPath() {
        return supportPath;
    }

    public OutboundRegistrationDetailEvent setSupportPath(@Nullable Boolean supportPath) {
        this.supportPath = supportPath;
        return this;
    }

    /**
     * Interval in seconds between retries if outbound registration is unsuccessful.
     */
    public @Nullable Duration getRetryInterval() {
        return retryInterval;
    }

    public OutboundRegistrationDetailEvent setRetryInterval(@Nullable Duration retryInterval) {
        this.retryInterval = retryInterval;
        return this;
    }

    /**
     * Header parameters to place in the Contact header.
     */
    public @Nullable String getContactHeaderParams() {
        return contactHeaderParams;
    }

    public OutboundRegistrationDetailEvent setContactHeaderParams(@Nullable String contactHeaderParams) {
        this.contactHeaderParams = contactHeaderParams;
        return this;
    }

    /**
     * Expiration time for registrations in seconds.
     */
    public @Nullable Duration getExpiration() {
        return expiration;
    }

    public OutboundRegistrationDetailEvent setExpiration(@Nullable Duration expiration) {
        this.expiration = expiration;
        return this;
    }

    /**
     * Transport used for outbound authentication.
     */
    public @Nullable String getTransport() {
        return transport;
    }

    public OutboundRegistrationDetailEvent setTransport(@Nullable String transport) {
        this.transport = transport;
        return this;
    }

    /**
     * Whether to add a 'line' parameter to the Contact for inbound call matching.
     */
    public @Nullable Boolean getLineParameter() {
        return lineParameter;
    }

    public OutboundRegistrationDetailEvent setLineParameter(@Nullable Boolean lineParameter) {
        this.lineParameter = lineParameter;
        return this;
    }

    /**
     * Contact User to use in request.
     */
    public @Nullable String getContactUser() {
        return contactUser;
    }

    public OutboundRegistrationDetailEvent setContactUser(@Nullable String contactUser) {
        this.contactUser = contactUser;
        return this;
    }

    /**
     * Endpoint to use for incoming related calls.
     */
    public @Nullable String getEndpoint() {
        return endpoint;
    }

    public OutboundRegistrationDetailEvent setEndpoint(@Nullable String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Interval used when receiving a 403 Forbidden response.
     */
    public @Nullable Duration getForbiddenRetryInterval() {
        return forbiddenRetryInterval;
    }

    public OutboundRegistrationDetailEvent setForbiddenRetryInterval(@Nullable Duration forbiddenRetryInterval) {
        this.forbiddenRetryInterval = forbiddenRetryInterval;
        return this;
    }

    /**
     * Authentication object(s) to be used for outbound registrations.
     */
    public @Nullable String getOutboundAuth() {
        return outboundAuth;
    }

    public OutboundRegistrationDetailEvent setOutboundAuth(@Nullable String outboundAuth) {
        this.outboundAuth = outboundAuth;
        return this;
    }

    /**
     * Full SIP URI of the outbound proxy used to send registrations.
     */
    public @Nullable String getOutboundProxy() {
        return outboundProxy;
    }

    public OutboundRegistrationDetailEvent setOutboundProxy(@Nullable String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * Interval used when receiving a Fatal response.
     */
    public @Nullable Duration getFatalRetryInterval() {
        return fatalRetryInterval;
    }

    public OutboundRegistrationDetailEvent setFatalRetryInterval(@Nullable Duration fatalRetryInterval) {
        this.fatalRetryInterval = fatalRetryInterval;
        return this;
    }

    /**
     * Enables advertising SIP Outbound support (RFC5626) for outbound REGISTER requests.
     */
    public @Nullable Boolean getSupportOutbound() {
        return supportOutbound;
    }

    public OutboundRegistrationDetailEvent setSupportOutbound(@Nullable Boolean supportOutbound) {
        this.supportOutbound = supportOutbound;
        return this;
    }

    /**
     * The current status of this registration.
     */
    public @Nullable RegistrationStatus getStatus() {
        return status;
    }

    public OutboundRegistrationDetailEvent setStatus(@Nullable RegistrationStatus status) {
        this.status = status;
        return this;
    }

    /**
     * The number of seconds until the next registration.
     */
    public @Nullable Duration getNextReg() {
        return nextReg;
    }

    public OutboundRegistrationDetailEvent setNextReg(@Nullable Duration nextReg) {
        this.nextReg = nextReg;
        return this;
    }

    /**
     * Overrides the User-Agent header that should be used for outbound REGISTER requests.
     */
    public @Nullable String getUserAgent() {
        return userAgent;
    }

    public OutboundRegistrationDetailEvent setUserAgent(@Nullable String userAgent) {
        this.userAgent = userAgent;
        return this;
    }
}
