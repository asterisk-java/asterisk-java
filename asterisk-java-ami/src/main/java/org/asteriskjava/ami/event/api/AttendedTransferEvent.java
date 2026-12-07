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
    private TransferResult result;
    private String origTransfererChannel;
    private ChannelState origTransfererChannelState;
    @AsteriskName("OrigTransfererChannelStateDesc")
    private String origTransfererChannelStateDescription;
    @AsteriskName("OrigTransfererCallerIDNum")
    private String origTransfererCallerIdNum;
    @AsteriskName("OrigTransfererCallerIDName")
    private String origTransfererCallerIdName;
    private String origTransfererConnectedLineNum;
    private String origTransfererConnectedLineName;
    private String origTransfererLanguage;
    private String origTransfererAccountCode;
    private String origTransfererContext;
    @AsteriskName("OrigTransfererExten")
    private String origTransfererExtension;
    private Integer origTransfererPriority;
    @AsteriskName("OrigTransfererUniqueid")
    private String origTransfererUniqueId;
    @AsteriskName("OrigTransfererLinkedid")
    private String origTransfererLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("OrigTransfererTenantid")
    private String origTransfererTenantId;
    @AsteriskName("OrigTransfererChanVariable")
    private Map<String, String> origTransfererChannelVariables;
    @AsteriskName("OrigBridgeUniqueid")
    private String origBridgeUniqueId;
    private String origBridgeType;
    private String origBridgeTechnology;
    private String origBridgeCreator;
    private String origBridgeName;
    private Integer origBridgeNumChannels;
    private String origBridgeVideoSourceMode;
    private String origBridgeVideoSource;
    private String secondTransfererChannel;
    private ChannelState secondTransfererChannelState;
    @AsteriskName("SecondTransfererChannelStateDesc")
    private String secondTransfererChannelStateDescription;
    @AsteriskName("SecondTransfererCallerIDNum")
    private String secondTransfererCallerIdNum;
    @AsteriskName("SecondTransfererCallerIDName")
    private String secondTransfererCallerIdName;
    private String secondTransfererConnectedLineNum;
    private String secondTransfererConnectedLineName;
    private String secondTransfererLanguage;
    private String secondTransfererAccountCode;
    private String secondTransfererContext;
    @AsteriskName("SecondTransfererExten")
    private String secondTransfererExtension;
    private Integer secondTransfererPriority;
    @AsteriskName("SecondTransfererUniqueid")
    private String secondTransfererUniqueId;
    @AsteriskName("SecondTransfererLinkedid")
    private String secondTransfererLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SecondTransfererTenantid")
    private String secondTransfererTenantId;
    @AsteriskName("SecondTransfererChanVariable")
    private Map<String, String> secondTransfererChannelVariables;
    @AsteriskName("SecondBridgeUniqueid")
    private String secondBridgeUniqueId;
    private String secondBridgeType;
    private String secondBridgeTechnology;
    private String secondBridgeCreator;
    private String secondBridgeName;
    private Integer secondBridgeNumChannels;
    private String secondBridgeVideoSourceMode;
    private String secondBridgeVideoSource;
    @AsteriskName("DestType")
    private DestinationType destinationType;
    @AsteriskName("DestBridgeUniqueid")
    private String destBridgeUniqueId;
    private String destBridgeType;
    private String destBridgeTechnology;
    private String destBridgeCreator;
    private String destBridgeName;
    private Integer destBridgeNumChannels;
    private String destBridgeVideoSourceMode;
    private String destBridgeVideoSource;
    @AsteriskName("DestApp")
    private String destinationApplication;
    private String localOneChannel;
    private ChannelState localOneChannelState;
    @AsteriskName("LocalOneChannelStateDesc")
    private String localOneChannelStateDescription;
    @AsteriskName("LocalOneCallerIDNum")
    private String localOneCallerIdNum;
    @AsteriskName("LocalOneCallerIDName")
    private String localOneCallerIdName;
    private String localOneConnectedLineNum;
    private String localOneConnectedLineName;
    private String localOneLanguage;
    private String localOneAccountCode;
    private String localOneContext;
    @AsteriskName("LocalOneExten")
    private String localOneExtension;
    private Integer localOnePriority;
    @AsteriskName("LocalOneUniqueid")
    private String localOneUniqueId;
    @AsteriskName("LocalOneLinkedid")
    private String localOneLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalOneTenantid")
    private String localOneTenantId;
    @AsteriskName("LocalOneChanVariable")
    private Map<String, String> localOneChannelVariables;
    private String localTwoChannel;
    private ChannelState localTwoChannelState;
    @AsteriskName("LocalTwoChannelStateDesc")
    private String localTwoChannelStateDescription;
    @AsteriskName("LocalTwoCallerIDNum")
    private String localTwoCallerIdNum;
    @AsteriskName("LocalTwoCallerIDName")
    private String localTwoCallerIdName;
    private String localTwoConnectedLineNum;
    private String localTwoConnectedLineName;
    private String localTwoLanguage;
    private String localTwoAccountCode;
    private String localTwoContext;
    @AsteriskName("LocalTwoExten")
    private String localTwoExtension;
    private Integer localTwoPriority;
    @AsteriskName("LocalTwoUniqueid")
    private String localTwoUniqueId;
    @AsteriskName("LocalTwoLinkedid")
    private String localTwoLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalTwoTenantid")
    private String localTwoTenantId;
    @AsteriskName("LocalTwoChanVariable")
    private Map<String, String> localTwoChannelVariables;
    private String destTransfererChannel;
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
    private String transferTargetChannel;
    private ChannelState transferTargetChannelState;
    @AsteriskName("TransferTargetChannelStateDesc")
    private String transferTargetChannelStateDescription;
    @AsteriskName("TransferTargetCallerIDNum")
    private String transferTargetCallerIdNum;
    @AsteriskName("TransferTargetCallerIDName")
    private String transferTargetCallerIdName;
    private String transferTargetConnectedLineNum;
    private String transferTargetConnectedLineName;
    private String transferTargetLanguage;
    private String transferTargetAccountCode;
    private String transferTargetContext;
    @AsteriskName("TransferTargetExten")
    private String transferTargetExtension;
    private Integer transferTargetPriority;
    @AsteriskName("TransferTargetUniqueid")
    private String transferTargetUniqueId;
    @AsteriskName("TransferTargetLinkedid")
    private String transferTargetLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("TransferTargetTenantid")
    private String transferTargetTenantId;
    @AsteriskName("TransferTargetChanVariable")
    private Map<String, String> transferTargetChannelVariables;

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
    public TransferResult getResult() {
        return result;
    }

    public AttendedTransferEvent setResult(TransferResult result) {
        this.result = result;
        return this;
    }

    /**
     * Name of the transferer's channel in the original bridge.
     */
    public String getOrigTransfererChannel() {
        return origTransfererChannel;
    }

    public AttendedTransferEvent setOrigTransfererChannel(String origTransfererChannel) {
        this.origTransfererChannel = origTransfererChannel;
        return this;
    }

    /**
     * State of the transferer's channel in the original bridge.
     */
    public ChannelState getOrigTransfererChannelState() {
        return origTransfererChannelState;
    }

    public AttendedTransferEvent setOrigTransfererChannelState(ChannelState origTransfererChannelState) {
        this.origTransfererChannelState = origTransfererChannelState;
        return this;
    }

    /**
     * State of the transferer's channel in the original bridge as text, e.g. {@code Up}.
     */
    public String getOrigTransfererChannelStateDescription() {
        return origTransfererChannelStateDescription;
    }

    public AttendedTransferEvent setOrigTransfererChannelStateDescription(String origTransfererChannelStateDescription) {
        this.origTransfererChannelStateDescription = origTransfererChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public String getOrigTransfererCallerIdNum() {
        return origTransfererCallerIdNum;
    }

    public AttendedTransferEvent setOrigTransfererCallerIdNum(String origTransfererCallerIdNum) {
        this.origTransfererCallerIdNum = origTransfererCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public String getOrigTransfererCallerIdName() {
        return origTransfererCallerIdName;
    }

    public AttendedTransferEvent setOrigTransfererCallerIdName(String origTransfererCallerIdName) {
        this.origTransfererCallerIdName = origTransfererCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public String getOrigTransfererConnectedLineNum() {
        return origTransfererConnectedLineNum;
    }

    public AttendedTransferEvent setOrigTransfererConnectedLineNum(String origTransfererConnectedLineNum) {
        this.origTransfererConnectedLineNum = origTransfererConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferer's channel in the original bridge, {@code <unknown>} when not set.
     */
    public String getOrigTransfererConnectedLineName() {
        return origTransfererConnectedLineName;
    }

    public AttendedTransferEvent setOrigTransfererConnectedLineName(String origTransfererConnectedLineName) {
        this.origTransfererConnectedLineName = origTransfererConnectedLineName;
        return this;
    }

    /**
     * Language of the transferer's channel in the original bridge.
     */
    public String getOrigTransfererLanguage() {
        return origTransfererLanguage;
    }

    public AttendedTransferEvent setOrigTransfererLanguage(String origTransfererLanguage) {
        this.origTransfererLanguage = origTransfererLanguage;
        return this;
    }

    /**
     * Account code of the transferer's channel in the original bridge.
     */
    public String getOrigTransfererAccountCode() {
        return origTransfererAccountCode;
    }

    public AttendedTransferEvent setOrigTransfererAccountCode(String origTransfererAccountCode) {
        this.origTransfererAccountCode = origTransfererAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferer's channel in the original bridge.
     */
    public String getOrigTransfererContext() {
        return origTransfererContext;
    }

    public AttendedTransferEvent setOrigTransfererContext(String origTransfererContext) {
        this.origTransfererContext = origTransfererContext;
        return this;
    }

    /**
     * Dialplan extension of the transferer's channel in the original bridge.
     */
    public String getOrigTransfererExtension() {
        return origTransfererExtension;
    }

    public AttendedTransferEvent setOrigTransfererExtension(String origTransfererExtension) {
        this.origTransfererExtension = origTransfererExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferer's channel in the original bridge.
     */
    public Integer getOrigTransfererPriority() {
        return origTransfererPriority;
    }

    public AttendedTransferEvent setOrigTransfererPriority(Integer origTransfererPriority) {
        this.origTransfererPriority = origTransfererPriority;
        return this;
    }

    /**
     * Unique id of the transferer's channel in the original bridge.
     */
    public String getOrigTransfererUniqueId() {
        return origTransfererUniqueId;
    }

    public AttendedTransferEvent setOrigTransfererUniqueId(String origTransfererUniqueId) {
        this.origTransfererUniqueId = origTransfererUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferer's channel in the original bridge.
     */
    public String getOrigTransfererLinkedId() {
        return origTransfererLinkedId;
    }

    public AttendedTransferEvent setOrigTransfererLinkedId(String origTransfererLinkedId) {
        this.origTransfererLinkedId = origTransfererLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferer's channel in the original bridge, present when set.
     */
    public String getOrigTransfererTenantId() {
        return origTransfererTenantId;
    }

    public AttendedTransferEvent setOrigTransfererTenantId(String origTransfererTenantId) {
        this.origTransfererTenantId = origTransfererTenantId;
        return this;
    }

    /**
     * Variables of the transferer's channel in the original bridge listed in {@code channelvars} of
     * {@code manager.conf}, by name.
     */
    public Map<String, String> getOrigTransfererChannelVariables() {
        return origTransfererChannelVariables;
    }

    public AttendedTransferEvent setOrigTransfererChannelVariables(Map<String, String> origTransfererChannelVariables) {
        this.origTransfererChannelVariables = origTransfererChannelVariables;
        return this;
    }

    /**
     * Unique id of the original bridge of the transferer.
     */
    public String getOrigBridgeUniqueId() {
        return origBridgeUniqueId;
    }

    public AttendedTransferEvent setOrigBridgeUniqueId(String origBridgeUniqueId) {
        this.origBridgeUniqueId = origBridgeUniqueId;
        return this;
    }

    /**
     * Type of the original bridge of the transferer, e.g. {@code basic}.
     */
    public String getOrigBridgeType() {
        return origBridgeType;
    }

    public AttendedTransferEvent setOrigBridgeType(String origBridgeType) {
        this.origBridgeType = origBridgeType;
        return this;
    }

    /**
     * Technology of the original bridge of the transferer, e.g. {@code simple_bridge}.
     */
    public String getOrigBridgeTechnology() {
        return origBridgeTechnology;
    }

    public AttendedTransferEvent setOrigBridgeTechnology(String origBridgeTechnology) {
        this.origBridgeTechnology = origBridgeTechnology;
        return this;
    }

    /**
     * Creator of the original bridge of the transferer, {@code <unknown>} when not set.
     */
    public String getOrigBridgeCreator() {
        return origBridgeCreator;
    }

    public AttendedTransferEvent setOrigBridgeCreator(String origBridgeCreator) {
        this.origBridgeCreator = origBridgeCreator;
        return this;
    }

    /**
     * Name of the original bridge of the transferer, {@code <unknown>} when not set.
     */
    public String getOrigBridgeName() {
        return origBridgeName;
    }

    public AttendedTransferEvent setOrigBridgeName(String origBridgeName) {
        this.origBridgeName = origBridgeName;
        return this;
    }

    /**
     * Number of channels in the original bridge of the transferer.
     */
    public Integer getOrigBridgeNumChannels() {
        return origBridgeNumChannels;
    }

    public AttendedTransferEvent setOrigBridgeNumChannels(Integer origBridgeNumChannels) {
        this.origBridgeNumChannels = origBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the original bridge of the transferer: {@code none}, {@code talker}, {@code single} or
     * {@code sfu}.
     */
    public String getOrigBridgeVideoSourceMode() {
        return origBridgeVideoSourceMode;
    }

    public AttendedTransferEvent setOrigBridgeVideoSourceMode(String origBridgeVideoSourceMode) {
        this.origBridgeVideoSourceMode = origBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the original bridge of the transferer, present in a video
     * mode with a source.
     */
    public String getOrigBridgeVideoSource() {
        return origBridgeVideoSource;
    }

    public AttendedTransferEvent setOrigBridgeVideoSource(String origBridgeVideoSource) {
        this.origBridgeVideoSource = origBridgeVideoSource;
        return this;
    }

    /**
     * Name of the transferer's channel in the second bridge.
     */
    public String getSecondTransfererChannel() {
        return secondTransfererChannel;
    }

    public AttendedTransferEvent setSecondTransfererChannel(String secondTransfererChannel) {
        this.secondTransfererChannel = secondTransfererChannel;
        return this;
    }

    /**
     * State of the transferer's channel in the second bridge.
     */
    public ChannelState getSecondTransfererChannelState() {
        return secondTransfererChannelState;
    }

    public AttendedTransferEvent setSecondTransfererChannelState(ChannelState secondTransfererChannelState) {
        this.secondTransfererChannelState = secondTransfererChannelState;
        return this;
    }

    /**
     * State of the transferer's channel in the second bridge as text, e.g. {@code Up}.
     */
    public String getSecondTransfererChannelStateDescription() {
        return secondTransfererChannelStateDescription;
    }

    public AttendedTransferEvent setSecondTransfererChannelStateDescription(String secondTransfererChannelStateDescription) {
        this.secondTransfererChannelStateDescription = secondTransfererChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public String getSecondTransfererCallerIdNum() {
        return secondTransfererCallerIdNum;
    }

    public AttendedTransferEvent setSecondTransfererCallerIdNum(String secondTransfererCallerIdNum) {
        this.secondTransfererCallerIdNum = secondTransfererCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public String getSecondTransfererCallerIdName() {
        return secondTransfererCallerIdName;
    }

    public AttendedTransferEvent setSecondTransfererCallerIdName(String secondTransfererCallerIdName) {
        this.secondTransfererCallerIdName = secondTransfererCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public String getSecondTransfererConnectedLineNum() {
        return secondTransfererConnectedLineNum;
    }

    public AttendedTransferEvent setSecondTransfererConnectedLineNum(String secondTransfererConnectedLineNum) {
        this.secondTransfererConnectedLineNum = secondTransfererConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferer's channel in the second bridge, {@code <unknown>} when not set.
     */
    public String getSecondTransfererConnectedLineName() {
        return secondTransfererConnectedLineName;
    }

    public AttendedTransferEvent setSecondTransfererConnectedLineName(String secondTransfererConnectedLineName) {
        this.secondTransfererConnectedLineName = secondTransfererConnectedLineName;
        return this;
    }

    /**
     * Language of the transferer's channel in the second bridge.
     */
    public String getSecondTransfererLanguage() {
        return secondTransfererLanguage;
    }

    public AttendedTransferEvent setSecondTransfererLanguage(String secondTransfererLanguage) {
        this.secondTransfererLanguage = secondTransfererLanguage;
        return this;
    }

    /**
     * Account code of the transferer's channel in the second bridge.
     */
    public String getSecondTransfererAccountCode() {
        return secondTransfererAccountCode;
    }

    public AttendedTransferEvent setSecondTransfererAccountCode(String secondTransfererAccountCode) {
        this.secondTransfererAccountCode = secondTransfererAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferer's channel in the second bridge.
     */
    public String getSecondTransfererContext() {
        return secondTransfererContext;
    }

    public AttendedTransferEvent setSecondTransfererContext(String secondTransfererContext) {
        this.secondTransfererContext = secondTransfererContext;
        return this;
    }

    /**
     * Dialplan extension of the transferer's channel in the second bridge.
     */
    public String getSecondTransfererExtension() {
        return secondTransfererExtension;
    }

    public AttendedTransferEvent setSecondTransfererExtension(String secondTransfererExtension) {
        this.secondTransfererExtension = secondTransfererExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferer's channel in the second bridge.
     */
    public Integer getSecondTransfererPriority() {
        return secondTransfererPriority;
    }

    public AttendedTransferEvent setSecondTransfererPriority(Integer secondTransfererPriority) {
        this.secondTransfererPriority = secondTransfererPriority;
        return this;
    }

    /**
     * Unique id of the transferer's channel in the second bridge.
     */
    public String getSecondTransfererUniqueId() {
        return secondTransfererUniqueId;
    }

    public AttendedTransferEvent setSecondTransfererUniqueId(String secondTransfererUniqueId) {
        this.secondTransfererUniqueId = secondTransfererUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferer's channel in the second bridge.
     */
    public String getSecondTransfererLinkedId() {
        return secondTransfererLinkedId;
    }

    public AttendedTransferEvent setSecondTransfererLinkedId(String secondTransfererLinkedId) {
        this.secondTransfererLinkedId = secondTransfererLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferer's channel in the second bridge, present when set.
     */
    public String getSecondTransfererTenantId() {
        return secondTransfererTenantId;
    }

    public AttendedTransferEvent setSecondTransfererTenantId(String secondTransfererTenantId) {
        this.secondTransfererTenantId = secondTransfererTenantId;
        return this;
    }

    /**
     * Variables of the transferer's channel in the second bridge listed in {@code channelvars} of {@code manager.conf},
     * by name.
     */
    public Map<String, String> getSecondTransfererChannelVariables() {
        return secondTransfererChannelVariables;
    }

    public AttendedTransferEvent setSecondTransfererChannelVariables(Map<String, String> secondTransfererChannelVariables) {
        this.secondTransfererChannelVariables = secondTransfererChannelVariables;
        return this;
    }

    /**
     * Unique id of the second bridge of the transferer.
     */
    public String getSecondBridgeUniqueId() {
        return secondBridgeUniqueId;
    }

    public AttendedTransferEvent setSecondBridgeUniqueId(String secondBridgeUniqueId) {
        this.secondBridgeUniqueId = secondBridgeUniqueId;
        return this;
    }

    /**
     * Type of the second bridge of the transferer, e.g. {@code basic}.
     */
    public String getSecondBridgeType() {
        return secondBridgeType;
    }

    public AttendedTransferEvent setSecondBridgeType(String secondBridgeType) {
        this.secondBridgeType = secondBridgeType;
        return this;
    }

    /**
     * Technology of the second bridge of the transferer, e.g. {@code simple_bridge}.
     */
    public String getSecondBridgeTechnology() {
        return secondBridgeTechnology;
    }

    public AttendedTransferEvent setSecondBridgeTechnology(String secondBridgeTechnology) {
        this.secondBridgeTechnology = secondBridgeTechnology;
        return this;
    }

    /**
     * Creator of the second bridge of the transferer, {@code <unknown>} when not set.
     */
    public String getSecondBridgeCreator() {
        return secondBridgeCreator;
    }

    public AttendedTransferEvent setSecondBridgeCreator(String secondBridgeCreator) {
        this.secondBridgeCreator = secondBridgeCreator;
        return this;
    }

    /**
     * Name of the second bridge of the transferer, {@code <unknown>} when not set.
     */
    public String getSecondBridgeName() {
        return secondBridgeName;
    }

    public AttendedTransferEvent setSecondBridgeName(String secondBridgeName) {
        this.secondBridgeName = secondBridgeName;
        return this;
    }

    /**
     * Number of channels in the second bridge of the transferer.
     */
    public Integer getSecondBridgeNumChannels() {
        return secondBridgeNumChannels;
    }

    public AttendedTransferEvent setSecondBridgeNumChannels(Integer secondBridgeNumChannels) {
        this.secondBridgeNumChannels = secondBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the second bridge of the transferer: {@code none}, {@code talker}, {@code single} or
     * {@code sfu}.
     */
    public String getSecondBridgeVideoSourceMode() {
        return secondBridgeVideoSourceMode;
    }

    public AttendedTransferEvent setSecondBridgeVideoSourceMode(String secondBridgeVideoSourceMode) {
        this.secondBridgeVideoSourceMode = secondBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the second bridge of the transferer, present in a video mode
     * with a source.
     */
    public String getSecondBridgeVideoSource() {
        return secondBridgeVideoSource;
    }

    public AttendedTransferEvent setSecondBridgeVideoSource(String secondBridgeVideoSource) {
        this.secondBridgeVideoSource = secondBridgeVideoSource;
        return this;
    }

    /**
     * Indicates the method by which the attended transfer completed.
     */
    public DestinationType getDestinationType() {
        return destinationType;
    }

    public AttendedTransferEvent setDestinationType(DestinationType destinationType) {
        this.destinationType = destinationType;
        return this;
    }

    /**
     * Unique id of the destination bridge.
     */
    public String getDestBridgeUniqueId() {
        return destBridgeUniqueId;
    }

    public AttendedTransferEvent setDestBridgeUniqueId(String destBridgeUniqueId) {
        this.destBridgeUniqueId = destBridgeUniqueId;
        return this;
    }

    /**
     * Type of the destination bridge, e.g. {@code basic}.
     */
    public String getDestBridgeType() {
        return destBridgeType;
    }

    public AttendedTransferEvent setDestBridgeType(String destBridgeType) {
        this.destBridgeType = destBridgeType;
        return this;
    }

    /**
     * Technology of the destination bridge, e.g. {@code simple_bridge}.
     */
    public String getDestBridgeTechnology() {
        return destBridgeTechnology;
    }

    public AttendedTransferEvent setDestBridgeTechnology(String destBridgeTechnology) {
        this.destBridgeTechnology = destBridgeTechnology;
        return this;
    }

    /**
     * Creator of the destination bridge, {@code <unknown>} when not set.
     */
    public String getDestBridgeCreator() {
        return destBridgeCreator;
    }

    public AttendedTransferEvent setDestBridgeCreator(String destBridgeCreator) {
        this.destBridgeCreator = destBridgeCreator;
        return this;
    }

    /**
     * Name of the destination bridge, {@code <unknown>} when not set.
     */
    public String getDestBridgeName() {
        return destBridgeName;
    }

    public AttendedTransferEvent setDestBridgeName(String destBridgeName) {
        this.destBridgeName = destBridgeName;
        return this;
    }

    /**
     * Number of channels in the destination bridge.
     */
    public Integer getDestBridgeNumChannels() {
        return destBridgeNumChannels;
    }

    public AttendedTransferEvent setDestBridgeNumChannels(Integer destBridgeNumChannels) {
        this.destBridgeNumChannels = destBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the destination bridge: {@code none}, {@code talker}, {@code single} or {@code sfu}.
     */
    public String getDestBridgeVideoSourceMode() {
        return destBridgeVideoSourceMode;
    }

    public AttendedTransferEvent setDestBridgeVideoSourceMode(String destBridgeVideoSourceMode) {
        this.destBridgeVideoSourceMode = destBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the destination bridge, present in a video mode with a
     * source.
     */
    public String getDestBridgeVideoSource() {
        return destBridgeVideoSource;
    }

    public AttendedTransferEvent setDestBridgeVideoSource(String destBridgeVideoSource) {
        this.destBridgeVideoSource = destBridgeVideoSource;
        return this;
    }

    /**
     * Indicates the application that is running when the transfer completes.
     */
    public String getDestinationApplication() {
        return destinationApplication;
    }

    public AttendedTransferEvent setDestinationApplication(String destinationApplication) {
        this.destinationApplication = destinationApplication;
        return this;
    }

    /**
     * Name of the first local channel (;1).
     */
    public String getLocalOneChannel() {
        return localOneChannel;
    }

    public AttendedTransferEvent setLocalOneChannel(String localOneChannel) {
        this.localOneChannel = localOneChannel;
        return this;
    }

    /**
     * State of the first local channel (;1).
     */
    public ChannelState getLocalOneChannelState() {
        return localOneChannelState;
    }

    public AttendedTransferEvent setLocalOneChannelState(ChannelState localOneChannelState) {
        this.localOneChannelState = localOneChannelState;
        return this;
    }

    /**
     * State of the first local channel (;1) as text, e.g. {@code Up}.
     */
    public String getLocalOneChannelStateDescription() {
        return localOneChannelStateDescription;
    }

    public AttendedTransferEvent setLocalOneChannelStateDescription(String localOneChannelStateDescription) {
        this.localOneChannelStateDescription = localOneChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneCallerIdNum() {
        return localOneCallerIdNum;
    }

    public AttendedTransferEvent setLocalOneCallerIdNum(String localOneCallerIdNum) {
        this.localOneCallerIdNum = localOneCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneCallerIdName() {
        return localOneCallerIdName;
    }

    public AttendedTransferEvent setLocalOneCallerIdName(String localOneCallerIdName) {
        this.localOneCallerIdName = localOneCallerIdName;
        return this;
    }

    /**
     * Connected line number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneConnectedLineNum() {
        return localOneConnectedLineNum;
    }

    public AttendedTransferEvent setLocalOneConnectedLineNum(String localOneConnectedLineNum) {
        this.localOneConnectedLineNum = localOneConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneConnectedLineName() {
        return localOneConnectedLineName;
    }

    public AttendedTransferEvent setLocalOneConnectedLineName(String localOneConnectedLineName) {
        this.localOneConnectedLineName = localOneConnectedLineName;
        return this;
    }

    /**
     * Language of the first local channel (;1).
     */
    public String getLocalOneLanguage() {
        return localOneLanguage;
    }

    public AttendedTransferEvent setLocalOneLanguage(String localOneLanguage) {
        this.localOneLanguage = localOneLanguage;
        return this;
    }

    /**
     * Account code of the first local channel (;1).
     */
    public String getLocalOneAccountCode() {
        return localOneAccountCode;
    }

    public AttendedTransferEvent setLocalOneAccountCode(String localOneAccountCode) {
        this.localOneAccountCode = localOneAccountCode;
        return this;
    }

    /**
     * Dialplan context of the first local channel (;1).
     */
    public String getLocalOneContext() {
        return localOneContext;
    }

    public AttendedTransferEvent setLocalOneContext(String localOneContext) {
        this.localOneContext = localOneContext;
        return this;
    }

    /**
     * Dialplan extension of the first local channel (;1).
     */
    public String getLocalOneExtension() {
        return localOneExtension;
    }

    public AttendedTransferEvent setLocalOneExtension(String localOneExtension) {
        this.localOneExtension = localOneExtension;
        return this;
    }

    /**
     * Dialplan priority of the first local channel (;1).
     */
    public Integer getLocalOnePriority() {
        return localOnePriority;
    }

    public AttendedTransferEvent setLocalOnePriority(Integer localOnePriority) {
        this.localOnePriority = localOnePriority;
        return this;
    }

    /**
     * Unique id of the first local channel (;1).
     */
    public String getLocalOneUniqueId() {
        return localOneUniqueId;
    }

    public AttendedTransferEvent setLocalOneUniqueId(String localOneUniqueId) {
        this.localOneUniqueId = localOneUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the first local channel (;1).
     */
    public String getLocalOneLinkedId() {
        return localOneLinkedId;
    }

    public AttendedTransferEvent setLocalOneLinkedId(String localOneLinkedId) {
        this.localOneLinkedId = localOneLinkedId;
        return this;
    }

    /**
     * Tenant id of the first local channel (;1), present when set.
     */
    public String getLocalOneTenantId() {
        return localOneTenantId;
    }

    public AttendedTransferEvent setLocalOneTenantId(String localOneTenantId) {
        this.localOneTenantId = localOneTenantId;
        return this;
    }

    /**
     * Variables of the first local channel (;1) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getLocalOneChannelVariables() {
        return localOneChannelVariables;
    }

    public AttendedTransferEvent setLocalOneChannelVariables(Map<String, String> localOneChannelVariables) {
        this.localOneChannelVariables = localOneChannelVariables;
        return this;
    }

    /**
     * Name of the second local channel (;2).
     */
    public String getLocalTwoChannel() {
        return localTwoChannel;
    }

    public AttendedTransferEvent setLocalTwoChannel(String localTwoChannel) {
        this.localTwoChannel = localTwoChannel;
        return this;
    }

    /**
     * State of the second local channel (;2).
     */
    public ChannelState getLocalTwoChannelState() {
        return localTwoChannelState;
    }

    public AttendedTransferEvent setLocalTwoChannelState(ChannelState localTwoChannelState) {
        this.localTwoChannelState = localTwoChannelState;
        return this;
    }

    /**
     * State of the second local channel (;2) as text, e.g. {@code Up}.
     */
    public String getLocalTwoChannelStateDescription() {
        return localTwoChannelStateDescription;
    }

    public AttendedTransferEvent setLocalTwoChannelStateDescription(String localTwoChannelStateDescription) {
        this.localTwoChannelStateDescription = localTwoChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoCallerIdNum() {
        return localTwoCallerIdNum;
    }

    public AttendedTransferEvent setLocalTwoCallerIdNum(String localTwoCallerIdNum) {
        this.localTwoCallerIdNum = localTwoCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoCallerIdName() {
        return localTwoCallerIdName;
    }

    public AttendedTransferEvent setLocalTwoCallerIdName(String localTwoCallerIdName) {
        this.localTwoCallerIdName = localTwoCallerIdName;
        return this;
    }

    /**
     * Connected line number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoConnectedLineNum() {
        return localTwoConnectedLineNum;
    }

    public AttendedTransferEvent setLocalTwoConnectedLineNum(String localTwoConnectedLineNum) {
        this.localTwoConnectedLineNum = localTwoConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoConnectedLineName() {
        return localTwoConnectedLineName;
    }

    public AttendedTransferEvent setLocalTwoConnectedLineName(String localTwoConnectedLineName) {
        this.localTwoConnectedLineName = localTwoConnectedLineName;
        return this;
    }

    /**
     * Language of the second local channel (;2).
     */
    public String getLocalTwoLanguage() {
        return localTwoLanguage;
    }

    public AttendedTransferEvent setLocalTwoLanguage(String localTwoLanguage) {
        this.localTwoLanguage = localTwoLanguage;
        return this;
    }

    /**
     * Account code of the second local channel (;2).
     */
    public String getLocalTwoAccountCode() {
        return localTwoAccountCode;
    }

    public AttendedTransferEvent setLocalTwoAccountCode(String localTwoAccountCode) {
        this.localTwoAccountCode = localTwoAccountCode;
        return this;
    }

    /**
     * Dialplan context of the second local channel (;2).
     */
    public String getLocalTwoContext() {
        return localTwoContext;
    }

    public AttendedTransferEvent setLocalTwoContext(String localTwoContext) {
        this.localTwoContext = localTwoContext;
        return this;
    }

    /**
     * Dialplan extension of the second local channel (;2).
     */
    public String getLocalTwoExtension() {
        return localTwoExtension;
    }

    public AttendedTransferEvent setLocalTwoExtension(String localTwoExtension) {
        this.localTwoExtension = localTwoExtension;
        return this;
    }

    /**
     * Dialplan priority of the second local channel (;2).
     */
    public Integer getLocalTwoPriority() {
        return localTwoPriority;
    }

    public AttendedTransferEvent setLocalTwoPriority(Integer localTwoPriority) {
        this.localTwoPriority = localTwoPriority;
        return this;
    }

    /**
     * Unique id of the second local channel (;2).
     */
    public String getLocalTwoUniqueId() {
        return localTwoUniqueId;
    }

    public AttendedTransferEvent setLocalTwoUniqueId(String localTwoUniqueId) {
        this.localTwoUniqueId = localTwoUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the second local channel (;2).
     */
    public String getLocalTwoLinkedId() {
        return localTwoLinkedId;
    }

    public AttendedTransferEvent setLocalTwoLinkedId(String localTwoLinkedId) {
        this.localTwoLinkedId = localTwoLinkedId;
        return this;
    }

    /**
     * Tenant id of the second local channel (;2), present when set.
     */
    public String getLocalTwoTenantId() {
        return localTwoTenantId;
    }

    public AttendedTransferEvent setLocalTwoTenantId(String localTwoTenantId) {
        this.localTwoTenantId = localTwoTenantId;
        return this;
    }

    /**
     * Variables of the second local channel (;2) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getLocalTwoChannelVariables() {
        return localTwoChannelVariables;
    }

    public AttendedTransferEvent setLocalTwoChannelVariables(Map<String, String> localTwoChannelVariables) {
        this.localTwoChannelVariables = localTwoChannelVariables;
        return this;
    }

    /**
     * The name of the surviving transferer channel when a transfer results in a threeway call.
     */
    public String getDestTransfererChannel() {
        return destTransfererChannel;
    }

    public AttendedTransferEvent setDestTransfererChannel(String destTransfererChannel) {
        this.destTransfererChannel = destTransfererChannel;
        return this;
    }

    /**
     * Name of the transferred channel.
     */
    public String getTransfereeChannel() {
        return transfereeChannel;
    }

    public AttendedTransferEvent setTransfereeChannel(String transfereeChannel) {
        this.transfereeChannel = transfereeChannel;
        return this;
    }

    /**
     * State of the transferred channel.
     */
    public ChannelState getTransfereeChannelState() {
        return transfereeChannelState;
    }

    public AttendedTransferEvent setTransfereeChannelState(ChannelState transfereeChannelState) {
        this.transfereeChannelState = transfereeChannelState;
        return this;
    }

    /**
     * State of the transferred channel as text, e.g. {@code Up}.
     */
    public String getTransfereeChannelStateDescription() {
        return transfereeChannelStateDescription;
    }

    public AttendedTransferEvent setTransfereeChannelStateDescription(String transfereeChannelStateDescription) {
        this.transfereeChannelStateDescription = transfereeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeCallerIdNum() {
        return transfereeCallerIdNum;
    }

    public AttendedTransferEvent setTransfereeCallerIdNum(String transfereeCallerIdNum) {
        this.transfereeCallerIdNum = transfereeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeCallerIdName() {
        return transfereeCallerIdName;
    }

    public AttendedTransferEvent setTransfereeCallerIdName(String transfereeCallerIdName) {
        this.transfereeCallerIdName = transfereeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeConnectedLineNum() {
        return transfereeConnectedLineNum;
    }

    public AttendedTransferEvent setTransfereeConnectedLineNum(String transfereeConnectedLineNum) {
        this.transfereeConnectedLineNum = transfereeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transferred channel, {@code <unknown>} when not set.
     */
    public String getTransfereeConnectedLineName() {
        return transfereeConnectedLineName;
    }

    public AttendedTransferEvent setTransfereeConnectedLineName(String transfereeConnectedLineName) {
        this.transfereeConnectedLineName = transfereeConnectedLineName;
        return this;
    }

    /**
     * Language of the transferred channel.
     */
    public String getTransfereeLanguage() {
        return transfereeLanguage;
    }

    public AttendedTransferEvent setTransfereeLanguage(String transfereeLanguage) {
        this.transfereeLanguage = transfereeLanguage;
        return this;
    }

    /**
     * Account code of the transferred channel.
     */
    public String getTransfereeAccountCode() {
        return transfereeAccountCode;
    }

    public AttendedTransferEvent setTransfereeAccountCode(String transfereeAccountCode) {
        this.transfereeAccountCode = transfereeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transferred channel.
     */
    public String getTransfereeContext() {
        return transfereeContext;
    }

    public AttendedTransferEvent setTransfereeContext(String transfereeContext) {
        this.transfereeContext = transfereeContext;
        return this;
    }

    /**
     * Dialplan extension of the transferred channel.
     */
    public String getTransfereeExtension() {
        return transfereeExtension;
    }

    public AttendedTransferEvent setTransfereeExtension(String transfereeExtension) {
        this.transfereeExtension = transfereeExtension;
        return this;
    }

    /**
     * Dialplan priority of the transferred channel.
     */
    public Integer getTransfereePriority() {
        return transfereePriority;
    }

    public AttendedTransferEvent setTransfereePriority(Integer transfereePriority) {
        this.transfereePriority = transfereePriority;
        return this;
    }

    /**
     * Unique id of the transferred channel.
     */
    public String getTransfereeUniqueId() {
        return transfereeUniqueId;
    }

    public AttendedTransferEvent setTransfereeUniqueId(String transfereeUniqueId) {
        this.transfereeUniqueId = transfereeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transferred channel.
     */
    public String getTransfereeLinkedId() {
        return transfereeLinkedId;
    }

    public AttendedTransferEvent setTransfereeLinkedId(String transfereeLinkedId) {
        this.transfereeLinkedId = transfereeLinkedId;
        return this;
    }

    /**
     * Tenant id of the transferred channel, present when set.
     */
    public String getTransfereeTenantId() {
        return transfereeTenantId;
    }

    public AttendedTransferEvent setTransfereeTenantId(String transfereeTenantId) {
        this.transfereeTenantId = transfereeTenantId;
        return this;
    }

    /**
     * Variables of the transferred channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getTransfereeChannelVariables() {
        return transfereeChannelVariables;
    }

    public AttendedTransferEvent setTransfereeChannelVariables(Map<String, String> transfereeChannelVariables) {
        this.transfereeChannelVariables = transfereeChannelVariables;
        return this;
    }

    /**
     * Name of the transfer target channel.
     */
    public String getTransferTargetChannel() {
        return transferTargetChannel;
    }

    public AttendedTransferEvent setTransferTargetChannel(String transferTargetChannel) {
        this.transferTargetChannel = transferTargetChannel;
        return this;
    }

    /**
     * State of the transfer target channel.
     */
    public ChannelState getTransferTargetChannelState() {
        return transferTargetChannelState;
    }

    public AttendedTransferEvent setTransferTargetChannelState(ChannelState transferTargetChannelState) {
        this.transferTargetChannelState = transferTargetChannelState;
        return this;
    }

    /**
     * State of the transfer target channel as text, e.g. {@code Up}.
     */
    public String getTransferTargetChannelStateDescription() {
        return transferTargetChannelStateDescription;
    }

    public AttendedTransferEvent setTransferTargetChannelStateDescription(String transferTargetChannelStateDescription) {
        this.transferTargetChannelStateDescription = transferTargetChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the transfer target channel, {@code <unknown>} when not set.
     */
    public String getTransferTargetCallerIdNum() {
        return transferTargetCallerIdNum;
    }

    public AttendedTransferEvent setTransferTargetCallerIdNum(String transferTargetCallerIdNum) {
        this.transferTargetCallerIdNum = transferTargetCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the transfer target channel, {@code <unknown>} when not set.
     */
    public String getTransferTargetCallerIdName() {
        return transferTargetCallerIdName;
    }

    public AttendedTransferEvent setTransferTargetCallerIdName(String transferTargetCallerIdName) {
        this.transferTargetCallerIdName = transferTargetCallerIdName;
        return this;
    }

    /**
     * Connected line number of the transfer target channel, {@code <unknown>} when not set.
     */
    public String getTransferTargetConnectedLineNum() {
        return transferTargetConnectedLineNum;
    }

    public AttendedTransferEvent setTransferTargetConnectedLineNum(String transferTargetConnectedLineNum) {
        this.transferTargetConnectedLineNum = transferTargetConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the transfer target channel, {@code <unknown>} when not set.
     */
    public String getTransferTargetConnectedLineName() {
        return transferTargetConnectedLineName;
    }

    public AttendedTransferEvent setTransferTargetConnectedLineName(String transferTargetConnectedLineName) {
        this.transferTargetConnectedLineName = transferTargetConnectedLineName;
        return this;
    }

    /**
     * Language of the transfer target channel.
     */
    public String getTransferTargetLanguage() {
        return transferTargetLanguage;
    }

    public AttendedTransferEvent setTransferTargetLanguage(String transferTargetLanguage) {
        this.transferTargetLanguage = transferTargetLanguage;
        return this;
    }

    /**
     * Account code of the transfer target channel.
     */
    public String getTransferTargetAccountCode() {
        return transferTargetAccountCode;
    }

    public AttendedTransferEvent setTransferTargetAccountCode(String transferTargetAccountCode) {
        this.transferTargetAccountCode = transferTargetAccountCode;
        return this;
    }

    /**
     * Dialplan context of the transfer target channel.
     */
    public String getTransferTargetContext() {
        return transferTargetContext;
    }

    public AttendedTransferEvent setTransferTargetContext(String transferTargetContext) {
        this.transferTargetContext = transferTargetContext;
        return this;
    }

    /**
     * Dialplan extension of the transfer target channel.
     */
    public String getTransferTargetExtension() {
        return transferTargetExtension;
    }

    public AttendedTransferEvent setTransferTargetExtension(String transferTargetExtension) {
        this.transferTargetExtension = transferTargetExtension;
        return this;
    }

    /**
     * Dialplan priority of the transfer target channel.
     */
    public Integer getTransferTargetPriority() {
        return transferTargetPriority;
    }

    public AttendedTransferEvent setTransferTargetPriority(Integer transferTargetPriority) {
        this.transferTargetPriority = transferTargetPriority;
        return this;
    }

    /**
     * Unique id of the transfer target channel.
     */
    public String getTransferTargetUniqueId() {
        return transferTargetUniqueId;
    }

    public AttendedTransferEvent setTransferTargetUniqueId(String transferTargetUniqueId) {
        this.transferTargetUniqueId = transferTargetUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the transfer target channel.
     */
    public String getTransferTargetLinkedId() {
        return transferTargetLinkedId;
    }

    public AttendedTransferEvent setTransferTargetLinkedId(String transferTargetLinkedId) {
        this.transferTargetLinkedId = transferTargetLinkedId;
        return this;
    }

    /**
     * Tenant id of the transfer target channel, present when set.
     */
    public String getTransferTargetTenantId() {
        return transferTargetTenantId;
    }

    public AttendedTransferEvent setTransferTargetTenantId(String transferTargetTenantId) {
        this.transferTargetTenantId = transferTargetTenantId;
        return this;
    }

    /**
     * Variables of the transfer target channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getTransferTargetChannelVariables() {
        return transferTargetChannelVariables;
    }

    public AttendedTransferEvent setTransferTargetChannelVariables(Map<String, String> transferTargetChannelVariables) {
        this.transferTargetChannelVariables = transferTargetChannelVariables;
        return this;
    }
}
