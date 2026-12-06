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

import org.asteriskjava.ami.action.api.PjsipShowRegistrationsInboundAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;

/**
 * Event {@code InboundRegistrationDetail}, sent in response to {@link PjsipShowRegistrationsInboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class InboundRegistrationDetailEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    @AsteriskDuration
    private Duration minimumExpiration;
    @AsteriskDuration
    private Duration defaultExpiration;
    @AsteriskDuration
    private Duration qualifyTimeout;
    private Boolean qualify2xxOnly;
    private String mailboxes;
    private Boolean supportPath;
    private Boolean removeUnavailable;
    private String voicemailExtension;
    private Integer maxContacts;
    private Boolean authenticateQualify;
    private String contact;
    @AsteriskDuration
    private Duration maximumExpiration;
    @AsteriskDuration
    private Duration qualifyFrequency;
    private Boolean removeExisting;
    private String outboundProxy;
    private String contacts;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public InboundRegistrationDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public InboundRegistrationDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Minimum keep alive time for an AoR.
     */
    public Duration getMinimumExpiration() {
        return minimumExpiration;
    }

    public InboundRegistrationDetailEvent setMinimumExpiration(Duration minimumExpiration) {
        this.minimumExpiration = minimumExpiration;
        return this;
    }

    /**
     * Default expiration time in seconds for contacts that are dynamically bound to an AoR.
     */
    public Duration getDefaultExpiration() {
        return defaultExpiration;
    }

    public InboundRegistrationDetailEvent setDefaultExpiration(Duration defaultExpiration) {
        this.defaultExpiration = defaultExpiration;
        return this;
    }

    /**
     * Timeout for qualify.
     */
    public Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public InboundRegistrationDetailEvent setQualifyTimeout(Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * Only qualify contact if OPTIONS request returns 2XX.
     */
    public Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public InboundRegistrationDetailEvent setQualify2xxOnly(Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }

    /**
     * Allow subscriptions for the specified mailbox(es).
     */
    public String getMailboxes() {
        return mailboxes;
    }

    public InboundRegistrationDetailEvent setMailboxes(String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }

    /**
     * Enables Path support for REGISTER requests and Route support for other requests.
     */
    public Boolean getSupportPath() {
        return supportPath;
    }

    public InboundRegistrationDetailEvent setSupportPath(Boolean supportPath) {
        this.supportPath = supportPath;
        return this;
    }

    /**
     * Determines whether new contacts should replace unavailable ones.
     */
    public Boolean getRemoveUnavailable() {
        return removeUnavailable;
    }

    public InboundRegistrationDetailEvent setRemoveUnavailable(Boolean removeUnavailable) {
        this.removeUnavailable = removeUnavailable;
        return this;
    }

    /**
     * The voicemail extension to send in the NOTIFY Message-Account header.
     */
    public String getVoicemailExtension() {
        return voicemailExtension;
    }

    public InboundRegistrationDetailEvent setVoicemailExtension(String voicemailExtension) {
        this.voicemailExtension = voicemailExtension;
        return this;
    }

    /**
     * Maximum number of contacts that can bind to an AoR.
     */
    public Integer getMaxContacts() {
        return maxContacts;
    }

    public InboundRegistrationDetailEvent setMaxContacts(Integer maxContacts) {
        this.maxContacts = maxContacts;
        return this;
    }

    /**
     * Authenticates a qualify challenge response if needed.
     */
    public Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public InboundRegistrationDetailEvent setAuthenticateQualify(Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * The specific contact associated with this registration.
     */
    public String getContact() {
        return contact;
    }

    public InboundRegistrationDetailEvent setContact(String contact) {
        this.contact = contact;
        return this;
    }

    /**
     * Maximum time to keep an AoR.
     */
    public Duration getMaximumExpiration() {
        return maximumExpiration;
    }

    public InboundRegistrationDetailEvent setMaximumExpiration(Duration maximumExpiration) {
        this.maximumExpiration = maximumExpiration;
        return this;
    }

    /**
     * Interval at which to qualify an AoR.
     */
    public Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public InboundRegistrationDetailEvent setQualifyFrequency(Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * Determines whether new contacts replace existing ones.
     */
    public Boolean getRemoveExisting() {
        return removeExisting;
    }

    public InboundRegistrationDetailEvent setRemoveExisting(Boolean removeExisting) {
        this.removeExisting = removeExisting;
        return this;
    }

    /**
     * Outbound proxy used when sending OPTIONS request.
     */
    public String getOutboundProxy() {
        return outboundProxy;
    }

    public InboundRegistrationDetailEvent setOutboundProxy(String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * A comma-separated list of contacts associated with this AoR.
     */
    public String getContacts() {
        return contacts;
    }

    public InboundRegistrationDetailEvent setContacts(String contacts) {
        this.contacts = contacts;
        return this;
    }
}
