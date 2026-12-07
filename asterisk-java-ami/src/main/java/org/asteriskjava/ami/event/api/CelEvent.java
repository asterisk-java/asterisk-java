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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskLocalDateTime;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

import java.time.Instant;

/**
 * Raised when a Channel Event Log is generated for a channel.
 * <p>
 * Asterisk sends the time in its local time zone without the zone; it is read in the time zone given to
 * {@link org.asteriskjava.ami.databind.AsteriskDecoder}, UTC by default.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/CEL/">CEL</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/CEL/">CEL</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/CEL/">CEL</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/CEL/">CEL</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Alexander Polakov
 * @since 1.0.0
 */
@AsteriskName("CEL")
public class CelEvent extends ManagerEvent {
    private String eventName;
    private String accountCode;
    @AsteriskName("CallerIDnum")
    private String callerIdNum;
    @AsteriskName("CallerIDname")
    private String callerIdName;
    @AsteriskName("CallerIDani")
    private String callerIdAni;
    @AsteriskName("CallerIDrdnis")
    private String callerIdRdnis;
    @AsteriskName("CallerIDdnid")
    private String callerIdDnid;
    @AsteriskName("Exten")
    private String extension;
    private String context;
    private String application;
    @AsteriskName("AppData")
    private String applicationData;
    @AsteriskLocalDateTime
    private Instant eventTime;
    @AsteriskName("AMAFlags")
    private AmaFlags amaFlags;
    @AsteriskName("UniqueID")
    private String uniqueId;
    @AsteriskName("LinkedID")
    private String linkedId;
    private String userField;
    private String peer;
    private String peerAccount;
    private String extra;
    private String channel;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TenantID")
    private String tenantId;
    @AsteriskName("UserDefType")
    private String userDefinedType;

    /**
     * The name of the CEL event being raised.
     */
    public String getEventName() {
        return eventName;
    }

    public CelEvent setEventName(String eventName) {
        this.eventName = eventName;
        return this;
    }

    /**
     * The channel's account code.
     */
    public String getAccountCode() {
        return accountCode;
    }

    public CelEvent setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    /**
     * The Caller ID number.
     */
    public String getCallerIdNum() {
        return callerIdNum;
    }

    public CelEvent setCallerIdNum(String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    /**
     * The Caller ID name.
     */
    public String getCallerIdName() {
        return callerIdName;
    }

    public CelEvent setCallerIdName(String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    /**
     * The Caller ID Automatic Number Identification.
     */
    public String getCallerIdAni() {
        return callerIdAni;
    }

    public CelEvent setCallerIdAni(String callerIdAni) {
        this.callerIdAni = callerIdAni;
        return this;
    }

    /**
     * The Caller ID Redirected Dialed Number Identification Service.
     */
    public String getCallerIdRdnis() {
        return callerIdRdnis;
    }

    public CelEvent setCallerIdRdnis(String callerIdRdnis) {
        this.callerIdRdnis = callerIdRdnis;
        return this;
    }

    /**
     * The Caller ID Dialed Number Identifier.
     */
    public String getCallerIdDnid() {
        return callerIdDnid;
    }

    public CelEvent setCallerIdDnid(String callerIdDnid) {
        this.callerIdDnid = callerIdDnid;
        return this;
    }

    /**
     * The dialplan extension the channel is currently executing in.
     */
    public String getExtension() {
        return extension;
    }

    public CelEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    /**
     * The dialplan context the channel is currently executing in.
     */
    public String getContext() {
        return context;
    }

    public CelEvent setContext(String context) {
        this.context = context;
        return this;
    }

    /**
     * The dialplan application the channel is currently executing.
     */
    public String getApplication() {
        return application;
    }

    public CelEvent setApplication(String application) {
        this.application = application;
        return this;
    }

    /**
     * The arguments passed to the dialplan Application.
     */
    public String getApplicationData() {
        return applicationData;
    }

    public CelEvent setApplicationData(String applicationData) {
        this.applicationData = applicationData;
        return this;
    }

    /**
     * The time the CEL event occurred.
     */
    public Instant getEventTime() {
        return eventTime;
    }

    public CelEvent setEventTime(Instant eventTime) {
        this.eventTime = eventTime;
        return this;
    }

    /**
     * A flag that informs a billing system how to treat the CEL.
     */
    public AmaFlags getAmaFlags() {
        return amaFlags;
    }

    public CelEvent setAmaFlags(AmaFlags amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    /**
     * The unique ID of the channel.
     */
    public String getUniqueId() {
        return uniqueId;
    }

    public CelEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    /**
     * The linked ID of the channel, which ties this event to other related channel's events.
     */
    public String getLinkedId() {
        return linkedId;
    }

    public CelEvent setLinkedId(String linkedId) {
        this.linkedId = linkedId;
        return this;
    }

    /**
     * A user defined field set on a channel, containing arbitrary application specific data.
     */
    public String getUserField() {
        return userField;
    }

    public CelEvent setUserField(String userField) {
        this.userField = userField;
        return this;
    }

    /**
     * If this channel is in a bridge, the channel that it is in a bridge with.
     */
    public String getPeer() {
        return peer;
    }

    public CelEvent setPeer(String peer) {
        this.peer = peer;
        return this;
    }

    /**
     * If this channel is in a bridge, the accountcode of the channel it is in a bridge with.
     */
    public String getPeerAccount() {
        return peerAccount;
    }

    public CelEvent setPeerAccount(String peerAccount) {
        this.peerAccount = peerAccount;
        return this;
    }

    /**
     * Some events will have event specific data that accompanies the CEL record.
     */
    public String getExtra() {
        return extra;
    }

    public CelEvent setExtra(String extra) {
        this.extra = extra;
        return this;
    }

    public String getChannel() {
        return channel;
    }

    public CelEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getTenantId() {
        return tenantId;
    }

    public CelEvent setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public String getUserDefinedType() {
        return userDefinedType;
    }

    public CelEvent setUserDefinedType(String userDefinedType) {
        this.userDefinedType = userDefinedType;
        return this;
    }
}
