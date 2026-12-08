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
 * Raised when an attended transfer is complete.
 * <p>
 * The headers in this event attempt to describe all the major details of the attended transfer. The two transferer
 * channels and the two bridges are determined based on their chronological establishment. So consider that Alice calls
 * Bob, and then Alice transfers the call to Voicemail. The transferer and bridge headers would be arranged as follows:
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AttendedTransfer/">AttendedTransfer</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AttendedTransfer/">AttendedTransfer</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AttendedTransfer/">AttendedTransfer</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AttendedTransfer/">AttendedTransfer</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Alexander Polakov
 * @author Peter Katzmann
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class AttendedTransferEvent extends ManagerEvent {
    private @Nullable TransferResult result;
    private @Nullable String origTransfererChannel;
    private @Nullable ChannelState origTransfererChannelState;
    @AsteriskName("OrigTransfererChannelStateDesc")
    private @Nullable String origTransfererChannelStateDescription;
    @AsteriskName("OrigTransfererCallerIDNum")
    private @Nullable String origTransfererCallerIdNum;
    @AsteriskName("OrigTransfererCallerIDName")
    private @Nullable String origTransfererCallerIdName;
    private @Nullable String origTransfererConnectedLineNum;
    private @Nullable String origTransfererConnectedLineName;
    private @Nullable String origTransfererLanguage;
    private @Nullable String origTransfererAccountCode;
    private @Nullable String origTransfererContext;
    @AsteriskName("OrigTransfererExten")
    private @Nullable String origTransfererExtension;
    private @Nullable Integer origTransfererPriority;
    @AsteriskName("OrigTransfererUniqueid")
    private @Nullable String origTransfererUniqueId;
    @AsteriskName("OrigTransfererLinkedid")
    private @Nullable String origTransfererLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("OrigTransfererTenantid")
    private @Nullable String origTransfererTenantId;
    @AsteriskName("OrigTransfererChanVariable")
    private @Nullable Map<String, String> origTransfererChannelVariables;
    @AsteriskName("OrigBridgeUniqueid")
    private @Nullable String origBridgeUniqueId;
    private @Nullable String origBridgeType;
    private @Nullable String origBridgeTechnology;
    private @Nullable String origBridgeCreator;
    private @Nullable String origBridgeName;
    private @Nullable Integer origBridgeNumChannels;
    private @Nullable String origBridgeVideoSourceMode;
    private @Nullable String origBridgeVideoSource;
    private @Nullable String secondTransfererChannel;
    private @Nullable ChannelState secondTransfererChannelState;
    @AsteriskName("SecondTransfererChannelStateDesc")
    private @Nullable String secondTransfererChannelStateDescription;
    @AsteriskName("SecondTransfererCallerIDNum")
    private @Nullable String secondTransfererCallerIdNum;
    @AsteriskName("SecondTransfererCallerIDName")
    private @Nullable String secondTransfererCallerIdName;
    private @Nullable String secondTransfererConnectedLineNum;
    private @Nullable String secondTransfererConnectedLineName;
    private @Nullable String secondTransfererLanguage;
    private @Nullable String secondTransfererAccountCode;
    private @Nullable String secondTransfererContext;
    @AsteriskName("SecondTransfererExten")
    private @Nullable String secondTransfererExtension;
    private @Nullable Integer secondTransfererPriority;
    @AsteriskName("SecondTransfererUniqueid")
    private @Nullable String secondTransfererUniqueId;
    @AsteriskName("SecondTransfererLinkedid")
    private @Nullable String secondTransfererLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SecondTransfererTenantid")
    private @Nullable String secondTransfererTenantId;
    @AsteriskName("SecondTransfererChanVariable")
    private @Nullable Map<String, String> secondTransfererChannelVariables;
    @AsteriskName("SecondBridgeUniqueid")
    private @Nullable String secondBridgeUniqueId;
    private @Nullable String secondBridgeType;
    private @Nullable String secondBridgeTechnology;
    private @Nullable String secondBridgeCreator;
    private @Nullable String secondBridgeName;
    private @Nullable Integer secondBridgeNumChannels;
    private @Nullable String secondBridgeVideoSourceMode;
    private @Nullable String secondBridgeVideoSource;
    @AsteriskName("DestType")
    private @Nullable DestinationType destinationType;
    @AsteriskName("DestBridgeUniqueid")
    private @Nullable String destBridgeUniqueId;
    private @Nullable String destBridgeType;
    private @Nullable String destBridgeTechnology;
    private @Nullable String destBridgeCreator;
    private @Nullable String destBridgeName;
    private @Nullable Integer destBridgeNumChannels;
    private @Nullable String destBridgeVideoSourceMode;
    private @Nullable String destBridgeVideoSource;
    @AsteriskName("DestApp")
    private @Nullable String destinationApplication;
    private @Nullable String localOneChannel;
    private @Nullable ChannelState localOneChannelState;
    @AsteriskName("LocalOneChannelStateDesc")
    private @Nullable String localOneChannelStateDescription;
    @AsteriskName("LocalOneCallerIDNum")
    private @Nullable String localOneCallerIdNum;
    @AsteriskName("LocalOneCallerIDName")
    private @Nullable String localOneCallerIdName;
    private @Nullable String localOneConnectedLineNum;
    private @Nullable String localOneConnectedLineName;
    private @Nullable String localOneLanguage;
    private @Nullable String localOneAccountCode;
    private @Nullable String localOneContext;
    @AsteriskName("LocalOneExten")
    private @Nullable String localOneExtension;
    private @Nullable Integer localOnePriority;
    @AsteriskName("LocalOneUniqueid")
    private @Nullable String localOneUniqueId;
    @AsteriskName("LocalOneLinkedid")
    private @Nullable String localOneLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalOneTenantid")
    private @Nullable String localOneTenantId;
    @AsteriskName("LocalOneChanVariable")
    private @Nullable Map<String, String> localOneChannelVariables;
    private @Nullable String localTwoChannel;
    private @Nullable ChannelState localTwoChannelState;
    @AsteriskName("LocalTwoChannelStateDesc")
    private @Nullable String localTwoChannelStateDescription;
    @AsteriskName("LocalTwoCallerIDNum")
    private @Nullable String localTwoCallerIdNum;
    @AsteriskName("LocalTwoCallerIDName")
    private @Nullable String localTwoCallerIdName;
    private @Nullable String localTwoConnectedLineNum;
    private @Nullable String localTwoConnectedLineName;
    private @Nullable String localTwoLanguage;
    private @Nullable String localTwoAccountCode;
    private @Nullable String localTwoContext;
    @AsteriskName("LocalTwoExten")
    private @Nullable String localTwoExtension;
    private @Nullable Integer localTwoPriority;
    @AsteriskName("LocalTwoUniqueid")
    private @Nullable String localTwoUniqueId;
    @AsteriskName("LocalTwoLinkedid")
    private @Nullable String localTwoLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalTwoTenantid")
    private @Nullable String localTwoTenantId;
    @AsteriskName("LocalTwoChanVariable")
    private @Nullable Map<String, String> localTwoChannelVariables;
    private @Nullable String destTransfererChannel;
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
    private @Nullable String transferTargetChannel;
    private @Nullable ChannelState transferTargetChannelState;
    @AsteriskName("TransferTargetChannelStateDesc")
    private @Nullable String transferTargetChannelStateDescription;
    @AsteriskName("TransferTargetCallerIDNum")
    private @Nullable String transferTargetCallerIdNum;
    @AsteriskName("TransferTargetCallerIDName")
    private @Nullable String transferTargetCallerIdName;
    private @Nullable String transferTargetConnectedLineNum;
    private @Nullable String transferTargetConnectedLineName;
    private @Nullable String transferTargetLanguage;
    private @Nullable String transferTargetAccountCode;
    private @Nullable String transferTargetContext;
    @AsteriskName("TransferTargetExten")
    private @Nullable String transferTargetExtension;
    private @Nullable Integer transferTargetPriority;
    @AsteriskName("TransferTargetUniqueid")
    private @Nullable String transferTargetUniqueId;
    @AsteriskName("TransferTargetLinkedid")
    private @Nullable String transferTargetLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TransferTargetTenantid")
    private @Nullable String transferTargetTenantId;
    @AsteriskName("TransferTargetChanVariable")
    private @Nullable Map<String, String> transferTargetChannelVariables;

    public enum DestinationType {
        @AsteriskName("Bridge")
        BRIDGE,
        @AsteriskName("App")
        APP,
        @AsteriskName("Link")
        LINK,
        @AsteriskName("Threeway")
        THREEWAY,
        @AsteriskName("Fail")
        FAIL,
        UNKNOWN,
    }

    /**
     * Indicates if the transfer was successful or if it failed.
     */
    public @Nullable TransferResult getResult() {
        return result;
    }

    public AttendedTransferEvent setResult(@Nullable TransferResult result) {
        this.result = result;
        return this;
    }

    /**
     * Name of the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererChannel() {
        return origTransfererChannel;
    }

    public AttendedTransferEvent setOrigTransfererChannel(@Nullable String origTransfererChannel) {
        this.origTransfererChannel = origTransfererChannel;
        return this;
    }

    /**
     * State of the transferer's channel in the original bridge.
     */
    public @Nullable ChannelState getOrigTransfererChannelState() {
        return origTransfererChannelState;
    }

    public AttendedTransferEvent setOrigTransfererChannelState(@Nullable ChannelState origTransfererChannelState) {
        this.origTransfererChannelState = origTransfererChannelState;
        return this;
    }

    /**
     * State of the transferer's channel in the original bridge as text, e.g. {@code Up}.
     */
    public @Nullable String getOrigTransfererChannelStateDescription() {
        return origTransfererChannelStateDescription;
    }

    public AttendedTransferEvent setOrigTransfererChannelStateDescription(@Nullable String origTransfererChannelStateDescription) {
        this.origTransfererChannelStateDescription = origTransfererChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getOrigTransfererCallerIdNum() {
        return origTransfererCallerIdNum;
    }

    public AttendedTransferEvent setOrigTransfererCallerIdNum(@Nullable String origTransfererCallerIdNum) {
        this.origTransfererCallerIdNum = origTransfererCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getOrigTransfererCallerIdName() {
        return origTransfererCallerIdName;
    }

    public AttendedTransferEvent setOrigTransfererCallerIdName(@Nullable String origTransfererCallerIdName) {
        this.origTransfererCallerIdName = origTransfererCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getOrigTransfererConnectedLineNum() {
        return origTransfererConnectedLineNum;
    }

    public AttendedTransferEvent setOrigTransfererConnectedLineNum(@Nullable String origTransfererConnectedLineNum) {
        this.origTransfererConnectedLineNum = origTransfererConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getOrigTransfererConnectedLineName() {
        return origTransfererConnectedLineName;
    }

    public AttendedTransferEvent setOrigTransfererConnectedLineName(@Nullable String origTransfererConnectedLineName) {
        this.origTransfererConnectedLineName = origTransfererConnectedLineName;
        return this;
    }

    /**
     * Language of the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererLanguage() {
        return origTransfererLanguage;
    }

    public AttendedTransferEvent setOrigTransfererLanguage(@Nullable String origTransfererLanguage) {
        this.origTransfererLanguage = origTransfererLanguage;
        return this;
    }

    /**
     * Account code of the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererAccountCode() {
        return origTransfererAccountCode;
    }

    public AttendedTransferEvent setOrigTransfererAccountCode(@Nullable String origTransfererAccountCode) {
        this.origTransfererAccountCode = origTransfererAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererContext() {
        return origTransfererContext;
    }

    public AttendedTransferEvent setOrigTransfererContext(@Nullable String origTransfererContext) {
        this.origTransfererContext = origTransfererContext;
        return this;
    }

    /**
     * Dialplan extension of the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererExtension() {
        return origTransfererExtension;
    }

    public AttendedTransferEvent setOrigTransfererExtension(@Nullable String origTransfererExtension) {
        this.origTransfererExtension = origTransfererExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferer's channel in the original bridge.
     */
    public @Nullable Integer getOrigTransfererPriority() {
        return origTransfererPriority;
    }

    public AttendedTransferEvent setOrigTransfererPriority(@Nullable Integer origTransfererPriority) {
        this.origTransfererPriority = origTransfererPriority;
        return this;
    }

    /**
     * Unique id of the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererUniqueId() {
        return origTransfererUniqueId;
    }

    public AttendedTransferEvent setOrigTransfererUniqueId(@Nullable String origTransfererUniqueId) {
        this.origTransfererUniqueId = origTransfererUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferer's channel in the original bridge.
     */
    public @Nullable String getOrigTransfererLinkedId() {
        return origTransfererLinkedId;
    }

    public AttendedTransferEvent setOrigTransfererLinkedId(@Nullable String origTransfererLinkedId) {
        this.origTransfererLinkedId = origTransfererLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferer's channel in the original bridge, present when set.
     */
    public @Nullable String getOrigTransfererTenantId() {
        return origTransfererTenantId;
    }

    public AttendedTransferEvent setOrigTransfererTenantId(@Nullable String origTransfererTenantId) {
        this.origTransfererTenantId = origTransfererTenantId;
        return this;
    }

    /**
     * Variables of the transferer's channel in the original bridge listed in {@code channelvars} of
     * {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getOrigTransfererChannelVariables() {
        return origTransfererChannelVariables;
    }

    public AttendedTransferEvent setOrigTransfererChannelVariables(@Nullable Map<String, String> origTransfererChannelVariables) {
        this.origTransfererChannelVariables = origTransfererChannelVariables;
        return this;
    }

    /**
     * Unique id of the original bridge of the transferer.
     */
    public @Nullable String getOrigBridgeUniqueId() {
        return origBridgeUniqueId;
    }

    public AttendedTransferEvent setOrigBridgeUniqueId(@Nullable String origBridgeUniqueId) {
        this.origBridgeUniqueId = origBridgeUniqueId;
        return this;
    }

    /**
     * Type of the original bridge of the transferer, e.g. {@code basic}.
     */
    public @Nullable String getOrigBridgeType() {
        return origBridgeType;
    }

    public AttendedTransferEvent setOrigBridgeType(@Nullable String origBridgeType) {
        this.origBridgeType = origBridgeType;
        return this;
    }

    /**
     * Technology of the original bridge of the transferer, e.g. {@code simple_bridge}.
     */
    public @Nullable String getOrigBridgeTechnology() {
        return origBridgeTechnology;
    }

    public AttendedTransferEvent setOrigBridgeTechnology(@Nullable String origBridgeTechnology) {
        this.origBridgeTechnology = origBridgeTechnology;
        return this;
    }

    /**
     * Creator of the original bridge of the transferer, {@code <unknown>} when not set.
     */
    public @Nullable String getOrigBridgeCreator() {
        return origBridgeCreator;
    }

    public AttendedTransferEvent setOrigBridgeCreator(@Nullable String origBridgeCreator) {
        this.origBridgeCreator = origBridgeCreator;
        return this;
    }

    /**
     * Name of the original bridge of the transferer, {@code <unknown>} when not set.
     */
    public @Nullable String getOrigBridgeName() {
        return origBridgeName;
    }

    public AttendedTransferEvent setOrigBridgeName(@Nullable String origBridgeName) {
        this.origBridgeName = origBridgeName;
        return this;
    }

    /**
     * Number of channels in the original bridge of the transferer.
     */
    public @Nullable Integer getOrigBridgeNumChannels() {
        return origBridgeNumChannels;
    }

    public AttendedTransferEvent setOrigBridgeNumChannels(@Nullable Integer origBridgeNumChannels) {
        this.origBridgeNumChannels = origBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the original bridge of the transferer: {@code none}, {@code talker}, {@code single} or
     * {@code sfu}.
     */
    public @Nullable String getOrigBridgeVideoSourceMode() {
        return origBridgeVideoSourceMode;
    }

    public AttendedTransferEvent setOrigBridgeVideoSourceMode(@Nullable String origBridgeVideoSourceMode) {
        this.origBridgeVideoSourceMode = origBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the original bridge of the transferer, present in a video
     * mode with a source.
     */
    public @Nullable String getOrigBridgeVideoSource() {
        return origBridgeVideoSource;
    }

    public AttendedTransferEvent setOrigBridgeVideoSource(@Nullable String origBridgeVideoSource) {
        this.origBridgeVideoSource = origBridgeVideoSource;
        return this;
    }

    /**
     * Name of the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererChannel() {
        return secondTransfererChannel;
    }

    public AttendedTransferEvent setSecondTransfererChannel(@Nullable String secondTransfererChannel) {
        this.secondTransfererChannel = secondTransfererChannel;
        return this;
    }

    /**
     * State of the transferer's channel in the second bridge.
     */
    public @Nullable ChannelState getSecondTransfererChannelState() {
        return secondTransfererChannelState;
    }

    public AttendedTransferEvent setSecondTransfererChannelState(@Nullable ChannelState secondTransfererChannelState) {
        this.secondTransfererChannelState = secondTransfererChannelState;
        return this;
    }

    /**
     * State of the transferer's channel in the second bridge as text, e.g. {@code Up}.
     */
    public @Nullable String getSecondTransfererChannelStateDescription() {
        return secondTransfererChannelStateDescription;
    }

    public AttendedTransferEvent setSecondTransfererChannelStateDescription(@Nullable String secondTransfererChannelStateDescription) {
        this.secondTransfererChannelStateDescription = secondTransfererChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getSecondTransfererCallerIdNum() {
        return secondTransfererCallerIdNum;
    }

    public AttendedTransferEvent setSecondTransfererCallerIdNum(@Nullable String secondTransfererCallerIdNum) {
        this.secondTransfererCallerIdNum = secondTransfererCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getSecondTransfererCallerIdName() {
        return secondTransfererCallerIdName;
    }

    public AttendedTransferEvent setSecondTransfererCallerIdName(@Nullable String secondTransfererCallerIdName) {
        this.secondTransfererCallerIdName = secondTransfererCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getSecondTransfererConnectedLineNum() {
        return secondTransfererConnectedLineNum;
    }

    public AttendedTransferEvent setSecondTransfererConnectedLineNum(@Nullable String secondTransfererConnectedLineNum) {
        this.secondTransfererConnectedLineNum = secondTransfererConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getSecondTransfererConnectedLineName() {
        return secondTransfererConnectedLineName;
    }

    public AttendedTransferEvent setSecondTransfererConnectedLineName(@Nullable String secondTransfererConnectedLineName) {
        this.secondTransfererConnectedLineName = secondTransfererConnectedLineName;
        return this;
    }

    /**
     * Language of the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererLanguage() {
        return secondTransfererLanguage;
    }

    public AttendedTransferEvent setSecondTransfererLanguage(@Nullable String secondTransfererLanguage) {
        this.secondTransfererLanguage = secondTransfererLanguage;
        return this;
    }

    /**
     * Account code of the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererAccountCode() {
        return secondTransfererAccountCode;
    }

    public AttendedTransferEvent setSecondTransfererAccountCode(@Nullable String secondTransfererAccountCode) {
        this.secondTransfererAccountCode = secondTransfererAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererContext() {
        return secondTransfererContext;
    }

    public AttendedTransferEvent setSecondTransfererContext(@Nullable String secondTransfererContext) {
        this.secondTransfererContext = secondTransfererContext;
        return this;
    }

    /**
     * Dialplan extension of the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererExtension() {
        return secondTransfererExtension;
    }

    public AttendedTransferEvent setSecondTransfererExtension(@Nullable String secondTransfererExtension) {
        this.secondTransfererExtension = secondTransfererExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferer's channel in the second bridge.
     */
    public @Nullable Integer getSecondTransfererPriority() {
        return secondTransfererPriority;
    }

    public AttendedTransferEvent setSecondTransfererPriority(@Nullable Integer secondTransfererPriority) {
        this.secondTransfererPriority = secondTransfererPriority;
        return this;
    }

    /**
     * Unique id of the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererUniqueId() {
        return secondTransfererUniqueId;
    }

    public AttendedTransferEvent setSecondTransfererUniqueId(@Nullable String secondTransfererUniqueId) {
        this.secondTransfererUniqueId = secondTransfererUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferer's channel in the second bridge.
     */
    public @Nullable String getSecondTransfererLinkedId() {
        return secondTransfererLinkedId;
    }

    public AttendedTransferEvent setSecondTransfererLinkedId(@Nullable String secondTransfererLinkedId) {
        this.secondTransfererLinkedId = secondTransfererLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferer's channel in the second bridge, present when set.
     */
    public @Nullable String getSecondTransfererTenantId() {
        return secondTransfererTenantId;
    }

    public AttendedTransferEvent setSecondTransfererTenantId(@Nullable String secondTransfererTenantId) {
        this.secondTransfererTenantId = secondTransfererTenantId;
        return this;
    }

    /**
     * Variables of the transferer's channel in the second bridge listed in {@code channelvars} of {@code manager.conf},
     * by name.
     */
    public @Nullable Map<String, String> getSecondTransfererChannelVariables() {
        return secondTransfererChannelVariables;
    }

    public AttendedTransferEvent setSecondTransfererChannelVariables(@Nullable Map<String, String> secondTransfererChannelVariables) {
        this.secondTransfererChannelVariables = secondTransfererChannelVariables;
        return this;
    }

    /**
     * Unique id of the second bridge of the transferer.
     */
    public @Nullable String getSecondBridgeUniqueId() {
        return secondBridgeUniqueId;
    }

    public AttendedTransferEvent setSecondBridgeUniqueId(@Nullable String secondBridgeUniqueId) {
        this.secondBridgeUniqueId = secondBridgeUniqueId;
        return this;
    }

    /**
     * Type of the second bridge of the transferer, e.g. {@code basic}.
     */
    public @Nullable String getSecondBridgeType() {
        return secondBridgeType;
    }

    public AttendedTransferEvent setSecondBridgeType(@Nullable String secondBridgeType) {
        this.secondBridgeType = secondBridgeType;
        return this;
    }

    /**
     * Technology of the second bridge of the transferer, e.g. {@code simple_bridge}.
     */
    public @Nullable String getSecondBridgeTechnology() {
        return secondBridgeTechnology;
    }

    public AttendedTransferEvent setSecondBridgeTechnology(@Nullable String secondBridgeTechnology) {
        this.secondBridgeTechnology = secondBridgeTechnology;
        return this;
    }

    /**
     * Creator of the second bridge of the transferer, {@code <unknown>} when not set.
     */
    public @Nullable String getSecondBridgeCreator() {
        return secondBridgeCreator;
    }

    public AttendedTransferEvent setSecondBridgeCreator(@Nullable String secondBridgeCreator) {
        this.secondBridgeCreator = secondBridgeCreator;
        return this;
    }

    /**
     * Name of the second bridge of the transferer, {@code <unknown>} when not set.
     */
    public @Nullable String getSecondBridgeName() {
        return secondBridgeName;
    }

    public AttendedTransferEvent setSecondBridgeName(@Nullable String secondBridgeName) {
        this.secondBridgeName = secondBridgeName;
        return this;
    }

    /**
     * Number of channels in the second bridge of the transferer.
     */
    public @Nullable Integer getSecondBridgeNumChannels() {
        return secondBridgeNumChannels;
    }

    public AttendedTransferEvent setSecondBridgeNumChannels(@Nullable Integer secondBridgeNumChannels) {
        this.secondBridgeNumChannels = secondBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the second bridge of the transferer: {@code none}, {@code talker}, {@code single} or
     * {@code sfu}.
     */
    public @Nullable String getSecondBridgeVideoSourceMode() {
        return secondBridgeVideoSourceMode;
    }

    public AttendedTransferEvent setSecondBridgeVideoSourceMode(@Nullable String secondBridgeVideoSourceMode) {
        this.secondBridgeVideoSourceMode = secondBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the second bridge of the transferer, present in a video mode
     * with a source.
     */
    public @Nullable String getSecondBridgeVideoSource() {
        return secondBridgeVideoSource;
    }

    public AttendedTransferEvent setSecondBridgeVideoSource(@Nullable String secondBridgeVideoSource) {
        this.secondBridgeVideoSource = secondBridgeVideoSource;
        return this;
    }

    /**
     * Indicates the method by which the attended transfer completed.
     */
    public @Nullable DestinationType getDestinationType() {
        return destinationType;
    }

    public AttendedTransferEvent setDestinationType(@Nullable DestinationType destinationType) {
        this.destinationType = destinationType;
        return this;
    }

    /**
     * Unique id of the destination bridge.
     */
    public @Nullable String getDestBridgeUniqueId() {
        return destBridgeUniqueId;
    }

    public AttendedTransferEvent setDestBridgeUniqueId(@Nullable String destBridgeUniqueId) {
        this.destBridgeUniqueId = destBridgeUniqueId;
        return this;
    }

    /**
     * Type of the destination bridge, e.g. {@code basic}.
     */
    public @Nullable String getDestBridgeType() {
        return destBridgeType;
    }

    public AttendedTransferEvent setDestBridgeType(@Nullable String destBridgeType) {
        this.destBridgeType = destBridgeType;
        return this;
    }

    /**
     * Technology of the destination bridge, e.g. {@code simple_bridge}.
     */
    public @Nullable String getDestBridgeTechnology() {
        return destBridgeTechnology;
    }

    public AttendedTransferEvent setDestBridgeTechnology(@Nullable String destBridgeTechnology) {
        this.destBridgeTechnology = destBridgeTechnology;
        return this;
    }

    /**
     * Creator of the destination bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getDestBridgeCreator() {
        return destBridgeCreator;
    }

    public AttendedTransferEvent setDestBridgeCreator(@Nullable String destBridgeCreator) {
        this.destBridgeCreator = destBridgeCreator;
        return this;
    }

    /**
     * Name of the destination bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getDestBridgeName() {
        return destBridgeName;
    }

    public AttendedTransferEvent setDestBridgeName(@Nullable String destBridgeName) {
        this.destBridgeName = destBridgeName;
        return this;
    }

    /**
     * Number of channels in the destination bridge.
     */
    public @Nullable Integer getDestBridgeNumChannels() {
        return destBridgeNumChannels;
    }

    public AttendedTransferEvent setDestBridgeNumChannels(@Nullable Integer destBridgeNumChannels) {
        this.destBridgeNumChannels = destBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the destination bridge: {@code none}, {@code talker}, {@code single} or {@code sfu}.
     */
    public @Nullable String getDestBridgeVideoSourceMode() {
        return destBridgeVideoSourceMode;
    }

    public AttendedTransferEvent setDestBridgeVideoSourceMode(@Nullable String destBridgeVideoSourceMode) {
        this.destBridgeVideoSourceMode = destBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the destination bridge, present in a video mode with a
     * source.
     */
    public @Nullable String getDestBridgeVideoSource() {
        return destBridgeVideoSource;
    }

    public AttendedTransferEvent setDestBridgeVideoSource(@Nullable String destBridgeVideoSource) {
        this.destBridgeVideoSource = destBridgeVideoSource;
        return this;
    }

    /**
     * Indicates the application that is running when the transfer completes.
     */
    public @Nullable String getDestinationApplication() {
        return destinationApplication;
    }

    public AttendedTransferEvent setDestinationApplication(@Nullable String destinationApplication) {
        this.destinationApplication = destinationApplication;
        return this;
    }

    /**
     * Name of the first local channel (;1).
     */
    public @Nullable String getLocalOneChannel() {
        return localOneChannel;
    }

    public AttendedTransferEvent setLocalOneChannel(@Nullable String localOneChannel) {
        this.localOneChannel = localOneChannel;
        return this;
    }

    /**
     * State of the first local channel (;1).
     */
    public @Nullable ChannelState getLocalOneChannelState() {
        return localOneChannelState;
    }

    public AttendedTransferEvent setLocalOneChannelState(@Nullable ChannelState localOneChannelState) {
        this.localOneChannelState = localOneChannelState;
        return this;
    }

    /**
     * State of the first local channel (;1) as text, e.g. {@code Up}.
     */
    public @Nullable String getLocalOneChannelStateDescription() {
        return localOneChannelStateDescription;
    }

    public AttendedTransferEvent setLocalOneChannelStateDescription(@Nullable String localOneChannelStateDescription) {
        this.localOneChannelStateDescription = localOneChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneCallerIdNum() {
        return localOneCallerIdNum;
    }

    public AttendedTransferEvent setLocalOneCallerIdNum(@Nullable String localOneCallerIdNum) {
        this.localOneCallerIdNum = localOneCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneCallerIdName() {
        return localOneCallerIdName;
    }

    public AttendedTransferEvent setLocalOneCallerIdName(@Nullable String localOneCallerIdName) {
        this.localOneCallerIdName = localOneCallerIdName;
        return this;
    }

    /**
     * Connected line number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneConnectedLineNum() {
        return localOneConnectedLineNum;
    }

    public AttendedTransferEvent setLocalOneConnectedLineNum(@Nullable String localOneConnectedLineNum) {
        this.localOneConnectedLineNum = localOneConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneConnectedLineName() {
        return localOneConnectedLineName;
    }

    public AttendedTransferEvent setLocalOneConnectedLineName(@Nullable String localOneConnectedLineName) {
        this.localOneConnectedLineName = localOneConnectedLineName;
        return this;
    }

    /**
     * Language of the first local channel (;1).
     */
    public @Nullable String getLocalOneLanguage() {
        return localOneLanguage;
    }

    public AttendedTransferEvent setLocalOneLanguage(@Nullable String localOneLanguage) {
        this.localOneLanguage = localOneLanguage;
        return this;
    }

    /**
     * Account code of the first local channel (;1).
     */
    public @Nullable String getLocalOneAccountCode() {
        return localOneAccountCode;
    }

    public AttendedTransferEvent setLocalOneAccountCode(@Nullable String localOneAccountCode) {
        this.localOneAccountCode = localOneAccountCode;
        return this;
    }

    /**
     * Dialplan context of the first local channel (;1).
     */
    public @Nullable String getLocalOneContext() {
        return localOneContext;
    }

    public AttendedTransferEvent setLocalOneContext(@Nullable String localOneContext) {
        this.localOneContext = localOneContext;
        return this;
    }

    /**
     * Dialplan extension of the first local channel (;1).
     */
    public @Nullable String getLocalOneExtension() {
        return localOneExtension;
    }

    public AttendedTransferEvent setLocalOneExtension(@Nullable String localOneExtension) {
        this.localOneExtension = localOneExtension;
        return this;
    }

    /**
     * Dialplan priority of the first local channel (;1).
     */
    public @Nullable Integer getLocalOnePriority() {
        return localOnePriority;
    }

    public AttendedTransferEvent setLocalOnePriority(@Nullable Integer localOnePriority) {
        this.localOnePriority = localOnePriority;
        return this;
    }

    /**
     * Unique id of the first local channel (;1).
     */
    public @Nullable String getLocalOneUniqueId() {
        return localOneUniqueId;
    }

    public AttendedTransferEvent setLocalOneUniqueId(@Nullable String localOneUniqueId) {
        this.localOneUniqueId = localOneUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the first local channel (;1).
     */
    public @Nullable String getLocalOneLinkedId() {
        return localOneLinkedId;
    }

    public AttendedTransferEvent setLocalOneLinkedId(@Nullable String localOneLinkedId) {
        this.localOneLinkedId = localOneLinkedId;
        return this;
    }

    /**
     * Tenant id of the first local channel (;1), present when set.
     */
    public @Nullable String getLocalOneTenantId() {
        return localOneTenantId;
    }

    public AttendedTransferEvent setLocalOneTenantId(@Nullable String localOneTenantId) {
        this.localOneTenantId = localOneTenantId;
        return this;
    }

    /**
     * Variables of the first local channel (;1) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getLocalOneChannelVariables() {
        return localOneChannelVariables;
    }

    public AttendedTransferEvent setLocalOneChannelVariables(@Nullable Map<String, String> localOneChannelVariables) {
        this.localOneChannelVariables = localOneChannelVariables;
        return this;
    }

    /**
     * Name of the second local channel (;2).
     */
    public @Nullable String getLocalTwoChannel() {
        return localTwoChannel;
    }

    public AttendedTransferEvent setLocalTwoChannel(@Nullable String localTwoChannel) {
        this.localTwoChannel = localTwoChannel;
        return this;
    }

    /**
     * State of the second local channel (;2).
     */
    public @Nullable ChannelState getLocalTwoChannelState() {
        return localTwoChannelState;
    }

    public AttendedTransferEvent setLocalTwoChannelState(@Nullable ChannelState localTwoChannelState) {
        this.localTwoChannelState = localTwoChannelState;
        return this;
    }

    /**
     * State of the second local channel (;2) as text, e.g. {@code Up}.
     */
    public @Nullable String getLocalTwoChannelStateDescription() {
        return localTwoChannelStateDescription;
    }

    public AttendedTransferEvent setLocalTwoChannelStateDescription(@Nullable String localTwoChannelStateDescription) {
        this.localTwoChannelStateDescription = localTwoChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoCallerIdNum() {
        return localTwoCallerIdNum;
    }

    public AttendedTransferEvent setLocalTwoCallerIdNum(@Nullable String localTwoCallerIdNum) {
        this.localTwoCallerIdNum = localTwoCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoCallerIdName() {
        return localTwoCallerIdName;
    }

    public AttendedTransferEvent setLocalTwoCallerIdName(@Nullable String localTwoCallerIdName) {
        this.localTwoCallerIdName = localTwoCallerIdName;
        return this;
    }

    /**
     * Connected line number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoConnectedLineNum() {
        return localTwoConnectedLineNum;
    }

    public AttendedTransferEvent setLocalTwoConnectedLineNum(@Nullable String localTwoConnectedLineNum) {
        this.localTwoConnectedLineNum = localTwoConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoConnectedLineName() {
        return localTwoConnectedLineName;
    }

    public AttendedTransferEvent setLocalTwoConnectedLineName(@Nullable String localTwoConnectedLineName) {
        this.localTwoConnectedLineName = localTwoConnectedLineName;
        return this;
    }

    /**
     * Language of the second local channel (;2).
     */
    public @Nullable String getLocalTwoLanguage() {
        return localTwoLanguage;
    }

    public AttendedTransferEvent setLocalTwoLanguage(@Nullable String localTwoLanguage) {
        this.localTwoLanguage = localTwoLanguage;
        return this;
    }

    /**
     * Account code of the second local channel (;2).
     */
    public @Nullable String getLocalTwoAccountCode() {
        return localTwoAccountCode;
    }

    public AttendedTransferEvent setLocalTwoAccountCode(@Nullable String localTwoAccountCode) {
        this.localTwoAccountCode = localTwoAccountCode;
        return this;
    }

    /**
     * Dialplan context of the second local channel (;2).
     */
    public @Nullable String getLocalTwoContext() {
        return localTwoContext;
    }

    public AttendedTransferEvent setLocalTwoContext(@Nullable String localTwoContext) {
        this.localTwoContext = localTwoContext;
        return this;
    }

    /**
     * Dialplan extension of the second local channel (;2).
     */
    public @Nullable String getLocalTwoExtension() {
        return localTwoExtension;
    }

    public AttendedTransferEvent setLocalTwoExtension(@Nullable String localTwoExtension) {
        this.localTwoExtension = localTwoExtension;
        return this;
    }

    /**
     * Dialplan priority of the second local channel (;2).
     */
    public @Nullable Integer getLocalTwoPriority() {
        return localTwoPriority;
    }

    public AttendedTransferEvent setLocalTwoPriority(@Nullable Integer localTwoPriority) {
        this.localTwoPriority = localTwoPriority;
        return this;
    }

    /**
     * Unique id of the second local channel (;2).
     */
    public @Nullable String getLocalTwoUniqueId() {
        return localTwoUniqueId;
    }

    public AttendedTransferEvent setLocalTwoUniqueId(@Nullable String localTwoUniqueId) {
        this.localTwoUniqueId = localTwoUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the second local channel (;2).
     */
    public @Nullable String getLocalTwoLinkedId() {
        return localTwoLinkedId;
    }

    public AttendedTransferEvent setLocalTwoLinkedId(@Nullable String localTwoLinkedId) {
        this.localTwoLinkedId = localTwoLinkedId;
        return this;
    }

    /**
     * Tenant id of the second local channel (;2), present when set.
     */
    public @Nullable String getLocalTwoTenantId() {
        return localTwoTenantId;
    }

    public AttendedTransferEvent setLocalTwoTenantId(@Nullable String localTwoTenantId) {
        this.localTwoTenantId = localTwoTenantId;
        return this;
    }

    /**
     * Variables of the second local channel (;2) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getLocalTwoChannelVariables() {
        return localTwoChannelVariables;
    }

    public AttendedTransferEvent setLocalTwoChannelVariables(@Nullable Map<String, String> localTwoChannelVariables) {
        this.localTwoChannelVariables = localTwoChannelVariables;
        return this;
    }

    /**
     * The name of the surviving transferer channel when a transfer results in a threeway call.
     */
    public @Nullable String getDestTransfererChannel() {
        return destTransfererChannel;
    }

    public AttendedTransferEvent setDestTransfererChannel(@Nullable String destTransfererChannel) {
        this.destTransfererChannel = destTransfererChannel;
        return this;
    }

    /**
     * Name of the transferred channel.
     */
    public @Nullable String getTransfereeChannel() {
        return transfereeChannel;
    }

    public AttendedTransferEvent setTransfereeChannel(@Nullable String transfereeChannel) {
        this.transfereeChannel = transfereeChannel;
        return this;
    }

    /**
     * State of the transferred channel.
     */
    public @Nullable ChannelState getTransfereeChannelState() {
        return transfereeChannelState;
    }

    public AttendedTransferEvent setTransfereeChannelState(@Nullable ChannelState transfereeChannelState) {
        this.transfereeChannelState = transfereeChannelState;
        return this;
    }

    /**
     * State of the transferred channel as text, e.g. {@code Up}.
     */
    public @Nullable String getTransfereeChannelStateDescription() {
        return transfereeChannelStateDescription;
    }

    public AttendedTransferEvent setTransfereeChannelStateDescription(@Nullable String transfereeChannelStateDescription) {
        this.transfereeChannelStateDescription = transfereeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeCallerIdNum() {
        return transfereeCallerIdNum;
    }

    public AttendedTransferEvent setTransfereeCallerIdNum(@Nullable String transfereeCallerIdNum) {
        this.transfereeCallerIdNum = transfereeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeCallerIdName() {
        return transfereeCallerIdName;
    }

    public AttendedTransferEvent setTransfereeCallerIdName(@Nullable String transfereeCallerIdName) {
        this.transfereeCallerIdName = transfereeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeConnectedLineNum() {
        return transfereeConnectedLineNum;
    }

    public AttendedTransferEvent setTransfereeConnectedLineNum(@Nullable String transfereeConnectedLineNum) {
        this.transfereeConnectedLineNum = transfereeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferred channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransfereeConnectedLineName() {
        return transfereeConnectedLineName;
    }

    public AttendedTransferEvent setTransfereeConnectedLineName(@Nullable String transfereeConnectedLineName) {
        this.transfereeConnectedLineName = transfereeConnectedLineName;
        return this;
    }

    /**
     * Language of the transferred channel.
     */
    public @Nullable String getTransfereeLanguage() {
        return transfereeLanguage;
    }

    public AttendedTransferEvent setTransfereeLanguage(@Nullable String transfereeLanguage) {
        this.transfereeLanguage = transfereeLanguage;
        return this;
    }

    /**
     * Account code of the transferred channel.
     */
    public @Nullable String getTransfereeAccountCode() {
        return transfereeAccountCode;
    }

    public AttendedTransferEvent setTransfereeAccountCode(@Nullable String transfereeAccountCode) {
        this.transfereeAccountCode = transfereeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferred channel.
     */
    public @Nullable String getTransfereeContext() {
        return transfereeContext;
    }

    public AttendedTransferEvent setTransfereeContext(@Nullable String transfereeContext) {
        this.transfereeContext = transfereeContext;
        return this;
    }

    /**
     * Dialplan extension of the transferred channel.
     */
    public @Nullable String getTransfereeExtension() {
        return transfereeExtension;
    }

    public AttendedTransferEvent setTransfereeExtension(@Nullable String transfereeExtension) {
        this.transfereeExtension = transfereeExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferred channel.
     */
    public @Nullable Integer getTransfereePriority() {
        return transfereePriority;
    }

    public AttendedTransferEvent setTransfereePriority(@Nullable Integer transfereePriority) {
        this.transfereePriority = transfereePriority;
        return this;
    }

    /**
     * Unique id of the transferred channel.
     */
    public @Nullable String getTransfereeUniqueId() {
        return transfereeUniqueId;
    }

    public AttendedTransferEvent setTransfereeUniqueId(@Nullable String transfereeUniqueId) {
        this.transfereeUniqueId = transfereeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferred channel.
     */
    public @Nullable String getTransfereeLinkedId() {
        return transfereeLinkedId;
    }

    public AttendedTransferEvent setTransfereeLinkedId(@Nullable String transfereeLinkedId) {
        this.transfereeLinkedId = transfereeLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferred channel, present when set.
     */
    public @Nullable String getTransfereeTenantId() {
        return transfereeTenantId;
    }

    public AttendedTransferEvent setTransfereeTenantId(@Nullable String transfereeTenantId) {
        this.transfereeTenantId = transfereeTenantId;
        return this;
    }

    /**
     * Variables of the transferred channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getTransfereeChannelVariables() {
        return transfereeChannelVariables;
    }

    public AttendedTransferEvent setTransfereeChannelVariables(@Nullable Map<String, String> transfereeChannelVariables) {
        this.transfereeChannelVariables = transfereeChannelVariables;
        return this;
    }

    /**
     * Name of the transfer target channel.
     */
    public @Nullable String getTransferTargetChannel() {
        return transferTargetChannel;
    }

    public AttendedTransferEvent setTransferTargetChannel(@Nullable String transferTargetChannel) {
        this.transferTargetChannel = transferTargetChannel;
        return this;
    }

    /**
     * State of the transfer target channel.
     */
    public @Nullable ChannelState getTransferTargetChannelState() {
        return transferTargetChannelState;
    }

    public AttendedTransferEvent setTransferTargetChannelState(@Nullable ChannelState transferTargetChannelState) {
        this.transferTargetChannelState = transferTargetChannelState;
        return this;
    }

    /**
     * State of the transfer target channel as text, e.g. {@code Up}.
     */
    public @Nullable String getTransferTargetChannelStateDescription() {
        return transferTargetChannelStateDescription;
    }

    public AttendedTransferEvent setTransferTargetChannelStateDescription(@Nullable String transferTargetChannelStateDescription) {
        this.transferTargetChannelStateDescription = transferTargetChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transfer target channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransferTargetCallerIdNum() {
        return transferTargetCallerIdNum;
    }

    public AttendedTransferEvent setTransferTargetCallerIdNum(@Nullable String transferTargetCallerIdNum) {
        this.transferTargetCallerIdNum = transferTargetCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transfer target channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransferTargetCallerIdName() {
        return transferTargetCallerIdName;
    }

    public AttendedTransferEvent setTransferTargetCallerIdName(@Nullable String transferTargetCallerIdName) {
        this.transferTargetCallerIdName = transferTargetCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transfer target channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransferTargetConnectedLineNum() {
        return transferTargetConnectedLineNum;
    }

    public AttendedTransferEvent setTransferTargetConnectedLineNum(@Nullable String transferTargetConnectedLineNum) {
        this.transferTargetConnectedLineNum = transferTargetConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transfer target channel, {@code <unknown>} when not set.
     */
    public @Nullable String getTransferTargetConnectedLineName() {
        return transferTargetConnectedLineName;
    }

    public AttendedTransferEvent setTransferTargetConnectedLineName(@Nullable String transferTargetConnectedLineName) {
        this.transferTargetConnectedLineName = transferTargetConnectedLineName;
        return this;
    }

    /**
     * Language of the transfer target channel.
     */
    public @Nullable String getTransferTargetLanguage() {
        return transferTargetLanguage;
    }

    public AttendedTransferEvent setTransferTargetLanguage(@Nullable String transferTargetLanguage) {
        this.transferTargetLanguage = transferTargetLanguage;
        return this;
    }

    /**
     * Account code of the transfer target channel.
     */
    public @Nullable String getTransferTargetAccountCode() {
        return transferTargetAccountCode;
    }

    public AttendedTransferEvent setTransferTargetAccountCode(@Nullable String transferTargetAccountCode) {
        this.transferTargetAccountCode = transferTargetAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transfer target channel.
     */
    public @Nullable String getTransferTargetContext() {
        return transferTargetContext;
    }

    public AttendedTransferEvent setTransferTargetContext(@Nullable String transferTargetContext) {
        this.transferTargetContext = transferTargetContext;
        return this;
    }

    /**
     * Dialplan extension of the transfer target channel.
     */
    public @Nullable String getTransferTargetExtension() {
        return transferTargetExtension;
    }

    public AttendedTransferEvent setTransferTargetExtension(@Nullable String transferTargetExtension) {
        this.transferTargetExtension = transferTargetExtension;
        return this;
    }

    /**
     * Dialplan priority of the transfer target channel.
     */
    public @Nullable Integer getTransferTargetPriority() {
        return transferTargetPriority;
    }

    public AttendedTransferEvent setTransferTargetPriority(@Nullable Integer transferTargetPriority) {
        this.transferTargetPriority = transferTargetPriority;
        return this;
    }

    /**
     * Unique id of the transfer target channel.
     */
    public @Nullable String getTransferTargetUniqueId() {
        return transferTargetUniqueId;
    }

    public AttendedTransferEvent setTransferTargetUniqueId(@Nullable String transferTargetUniqueId) {
        this.transferTargetUniqueId = transferTargetUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transfer target channel.
     */
    public @Nullable String getTransferTargetLinkedId() {
        return transferTargetLinkedId;
    }

    public AttendedTransferEvent setTransferTargetLinkedId(@Nullable String transferTargetLinkedId) {
        this.transferTargetLinkedId = transferTargetLinkedId;
        return this;
    }

    /**
     * Tenant id of the transfer target channel, present when set.
     */
    public @Nullable String getTransferTargetTenantId() {
        return transferTargetTenantId;
    }

    public AttendedTransferEvent setTransferTargetTenantId(@Nullable String transferTargetTenantId) {
        this.transferTargetTenantId = transferTargetTenantId;
        return this;
    }

    /**
     * Variables of the transfer target channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getTransferTargetChannelVariables() {
        return transferTargetChannelVariables;
    }

    public AttendedTransferEvent setTransferTargetChannelVariables(@Nullable Map<String, String> transferTargetChannelVariables) {
        this.transferTargetChannelVariables = transferTargetChannelVariables;
        return this;
    }
}
