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

import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.Map;

/**
 * Raised when a queue member answers and is bridged to a caller in the queue.
 * <p>
 * The documentation of Asterisk describes {@code HoldTime} and {@code RingTime} as Unix time; Asterisk sends the number
 * of seconds.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AgentConnect/">AgentConnect</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AgentConnect/">AgentConnect</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AgentConnect/">AgentConnect</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AgentConnect/">AgentConnect</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class AgentConnectEvent extends AbstractChannelEvent {
    private @Nullable String destChannel;
    private @Nullable ChannelState destChannelState;
    @AsteriskName("DestChannelStateDesc")
    private @Nullable String destChannelStateDescription;
    @AsteriskName("DestCallerIDNum")
    private @Nullable String destCallerIdNum;
    @AsteriskName("DestCallerIDName")
    private @Nullable String destCallerIdName;
    private @Nullable String destConnectedLineNum;
    private @Nullable String destConnectedLineName;
    private @Nullable String destLanguage;
    private @Nullable String destAccountCode;
    private @Nullable String destContext;
    @AsteriskName("DestExten")
    private @Nullable String destExtension;
    private @Nullable Integer destPriority;
    @AsteriskName("DestUniqueid")
    private @Nullable String destUniqueId;
    @AsteriskName("DestLinkedid")
    private @Nullable String destLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("DestTenantid")
    private @Nullable String destTenantId;
    @AsteriskName("DestChanVariable")
    private @Nullable Map<String, String> destChannelVariables;
    private @Nullable String queue;
    private @Nullable String memberName;
    @AsteriskName("Interface")
    private @Nullable String iface;
    @AsteriskDuration
    private @Nullable Duration ringTime;
    @AsteriskDuration
    private @Nullable Duration holdTime;

    /**
     * Name of the queue member channel.
     */
    public @Nullable String getDestChannel() {
        return destChannel;
    }

    public AgentConnectEvent setDestChannel(@Nullable String destChannel) {
        this.destChannel = destChannel;
        return this;
    }

    /**
     * State of the queue member channel.
     */
    public @Nullable ChannelState getDestChannelState() {
        return destChannelState;
    }

    public AgentConnectEvent setDestChannelState(@Nullable ChannelState destChannelState) {
        this.destChannelState = destChannelState;
        return this;
    }

    /**
     * State of the queue member channel as text, e.g. {@code Up}.
     */
    public @Nullable String getDestChannelStateDescription() {
        return destChannelStateDescription;
    }

    public AgentConnectEvent setDestChannelStateDescription(@Nullable String destChannelStateDescription) {
        this.destChannelStateDescription = destChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the queue member channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestCallerIdNum() {
        return destCallerIdNum;
    }

    public AgentConnectEvent setDestCallerIdNum(@Nullable String destCallerIdNum) {
        this.destCallerIdNum = destCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the queue member channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestCallerIdName() {
        return destCallerIdName;
    }

    public AgentConnectEvent setDestCallerIdName(@Nullable String destCallerIdName) {
        this.destCallerIdName = destCallerIdName;
        return this;
    }

    /**
     * Connected line number of the queue member channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestConnectedLineNum() {
        return destConnectedLineNum;
    }

    public AgentConnectEvent setDestConnectedLineNum(@Nullable String destConnectedLineNum) {
        this.destConnectedLineNum = destConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the queue member channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestConnectedLineName() {
        return destConnectedLineName;
    }

    public AgentConnectEvent setDestConnectedLineName(@Nullable String destConnectedLineName) {
        this.destConnectedLineName = destConnectedLineName;
        return this;
    }

    /**
     * Language of the queue member channel.
     */
    public @Nullable String getDestLanguage() {
        return destLanguage;
    }

    public AgentConnectEvent setDestLanguage(@Nullable String destLanguage) {
        this.destLanguage = destLanguage;
        return this;
    }

    /**
     * Account code of the queue member channel.
     */
    public @Nullable String getDestAccountCode() {
        return destAccountCode;
    }

    public AgentConnectEvent setDestAccountCode(@Nullable String destAccountCode) {
        this.destAccountCode = destAccountCode;
        return this;
    }

    /**
     * Dialplan context of the queue member channel.
     */
    public @Nullable String getDestContext() {
        return destContext;
    }

    public AgentConnectEvent setDestContext(@Nullable String destContext) {
        this.destContext = destContext;
        return this;
    }

    /**
     * Dialplan extension of the queue member channel.
     */
    public @Nullable String getDestExtension() {
        return destExtension;
    }

    public AgentConnectEvent setDestExtension(@Nullable String destExtension) {
        this.destExtension = destExtension;
        return this;
    }

    /**
     * Dialplan priority of the queue member channel.
     */
    public @Nullable Integer getDestPriority() {
        return destPriority;
    }

    public AgentConnectEvent setDestPriority(@Nullable Integer destPriority) {
        this.destPriority = destPriority;
        return this;
    }

    /**
     * Unique id of the queue member channel.
     */
    public @Nullable String getDestUniqueId() {
        return destUniqueId;
    }

    public AgentConnectEvent setDestUniqueId(@Nullable String destUniqueId) {
        this.destUniqueId = destUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the queue member channel.
     */
    public @Nullable String getDestLinkedId() {
        return destLinkedId;
    }

    public AgentConnectEvent setDestLinkedId(@Nullable String destLinkedId) {
        this.destLinkedId = destLinkedId;
        return this;
    }

    /**
     * Tenant id of the queue member channel, present when set.
     */
    public @Nullable String getDestTenantId() {
        return destTenantId;
    }

    public AgentConnectEvent setDestTenantId(@Nullable String destTenantId) {
        this.destTenantId = destTenantId;
        return this;
    }

    /**
     * Variables of the queue member channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getDestChannelVariables() {
        return destChannelVariables;
    }

    public AgentConnectEvent setDestChannelVariables(@Nullable Map<String, String> destChannelVariables) {
        this.destChannelVariables = destChannelVariables;
        return this;
    }

    /**
     * The name of the queue.
     */
    public @Nullable String getQueue() {
        return queue;
    }

    public AgentConnectEvent setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The name of the queue member.
     */
    public @Nullable String getMemberName() {
        return memberName;
    }

    public AgentConnectEvent setMemberName(@Nullable String memberName) {
        this.memberName = memberName;
        return this;
    }

    /**
     * The queue member's channel technology or location.
     */
    public @Nullable String getInterface() {
        return iface;
    }

    public AgentConnectEvent setInterface(@Nullable String iface) {
        this.iface = iface;
        return this;
    }

    /**
     * The time the queue member was rung, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public @Nullable Duration getRingTime() {
        return ringTime;
    }

    public AgentConnectEvent setRingTime(@Nullable Duration ringTime) {
        this.ringTime = ringTime;
        return this;
    }

    /**
     * The time the channel was in the queue, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public @Nullable Duration getHoldTime() {
        return holdTime;
    }

    public AgentConnectEvent setHoldTime(@Nullable Duration holdTime) {
        this.holdTime = holdTime;
        return this;
    }
}
