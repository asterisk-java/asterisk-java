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
 * Raised when one channel begins spying on another channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ChanSpyStart/">ChanSpyStart</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ChanSpyStart/">ChanSpyStart</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ChanSpyStart/">ChanSpyStart</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ChanSpyStart/">ChanSpyStart</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class ChanSpyStartEvent extends ManagerEvent {
    private String spyerChannel;
    private ChannelState spyerChannelState;
    @AsteriskName("SpyerChannelStateDesc")
    private String spyerChannelStateDescription;
    @AsteriskName("SpyerCallerIDNum")
    private String spyerCallerIdNum;
    @AsteriskName("SpyerCallerIDName")
    private String spyerCallerIdName;
    private String spyerConnectedLineNum;
    private String spyerConnectedLineName;
    private String spyerLanguage;
    private String spyerAccountCode;
    private String spyerContext;
    @AsteriskName("SpyerExten")
    private String spyerExtension;
    private Integer spyerPriority;
    @AsteriskName("SpyerUniqueid")
    private String spyerUniqueId;
    @AsteriskName("SpyerLinkedid")
    private String spyerLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SpyerTenantid")
    private String spyerTenantId;
    @AsteriskName("SpyerChanVariable")
    private Map<String, String> spyerChannelVariables;
    private String spyeeChannel;
    private ChannelState spyeeChannelState;
    @AsteriskName("SpyeeChannelStateDesc")
    private String spyeeChannelStateDescription;
    @AsteriskName("SpyeeCallerIDNum")
    private String spyeeCallerIdNum;
    @AsteriskName("SpyeeCallerIDName")
    private String spyeeCallerIdName;
    private String spyeeConnectedLineNum;
    private String spyeeConnectedLineName;
    private String spyeeLanguage;
    private String spyeeAccountCode;
    private String spyeeContext;
    @AsteriskName("SpyeeExten")
    private String spyeeExtension;
    private Integer spyeePriority;
    @AsteriskName("SpyeeUniqueid")
    private String spyeeUniqueId;
    @AsteriskName("SpyeeLinkedid")
    private String spyeeLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SpyeeTenantid")
    private String spyeeTenantId;
    @AsteriskName("SpyeeChanVariable")
    private Map<String, String> spyeeChannelVariables;

    /**
     * Name of the spying channel.
     */
    public String getSpyerChannel() {
        return spyerChannel;
    }

    public ChanSpyStartEvent setSpyerChannel(String spyerChannel) {
        this.spyerChannel = spyerChannel;
        return this;
    }

    /**
     * State of the spying channel.
     */
    public ChannelState getSpyerChannelState() {
        return spyerChannelState;
    }

    public ChanSpyStartEvent setSpyerChannelState(ChannelState spyerChannelState) {
        this.spyerChannelState = spyerChannelState;
        return this;
    }

    /**
     * State of the spying channel as text, e.g. {@code Up}.
     */
    public String getSpyerChannelStateDescription() {
        return spyerChannelStateDescription;
    }

    public ChanSpyStartEvent setSpyerChannelStateDescription(String spyerChannelStateDescription) {
        this.spyerChannelStateDescription = spyerChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerCallerIdNum() {
        return spyerCallerIdNum;
    }

    public ChanSpyStartEvent setSpyerCallerIdNum(String spyerCallerIdNum) {
        this.spyerCallerIdNum = spyerCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerCallerIdName() {
        return spyerCallerIdName;
    }

    public ChanSpyStartEvent setSpyerCallerIdName(String spyerCallerIdName) {
        this.spyerCallerIdName = spyerCallerIdName;
        return this;
    }

    /**
     * Connected line number of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerConnectedLineNum() {
        return spyerConnectedLineNum;
    }

    public ChanSpyStartEvent setSpyerConnectedLineNum(String spyerConnectedLineNum) {
        this.spyerConnectedLineNum = spyerConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerConnectedLineName() {
        return spyerConnectedLineName;
    }

    public ChanSpyStartEvent setSpyerConnectedLineName(String spyerConnectedLineName) {
        this.spyerConnectedLineName = spyerConnectedLineName;
        return this;
    }

    /**
     * Language of the spying channel.
     */
    public String getSpyerLanguage() {
        return spyerLanguage;
    }

    public ChanSpyStartEvent setSpyerLanguage(String spyerLanguage) {
        this.spyerLanguage = spyerLanguage;
        return this;
    }

    /**
     * Account code of the spying channel.
     */
    public String getSpyerAccountCode() {
        return spyerAccountCode;
    }

    public ChanSpyStartEvent setSpyerAccountCode(String spyerAccountCode) {
        this.spyerAccountCode = spyerAccountCode;
        return this;
    }

    /**
     * Dialplan context of the spying channel.
     */
    public String getSpyerContext() {
        return spyerContext;
    }

    public ChanSpyStartEvent setSpyerContext(String spyerContext) {
        this.spyerContext = spyerContext;
        return this;
    }

    /**
     * Dialplan extension of the spying channel.
     */
    public String getSpyerExtension() {
        return spyerExtension;
    }

    public ChanSpyStartEvent setSpyerExtension(String spyerExtension) {
        this.spyerExtension = spyerExtension;
        return this;
    }

    /**
     * Dialplan priority of the spying channel.
     */
    public Integer getSpyerPriority() {
        return spyerPriority;
    }

    public ChanSpyStartEvent setSpyerPriority(Integer spyerPriority) {
        this.spyerPriority = spyerPriority;
        return this;
    }

    /**
     * Unique id of the spying channel.
     */
    public String getSpyerUniqueId() {
        return spyerUniqueId;
    }

    public ChanSpyStartEvent setSpyerUniqueId(String spyerUniqueId) {
        this.spyerUniqueId = spyerUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the spying channel.
     */
    public String getSpyerLinkedId() {
        return spyerLinkedId;
    }

    public ChanSpyStartEvent setSpyerLinkedId(String spyerLinkedId) {
        this.spyerLinkedId = spyerLinkedId;
        return this;
    }

    /**
     * Tenant id of the spying channel, present when set.
     */
    public String getSpyerTenantId() {
        return spyerTenantId;
    }

    public ChanSpyStartEvent setSpyerTenantId(String spyerTenantId) {
        this.spyerTenantId = spyerTenantId;
        return this;
    }

    /**
     * Variables of the spying channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getSpyerChannelVariables() {
        return spyerChannelVariables;
    }

    public ChanSpyStartEvent setSpyerChannelVariables(Map<String, String> spyerChannelVariables) {
        this.spyerChannelVariables = spyerChannelVariables;
        return this;
    }

    /**
     * Name of the spied channel.
     */
    public String getSpyeeChannel() {
        return spyeeChannel;
    }

    public ChanSpyStartEvent setSpyeeChannel(String spyeeChannel) {
        this.spyeeChannel = spyeeChannel;
        return this;
    }

    /**
     * State of the spied channel.
     */
    public ChannelState getSpyeeChannelState() {
        return spyeeChannelState;
    }

    public ChanSpyStartEvent setSpyeeChannelState(ChannelState spyeeChannelState) {
        this.spyeeChannelState = spyeeChannelState;
        return this;
    }

    /**
     * State of the spied channel as text, e.g. {@code Up}.
     */
    public String getSpyeeChannelStateDescription() {
        return spyeeChannelStateDescription;
    }

    public ChanSpyStartEvent setSpyeeChannelStateDescription(String spyeeChannelStateDescription) {
        this.spyeeChannelStateDescription = spyeeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeCallerIdNum() {
        return spyeeCallerIdNum;
    }

    public ChanSpyStartEvent setSpyeeCallerIdNum(String spyeeCallerIdNum) {
        this.spyeeCallerIdNum = spyeeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeCallerIdName() {
        return spyeeCallerIdName;
    }

    public ChanSpyStartEvent setSpyeeCallerIdName(String spyeeCallerIdName) {
        this.spyeeCallerIdName = spyeeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeConnectedLineNum() {
        return spyeeConnectedLineNum;
    }

    public ChanSpyStartEvent setSpyeeConnectedLineNum(String spyeeConnectedLineNum) {
        this.spyeeConnectedLineNum = spyeeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeConnectedLineName() {
        return spyeeConnectedLineName;
    }

    public ChanSpyStartEvent setSpyeeConnectedLineName(String spyeeConnectedLineName) {
        this.spyeeConnectedLineName = spyeeConnectedLineName;
        return this;
    }

    /**
     * Language of the spied channel.
     */
    public String getSpyeeLanguage() {
        return spyeeLanguage;
    }

    public ChanSpyStartEvent setSpyeeLanguage(String spyeeLanguage) {
        this.spyeeLanguage = spyeeLanguage;
        return this;
    }

    /**
     * Account code of the spied channel.
     */
    public String getSpyeeAccountCode() {
        return spyeeAccountCode;
    }

    public ChanSpyStartEvent setSpyeeAccountCode(String spyeeAccountCode) {
        this.spyeeAccountCode = spyeeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the spied channel.
     */
    public String getSpyeeContext() {
        return spyeeContext;
    }

    public ChanSpyStartEvent setSpyeeContext(String spyeeContext) {
        this.spyeeContext = spyeeContext;
        return this;
    }

    /**
     * Dialplan extension of the spied channel.
     */
    public String getSpyeeExtension() {
        return spyeeExtension;
    }

    public ChanSpyStartEvent setSpyeeExtension(String spyeeExtension) {
        this.spyeeExtension = spyeeExtension;
        return this;
    }

    /**
     * Dialplan priority of the spied channel.
     */
    public Integer getSpyeePriority() {
        return spyeePriority;
    }

    public ChanSpyStartEvent setSpyeePriority(Integer spyeePriority) {
        this.spyeePriority = spyeePriority;
        return this;
    }

    /**
     * Unique id of the spied channel.
     */
    public String getSpyeeUniqueId() {
        return spyeeUniqueId;
    }

    public ChanSpyStartEvent setSpyeeUniqueId(String spyeeUniqueId) {
        this.spyeeUniqueId = spyeeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the spied channel.
     */
    public String getSpyeeLinkedId() {
        return spyeeLinkedId;
    }

    public ChanSpyStartEvent setSpyeeLinkedId(String spyeeLinkedId) {
        this.spyeeLinkedId = spyeeLinkedId;
        return this;
    }

    /**
     * Tenant id of the spied channel, present when set.
     */
    public String getSpyeeTenantId() {
        return spyeeTenantId;
    }

    public ChanSpyStartEvent setSpyeeTenantId(String spyeeTenantId) {
        this.spyeeTenantId = spyeeTenantId;
        return this;
    }

    /**
     * Variables of the spied channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getSpyeeChannelVariables() {
        return spyeeChannelVariables;
    }

    public ChanSpyStartEvent setSpyeeChannelVariables(Map<String, String> spyeeChannelVariables) {
        this.spyeeChannelVariables = spyeeChannelVariables;
        return this;
    }
}
