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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String eventName;
    private @Nullable String accountCode;
    @AsteriskName("CallerIDnum")
    private @Nullable String callerIdNum;
    @AsteriskName("CallerIDname")
    private @Nullable String callerIdName;
    @AsteriskName("CallerIDani")
    private @Nullable String callerIdAni;
    @AsteriskName("CallerIDrdnis")
    private @Nullable String callerIdRdnis;
    @AsteriskName("CallerIDdnid")
    private @Nullable String callerIdDnid;
    @AsteriskName("Exten")
    private @Nullable String extension;
    private @Nullable String context;
    private @Nullable String application;
    @AsteriskName("AppData")
    private @Nullable String applicationData;
    @AsteriskLocalDateTime
    private @Nullable Instant eventTime;
    @AsteriskName("AMAFlags")
    private @Nullable AmaFlags amaFlags;
    @AsteriskName("UniqueID")
    private @Nullable String uniqueId;
    @AsteriskName("LinkedID")
    private @Nullable String linkedId;
    private @Nullable String userField;
    private @Nullable String peer;
    private @Nullable String peerAccount;
    private @Nullable String extra;
    private @Nullable String channel;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TenantID")
    private @Nullable String tenantId;
    @AsteriskName("UserDefType")
    private @Nullable String userDefinedType;

    /**
     * The name of the CEL event being raised.
     */
    public @Nullable String getEventName() {
        return eventName;
    }

    public CelEvent setEventName(@Nullable String eventName) {
        this.eventName = eventName;
        return this;
    }

    /**
     * The channel's account code.
     */
    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public CelEvent setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    /**
     * The Caller ID number.
     */
    public @Nullable String getCallerIdNum() {
        return callerIdNum;
    }

    public CelEvent setCallerIdNum(@Nullable String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    /**
     * The Caller ID name.
     */
    public @Nullable String getCallerIdName() {
        return callerIdName;
    }

    public CelEvent setCallerIdName(@Nullable String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    /**
     * The Caller ID Automatic Number Identification.
     */
    public @Nullable String getCallerIdAni() {
        return callerIdAni;
    }

    public CelEvent setCallerIdAni(@Nullable String callerIdAni) {
        this.callerIdAni = callerIdAni;
        return this;
    }

    /**
     * The Caller ID Redirected Dialed Number Identification Service.
     */
    public @Nullable String getCallerIdRdnis() {
        return callerIdRdnis;
    }

    public CelEvent setCallerIdRdnis(@Nullable String callerIdRdnis) {
        this.callerIdRdnis = callerIdRdnis;
        return this;
    }

    /**
     * The Caller ID Dialed Number Identifier.
     */
    public @Nullable String getCallerIdDnid() {
        return callerIdDnid;
    }

    public CelEvent setCallerIdDnid(@Nullable String callerIdDnid) {
        this.callerIdDnid = callerIdDnid;
        return this;
    }

    /**
     * The dialplan extension the channel is currently executing in.
     */
    public @Nullable String getExtension() {
        return extension;
    }

    public CelEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    /**
     * The dialplan context the channel is currently executing in.
     */
    public @Nullable String getContext() {
        return context;
    }

    public CelEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    /**
     * The dialplan application the channel is currently executing.
     */
    public @Nullable String getApplication() {
        return application;
    }

    public CelEvent setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    /**
     * The arguments passed to the dialplan Application.
     */
    public @Nullable String getApplicationData() {
        return applicationData;
    }

    public CelEvent setApplicationData(@Nullable String applicationData) {
        this.applicationData = applicationData;
        return this;
    }

    /**
     * The time the CEL event occurred.
     */
    public @Nullable Instant getEventTime() {
        return eventTime;
    }

    public CelEvent setEventTime(@Nullable Instant eventTime) {
        this.eventTime = eventTime;
        return this;
    }

    /**
     * A flag that informs a billing system how to treat the CEL.
     */
    public @Nullable AmaFlags getAmaFlags() {
        return amaFlags;
    }

    public CelEvent setAmaFlags(@Nullable AmaFlags amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    /**
     * The unique ID of the channel.
     */
    public @Nullable String getUniqueId() {
        return uniqueId;
    }

    public CelEvent setUniqueId(@Nullable String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    /**
     * The linked ID of the channel, which ties this event to other related channel's events.
     */
    public @Nullable String getLinkedId() {
        return linkedId;
    }

    public CelEvent setLinkedId(@Nullable String linkedId) {
        this.linkedId = linkedId;
        return this;
    }

    /**
     * A user defined field set on a channel, containing arbitrary application specific data.
     */
    public @Nullable String getUserField() {
        return userField;
    }

    public CelEvent setUserField(@Nullable String userField) {
        this.userField = userField;
        return this;
    }

    /**
     * If this channel is in a bridge, the channel that it is in a bridge with.
     */
    public @Nullable String getPeer() {
        return peer;
    }

    public CelEvent setPeer(@Nullable String peer) {
        this.peer = peer;
        return this;
    }

    /**
     * If this channel is in a bridge, the accountcode of the channel it is in a bridge with.
     */
    public @Nullable String getPeerAccount() {
        return peerAccount;
    }

    public CelEvent setPeerAccount(@Nullable String peerAccount) {
        this.peerAccount = peerAccount;
        return this;
    }

    /**
     * Some events will have event specific data that accompanies the CEL record.
     */
    public @Nullable String getExtra() {
        return extra;
    }

    public CelEvent setExtra(@Nullable String extra) {
        this.extra = extra;
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    public CelEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getTenantId() {
        return tenantId;
    }

    public CelEvent setTenantId(@Nullable String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    public @Nullable String getUserDefinedType() {
        return userDefinedType;
    }

    public CelEvent setUserDefinedType(@Nullable String userDefinedType) {
        this.userDefinedType = userDefinedType;
        return this;
    }
}
