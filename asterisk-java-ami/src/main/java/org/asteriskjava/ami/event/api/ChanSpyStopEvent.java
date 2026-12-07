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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String spyerChannel;
    private @Nullable ChannelState spyerChannelState;
    @AsteriskName("SpyerChannelStateDesc")
    private @Nullable String spyerChannelStateDescription;
    @AsteriskName("SpyerCallerIDNum")
    private @Nullable String spyerCallerIdNum;
    @AsteriskName("SpyerCallerIDName")
    private @Nullable String spyerCallerIdName;
    private @Nullable String spyerConnectedLineNum;
    private @Nullable String spyerConnectedLineName;
    private @Nullable String spyerLanguage;
    private @Nullable String spyerAccountCode;
    private @Nullable String spyerContext;
    @AsteriskName("SpyerExten")
    private @Nullable String spyerExtension;
    private @Nullable Integer spyerPriority;
    @AsteriskName("SpyerUniqueid")
    private @Nullable String spyerUniqueId;
    @AsteriskName("SpyerLinkedid")
    private @Nullable String spyerLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SpyerTenantid")
    private @Nullable String spyerTenantId;
    @AsteriskName("SpyerChanVariable")
    private @Nullable Map<String, String> spyerChannelVariables;
    private @Nullable String spyeeChannel;
    private @Nullable ChannelState spyeeChannelState;
    @AsteriskName("SpyeeChannelStateDesc")
    private @Nullable String spyeeChannelStateDescription;
    @AsteriskName("SpyeeCallerIDNum")
    private @Nullable String spyeeCallerIdNum;
    @AsteriskName("SpyeeCallerIDName")
    private @Nullable String spyeeCallerIdName;
    private @Nullable String spyeeConnectedLineNum;
    private @Nullable String spyeeConnectedLineName;
    private @Nullable String spyeeLanguage;
    private @Nullable String spyeeAccountCode;
    private @Nullable String spyeeContext;
    @AsteriskName("SpyeeExten")
    private @Nullable String spyeeExtension;
    private @Nullable Integer spyeePriority;
    @AsteriskName("SpyeeUniqueid")
    private @Nullable String spyeeUniqueId;
    @AsteriskName("SpyeeLinkedid")
    private @Nullable String spyeeLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SpyeeTenantid")
    private @Nullable String spyeeTenantId;
    @AsteriskName("SpyeeChanVariable")
    private @Nullable Map<String, String> spyeeChannelVariables;

    /**
     * Name of the spying channel.
     */
    public @Nullable String getSpyerChannel() {
        return spyerChannel;
    }

    public ChanSpyStopEvent setSpyerChannel(@Nullable String spyerChannel) {
        this.spyerChannel = spyerChannel;
        return this;
    }

    /**
     * State of the spying channel.
     */
    public @Nullable ChannelState getSpyerChannelState() {
        return spyerChannelState;
    }

    public ChanSpyStopEvent setSpyerChannelState(@Nullable ChannelState spyerChannelState) {
        this.spyerChannelState = spyerChannelState;
        return this;
    }

    /**
     * State of the spying channel as text, e.g. {@code Up}.
     */
    public @Nullable String getSpyerChannelStateDescription() {
        return spyerChannelStateDescription;
    }

    public ChanSpyStopEvent setSpyerChannelStateDescription(@Nullable String spyerChannelStateDescription) {
        this.spyerChannelStateDescription = spyerChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the spying channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyerCallerIdNum() {
        return spyerCallerIdNum;
    }

    public ChanSpyStopEvent setSpyerCallerIdNum(@Nullable String spyerCallerIdNum) {
        this.spyerCallerIdNum = spyerCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the spying channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyerCallerIdName() {
        return spyerCallerIdName;
    }

    public ChanSpyStopEvent setSpyerCallerIdName(@Nullable String spyerCallerIdName) {
        this.spyerCallerIdName = spyerCallerIdName;
        return this;
    }

    /**
     * Connected line number of the spying channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyerConnectedLineNum() {
        return spyerConnectedLineNum;
    }

    public ChanSpyStopEvent setSpyerConnectedLineNum(@Nullable String spyerConnectedLineNum) {
        this.spyerConnectedLineNum = spyerConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the spying channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyerConnectedLineName() {
        return spyerConnectedLineName;
    }

    public ChanSpyStopEvent setSpyerConnectedLineName(@Nullable String spyerConnectedLineName) {
        this.spyerConnectedLineName = spyerConnectedLineName;
        return this;
    }

    /**
     * Language of the spying channel.
     */
    public @Nullable String getSpyerLanguage() {
        return spyerLanguage;
    }

    public ChanSpyStopEvent setSpyerLanguage(@Nullable String spyerLanguage) {
        this.spyerLanguage = spyerLanguage;
        return this;
    }

    /**
     * Account code of the spying channel.
     */
    public @Nullable String getSpyerAccountCode() {
        return spyerAccountCode;
    }

    public ChanSpyStopEvent setSpyerAccountCode(@Nullable String spyerAccountCode) {
        this.spyerAccountCode = spyerAccountCode;
        return this;
    }

    /**
     * Dialplan context of the spying channel.
     */
    public @Nullable String getSpyerContext() {
        return spyerContext;
    }

    public ChanSpyStopEvent setSpyerContext(@Nullable String spyerContext) {
        this.spyerContext = spyerContext;
        return this;
    }

    /**
     * Dialplan extension of the spying channel.
     */
    public @Nullable String getSpyerExtension() {
        return spyerExtension;
    }

    public ChanSpyStopEvent setSpyerExtension(@Nullable String spyerExtension) {
        this.spyerExtension = spyerExtension;
        return this;
    }

    /**
     * Dialplan priority of the spying channel.
     */
    public @Nullable Integer getSpyerPriority() {
        return spyerPriority;
    }

    public ChanSpyStopEvent setSpyerPriority(@Nullable Integer spyerPriority) {
        this.spyerPriority = spyerPriority;
        return this;
    }

    /**
     * Unique id of the spying channel.
     */
    public @Nullable String getSpyerUniqueId() {
        return spyerUniqueId;
    }

    public ChanSpyStopEvent setSpyerUniqueId(@Nullable String spyerUniqueId) {
        this.spyerUniqueId = spyerUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the spying channel.
     */
    public @Nullable String getSpyerLinkedId() {
        return spyerLinkedId;
    }

    public ChanSpyStopEvent setSpyerLinkedId(@Nullable String spyerLinkedId) {
        this.spyerLinkedId = spyerLinkedId;
        return this;
    }

    /**
     * Tenant id of the spying channel, present when set.
     */
    public @Nullable String getSpyerTenantId() {
        return spyerTenantId;
    }

    public ChanSpyStopEvent setSpyerTenantId(@Nullable String spyerTenantId) {
        this.spyerTenantId = spyerTenantId;
        return this;
    }

    /**
     * Variables of the spying channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getSpyerChannelVariables() {
        return spyerChannelVariables;
    }

    public ChanSpyStopEvent setSpyerChannelVariables(@Nullable Map<String, String> spyerChannelVariables) {
        this.spyerChannelVariables = spyerChannelVariables;
        return this;
    }

    /**
     * Name of the spied channel.
     */
    public @Nullable String getSpyeeChannel() {
        return spyeeChannel;
    }

    public ChanSpyStopEvent setSpyeeChannel(@Nullable String spyeeChannel) {
        this.spyeeChannel = spyeeChannel;
        return this;
    }

    /**
     * State of the spied channel.
     */
    public @Nullable ChannelState getSpyeeChannelState() {
        return spyeeChannelState;
    }

    public ChanSpyStopEvent setSpyeeChannelState(@Nullable ChannelState spyeeChannelState) {
        this.spyeeChannelState = spyeeChannelState;
        return this;
    }

    /**
     * State of the spied channel as text, e.g. {@code Up}.
     */
    public @Nullable String getSpyeeChannelStateDescription() {
        return spyeeChannelStateDescription;
    }

    public ChanSpyStopEvent setSpyeeChannelStateDescription(@Nullable String spyeeChannelStateDescription) {
        this.spyeeChannelStateDescription = spyeeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the spied channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyeeCallerIdNum() {
        return spyeeCallerIdNum;
    }

    public ChanSpyStopEvent setSpyeeCallerIdNum(@Nullable String spyeeCallerIdNum) {
        this.spyeeCallerIdNum = spyeeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the spied channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyeeCallerIdName() {
        return spyeeCallerIdName;
    }

    public ChanSpyStopEvent setSpyeeCallerIdName(@Nullable String spyeeCallerIdName) {
        this.spyeeCallerIdName = spyeeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the spied channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyeeConnectedLineNum() {
        return spyeeConnectedLineNum;
    }

    public ChanSpyStopEvent setSpyeeConnectedLineNum(@Nullable String spyeeConnectedLineNum) {
        this.spyeeConnectedLineNum = spyeeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the spied channel, {@code <unknown>} when not set.
     */
    public @Nullable String getSpyeeConnectedLineName() {
        return spyeeConnectedLineName;
    }

    public ChanSpyStopEvent setSpyeeConnectedLineName(@Nullable String spyeeConnectedLineName) {
        this.spyeeConnectedLineName = spyeeConnectedLineName;
        return this;
    }

    /**
     * Language of the spied channel.
     */
    public @Nullable String getSpyeeLanguage() {
        return spyeeLanguage;
    }

    public ChanSpyStopEvent setSpyeeLanguage(@Nullable String spyeeLanguage) {
        this.spyeeLanguage = spyeeLanguage;
        return this;
    }

    /**
     * Account code of the spied channel.
     */
    public @Nullable String getSpyeeAccountCode() {
        return spyeeAccountCode;
    }

    public ChanSpyStopEvent setSpyeeAccountCode(@Nullable String spyeeAccountCode) {
        this.spyeeAccountCode = spyeeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the spied channel.
     */
    public @Nullable String getSpyeeContext() {
        return spyeeContext;
    }

    public ChanSpyStopEvent setSpyeeContext(@Nullable String spyeeContext) {
        this.spyeeContext = spyeeContext;
        return this;
    }

    /**
     * Dialplan extension of the spied channel.
     */
    public @Nullable String getSpyeeExtension() {
        return spyeeExtension;
    }

    public ChanSpyStopEvent setSpyeeExtension(@Nullable String spyeeExtension) {
        this.spyeeExtension = spyeeExtension;
        return this;
    }

    /**
     * Dialplan priority of the spied channel.
     */
    public @Nullable Integer getSpyeePriority() {
        return spyeePriority;
    }

    public ChanSpyStopEvent setSpyeePriority(@Nullable Integer spyeePriority) {
        this.spyeePriority = spyeePriority;
        return this;
    }

    /**
     * Unique id of the spied channel.
     */
    public @Nullable String getSpyeeUniqueId() {
        return spyeeUniqueId;
    }

    public ChanSpyStopEvent setSpyeeUniqueId(@Nullable String spyeeUniqueId) {
        this.spyeeUniqueId = spyeeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the spied channel.
     */
    public @Nullable String getSpyeeLinkedId() {
        return spyeeLinkedId;
    }

    public ChanSpyStopEvent setSpyeeLinkedId(@Nullable String spyeeLinkedId) {
        this.spyeeLinkedId = spyeeLinkedId;
        return this;
    }

    /**
     * Tenant id of the spied channel, present when set.
     */
    public @Nullable String getSpyeeTenantId() {
        return spyeeTenantId;
    }

    public ChanSpyStopEvent setSpyeeTenantId(@Nullable String spyeeTenantId) {
        this.spyeeTenantId = spyeeTenantId;
        return this;
    }

    /**
     * Variables of the spied channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getSpyeeChannelVariables() {
        return spyeeChannelVariables;
    }

    public ChanSpyStopEvent setSpyeeChannelVariables(@Nullable Map<String, String> spyeeChannelVariables) {
        this.spyeeChannelVariables = spyeeChannelVariables;
        return this;
    }
}
