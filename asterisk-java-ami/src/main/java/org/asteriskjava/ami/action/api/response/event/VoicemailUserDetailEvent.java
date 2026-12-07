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

import org.asteriskjava.ami.action.api.VoicemailUserStatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code VoicemailUserDetail}, sent in response to {@link VoicemailUserStatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class VoicemailUserDetailEvent extends ManagerEvent {
    @AsteriskName("VMContext")
    private @Nullable String vmContext;
    private @Nullable String voiceMailbox;
    @AsteriskName("Fullname")
    private @Nullable String fullName;
    private @Nullable String email;
    private @Nullable String pager;
    private @Nullable String serverEmail;
    private @Nullable String fromString;
    private @Nullable String mailCommand;
    private @Nullable String language;
    private @Nullable String timeZone;
    private @Nullable String callback;
    @AsteriskName("Dialout")
    private @Nullable String dialOut;
    @AsteriskName("UniqueID")
    private @Nullable String uniqueId;
    private @Nullable String exitContext;
    @AsteriskDuration
    private @Nullable Duration sayDurationMinimum;
    private @Nullable Boolean sayEnvelope;
    @AsteriskName("SayCID")
    private @Nullable Boolean sayCid;
    private @Nullable Boolean attachMessage;
    private @Nullable String attachmentFormat;
    private @Nullable Boolean deleteMessage;
    private @Nullable Double volumeGain;
    private @Nullable Boolean canReview;
    private @Nullable Boolean canMarkUrgent;
    private @Nullable Boolean callOperator;
    private @Nullable Integer maxMessageCount;
    @AsteriskDuration
    private @Nullable Duration maxMessageLength;
    private @Nullable Integer newMessageCount;
    private @Nullable Integer oldMessageCount;

    public @Nullable String getVmContext() {
        return vmContext;
    }

    public VoicemailUserDetailEvent setVmContext(@Nullable String vmContext) {
        this.vmContext = vmContext;
        return this;
    }

    public @Nullable String getVoiceMailbox() {
        return voiceMailbox;
    }

    public VoicemailUserDetailEvent setVoiceMailbox(@Nullable String voiceMailbox) {
        this.voiceMailbox = voiceMailbox;
        return this;
    }

    public @Nullable String getFullName() {
        return fullName;
    }

    public VoicemailUserDetailEvent setFullName(@Nullable String fullName) {
        this.fullName = fullName;
        return this;
    }

    public @Nullable String getEmail() {
        return email;
    }

    public VoicemailUserDetailEvent setEmail(@Nullable String email) {
        this.email = email;
        return this;
    }

    public @Nullable String getPager() {
        return pager;
    }

    public VoicemailUserDetailEvent setPager(@Nullable String pager) {
        this.pager = pager;
        return this;
    }

    public @Nullable String getServerEmail() {
        return serverEmail;
    }

    public VoicemailUserDetailEvent setServerEmail(@Nullable String serverEmail) {
        this.serverEmail = serverEmail;
        return this;
    }

    public @Nullable String getFromString() {
        return fromString;
    }

    public VoicemailUserDetailEvent setFromString(@Nullable String fromString) {
        this.fromString = fromString;
        return this;
    }

    public @Nullable String getMailCommand() {
        return mailCommand;
    }

    public VoicemailUserDetailEvent setMailCommand(@Nullable String mailCommand) {
        this.mailCommand = mailCommand;
        return this;
    }

    public @Nullable String getLanguage() {
        return language;
    }

    public VoicemailUserDetailEvent setLanguage(@Nullable String language) {
        this.language = language;
        return this;
    }

    public @Nullable String getTimeZone() {
        return timeZone;
    }

    public VoicemailUserDetailEvent setTimeZone(@Nullable String timeZone) {
        this.timeZone = timeZone;
        return this;
    }

    public @Nullable String getCallback() {
        return callback;
    }

    public VoicemailUserDetailEvent setCallback(@Nullable String callback) {
        this.callback = callback;
        return this;
    }

    public @Nullable String getDialOut() {
        return dialOut;
    }

    public VoicemailUserDetailEvent setDialOut(@Nullable String dialOut) {
        this.dialOut = dialOut;
        return this;
    }

    public @Nullable String getUniqueId() {
        return uniqueId;
    }

    public VoicemailUserDetailEvent setUniqueId(@Nullable String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public @Nullable String getExitContext() {
        return exitContext;
    }

    public VoicemailUserDetailEvent setExitContext(@Nullable String exitContext) {
        this.exitContext = exitContext;
        return this;
    }

    public @Nullable Duration getSayDurationMinimum() {
        return sayDurationMinimum;
    }

    public VoicemailUserDetailEvent setSayDurationMinimum(@Nullable Duration sayDurationMinimum) {
        this.sayDurationMinimum = sayDurationMinimum;
        return this;
    }

    public @Nullable Boolean getSayEnvelope() {
        return sayEnvelope;
    }

    public VoicemailUserDetailEvent setSayEnvelope(@Nullable Boolean sayEnvelope) {
        this.sayEnvelope = sayEnvelope;
        return this;
    }

    public @Nullable Boolean getSayCid() {
        return sayCid;
    }

    public VoicemailUserDetailEvent setSayCid(@Nullable Boolean sayCid) {
        this.sayCid = sayCid;
        return this;
    }

    public @Nullable Boolean getAttachMessage() {
        return attachMessage;
    }

    public VoicemailUserDetailEvent setAttachMessage(@Nullable Boolean attachMessage) {
        this.attachMessage = attachMessage;
        return this;
    }

    public @Nullable String getAttachmentFormat() {
        return attachmentFormat;
    }

    public VoicemailUserDetailEvent setAttachmentFormat(@Nullable String attachmentFormat) {
        this.attachmentFormat = attachmentFormat;
        return this;
    }

    public @Nullable Boolean getDeleteMessage() {
        return deleteMessage;
    }

    public VoicemailUserDetailEvent setDeleteMessage(@Nullable Boolean deleteMessage) {
        this.deleteMessage = deleteMessage;
        return this;
    }

    public @Nullable Double getVolumeGain() {
        return volumeGain;
    }

    public VoicemailUserDetailEvent setVolumeGain(@Nullable Double volumeGain) {
        this.volumeGain = volumeGain;
        return this;
    }

    public @Nullable Boolean getCanReview() {
        return canReview;
    }

    public VoicemailUserDetailEvent setCanReview(@Nullable Boolean canReview) {
        this.canReview = canReview;
        return this;
    }

    public @Nullable Boolean getCanMarkUrgent() {
        return canMarkUrgent;
    }

    public VoicemailUserDetailEvent setCanMarkUrgent(@Nullable Boolean canMarkUrgent) {
        this.canMarkUrgent = canMarkUrgent;
        return this;
    }

    public @Nullable Boolean getCallOperator() {
        return callOperator;
    }

    public VoicemailUserDetailEvent setCallOperator(@Nullable Boolean callOperator) {
        this.callOperator = callOperator;
        return this;
    }

    public @Nullable Integer getMaxMessageCount() {
        return maxMessageCount;
    }

    public VoicemailUserDetailEvent setMaxMessageCount(@Nullable Integer maxMessageCount) {
        this.maxMessageCount = maxMessageCount;
        return this;
    }

    public @Nullable Duration getMaxMessageLength() {
        return maxMessageLength;
    }

    public VoicemailUserDetailEvent setMaxMessageLength(@Nullable Duration maxMessageLength) {
        this.maxMessageLength = maxMessageLength;
        return this;
    }

    public @Nullable Integer getNewMessageCount() {
        return newMessageCount;
    }

    public VoicemailUserDetailEvent setNewMessageCount(@Nullable Integer newMessageCount) {
        this.newMessageCount = newMessageCount;
        return this;
    }

    public @Nullable Integer getOldMessageCount() {
        return oldMessageCount;
    }

    public VoicemailUserDetailEvent setOldMessageCount(@Nullable Integer oldMessageCount) {
        this.oldMessageCount = oldMessageCount;
        return this;
    }
}
