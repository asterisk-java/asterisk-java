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
    private String targetChannel;
    private ChannelState targetChannelState;
    @AsteriskName("TargetChannelStateDesc")
    private String targetChannelStateDescription;
    @AsteriskName("TargetCallerIDNum")
    private String targetCallerIdNum;
    @AsteriskName("TargetCallerIDName")
    private String targetCallerIdName;
    private String targetConnectedLineNum;
    private String targetConnectedLineName;
    private String targetLanguage;
    private String targetAccountCode;
    private String targetContext;
    @AsteriskName("TargetExten")
    private String targetExtension;
    private Integer targetPriority;
    @AsteriskName("TargetUniqueid")
    private String targetUniqueId;
    @AsteriskName("TargetLinkedid")
    private String targetLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TargetTenantid")
    private String targetTenantId;
    @AsteriskName("TargetChanVariable")
    private Map<String, String> targetChannelVariables;

    /**
     * Name of the channel that was picked up.
     */
    public String getTargetChannel() {
        return targetChannel;
    }

    public PickupEvent setTargetChannel(String targetChannel) {
        this.targetChannel = targetChannel;
        return this;
    }

    /**
     * State of the channel that was picked up.
     */
    public ChannelState getTargetChannelState() {
        return targetChannelState;
    }

    public PickupEvent setTargetChannelState(ChannelState targetChannelState) {
        this.targetChannelState = targetChannelState;
        return this;
    }

    /**
     * State of the channel that was picked up as text, e.g. {@code Up}.
     */
    public String getTargetChannelStateDescription() {
        return targetChannelStateDescription;
    }

    public PickupEvent setTargetChannelStateDescription(String targetChannelStateDescription) {
        this.targetChannelStateDescription = targetChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that was picked up, {@code <unknown>} when not set.
     */
    public String getTargetCallerIdNum() {
        return targetCallerIdNum;
    }

    public PickupEvent setTargetCallerIdNum(String targetCallerIdNum) {
        this.targetCallerIdNum = targetCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that was picked up, {@code <unknown>} when not set.
     */
    public String getTargetCallerIdName() {
        return targetCallerIdName;
    }

    public PickupEvent setTargetCallerIdName(String targetCallerIdName) {
        this.targetCallerIdName = targetCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that was picked up, {@code <unknown>} when not set.
     */
    public String getTargetConnectedLineNum() {
        return targetConnectedLineNum;
    }

    public PickupEvent setTargetConnectedLineNum(String targetConnectedLineNum) {
        this.targetConnectedLineNum = targetConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that was picked up, {@code <unknown>} when not set.
     */
    public String getTargetConnectedLineName() {
        return targetConnectedLineName;
    }

    public PickupEvent setTargetConnectedLineName(String targetConnectedLineName) {
        this.targetConnectedLineName = targetConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that was picked up.
     */
    public String getTargetLanguage() {
        return targetLanguage;
    }

    public PickupEvent setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
        return this;
    }

    /**
     * Account code of the channel that was picked up.
     */
    public String getTargetAccountCode() {
        return targetAccountCode;
    }

    public PickupEvent setTargetAccountCode(String targetAccountCode) {
        this.targetAccountCode = targetAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that was picked up.
     */
    public String getTargetContext() {
        return targetContext;
    }

    public PickupEvent setTargetContext(String targetContext) {
        this.targetContext = targetContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that was picked up.
     */
    public String getTargetExtension() {
        return targetExtension;
    }

    public PickupEvent setTargetExtension(String targetExtension) {
        this.targetExtension = targetExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that was picked up.
     */
    public Integer getTargetPriority() {
        return targetPriority;
    }

    public PickupEvent setTargetPriority(Integer targetPriority) {
        this.targetPriority = targetPriority;
        return this;
    }

    /**
     * Unique id of the channel that was picked up.
     */
    public String getTargetUniqueId() {
        return targetUniqueId;
    }

    public PickupEvent setTargetUniqueId(String targetUniqueId) {
        this.targetUniqueId = targetUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that was picked up.
     */
    public String getTargetLinkedId() {
        return targetLinkedId;
    }

    public PickupEvent setTargetLinkedId(String targetLinkedId) {
        this.targetLinkedId = targetLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that was picked up, present when set.
     */
    public String getTargetTenantId() {
        return targetTenantId;
    }

    public PickupEvent setTargetTenantId(String targetTenantId) {
        this.targetTenantId = targetTenantId;
        return this;
    }

    /**
     * Variables of the channel that was picked up listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getTargetChannelVariables() {
        return targetChannelVariables;
    }

    public PickupEvent setTargetChannelVariables(Map<String, String> targetChannelVariables) {
        this.targetChannelVariables = targetChannelVariables;
        return this;
    }
}
