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
 * Raised when a channel has stopped spying.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ChanSpyStop/">ChanSpyStop</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ChanSpyStop/">ChanSpyStop</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ChanSpyStop/">ChanSpyStop</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ChanSpyStop/">ChanSpyStop</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class ChanSpyStopEvent extends ManagerEvent {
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

    public ChanSpyStopEvent setSpyerChannel(String spyerChannel) {
        this.spyerChannel = spyerChannel;
        return this;
    }

    /**
     * State of the spying channel.
     */
    public ChannelState getSpyerChannelState() {
        return spyerChannelState;
    }

    public ChanSpyStopEvent setSpyerChannelState(ChannelState spyerChannelState) {
        this.spyerChannelState = spyerChannelState;
        return this;
    }

    /**
     * State of the spying channel as text, e.g. {@code Up}.
     */
    public String getSpyerChannelStateDescription() {
        return spyerChannelStateDescription;
    }

    public ChanSpyStopEvent setSpyerChannelStateDescription(String spyerChannelStateDescription) {
        this.spyerChannelStateDescription = spyerChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerCallerIdNum() {
        return spyerCallerIdNum;
    }

    public ChanSpyStopEvent setSpyerCallerIdNum(String spyerCallerIdNum) {
        this.spyerCallerIdNum = spyerCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerCallerIdName() {
        return spyerCallerIdName;
    }

    public ChanSpyStopEvent setSpyerCallerIdName(String spyerCallerIdName) {
        this.spyerCallerIdName = spyerCallerIdName;
        return this;
    }

    /**
     * Connected line number of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerConnectedLineNum() {
        return spyerConnectedLineNum;
    }

    public ChanSpyStopEvent setSpyerConnectedLineNum(String spyerConnectedLineNum) {
        this.spyerConnectedLineNum = spyerConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the spying channel, {@code <unknown>} when not set.
     */
    public String getSpyerConnectedLineName() {
        return spyerConnectedLineName;
    }

    public ChanSpyStopEvent setSpyerConnectedLineName(String spyerConnectedLineName) {
        this.spyerConnectedLineName = spyerConnectedLineName;
        return this;
    }

    /**
     * Language of the spying channel.
     */
    public String getSpyerLanguage() {
        return spyerLanguage;
    }

    public ChanSpyStopEvent setSpyerLanguage(String spyerLanguage) {
        this.spyerLanguage = spyerLanguage;
        return this;
    }

    /**
     * Account code of the spying channel.
     */
    public String getSpyerAccountCode() {
        return spyerAccountCode;
    }

    public ChanSpyStopEvent setSpyerAccountCode(String spyerAccountCode) {
        this.spyerAccountCode = spyerAccountCode;
        return this;
    }

    /**
     * Dialplan context of the spying channel.
     */
    public String getSpyerContext() {
        return spyerContext;
    }

    public ChanSpyStopEvent setSpyerContext(String spyerContext) {
        this.spyerContext = spyerContext;
        return this;
    }

    /**
     * Dialplan extension of the spying channel.
     */
    public String getSpyerExtension() {
        return spyerExtension;
    }

    public ChanSpyStopEvent setSpyerExtension(String spyerExtension) {
        this.spyerExtension = spyerExtension;
        return this;
    }

    /**
     * Dialplan priority of the spying channel.
     */
    public Integer getSpyerPriority() {
        return spyerPriority;
    }

    public ChanSpyStopEvent setSpyerPriority(Integer spyerPriority) {
        this.spyerPriority = spyerPriority;
        return this;
    }

    /**
     * Unique id of the spying channel.
     */
    public String getSpyerUniqueId() {
        return spyerUniqueId;
    }

    public ChanSpyStopEvent setSpyerUniqueId(String spyerUniqueId) {
        this.spyerUniqueId = spyerUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the spying channel.
     */
    public String getSpyerLinkedId() {
        return spyerLinkedId;
    }

    public ChanSpyStopEvent setSpyerLinkedId(String spyerLinkedId) {
        this.spyerLinkedId = spyerLinkedId;
        return this;
    }

    /**
     * Tenant id of the spying channel, present when set.
     */
    public String getSpyerTenantId() {
        return spyerTenantId;
    }

    public ChanSpyStopEvent setSpyerTenantId(String spyerTenantId) {
        this.spyerTenantId = spyerTenantId;
        return this;
    }

    /**
     * Variables of the spying channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getSpyerChannelVariables() {
        return spyerChannelVariables;
    }

    public ChanSpyStopEvent setSpyerChannelVariables(Map<String, String> spyerChannelVariables) {
        this.spyerChannelVariables = spyerChannelVariables;
        return this;
    }

    /**
     * Name of the spied channel.
     */
    public String getSpyeeChannel() {
        return spyeeChannel;
    }

    public ChanSpyStopEvent setSpyeeChannel(String spyeeChannel) {
        this.spyeeChannel = spyeeChannel;
        return this;
    }

    /**
     * State of the spied channel.
     */
    public ChannelState getSpyeeChannelState() {
        return spyeeChannelState;
    }

    public ChanSpyStopEvent setSpyeeChannelState(ChannelState spyeeChannelState) {
        this.spyeeChannelState = spyeeChannelState;
        return this;
    }

    /**
     * State of the spied channel as text, e.g. {@code Up}.
     */
    public String getSpyeeChannelStateDescription() {
        return spyeeChannelStateDescription;
    }

    public ChanSpyStopEvent setSpyeeChannelStateDescription(String spyeeChannelStateDescription) {
        this.spyeeChannelStateDescription = spyeeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeCallerIdNum() {
        return spyeeCallerIdNum;
    }

    public ChanSpyStopEvent setSpyeeCallerIdNum(String spyeeCallerIdNum) {
        this.spyeeCallerIdNum = spyeeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeCallerIdName() {
        return spyeeCallerIdName;
    }

    public ChanSpyStopEvent setSpyeeCallerIdName(String spyeeCallerIdName) {
        this.spyeeCallerIdName = spyeeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeConnectedLineNum() {
        return spyeeConnectedLineNum;
    }

    public ChanSpyStopEvent setSpyeeConnectedLineNum(String spyeeConnectedLineNum) {
        this.spyeeConnectedLineNum = spyeeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the spied channel, {@code <unknown>} when not set.
     */
    public String getSpyeeConnectedLineName() {
        return spyeeConnectedLineName;
    }

    public ChanSpyStopEvent setSpyeeConnectedLineName(String spyeeConnectedLineName) {
        this.spyeeConnectedLineName = spyeeConnectedLineName;
        return this;
    }

    /**
     * Language of the spied channel.
     */
    public String getSpyeeLanguage() {
        return spyeeLanguage;
    }

    public ChanSpyStopEvent setSpyeeLanguage(String spyeeLanguage) {
        this.spyeeLanguage = spyeeLanguage;
        return this;
    }

    /**
     * Account code of the spied channel.
     */
    public String getSpyeeAccountCode() {
        return spyeeAccountCode;
    }

    public ChanSpyStopEvent setSpyeeAccountCode(String spyeeAccountCode) {
        this.spyeeAccountCode = spyeeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the spied channel.
     */
    public String getSpyeeContext() {
        return spyeeContext;
    }

    public ChanSpyStopEvent setSpyeeContext(String spyeeContext) {
        this.spyeeContext = spyeeContext;
        return this;
    }

    /**
     * Dialplan extension of the spied channel.
     */
    public String getSpyeeExtension() {
        return spyeeExtension;
    }

    public ChanSpyStopEvent setSpyeeExtension(String spyeeExtension) {
        this.spyeeExtension = spyeeExtension;
        return this;
    }

    /**
     * Dialplan priority of the spied channel.
     */
    public Integer getSpyeePriority() {
        return spyeePriority;
    }

    public ChanSpyStopEvent setSpyeePriority(Integer spyeePriority) {
        this.spyeePriority = spyeePriority;
        return this;
    }

    /**
     * Unique id of the spied channel.
     */
    public String getSpyeeUniqueId() {
        return spyeeUniqueId;
    }

    public ChanSpyStopEvent setSpyeeUniqueId(String spyeeUniqueId) {
        this.spyeeUniqueId = spyeeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the spied channel.
     */
    public String getSpyeeLinkedId() {
        return spyeeLinkedId;
    }

    public ChanSpyStopEvent setSpyeeLinkedId(String spyeeLinkedId) {
        this.spyeeLinkedId = spyeeLinkedId;
        return this;
    }

    /**
     * Tenant id of the spied channel, present when set.
     */
    public String getSpyeeTenantId() {
        return spyeeTenantId;
    }

    public ChanSpyStopEvent setSpyeeTenantId(String spyeeTenantId) {
        this.spyeeTenantId = spyeeTenantId;
        return this;
    }

    /**
     * Variables of the spied channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getSpyeeChannelVariables() {
        return spyeeChannelVariables;
    }

    public ChanSpyStopEvent setSpyeeChannelVariables(Map<String, String> spyeeChannelVariables) {
        this.spyeeChannelVariables = spyeeChannelVariables;
        return this;
    }
}
