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
 * Raised when dial status has changed.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/DialState/">DialState</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/DialState/">DialState</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/DialState/">DialState</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/DialState/">DialState</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 1.0.0
 */
public class DialStateEvent extends AbstractChannelEvent {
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
    private @Nullable DialStatus dialStatus;
    private @Nullable String forward;

    /**
     * Name of the dialed channel.
     */
    public @Nullable String getDestChannel() {
        return destChannel;
    }

    public DialStateEvent setDestChannel(@Nullable String destChannel) {
        this.destChannel = destChannel;
        return this;
    }

    /**
     * State of the dialed channel.
     */
    public @Nullable ChannelState getDestChannelState() {
        return destChannelState;
    }

    public DialStateEvent setDestChannelState(@Nullable ChannelState destChannelState) {
        this.destChannelState = destChannelState;
        return this;
    }

    /**
     * State of the dialed channel as text, e.g. {@code Up}.
     */
    public @Nullable String getDestChannelStateDescription() {
        return destChannelStateDescription;
    }

    public DialStateEvent setDestChannelStateDescription(@Nullable String destChannelStateDescription) {
        this.destChannelStateDescription = destChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the dialed channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestCallerIdNum() {
        return destCallerIdNum;
    }

    public DialStateEvent setDestCallerIdNum(@Nullable String destCallerIdNum) {
        this.destCallerIdNum = destCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the dialed channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestCallerIdName() {
        return destCallerIdName;
    }

    public DialStateEvent setDestCallerIdName(@Nullable String destCallerIdName) {
        this.destCallerIdName = destCallerIdName;
        return this;
    }

    /**
     * Connected line number of the dialed channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestConnectedLineNum() {
        return destConnectedLineNum;
    }

    public DialStateEvent setDestConnectedLineNum(@Nullable String destConnectedLineNum) {
        this.destConnectedLineNum = destConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the dialed channel, {@code <unknown>} when not set.
     */
    public @Nullable String getDestConnectedLineName() {
        return destConnectedLineName;
    }

    public DialStateEvent setDestConnectedLineName(@Nullable String destConnectedLineName) {
        this.destConnectedLineName = destConnectedLineName;
        return this;
    }

    /**
     * Language of the dialed channel.
     */
    public @Nullable String getDestLanguage() {
        return destLanguage;
    }

    public DialStateEvent setDestLanguage(@Nullable String destLanguage) {
        this.destLanguage = destLanguage;
        return this;
    }

    /**
     * Account code of the dialed channel.
     */
    public @Nullable String getDestAccountCode() {
        return destAccountCode;
    }

    public DialStateEvent setDestAccountCode(@Nullable String destAccountCode) {
        this.destAccountCode = destAccountCode;
        return this;
    }

    /**
     * Dialplan context of the dialed channel.
     */
    public @Nullable String getDestContext() {
        return destContext;
    }

    public DialStateEvent setDestContext(@Nullable String destContext) {
        this.destContext = destContext;
        return this;
    }

    /**
     * Dialplan extension of the dialed channel.
     */
    public @Nullable String getDestExtension() {
        return destExtension;
    }

    public DialStateEvent setDestExtension(@Nullable String destExtension) {
        this.destExtension = destExtension;
        return this;
    }

    /**
     * Dialplan priority of the dialed channel.
     */
    public @Nullable Integer getDestPriority() {
        return destPriority;
    }

    public DialStateEvent setDestPriority(@Nullable Integer destPriority) {
        this.destPriority = destPriority;
        return this;
    }

    /**
     * Unique id of the dialed channel.
     */
    public @Nullable String getDestUniqueId() {
        return destUniqueId;
    }

    public DialStateEvent setDestUniqueId(@Nullable String destUniqueId) {
        this.destUniqueId = destUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the dialed channel.
     */
    public @Nullable String getDestLinkedId() {
        return destLinkedId;
    }

    public DialStateEvent setDestLinkedId(@Nullable String destLinkedId) {
        this.destLinkedId = destLinkedId;
        return this;
    }

    /**
     * Tenant id of the dialed channel, present when set.
     */
    public @Nullable String getDestTenantId() {
        return destTenantId;
    }

    public DialStateEvent setDestTenantId(@Nullable String destTenantId) {
        this.destTenantId = destTenantId;
        return this;
    }

    /**
     * Variables of the dialed channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getDestChannelVariables() {
        return destChannelVariables;
    }

    public DialStateEvent setDestChannelVariables(@Nullable Map<String, String> destChannelVariables) {
        this.destChannelVariables = destChannelVariables;
        return this;
    }

    /**
     * The new state of the outbound dial attempt.
     */
    public @Nullable DialStatus getDialStatus() {
        return dialStatus;
    }

    public DialStateEvent setDialStatus(@Nullable DialStatus dialStatus) {
        this.dialStatus = dialStatus;
        return this;
    }

    /**
     * If the call was forwarded, where the call was forwarded to.
     */
    public @Nullable String getForward() {
        return forward;
    }

    public DialStateEvent setForward(@Nullable String forward) {
        this.forward = forward;
        return this;
    }
}
