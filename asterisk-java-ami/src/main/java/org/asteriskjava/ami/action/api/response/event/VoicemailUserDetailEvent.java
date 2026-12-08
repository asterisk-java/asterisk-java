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

    public VoicemailUserDetailEvent setVmContext(String vmContext) {
        this.vmContext = vmContext;
        return this;
    }

    public String getVoiceMailbox() {
        return voiceMailbox;
    }

    public VoicemailUserDetailEvent setVoiceMailbox(String voiceMailbox) {
        this.voiceMailbox = voiceMailbox;
        return this;
    }

    public String getFullName() {
        return fullName;
    }

    public VoicemailUserDetailEvent setFullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public VoicemailUserDetailEvent setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPager() {
        return pager;
    }

    public VoicemailUserDetailEvent setPager(String pager) {
        this.pager = pager;
        return this;
    }

    public String getServerEmail() {
        return serverEmail;
    }

    public VoicemailUserDetailEvent setServerEmail(String serverEmail) {
        this.serverEmail = serverEmail;
        return this;
    }

    public String getFromString() {
        return fromString;
    }

    public VoicemailUserDetailEvent setFromString(String fromString) {
        this.fromString = fromString;
        return this;
    }

    public String getMailCommand() {
        return mailCommand;
    }

    public VoicemailUserDetailEvent setMailCommand(String mailCommand) {
        this.mailCommand = mailCommand;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public VoicemailUserDetailEvent setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public VoicemailUserDetailEvent setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }

    public String getCallback() {
        return callback;
    }

    public VoicemailUserDetailEvent setCallback(String callback) {
        this.callback = callback;
        return this;
    }

    public String getDialOut() {
        return dialOut;
    }

    public VoicemailUserDetailEvent setDialOut(String dialOut) {
        this.dialOut = dialOut;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public VoicemailUserDetailEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public String getExitContext() {
        return exitContext;
    }

    public VoicemailUserDetailEvent setExitContext(String exitContext) {
        this.exitContext = exitContext;
        return this;
    }

    public Duration getSayDurationMinimum() {
        return sayDurationMinimum;
    }

    public VoicemailUserDetailEvent setSayDurationMinimum(Duration sayDurationMinimum) {
        this.sayDurationMinimum = sayDurationMinimum;
        return this;
    }

    public Boolean getSayEnvelope() {
        return sayEnvelope;
    }

    public VoicemailUserDetailEvent setSayEnvelope(Boolean sayEnvelope) {
        this.sayEnvelope = sayEnvelope;
        return this;
    }

    public Boolean getSayCid() {
        return sayCid;
    }

    public VoicemailUserDetailEvent setSayCid(Boolean sayCid) {
        this.sayCid = sayCid;
        return this;
    }

    public Boolean getAttachMessage() {
        return attachMessage;
    }

    public VoicemailUserDetailEvent setAttachMessage(Boolean attachMessage) {
        this.attachMessage = attachMessage;
        return this;
    }

    public String getAttachmentFormat() {
        return attachmentFormat;
    }

    public VoicemailUserDetailEvent setAttachmentFormat(String attachmentFormat) {
        this.attachmentFormat = attachmentFormat;
        return this;
    }

    public Boolean getDeleteMessage() {
        return deleteMessage;
    }

    public VoicemailUserDetailEvent setDeleteMessage(Boolean deleteMessage) {
        this.deleteMessage = deleteMessage;
        return this;
    }

    public Double getVolumeGain() {
        return volumeGain;
    }

    public VoicemailUserDetailEvent setVolumeGain(Double volumeGain) {
        this.volumeGain = volumeGain;
        return this;
    }

    public Boolean getCanReview() {
        return canReview;
    }

    public VoicemailUserDetailEvent setCanReview(Boolean canReview) {
        this.canReview = canReview;
        return this;
    }

    public Boolean getCanMarkUrgent() {
        return canMarkUrgent;
    }

    public VoicemailUserDetailEvent setCanMarkUrgent(Boolean canMarkUrgent) {
        this.canMarkUrgent = canMarkUrgent;
        return this;
    }

    public Boolean getCallOperator() {
        return callOperator;
    }

    public VoicemailUserDetailEvent setCallOperator(Boolean callOperator) {
        this.callOperator = callOperator;
        return this;
    }

    public Integer getMaxMessageCount() {
        return maxMessageCount;
    }

    public VoicemailUserDetailEvent setMaxMessageCount(Integer maxMessageCount) {
        this.maxMessageCount = maxMessageCount;
        return this;
    }

    public Duration getMaxMessageLength() {
        return maxMessageLength;
    }

    public VoicemailUserDetailEvent setMaxMessageLength(Duration maxMessageLength) {
        this.maxMessageLength = maxMessageLength;
        return this;
    }

    public Integer getNewMessageCount() {
        return newMessageCount;
    }

    public VoicemailUserDetailEvent setNewMessageCount(Integer newMessageCount) {
        this.newMessageCount = newMessageCount;
        return this;
    }

    public Integer getOldMessageCount() {
        return oldMessageCount;
    }

    public VoicemailUserDetailEvent setOldMessageCount(Integer oldMessageCount) {
        this.oldMessageCount = oldMessageCount;
        return this;
    }
}
