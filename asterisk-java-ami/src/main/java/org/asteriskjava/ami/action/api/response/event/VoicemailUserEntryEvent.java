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

import org.asteriskjava.ami.action.api.VoicemailUsersListAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;

/**
 * Event {@code VoicemailUserEntry}, sent in response to {@link VoicemailUsersListAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class VoicemailUserEntryEvent extends ManagerEvent {
    @AsteriskName("VMContext")
    private String vmContext;
    private String voiceMailbox;
    @AsteriskName("Fullname")
    private String fullName;
    private String email;
    private String pager;
    private String serverEmail;
    private String fromString;
    private String mailCommand;
    private String language;
    private String timeZone;
    private String callback;
    @AsteriskName("Dialout")
    private String dialOut;
    @AsteriskName("UniqueID")
    private String uniqueId;
    private String exitContext;
    @AsteriskDuration
    private Duration sayDurationMinimum;
    private Boolean sayEnvelope;
    @AsteriskName("SayCID")
    private Boolean sayCid;
    private Boolean attachMessage;
    private String attachmentFormat;
    private Boolean deleteMessage;
    private Double volumeGain;
    private Boolean canReview;
    private Boolean canMarkUrgent;
    private Boolean callOperator;
    private Integer maxMessageCount;
    @AsteriskDuration
    private Duration maxMessageLength;
    private Integer newMessageCount;
    private Integer oldMessageCount;

    public String getVmContext() {
        return vmContext;
    }

    public VoicemailUserEntryEvent setVmContext(String vmContext) {
        this.vmContext = vmContext;
        return this;
    }

    public String getVoiceMailbox() {
        return voiceMailbox;
    }

    public VoicemailUserEntryEvent setVoiceMailbox(String voiceMailbox) {
        this.voiceMailbox = voiceMailbox;
        return this;
    }

    public String getFullName() {
        return fullName;
    }

    public VoicemailUserEntryEvent setFullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public VoicemailUserEntryEvent setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPager() {
        return pager;
    }

    public VoicemailUserEntryEvent setPager(String pager) {
        this.pager = pager;
        return this;
    }

    public String getServerEmail() {
        return serverEmail;
    }

    public VoicemailUserEntryEvent setServerEmail(String serverEmail) {
        this.serverEmail = serverEmail;
        return this;
    }

    public String getFromString() {
        return fromString;
    }

    public VoicemailUserEntryEvent setFromString(String fromString) {
        this.fromString = fromString;
        return this;
    }

    public String getMailCommand() {
        return mailCommand;
    }

    public VoicemailUserEntryEvent setMailCommand(String mailCommand) {
        this.mailCommand = mailCommand;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public VoicemailUserEntryEvent setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public VoicemailUserEntryEvent setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }

    public String getCallback() {
        return callback;
    }

    public VoicemailUserEntryEvent setCallback(String callback) {
        this.callback = callback;
        return this;
    }

    public String getDialOut() {
        return dialOut;
    }

    public VoicemailUserEntryEvent setDialOut(String dialOut) {
        this.dialOut = dialOut;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public VoicemailUserEntryEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public String getExitContext() {
        return exitContext;
    }

    public VoicemailUserEntryEvent setExitContext(String exitContext) {
        this.exitContext = exitContext;
        return this;
    }

    public Duration getSayDurationMinimum() {
        return sayDurationMinimum;
    }

    public VoicemailUserEntryEvent setSayDurationMinimum(Duration sayDurationMinimum) {
        this.sayDurationMinimum = sayDurationMinimum;
        return this;
    }

    public Boolean getSayEnvelope() {
        return sayEnvelope;
    }

    public VoicemailUserEntryEvent setSayEnvelope(Boolean sayEnvelope) {
        this.sayEnvelope = sayEnvelope;
        return this;
    }

    public Boolean getSayCid() {
        return sayCid;
    }

    public VoicemailUserEntryEvent setSayCid(Boolean sayCid) {
        this.sayCid = sayCid;
        return this;
    }

    public Boolean getAttachMessage() {
        return attachMessage;
    }

    public VoicemailUserEntryEvent setAttachMessage(Boolean attachMessage) {
        this.attachMessage = attachMessage;
        return this;
    }

    public String getAttachmentFormat() {
        return attachmentFormat;
    }

    public VoicemailUserEntryEvent setAttachmentFormat(String attachmentFormat) {
        this.attachmentFormat = attachmentFormat;
        return this;
    }

    public Boolean getDeleteMessage() {
        return deleteMessage;
    }

    public VoicemailUserEntryEvent setDeleteMessage(Boolean deleteMessage) {
        this.deleteMessage = deleteMessage;
        return this;
    }

    public Double getVolumeGain() {
        return volumeGain;
    }

    public VoicemailUserEntryEvent setVolumeGain(Double volumeGain) {
        this.volumeGain = volumeGain;
        return this;
    }

    public Boolean getCanReview() {
        return canReview;
    }

    public VoicemailUserEntryEvent setCanReview(Boolean canReview) {
        this.canReview = canReview;
        return this;
    }

    public Boolean getCanMarkUrgent() {
        return canMarkUrgent;
    }

    public VoicemailUserEntryEvent setCanMarkUrgent(Boolean canMarkUrgent) {
        this.canMarkUrgent = canMarkUrgent;
        return this;
    }

    public Boolean getCallOperator() {
        return callOperator;
    }

    public VoicemailUserEntryEvent setCallOperator(Boolean callOperator) {
        this.callOperator = callOperator;
        return this;
    }

    public Integer getMaxMessageCount() {
        return maxMessageCount;
    }

    public VoicemailUserEntryEvent setMaxMessageCount(Integer maxMessageCount) {
        this.maxMessageCount = maxMessageCount;
        return this;
    }

    public Duration getMaxMessageLength() {
        return maxMessageLength;
    }

    public VoicemailUserEntryEvent setMaxMessageLength(Duration maxMessageLength) {
        this.maxMessageLength = maxMessageLength;
        return this;
    }

    public Integer getNewMessageCount() {
        return newMessageCount;
    }

    public VoicemailUserEntryEvent setNewMessageCount(Integer newMessageCount) {
        this.newMessageCount = newMessageCount;
        return this;
    }

    public Integer getOldMessageCount() {
        return oldMessageCount;
    }

    public VoicemailUserEntryEvent setOldMessageCount(Integer oldMessageCount) {
        this.oldMessageCount = oldMessageCount;
        return this;
    }
}
