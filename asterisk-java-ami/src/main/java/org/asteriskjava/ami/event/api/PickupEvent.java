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
 * Raised when a call pickup occurs.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Pickup/">Pickup</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Pickup/">Pickup</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Pickup/">Pickup</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Pickup/">Pickup</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class PickupEvent extends AbstractChannelEvent {
    private @Nullable String targetChannel;
    private @Nullable ChannelState targetChannelState;
    @AsteriskName("TargetChannelStateDesc")
    private @Nullable String targetChannelStateDescription;
    @AsteriskName("TargetCallerIDNum")
    private @Nullable String targetCallerIdNum;
    @AsteriskName("TargetCallerIDName")
    private @Nullable String targetCallerIdName;
    private @Nullable String targetConnectedLineNum;
    private @Nullable String targetConnectedLineName;
    private @Nullable String targetLanguage;
    private @Nullable String targetAccountCode;
    private @Nullable String targetContext;
    @AsteriskName("TargetExten")
    private @Nullable String targetExtension;
    private @Nullable Integer targetPriority;
    @AsteriskName("TargetUniqueid")
    private @Nullable String targetUniqueId;
    @AsteriskName("TargetLinkedid")
    private @Nullable String targetLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TargetTenantid")
    private @Nullable String targetTenantId;
    @AsteriskName("TargetChanVariable")
    private @Nullable Map<String, String> targetChannelVariables;

    /**
     * Name of the channel that was picked up.
     */
    public @Nullable String getTargetChannel() {
        return targetChannel;
    }

    public PickupEvent setTargetChannel(@Nullable String targetChannel) {
        this.targetChannel = targetChannel;
        return this;
    }

    /**
     * State of the channel that was picked up.
     */
    public @Nullable ChannelState getTargetChannelState() {
        return targetChannelState;
    }

    public PickupEvent setTargetChannelState(@Nullable ChannelState targetChannelState) {
        this.targetChannelState = targetChannelState;
        return this;
    }

    /**
     * State of the channel that was picked up as text, e.g. {@code Up}.
     */
    public @Nullable String getTargetChannelStateDescription() {
        return targetChannelStateDescription;
    }

    public PickupEvent setTargetChannelStateDescription(@Nullable String targetChannelStateDescription) {
        this.targetChannelStateDescription = targetChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that was picked up, {@code <unknown>} when not set.
     */
    public @Nullable String getTargetCallerIdNum() {
        return targetCallerIdNum;
    }

    public PickupEvent setTargetCallerIdNum(@Nullable String targetCallerIdNum) {
        this.targetCallerIdNum = targetCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that was picked up, {@code <unknown>} when not set.
     */
    public @Nullable String getTargetCallerIdName() {
        return targetCallerIdName;
    }

    public PickupEvent setTargetCallerIdName(@Nullable String targetCallerIdName) {
        this.targetCallerIdName = targetCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that was picked up, {@code <unknown>} when not set.
     */
    public @Nullable String getTargetConnectedLineNum() {
        return targetConnectedLineNum;
    }

    public PickupEvent setTargetConnectedLineNum(@Nullable String targetConnectedLineNum) {
        this.targetConnectedLineNum = targetConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that was picked up, {@code <unknown>} when not set.
     */
    public @Nullable String getTargetConnectedLineName() {
        return targetConnectedLineName;
    }

    public PickupEvent setTargetConnectedLineName(@Nullable String targetConnectedLineName) {
        this.targetConnectedLineName = targetConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that was picked up.
     */
    public @Nullable String getTargetLanguage() {
        return targetLanguage;
    }

    public PickupEvent setTargetLanguage(@Nullable String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }

    /**
     * Account code of the channel that was picked up.
     */
    public @Nullable String getTargetAccountCode() {
        return targetAccountCode;
    }

    public PickupEvent setTargetAccountCode(@Nullable String targetAccountCode) {
        this.targetAccountCode = targetAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that was picked up.
     */
    public @Nullable String getTargetContext() {
        return targetContext;
    }

    public PickupEvent setTargetContext(@Nullable String targetContext) {
        this.targetContext = targetContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that was picked up.
     */
    public @Nullable String getTargetExtension() {
        return targetExtension;
    }

    public PickupEvent setTargetExtension(@Nullable String targetExtension) {
        this.targetExtension = targetExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that was picked up.
     */
    public @Nullable Integer getTargetPriority() {
        return targetPriority;
    }

    public PickupEvent setTargetPriority(@Nullable Integer targetPriority) {
        this.targetPriority = targetPriority;
        return this;
    }

    /**
     * Unique id of the channel that was picked up.
     */
    public @Nullable String getTargetUniqueId() {
        return targetUniqueId;
    }

    public PickupEvent setTargetUniqueId(@Nullable String targetUniqueId) {
        this.targetUniqueId = targetUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that was picked up.
     */
    public @Nullable String getTargetLinkedId() {
        return targetLinkedId;
    }

    public PickupEvent setTargetLinkedId(@Nullable String targetLinkedId) {
        this.targetLinkedId = targetLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that was picked up, present when set.
     */
    public @Nullable String getTargetTenantId() {
        return targetTenantId;
    }

    public PickupEvent setTargetTenantId(@Nullable String targetTenantId) {
        this.targetTenantId = targetTenantId;
        return this;
    }

    /**
     * Variables of the channel that was picked up listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getTargetChannelVariables() {
        return targetChannelVariables;
    }

    public PickupEvent setTargetChannelVariables(@Nullable Map<String, String> targetChannelVariables) {
        this.targetChannelVariables = targetChannelVariables;
        return this;
    }
}
