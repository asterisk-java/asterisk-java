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

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.annotation.Since;

import java.util.Map;

/**
 * Raised when a queue member hangs up on a caller in the queue.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AgentDump/">AgentDump</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AgentDump/">AgentDump</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AgentDump/">AgentDump</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AgentDump/">AgentDump</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class AgentDumpEvent extends AbstractChannelEvent {
    private String destChannel;
    private ChannelState destChannelState;
    @AsteriskName("DestChannelStateDesc")
    private String destChannelStateDescription;
    @AsteriskName("DestCallerIDNum")
    private String destCallerIdNum;
    @AsteriskName("DestCallerIDName")
    private String destCallerIdName;
    private String destConnectedLineNum;
    private String destConnectedLineName;
    private String destLanguage;
    private String destAccountCode;
    private String destContext;
    @AsteriskName("DestExten")
    private String destExtension;
    private Integer destPriority;
    @AsteriskName("DestUniqueid")
    private String destUniqueId;
    @AsteriskName("DestLinkedid")
    private String destLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("DestTenantid")
    private String destTenantId;
    @AsteriskName("DestChanVariable")
    private Map<String, String> destChannelVariables;
    private String queue;
    private String memberName;
    @AsteriskName("Interface")
    private String iface;

    /**
     * Name of the queue member channel.
     */
    public String getDestChannel() {
        return destChannel;
    }

    public AgentDumpEvent setDestChannel(String destChannel) {
        this.destChannel = destChannel;
        return this;
    }

    /**
     * State of the queue member channel.
     */
    public ChannelState getDestChannelState() {
        return destChannelState;
    }

    public AgentDumpEvent setDestChannelState(ChannelState destChannelState) {
        this.destChannelState = destChannelState;
        return this;
    }

    /**
     * State of the queue member channel as text, e.g. {@code Up}.
     */
    public String getDestChannelStateDescription() {
        return destChannelStateDescription;
    }

    public AgentDumpEvent setDestChannelStateDescription(String destChannelStateDescription) {
        this.destChannelStateDescription = destChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the queue member channel, {@code <unknown>} when not set.
     */
    public String getDestCallerIdNum() {
        return destCallerIdNum;
    }

    public AgentDumpEvent setDestCallerIdNum(String destCallerIdNum) {
        this.destCallerIdNum = destCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the queue member channel, {@code <unknown>} when not set.
     */
    public String getDestCallerIdName() {
        return destCallerIdName;
    }

    public AgentDumpEvent setDestCallerIdName(String destCallerIdName) {
        this.destCallerIdName = destCallerIdName;
        return this;
    }

    /**
     * Connected line number of the queue member channel, {@code <unknown>} when not set.
     */
    public String getDestConnectedLineNum() {
        return destConnectedLineNum;
    }

    public AgentDumpEvent setDestConnectedLineNum(String destConnectedLineNum) {
        this.destConnectedLineNum = destConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the queue member channel, {@code <unknown>} when not set.
     */
    public String getDestConnectedLineName() {
        return destConnectedLineName;
    }

    public AgentDumpEvent setDestConnectedLineName(String destConnectedLineName) {
        this.destConnectedLineName = destConnectedLineName;
        return this;
    }

    /**
     * Language of the queue member channel.
     */
    public String getDestLanguage() {
        return destLanguage;
    }

    public AgentDumpEvent setDestLanguage(String destLanguage) {
        this.destLanguage = destLanguage;
        return this;
    }

    /**
     * Account code of the queue member channel.
     */
    public String getDestAccountCode() {
        return destAccountCode;
    }

    public AgentDumpEvent setDestAccountCode(String destAccountCode) {
        this.destAccountCode = destAccountCode;
        return this;
    }

    /**
     * Dialplan context of the queue member channel.
     */
    public String getDestContext() {
        return destContext;
    }

    public AgentDumpEvent setDestContext(String destContext) {
        this.destContext = destContext;
        return this;
    }

    /**
     * Dialplan extension of the queue member channel.
     */
    public String getDestExtension() {
        return destExtension;
    }

    public AgentDumpEvent setDestExtension(String destExtension) {
        this.destExtension = destExtension;
        return this;
    }

    /**
     * Dialplan priority of the queue member channel.
     */
    public Integer getDestPriority() {
        return destPriority;
    }

    public AgentDumpEvent setDestPriority(Integer destPriority) {
        this.destPriority = destPriority;
        return this;
    }

    /**
     * Unique id of the queue member channel.
     */
    public String getDestUniqueId() {
        return destUniqueId;
    }

    public AgentDumpEvent setDestUniqueId(String destUniqueId) {
        this.destUniqueId = destUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the queue member channel.
     */
    public String getDestLinkedId() {
        return destLinkedId;
    }

    public AgentDumpEvent setDestLinkedId(String destLinkedId) {
        this.destLinkedId = destLinkedId;
        return this;
    }

    /**
     * Tenant id of the queue member channel, present when set.
     */
    public String getDestTenantId() {
        return destTenantId;
    }

    public AgentDumpEvent setDestTenantId(String destTenantId) {
        this.destTenantId = destTenantId;
        return this;
    }

    /**
     * Variables of the queue member channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getDestChannelVariables() {
        return destChannelVariables;
    }

    public AgentDumpEvent setDestChannelVariables(Map<String, String> destChannelVariables) {
        this.destChannelVariables = destChannelVariables;
        return this;
    }

    /**
     * The name of the queue.
     */
    public String getQueue() {
        return queue;
    }

    public AgentDumpEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The name of the queue member.
     */
    public String getMemberName() {
        return memberName;
    }

    public AgentDumpEvent setMemberName(String memberName) {
        this.memberName = memberName;
        return this;
    }

    /**
     * The queue member's channel technology or location.
     */
    public String getInterface() {
        return iface;
    }

    public AgentDumpEvent setInterface(String iface) {
        this.iface = iface;
        return this;
    }
}
