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
 * Raised when a blind transfer is complete.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/BlindTransfer/">BlindTransfer</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/BlindTransfer/">BlindTransfer</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/BlindTransfer/">BlindTransfer</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/BlindTransfer/">BlindTransfer</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author kantv
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class BlindTransferEvent extends ManagerEvent {
    private @Nullable TransferResult result;
    private @Nullable String transfererChannel;
    private @Nullable ChannelState transfererChannelState;
    @AsteriskName("TransfererChannelStateDesc")
    private @Nullable String transfererChannelStateDescription;
    @AsteriskName("TransfererCallerIDNum")
    private @Nullable String transfererCallerIdNum;
    @AsteriskName("TransfererCallerIDName")
    private @Nullable String transfererCallerIdName;
    private @Nullable String transfererConnectedLineNum;
    private @Nullable String transfererConnectedLineName;
    private @Nullable String transfererLanguage;
    private @Nullable String transfererAccountCode;
    private @Nullable String transfererContext;
    @AsteriskName("TransfererExten")
    private @Nullable String transfererExtension;
    private @Nullable Integer transfererPriority;
    @AsteriskName("TransfererUniqueid")
    private @Nullable String transfererUniqueId;
    @AsteriskName("TransfererLinkedid")
    private @Nullable String transfererLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TransfererTenantid")
    private @Nullable String transfererTenantId;
    @AsteriskName("TransfererChanVariable")
    private @Nullable Map<String, String> transfererChannelVariables;
    private @Nullable String transfereeChannel;
    private @Nullable ChannelState transfereeChannelState;
    @AsteriskName("TransfereeChannelStateDesc")
    private @Nullable String transfereeChannelStateDescription;
    @AsteriskName("TransfereeCallerIDNum")
    private @Nullable String transfereeCallerIdNum;
    @AsteriskName("TransfereeCallerIDName")
    private @Nullable String transfereeCallerIdName;
    private @Nullable String transfereeConnectedLineNum;
    private @Nullable String transfereeConnectedLineName;
    private @Nullable String transfereeLanguage;
    private @Nullable String transfereeAccountCode;
    private @Nullable String transfereeContext;
    @AsteriskName("TransfereeExten")
    private @Nullable String transfereeExtension;
    private @Nullable Integer transfereePriority;
    @AsteriskName("TransfereeUniqueid")
    private @Nullable String transfereeUniqueId;
    @AsteriskName("TransfereeLinkedid")
    private @Nullable String transfereeLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TransfereeTenantid")
    private @Nullable String transfereeTenantId;
    @AsteriskName("TransfereeChanVariable")
    private @Nullable Map<String, String> transfereeChannelVariables;
    @AsteriskName("BridgeUniqueid")
    private @Nullable String bridgeUniqueId;
    private @Nullable String bridgeType;
    private @Nullable String bridgeTechnology;
    private @Nullable String bridgeCreator;
    private @Nullable String bridgeName;
    private @Nullable Integer bridgeNumChannels;
    private @Nullable String bridgeVideoSourceMode;
    private @Nullable String bridgeVideoSource;
    private @Nullable Boolean isExternal;
    private @Nullable String context;
    private @Nullable String extension;

    /**
     * Indicates if the transfer was successful or if it failed.
     */
    public @Nullable TransferResult getResult() {
        return result;
    }

    public BlindTransferEvent setResult(@Nullable TransferResult result) {
        this.result = result;
        return this;
    }

    /**
     * Name of the transferer channel.
     */
    public @Nullable String getTransfererChannel() {
        return transfererChannel;
    }

    public BlindTransferEvent setTransfererChannel(@Nullable String transfererChannel) {
        this.transfererChannel = transfererChannel;
        return this;
    }

    /**
     * State of the transferer channel.
     */
    public @Nullable ChannelState getTransfererChannelState() {
        return transfererChannelState;
    }

    public BlindTransferEvent setTransfererChannelState(@Nullable ChannelState transfererChannelState) {
        this.transfererChannelState = transfererChannelState;
        return this;
    }

    /**
     * State of the transferer channel as text, e.g. {@code Up}.
     */
    public @Nullable String getTransfererChannelStateDescription() {
        return transfererChannelStateDescription;
    }

    public BlindTransferEvent setTransfererChannelStateDescription(@Nullable String transfererChannelStateDescription) {
        this.transfererChannelStateDescription = transfererChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferer channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfererCallerIdNum() {
        return transfererCallerIdNum;
    }

    public BlindTransferEvent setTransfererCallerIdNum(@Nullable String transfererCallerIdNum) {
        this.transfererCallerIdNum = transfererCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferer channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfererCallerIdName() {
        return transfererCallerIdName;
    }

    public BlindTransferEvent setTransfererCallerIdName(@Nullable String transfererCallerIdName) {
        this.transfererCallerIdName = transfererCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferer channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfererConnectedLineNum() {
        return transfererConnectedLineNum;
    }

    public BlindTransferEvent setTransfererConnectedLineNum(@Nullable String transfererConnectedLineNum) {
        this.transfererConnectedLineNum = transfererConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferer channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfererConnectedLineName() {
        return transfererConnectedLineName;
    }

    public BlindTransferEvent setTransfererConnectedLineName(@Nullable String transfererConnectedLineName) {
        this.transfererConnectedLineName = transfererConnectedLineName;
        return this;
    }

    /**
     * Language of the transferer channel.
     */
    public @Nullable String getTransfererLanguage() {
        return transfererLanguage;
    }

    public BlindTransferEvent setTransfererLanguage(@Nullable String transfererLanguage) {
        this.transfererLanguage = transfererLanguage;
        return this;
    }

    /**
     * Account code of the transferer channel.
     */
    public @Nullable String getTransfererAccountCode() {
        return transfererAccountCode;
    }

    public BlindTransferEvent setTransfererAccountCode(@Nullable String transfererAccountCode) {
        this.transfererAccountCode = transfererAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferer channel.
     */
    public @Nullable String getTransfererContext() {
        return transfererContext;
    }

    public BlindTransferEvent setTransfererContext(@Nullable String transfererContext) {
        this.transfererContext = transfererContext;
        return this;
    }

    /**
     * Dialplan extension of the transferer channel.
     */
    public @Nullable String getTransfererExtension() {
        return transfererExtension;
    }

    public BlindTransferEvent setTransfererExtension(@Nullable String transfererExtension) {
        this.transfererExtension = transfererExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferer channel.
     */
    public @Nullable Integer getTransfererPriority() {
        return transfererPriority;
    }

    public BlindTransferEvent setTransfererPriority(@Nullable Integer transfererPriority) {
        this.transfererPriority = transfererPriority;
        return this;
    }

    /**
     * Unique id of the transferer channel.
     */
    public @Nullable String getTransfererUniqueId() {
        return transfererUniqueId;
    }

    public BlindTransferEvent setTransfererUniqueId(@Nullable String transfererUniqueId) {
        this.transfererUniqueId = transfererUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferer channel.
     */
    public @Nullable String getTransfererLinkedId() {
        return transfererLinkedId;
    }

    public BlindTransferEvent setTransfererLinkedId(@Nullable String transfererLinkedId) {
        this.transfererLinkedId = transfererLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferer channel, present when set.
     */
    public @Nullable String getTransfererTenantId() {
        return transfererTenantId;
    }

    public BlindTransferEvent setTransfererTenantId(@Nullable String transfererTenantId) {
        this.transfererTenantId = transfererTenantId;
        return this;
    }

    /**
     * Variables of the transferer channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getTransfererChannelVariables() {
        return transfererChannelVariables;
    }

    public BlindTransferEvent setTransfererChannelVariables(@Nullable Map<String, String> transfererChannelVariables) {
        this.transfererChannelVariables = transfererChannelVariables;
        return this;
    }

    /**
     * Name of the transferred channel.
     */
    public @Nullable String getTransfereeChannel() {
        return transfereeChannel;
    }

    public BlindTransferEvent setTransfereeChannel(@Nullable String transfereeChannel) {
        this.transfereeChannel = transfereeChannel;
        return this;
    }

    /**
     * State of the transferred channel.
     */
    public @Nullable ChannelState getTransfereeChannelState() {
        return transfereeChannelState;
    }

    public BlindTransferEvent setTransfereeChannelState(@Nullable ChannelState transfereeChannelState) {
        this.transfereeChannelState = transfereeChannelState;
        return this;
    }

    /**
     * State of the transferred channel as text, e.g. {@code Up}.
     */
    public @Nullable String getTransfereeChannelStateDescription() {
        return transfereeChannelStateDescription;
    }

    public BlindTransferEvent setTransfereeChannelStateDescription(@Nullable String transfereeChannelStateDescription) {
        this.transfereeChannelStateDescription = transfereeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeCallerIdNum() {
        return transfereeCallerIdNum;
    }

    public BlindTransferEvent setTransfereeCallerIdNum(@Nullable String transfereeCallerIdNum) {
        this.transfereeCallerIdNum = transfereeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeCallerIdName() {
        return transfereeCallerIdName;
    }

    public BlindTransferEvent setTransfereeCallerIdName(@Nullable String transfereeCallerIdName) {
        this.transfereeCallerIdName = transfereeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeConnectedLineNum() {
        return transfereeConnectedLineNum;
    }

    public BlindTransferEvent setTransfereeConnectedLineNum(@Nullable String transfereeConnectedLineNum) {
        this.transfereeConnectedLineNum = transfereeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeConnectedLineName() {
        return transfereeConnectedLineName;
    }

    public BlindTransferEvent setTransfereeConnectedLineName(@Nullable String transfereeConnectedLineName) {
        this.transfereeConnectedLineName = transfereeConnectedLineName;
        return this;
    }

    /**
     * Language of the transferred channel.
     */
    public @Nullable String getTransfereeLanguage() {
        return transfereeLanguage;
    }

    public BlindTransferEvent setTransfereeLanguage(@Nullable String transfereeLanguage) {
        this.transfereeLanguage = transfereeLanguage;
        return this;
    }

    /**
     * Account code of the transferred channel.
     */
    public @Nullable String getTransfereeAccountCode() {
        return transfereeAccountCode;
    }

    public BlindTransferEvent setTransfereeAccountCode(@Nullable String transfereeAccountCode) {
        this.transfereeAccountCode = transfereeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferred channel.
     */
    public @Nullable String getTransfereeContext() {
        return transfereeContext;
    }

    public BlindTransferEvent setTransfereeContext(@Nullable String transfereeContext) {
        this.transfereeContext = transfereeContext;
        return this;
    }

    /**
     * Dialplan extension of the transferred channel.
     */
    public @Nullable String getTransfereeExtension() {
        return transfereeExtension;
    }

    public BlindTransferEvent setTransfereeExtension(@Nullable String transfereeExtension) {
        this.transfereeExtension = transfereeExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferred channel.
     */
    public @Nullable Integer getTransfereePriority() {
        return transfereePriority;
    }

    public BlindTransferEvent setTransfereePriority(@Nullable Integer transfereePriority) {
        this.transfereePriority = transfereePriority;
        return this;
    }

    /**
     * Unique id of the transferred channel.
     */
    public @Nullable String getTransfereeUniqueId() {
        return transfereeUniqueId;
    }

    public BlindTransferEvent setTransfereeUniqueId(@Nullable String transfereeUniqueId) {
        this.transfereeUniqueId = transfereeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferred channel.
     */
    public @Nullable String getTransfereeLinkedId() {
        return transfereeLinkedId;
    }

    public BlindTransferEvent setTransfereeLinkedId(@Nullable String transfereeLinkedId) {
        this.transfereeLinkedId = transfereeLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferred channel, present when set.
     */
    public @Nullable String getTransfereeTenantId() {
        return transfereeTenantId;
    }

    public BlindTransferEvent setTransfereeTenantId(@Nullable String transfereeTenantId) {
        this.transfereeTenantId = transfereeTenantId;
        return this;
    }

    /**
     * Variables of the transferred channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getTransfereeChannelVariables() {
        return transfereeChannelVariables;
    }

    public BlindTransferEvent setTransfereeChannelVariables(@Nullable Map<String, String> transfereeChannelVariables) {
        this.transfereeChannelVariables = transfereeChannelVariables;
        return this;
    }

    /**
     * Unique id of the bridge.
     */
    public @Nullable String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public BlindTransferEvent setBridgeUniqueId(@Nullable String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    /**
     * Type of the bridge, e.g. {@code basic}.
     */
    public @Nullable String getBridgeType() {
        return bridgeType;
    }

    public BlindTransferEvent setBridgeType(@Nullable String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    /**
     * Technology of the bridge, e.g. {@code simple_bridge}.
     */
    public @Nullable String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BlindTransferEvent setBridgeTechnology(@Nullable String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    /**
     * Creator of the bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getBridgeCreator() {
        return bridgeCreator;
    }

    public BlindTransferEvent setBridgeCreator(@Nullable String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    /**
     * Name of the bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getBridgeName() {
        return bridgeName;
    }

    public BlindTransferEvent setBridgeName(@Nullable String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    /**
     * Number of channels in the bridge.
     */
    public @Nullable Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public BlindTransferEvent setBridgeNumChannels(@Nullable Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the bridge: {@code none}, {@code talker}, {@code single} or {@code sfu}.
     */
    public @Nullable String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public BlindTransferEvent setBridgeVideoSourceMode(@Nullable String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the bridge, present in a video mode with a source.
     */
    public @Nullable String getBridgeVideoSource() {
        return bridgeVideoSource;
    }

    public BlindTransferEvent setBridgeVideoSource(@Nullable String bridgeVideoSource) {
        this.bridgeVideoSource = bridgeVideoSource;
        return this;
    }

    /**
     * Indicates if the transfer was performed outside of Asterisk.
     */
    public @Nullable Boolean getIsExternal() {
        return isExternal;
    }

    public BlindTransferEvent setIsExternal(@Nullable Boolean isExternal) {
        this.isExternal = isExternal;
        return this;
    }

    /**
     * Destination context for the blind transfer.
     */
    public @Nullable String getContext() {
        return context;
    }

    public BlindTransferEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    /**
     * Destination extension for the blind transfer.
     */
    public @Nullable String getExtension() {
        return extension;
    }

    public BlindTransferEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }
}
