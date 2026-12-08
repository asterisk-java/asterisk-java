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

import org.asteriskjava.ami.action.api.PjsipShowAorsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code AorList}, sent in response to {@link PjsipShowAorsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AorListEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    @AsteriskDuration
    private @Nullable Duration minimumExpiration;
    @AsteriskDuration
    private @Nullable Duration defaultExpiration;
    @AsteriskDuration
    private @Nullable Duration qualifyTimeout;
    private @Nullable Boolean qualify2xxOnly;
    private @Nullable String mailboxes;
    private @Nullable Boolean supportPath;
    private @Nullable Boolean removeUnavailable;
    private @Nullable String voicemailExtension;
    private @Nullable Integer maxContacts;
    private @Nullable Boolean authenticateQualify;
    private @Nullable String contacts;
    @AsteriskDuration
    private @Nullable Duration maximumExpiration;
    @AsteriskDuration
    private @Nullable Duration qualifyFrequency;
    private @Nullable Boolean removeExisting;
    private @Nullable String outboundProxy;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public AorListEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public AorListEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Minimum keep alive time for an AoR.
     */
    public @Nullable Duration getMinimumExpiration() {
        return minimumExpiration;
    }

    public AorListEvent setMinimumExpiration(@Nullable Duration minimumExpiration) {
        this.minimumExpiration = minimumExpiration;
        return this;
    }

    /**
     * Default expiration time in seconds for contacts that are dynamically bound to an AoR.
     */
    public @Nullable Duration getDefaultExpiration() {
        return defaultExpiration;
    }

    public AorListEvent setDefaultExpiration(@Nullable Duration defaultExpiration) {
        this.defaultExpiration = defaultExpiration;
        return this;
    }

    /**
     * Timeout for qualify.
     */
    public @Nullable Duration getQualifyTimeout() {
        return qualifyTimeout;
    }

    public AorListEvent setQualifyTimeout(@Nullable Duration qualifyTimeout) {
        this.qualifyTimeout = qualifyTimeout;
        return this;
    }

    /**
     * Only qualify contact if OPTIONS request returns 2XX.
     */
    public @Nullable Boolean getQualify2xxOnly() {
        return qualify2xxOnly;
    }

    public AorListEvent setQualify2xxOnly(@Nullable Boolean qualify2xxOnly) {
        this.qualify2xxOnly = qualify2xxOnly;
        return this;
    }

    /**
     * Allow subscriptions for the specified mailbox(es).
     */
    public @Nullable String getMailboxes() {
        return mailboxes;
    }

    public AorListEvent setMailboxes(@Nullable String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }

    /**
     * Enables Path support for REGISTER requests and Route support for other requests.
     */
    public @Nullable Boolean getSupportPath() {
        return supportPath;
    }

    public AorListEvent setSupportPath(@Nullable Boolean supportPath) {
        this.supportPath = supportPath;
        return this;
    }

    /**
     * Determines whether new contacts should replace unavailable ones.
     */
    public @Nullable Boolean getRemoveUnavailable() {
        return removeUnavailable;
    }

    public AorListEvent setRemoveUnavailable(@Nullable Boolean removeUnavailable) {
        this.removeUnavailable = removeUnavailable;
        return this;
    }

    /**
     * The voicemail extension to send in the NOTIFY Message-Account header.
     */
    public @Nullable String getVoicemailExtension() {
        return voicemailExtension;
    }

    public AorListEvent setVoicemailExtension(@Nullable String voicemailExtension) {
        this.voicemailExtension = voicemailExtension;
        return this;
    }

    /**
     * Maximum number of contacts that can bind to an AoR.
     */
    public @Nullable Integer getMaxContacts() {
        return maxContacts;
    }

    public AorListEvent setMaxContacts(@Nullable Integer maxContacts) {
        this.maxContacts = maxContacts;
        return this;
    }

    /**
     * Authenticates a qualify challenge response if needed.
     */
    public @Nullable Boolean getAuthenticateQualify() {
        return authenticateQualify;
    }

    public AorListEvent setAuthenticateQualify(@Nullable Boolean authenticateQualify) {
        this.authenticateQualify = authenticateQualify;
        return this;
    }

    /**
     * A comma-separated list of contacts associated with this AoR.
     */
    public @Nullable String getContacts() {
        return contacts;
    }

    public AorListEvent setContacts(@Nullable String contacts) {
        this.contacts = contacts;
        return this;
    }

    /**
     * Maximum time to keep an AoR.
     */
    public @Nullable Duration getMaximumExpiration() {
        return maximumExpiration;
    }

    public AorListEvent setMaximumExpiration(@Nullable Duration maximumExpiration) {
        this.maximumExpiration = maximumExpiration;
        return this;
    }

    /**
     * Interval at which to qualify an AoR.
     */
    public @Nullable Duration getQualifyFrequency() {
        return qualifyFrequency;
    }

    public AorListEvent setQualifyFrequency(@Nullable Duration qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    /**
     * Determines whether new contacts replace existing ones.
     */
    public @Nullable Boolean getRemoveExisting() {
        return removeExisting;
    }

    public AorListEvent setRemoveExisting(@Nullable Boolean removeExisting) {
        this.removeExisting = removeExisting;
        return this;
    }

    /**
     * Outbound proxy used when sending OPTIONS request.
     */
    public @Nullable String getOutboundProxy() {
        return outboundProxy;
    }

    public AorListEvent setOutboundProxy(@Nullable String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }
}
