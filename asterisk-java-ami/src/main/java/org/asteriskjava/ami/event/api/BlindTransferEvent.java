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
    private TransferResult result;
    private String transfererChannel;
    private ChannelState transfererChannelState;
    @AsteriskName("TransfererChannelStateDesc")
    private String transfererChannelStateDescription;
    @AsteriskName("TransfererCallerIDNum")
    private String transfererCallerIdNum;
    @AsteriskName("TransfererCallerIDName")
    private String transfererCallerIdName;
    private String transfererConnectedLineNum;
    private String transfererConnectedLineName;
    private String transfererLanguage;
    private String transfererAccountCode;
    private String transfererContext;
    @AsteriskName("TransfererExten")
    private String transfererExtension;
    private Integer transfererPriority;
    @AsteriskName("TransfererUniqueid")
    private String transfererUniqueId;
    @AsteriskName("TransfererLinkedid")
    private String transfererLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TransfererTenantid")
    private String transfererTenantId;
    @AsteriskName("TransfererChanVariable")
    private Map<String, String> transfererChannelVariables;
    private String transfereeChannel;
    private ChannelState transfereeChannelState;
    @AsteriskName("TransfereeChannelStateDesc")
    private String transfereeChannelStateDescription;
    @AsteriskName("TransfereeCallerIDNum")
    private String transfereeCallerIdNum;
    @AsteriskName("TransfereeCallerIDName")
    private String transfereeCallerIdName;
    private String transfereeConnectedLineNum;
    private String transfereeConnectedLineName;
    private String transfereeLanguage;
    private String transfereeAccountCode;
    private String transfereeContext;
    @AsteriskName("TransfereeExten")
    private String transfereeExtension;
    private Integer transfereePriority;
    @AsteriskName("TransfereeUniqueid")
    private String transfereeUniqueId;
    @AsteriskName("TransfereeLinkedid")
    private String transfereeLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TransfereeTenantid")
    private String transfereeTenantId;
    @AsteriskName("TransfereeChanVariable")
    private Map<String, String> transfereeChannelVariables;
    @AsteriskName("BridgeUniqueid")
    private String bridgeUniqueId;
    private String bridgeType;
    private String bridgeTechnology;
    private String bridgeCreator;
    private String bridgeName;
    private Integer bridgeNumChannels;
    private String bridgeVideoSourceMode;
    private String bridgeVideoSource;
    private Boolean isExternal;
    private String context;
    private String extension;

    /**
     * Indicates if the transfer was successful or if it failed.
     */
    public TransferResult getResult() {
        return result;
    }

    public BlindTransferEvent setResult(TransferResult result) {
        this.result = result;
        return this;
    }

    /**
     * Name of the transferer channel.
     */
    public String getTransfererChannel() {
        return transfererChannel;
    }

    public BlindTransferEvent setTransfererChannel(String transfererChannel) {
        this.transfererChannel = transfererChannel;
        return this;
    }

    /**
     * State of the transferer channel.
     */
    public ChannelState getTransfererChannelState() {
        return transfererChannelState;
    }

    public BlindTransferEvent setTransfererChannelState(ChannelState transfererChannelState) {
        this.transfererChannelState = transfererChannelState;
        return this;
    }

    /**
     * State of the transferer channel as text, e.g. {@code Up}.
     */
    public String getTransfererChannelStateDescription() {
        return transfererChannelStateDescription;
    }

    public BlindTransferEvent setTransfererChannelStateDescription(String transfererChannelStateDescription) {
        this.transfererChannelStateDescription = transfererChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferer channel, {@code <unknown>} when not set.
     */
    public String getTransfererCallerIdNum() {
        return transfererCallerIdNum;
    }

    public BlindTransferEvent setTransfererCallerIdNum(String transfererCallerIdNum) {
        this.transfererCallerIdNum = transfererCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferer channel, {@code <unknown>} when not set.
     */
    public String getTransfererCallerIdName() {
        return transfererCallerIdName;
    }

    public BlindTransferEvent setTransfererCallerIdName(String transfererCallerIdName) {
        this.transfererCallerIdName = transfererCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferer channel, {@code <unknown>} when not set.
     */
    public String getTransfererConnectedLineNum() {
        return transfererConnectedLineNum;
    }

    public BlindTransferEvent setTransfererConnectedLineNum(String transfererConnectedLineNum) {
        this.transfererConnectedLineNum = transfererConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferer channel, {@code <unknown>} when not set.
     */
    public String getTransfererConnectedLineName() {
        return transfererConnectedLineName;
    }

    public BlindTransferEvent setTransfererConnectedLineName(String transfererConnectedLineName) {
        this.transfererConnectedLineName = transfererConnectedLineName;
        return this;
    }

    /**
     * Language of the transferer channel.
     */
    public String getTransfererLanguage() {
        return transfererLanguage;
    }

    public BlindTransferEvent setTransfererLanguage(String transfererLanguage) {
        this.transfererLanguage = transfererLanguage;
        return this;
    }

    /**
     * Account code of the transferer channel.
     */
    public String getTransfererAccountCode() {
        return transfererAccountCode;
    }

    public BlindTransferEvent setTransfererAccountCode(String transfererAccountCode) {
        this.transfererAccountCode = transfererAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferer channel.
     */
    public String getTransfererContext() {
        return transfererContext;
    }

    public BlindTransferEvent setTransfererContext(String transfererContext) {
        this.transfererContext = transfererContext;
        return this;
    }

    /**
     * Dialplan extension of the transferer channel.
     */
    public String getTransfererExtension() {
        return transfererExtension;
    }

    public BlindTransferEvent setTransfererExtension(String transfererExtension) {
        this.transfererExtension = transfererExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferer channel.
     */
    public Integer getTransfererPriority() {
        return transfererPriority;
    }

    public BlindTransferEvent setTransfererPriority(Integer transfererPriority) {
        this.transfererPriority = transfererPriority;
        return this;
    }

    /**
     * Unique id of the transferer channel.
     */
    public String getTransfererUniqueId() {
        return transfererUniqueId;
    }

    public BlindTransferEvent setTransfererUniqueId(String transfererUniqueId) {
        this.transfererUniqueId = transfererUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferer channel.
     */
    public String getTransfererLinkedId() {
        return transfererLinkedId;
    }

    public BlindTransferEvent setTransfererLinkedId(String transfererLinkedId) {
        this.transfererLinkedId = transfererLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferer channel, present when set.
     */
    public String getTransfererTenantId() {
        return transfererTenantId;
    }

    public BlindTransferEvent setTransfererTenantId(String transfererTenantId) {
        this.transfererTenantId = transfererTenantId;
        return this;
    }

    /**
     * Variables of the transferer channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getTransfererChannelVariables() {
        return transfererChannelVariables;
    }

    public BlindTransferEvent setTransfererChannelVariables(Map<String, String> transfererChannelVariables) {
        this.transfererChannelVariables = transfererChannelVariables;
        return this;
    }

    /**
     * Name of the transferred channel.
     */
    public String getTransfereeChannel() {
        return transfereeChannel;
    }

    public BlindTransferEvent setTransfereeChannel(String transfereeChannel) {
        this.transfereeChannel = transfereeChannel;
        return this;
    }

    /**
     * State of the transferred channel.
     */
    public ChannelState getTransfereeChannelState() {
        return transfereeChannelState;
    }

    public BlindTransferEvent setTransfereeChannelState(ChannelState transfereeChannelState) {
        this.transfereeChannelState = transfereeChannelState;
        return this;
    }

    /**
     * State of the transferred channel as text, e.g. {@code Up}.
     */
    public String getTransfereeChannelStateDescription() {
        return transfereeChannelStateDescription;
    }

    public BlindTransferEvent setTransfereeChannelStateDescription(String transfereeChannelStateDescription) {
        this.transfereeChannelStateDescription = transfereeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeCallerIdNum() {
        return transfereeCallerIdNum;
    }

    public BlindTransferEvent setTransfereeCallerIdNum(String transfereeCallerIdNum) {
        this.transfereeCallerIdNum = transfereeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeCallerIdName() {
        return transfereeCallerIdName;
    }

    public BlindTransferEvent setTransfereeCallerIdName(String transfereeCallerIdName) {
        this.transfereeCallerIdName = transfereeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeConnectedLineNum() {
        return transfereeConnectedLineNum;
    }

    public BlindTransferEvent setTransfereeConnectedLineNum(String transfereeConnectedLineNum) {
        this.transfereeConnectedLineNum = transfereeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeConnectedLineName() {
        return transfereeConnectedLineName;
    }

    public BlindTransferEvent setTransfereeConnectedLineName(String transfereeConnectedLineName) {
        this.transfereeConnectedLineName = transfereeConnectedLineName;
        return this;
    }

    /**
     * Language of the transferred channel.
     */
    public String getTransfereeLanguage() {
        return transfereeLanguage;
    }

    public BlindTransferEvent setTransfereeLanguage(String transfereeLanguage) {
        this.transfereeLanguage = transfereeLanguage;
        return this;
    }

    /**
     * Account code of the transferred channel.
     */
    public String getTransfereeAccountCode() {
        return transfereeAccountCode;
    }

    public BlindTransferEvent setTransfereeAccountCode(String transfereeAccountCode) {
        this.transfereeAccountCode = transfereeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferred channel.
     */
    public String getTransfereeContext() {
        return transfereeContext;
    }

    public BlindTransferEvent setTransfereeContext(String transfereeContext) {
        this.transfereeContext = transfereeContext;
        return this;
    }

    /**
     * Dialplan extension of the transferred channel.
     */
    public String getTransfereeExtension() {
        return transfereeExtension;
    }

    public BlindTransferEvent setTransfereeExtension(String transfereeExtension) {
        this.transfereeExtension = transfereeExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferred channel.
     */
    public Integer getTransfereePriority() {
        return transfereePriority;
    }

    public BlindTransferEvent setTransfereePriority(Integer transfereePriority) {
        this.transfereePriority = transfereePriority;
        return this;
    }

    /**
     * Unique id of the transferred channel.
     */
    public String getTransfereeUniqueId() {
        return transfereeUniqueId;
    }

    public BlindTransferEvent setTransfereeUniqueId(String transfereeUniqueId) {
        this.transfereeUniqueId = transfereeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferred channel.
     */
    public String getTransfereeLinkedId() {
        return transfereeLinkedId;
    }

    public BlindTransferEvent setTransfereeLinkedId(String transfereeLinkedId) {
        this.transfereeLinkedId = transfereeLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferred channel, present when set.
     */
    public String getTransfereeTenantId() {
        return transfereeTenantId;
    }

    public BlindTransferEvent setTransfereeTenantId(String transfereeTenantId) {
        this.transfereeTenantId = transfereeTenantId;
        return this;
    }

    /**
     * Variables of the transferred channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getTransfereeChannelVariables() {
        return transfereeChannelVariables;
    }

    public BlindTransferEvent setTransfereeChannelVariables(Map<String, String> transfereeChannelVariables) {
        this.transfereeChannelVariables = transfereeChannelVariables;
        return this;
    }

    /**
     * Unique id of the bridge.
     */
    public String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public BlindTransferEvent setBridgeUniqueId(String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    /**
     * Type of the bridge, e.g. {@code basic}.
     */
    public String getBridgeType() {
        return bridgeType;
    }

    public BlindTransferEvent setBridgeType(String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    /**
     * Technology of the bridge, e.g. {@code simple_bridge}.
     */
    public String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BlindTransferEvent setBridgeTechnology(String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    /**
     * Creator of the bridge, {@code <unknown>} when not set.
     */
    public String getBridgeCreator() {
        return bridgeCreator;
    }

    public BlindTransferEvent setBridgeCreator(String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    /**
     * Name of the bridge, {@code <unknown>} when not set.
     */
    public String getBridgeName() {
        return bridgeName;
    }

    public BlindTransferEvent setBridgeName(String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    /**
     * Number of channels in the bridge.
     */
    public Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public BlindTransferEvent setBridgeNumChannels(Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the bridge: {@code none}, {@code talker}, {@code single} or {@code sfu}.
     */
    public String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public BlindTransferEvent setBridgeVideoSourceMode(String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the bridge, present in a video mode with a source.
     */
    public String getBridgeVideoSource() {
        return bridgeVideoSource;
    }

    public BlindTransferEvent setBridgeVideoSource(String bridgeVideoSource) {
        this.bridgeVideoSource = bridgeVideoSource;
        return this;
    }

    /**
     * Indicates if the transfer was performed outside of Asterisk.
     */
    public Boolean getIsExternal() {
        return isExternal;
    }

    public BlindTransferEvent setIsExternal(Boolean isExternal) {
        this.isExternal = isExternal;
        return this;
    }

    /**
     * Destination context for the blind transfer.
     */
    public String getContext() {
        return context;
    }

    public BlindTransferEvent setContext(String context) {
        this.context = context;
        return this;
    }

    /**
     * Destination extension for the blind transfer.
     */
    public String getExtension() {
        return extension;
    }

    public BlindTransferEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }
}
