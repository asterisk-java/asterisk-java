/*
 * Copyright 2004-2023 Asterisk Java contributors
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

import java.time.Duration;

/**
 * Event {@code OutboundRegistrationDetail}, sent in response to {@link PjsipShowRegistrationsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class OutboundRegistrationDetailEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    private Integer maxRetries;
    private String clientUri;
    private String securityNegotiation;
    private Boolean authRejectionPermanent;
    private String serverUri;
    @AsteriskDuration
    private Duration maxRandomInitialDelay;
    private Boolean supportPath;
    @AsteriskDuration
    private Duration retryInterval;
    private String contactHeaderParams;
    @AsteriskDuration
    private Duration expiration;
    private String transport;
    @AsteriskName("Line")
    private Boolean lineParameter;
    private String contactUser;
    private String endpoint;
    @AsteriskDuration
    private Duration forbiddenRetryInterval;
    private String outboundAuth;
    private String outboundProxy;
    @AsteriskDuration
    private Duration fatalRetryInterval;
    private Boolean supportOutbound;
    private RegistrationStatus status;
    @AsteriskDuration
    private Duration nextReg;
    private String userAgent;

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
    public String getObjectType() {
        return objectType;
    }

    public OutboundRegistrationDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public OutboundRegistrationDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Maximum number of registration attempts.
     */
    public Integer getMaxRetries() {
        return maxRetries;
    }

    public OutboundRegistrationDetailEvent setMaxRetries(Integer maxRetries) {
        this.maxRetries = maxRetries;
        return this;
    }

    /**
     * Client SIP URI used when attemping outbound registration.
     */
    public String getClientUri() {
        return clientUri;
    }

    public OutboundRegistrationDetailEvent setClientUri(String clientUri) {
        this.clientUri = clientUri;
        return this;
    }

    /**
     * The kind of security agreement negotiation to use.
     */
    public String getSecurityNegotiation() {
        return securityNegotiation;
    }

    public OutboundRegistrationDetailEvent setSecurityNegotiation(String securityNegotiation) {
        this.securityNegotiation = securityNegotiation;
        return this;
    }

    /**
     * Determines whether failed authentication challenges are treated as permanent failures.
     */
    public Boolean getAuthRejectionPermanent() {
        return authRejectionPermanent;
    }

    public OutboundRegistrationDetailEvent setAuthRejectionPermanent(Boolean authRejectionPermanent) {
        this.authRejectionPermanent = authRejectionPermanent;
        return this;
    }

    /**
     * SIP URI of the server to register against.
     */
    public String getServerUri() {
        return serverUri;
    }

    public OutboundRegistrationDetailEvent setServerUri(String serverUri) {
        this.serverUri = serverUri;
        return this;
    }

    /**
     * Maximum interval in seconds for which an initial registration may be randomly delayed.
     */
    public Duration getMaxRandomInitialDelay() {
        return maxRandomInitialDelay;
    }

    public OutboundRegistrationDetailEvent setMaxRandomInitialDelay(Duration maxRandomInitialDelay) {
        this.maxRandomInitialDelay = maxRandomInitialDelay;
        return this;
    }

    /**
     * Enables advertising SIP Path support for outbound REGISTER requests.
     */
    public Boolean getSupportPath() {
        return supportPath;
    }

    public OutboundRegistrationDetailEvent setSupportPath(Boolean supportPath) {
        this.supportPath = supportPath;
        return this;
    }

    /**
     * Interval in seconds between retries if outbound registration is unsuccessful.
     */
    public Duration getRetryInterval() {
        return retryInterval;
    }

    public OutboundRegistrationDetailEvent setRetryInterval(Duration retryInterval) {
        this.retryInterval = retryInterval;
        return this;
    }

    /**
     * Header parameters to place in the Contact header.
     */
    public String getContactHeaderParams() {
        return contactHeaderParams;
    }

    public OutboundRegistrationDetailEvent setContactHeaderParams(String contactHeaderParams) {
        this.contactHeaderParams = contactHeaderParams;
        return this;
    }

    /**
     * Expiration time for registrations in seconds.
     */
    public Duration getExpiration() {
        return expiration;
    }

    public OutboundRegistrationDetailEvent setExpiration(Duration expiration) {
        this.expiration = expiration;
        return this;
    }

    /**
     * Transport used for outbound authentication.
     */
    public String getTransport() {
        return transport;
    }

    public OutboundRegistrationDetailEvent setTransport(String transport) {
        this.transport = transport;
        return this;
    }

    /**
     * Whether to add a 'line' parameter to the Contact for inbound call matching.
     */
    public Boolean getLineParameter() {
        return lineParameter;
    }

    public OutboundRegistrationDetailEvent setLineParameter(Boolean lineParameter) {
        this.lineParameter = lineParameter;
        return this;
    }

    /**
     * Contact User to use in request.
     */
    public String getContactUser() {
        return contactUser;
    }

    public OutboundRegistrationDetailEvent setContactUser(String contactUser) {
        this.contactUser = contactUser;
        return this;
    }

    /**
     * Endpoint to use for incoming related calls.
     */
    public String getEndpoint() {
        return endpoint;
    }

    public OutboundRegistrationDetailEvent setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Interval used when receiving a 403 Forbidden response.
     */
    public Duration getForbiddenRetryInterval() {
        return forbiddenRetryInterval;
    }

    public OutboundRegistrationDetailEvent setForbiddenRetryInterval(Duration forbiddenRetryInterval) {
        this.forbiddenRetryInterval = forbiddenRetryInterval;
        return this;
    }

    /**
     * Authentication object(s) to be used for outbound registrations.
     */
    public String getOutboundAuth() {
        return outboundAuth;
    }

    public OutboundRegistrationDetailEvent setOutboundAuth(String outboundAuth) {
        this.outboundAuth = outboundAuth;
        return this;
    }

    /**
     * Full SIP URI of the outbound proxy used to send registrations.
     */
    public String getOutboundProxy() {
        return outboundProxy;
    }

    public OutboundRegistrationDetailEvent setOutboundProxy(String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * Interval used when receiving a Fatal response.
     */
    public Duration getFatalRetryInterval() {
        return fatalRetryInterval;
    }

    public OutboundRegistrationDetailEvent setFatalRetryInterval(Duration fatalRetryInterval) {
        this.fatalRetryInterval = fatalRetryInterval;
        return this;
    }

    /**
     * Enables advertising SIP Outbound support (RFC5626) for outbound REGISTER requests.
     */
    public Boolean getSupportOutbound() {
        return supportOutbound;
    }

    public OutboundRegistrationDetailEvent setSupportOutbound(Boolean supportOutbound) {
        this.supportOutbound = supportOutbound;
        return this;
    }

    /**
     * The current status of this registration.
     */
    public RegistrationStatus getStatus() {
        return status;
    }

    public OutboundRegistrationDetailEvent setStatus(RegistrationStatus status) {
        this.status = status;
        return this;
    }

    /**
     * The number of seconds until the next registration.
     */
    public Duration getNextReg() {
        return nextReg;
    }

    public OutboundRegistrationDetailEvent setNextReg(Duration nextReg) {
        this.nextReg = nextReg;
        return this;
    }

    /**
     * Overrides the User-Agent header that should be used for outbound REGISTER requests.
     */
    public String getUserAgent() {
        return userAgent;
    }

    public OutboundRegistrationDetailEvent setUserAgent(String userAgent) {
        this.userAgent = userAgent;
        return this;
    }
}
