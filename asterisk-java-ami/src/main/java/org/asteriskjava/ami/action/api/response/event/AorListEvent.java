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

import org.asteriskjava.ami.action.api.PjsipShowAorsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;

/**
 * Event {@code AorList}, sent in response to {@link PjsipShowAorsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AorListEvent extends ManagerEvent {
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
    private String contacts;
    @AsteriskDuration
    private Duration maximumExpiration;
    @AsteriskDuration
    private Duration qualifyFrequency;
    private Boolean removeExisting;
    private String outboundProxy;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public AorListEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public AorListEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Minimum keep alive time for an AoR.
     */
    public Duration getMinimumExpiration() {
        return minimumExpiration;
    }

    public AorListEvent setMinimumExpiration(Duration minimumExpiration) {
        this.minimumExpiration = minimumExpiration;
        return this;
    }

    /**
     * Default expiration time in seconds for contacts that are dynamically bound to an AoR.
     */
    public Duration getDefaultExpiration() {
        return defaultExpiration;
    }

    public AorListEvent setDefaultExpiration(Duration defaultExpiration) {
        this.defaultExpiration = defaultExpiration;
        return this;
    }

    /**
     * Timeout for qualify.
     */
    public Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public AorListEvent setQualifyTimeout(Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * Only qualify contact if OPTIONS request returns 2XX.
     */
    public Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public AorListEvent setQualify2xxOnly(Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }

    /**
     * Allow subscriptions for the specified mailbox(es).
     */
    public String getMailboxes() {
        return mailboxes;
    }

    public AorListEvent setMailboxes(String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }

    /**
     * Enables Path support for REGISTER requests and Route support for other requests.
     */
    public Boolean getSupportPath() {
        return supportPath;
    }

    public AorListEvent setSupportPath(Boolean supportPath) {
        this.supportPath = supportPath;
        return this;
    }

    /**
     * Determines whether new contacts should replace unavailable ones.
     */
    public Boolean getRemoveUnavailable() {
        return removeUnavailable;
    }

    public AorListEvent setRemoveUnavailable(Boolean removeUnavailable) {
        this.removeUnavailable = removeUnavailable;
        return this;
    }

    /**
     * The voicemail extension to send in the NOTIFY Message-Account header.
     */
    public String getVoicemailExtension() {
        return voicemailExtension;
    }

    public AorListEvent setVoicemailExtension(String voicemailExtension) {
        this.voicemailExtension = voicemailExtension;
        return this;
    }

    /**
     * Maximum number of contacts that can bind to an AoR.
     */
    public Integer getMaxContacts() {
        return maxContacts;
    }

    public AorListEvent setMaxContacts(Integer maxContacts) {
        this.maxContacts = maxContacts;
        return this;
    }

    /**
     * Authenticates a qualify challenge response if needed.
     */
    public Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public AorListEvent setAuthenticateQualify(Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * A comma-separated list of contacts associated with this AoR.
     */
    public String getContacts() {
        return contacts;
    }

    public AorListEvent setContacts(String contacts) {
        this.contacts = contacts;
        return this;
    }

    /**
     * Maximum time to keep an AoR.
     */
    public Duration getMaximumExpiration() {
        return maximumExpiration;
    }

    public AorListEvent setMaximumExpiration(Duration maximumExpiration) {
        this.maximumExpiration = maximumExpiration;
        return this;
    }

    /**
     * Interval at which to qualify an AoR.
     */
    public Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public AorListEvent setQualifyFrequency(Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * Determines whether new contacts replace existing ones.
     */
    public Boolean getRemoveExisting() {
        return removeExisting;
    }

    public AorListEvent setRemoveExisting(Boolean removeExisting) {
        this.removeExisting = removeExisting;
        return this;
    }

    /**
     * Outbound proxy used when sending OPTIONS request.
     */
    public String getOutboundProxy() {
        return outboundProxy;
    }

    public AorListEvent setOutboundProxy(String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }
}
