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

import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.annotation.Since;

import java.time.Duration;
import java.util.Map;

/**
 * Raised when a channel leaves a parking lot due to reaching the time limit of being parked.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ParkedCallTimeOut/">ParkedCallTimeOut</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ParkedCallTimeOut/">ParkedCallTimeOut</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ParkedCallTimeOut/">ParkedCallTimeOut</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ParkedCallTimeOut/">ParkedCallTimeOut</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author enro
 * @author Sebastian Gutierrez
 * @since 1.0.0
 */
public class ParkedCallTimeOutEvent extends ManagerEvent {
    private String parkeeChannel;
    private ChannelState parkeeChannelState;
    @AsteriskName("ParkeeChannelStateDesc")
    private String parkeeChannelStateDescription;
    @AsteriskName("ParkeeCallerIDNum")
    private String parkeeCallerIdNum;
    @AsteriskName("ParkeeCallerIDName")
    private String parkeeCallerIdName;
    private String parkeeConnectedLineNum;
    private String parkeeConnectedLineName;
    private String parkeeLanguage;
    private String parkeeAccountCode;
    private String parkeeContext;
    @AsteriskName("ParkeeExten")
    private String parkeeExtension;
    private Integer parkeePriority;
    @AsteriskName("ParkeeUniqueid")
    private String parkeeUniqueId;
    @AsteriskName("ParkeeLinkedid")
    private String parkeeLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("ParkeeTenantid")
    private String parkeeTenantId;
    @AsteriskName("ParkeeChanVariable")
    private Map<String, String> parkeeChannelVariables;
    private String parkerChannel;
    private ChannelState parkerChannelState;
    @AsteriskName("ParkerChannelStateDesc")
    private String parkerChannelStateDescription;
    @AsteriskName("ParkerCallerIDNum")
    private String parkerCallerIdNum;
    @AsteriskName("ParkerCallerIDName")
    private String parkerCallerIdName;
    private String parkerConnectedLineNum;
    private String parkerConnectedLineName;
    private String parkerLanguage;
    private String parkerAccountCode;
    private String parkerContext;
    @AsteriskName("ParkerExten")
    private String parkerExtension;
    private Integer parkerPriority;
    @AsteriskName("ParkerUniqueid")
    private String parkerUniqueId;
    @AsteriskName("ParkerLinkedid")
    private String parkerLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("ParkerTenantid")
    private String parkerTenantId;
    @AsteriskName("ParkerChanVariable")
    private Map<String, String> parkerChannelVariables;
    private String parkerDialString;
    @AsteriskName("Parkinglot")
    private String parkingLot;
    private String parkingSpace;
    @AsteriskDuration
    private Duration parkingTimeout;
    @AsteriskDuration
    private Duration parkingDuration;

    /**
     * Name of the parked channel.
     */
    public String getParkeeChannel() {
        return parkeeChannel;
    }

    public ParkedCallTimeOutEvent setParkeeChannel(String parkeeChannel) {
        this.parkeeChannel = parkeeChannel;
        return this;
    }

    /**
     * State of the parked channel.
     */
    public ChannelState getParkeeChannelState() {
        return parkeeChannelState;
    }

    public ParkedCallTimeOutEvent setParkeeChannelState(ChannelState parkeeChannelState) {
        this.parkeeChannelState = parkeeChannelState;
        return this;
    }

    /**
     * State of the parked channel as text, e.g. {@code Up}.
     */
    public String getParkeeChannelStateDescription() {
        return parkeeChannelStateDescription;
    }

    public ParkedCallTimeOutEvent setParkeeChannelStateDescription(String parkeeChannelStateDescription) {
        this.parkeeChannelStateDescription = parkeeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the parked channel, {@code <unknown>} when not set.
     */
    public String getParkeeCallerIdNum() {
        return parkeeCallerIdNum;
    }

    public ParkedCallTimeOutEvent setParkeeCallerIdNum(String parkeeCallerIdNum) {
        this.parkeeCallerIdNum = parkeeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the parked channel, {@code <unknown>} when not set.
     */
    public String getParkeeCallerIdName() {
        return parkeeCallerIdName;
    }

    public ParkedCallTimeOutEvent setParkeeCallerIdName(String parkeeCallerIdName) {
        this.parkeeCallerIdName = parkeeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the parked channel, {@code <unknown>} when not set.
     */
    public String getParkeeConnectedLineNum() {
        return parkeeConnectedLineNum;
    }

    public ParkedCallTimeOutEvent setParkeeConnectedLineNum(String parkeeConnectedLineNum) {
        this.parkeeConnectedLineNum = parkeeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the parked channel, {@code <unknown>} when not set.
     */
    public String getParkeeConnectedLineName() {
        return parkeeConnectedLineName;
    }

    public ParkedCallTimeOutEvent setParkeeConnectedLineName(String parkeeConnectedLineName) {
        this.parkeeConnectedLineName = parkeeConnectedLineName;
        return this;
    }

    /**
     * Language of the parked channel.
     */
    public String getParkeeLanguage() {
        return parkeeLanguage;
    }

    public ParkedCallTimeOutEvent setParkeeLanguage(String parkeeLanguage) {
        this.parkeeLanguage = parkeeLanguage;
        return this;
    }

    /**
     * Account code of the parked channel.
     */
    public String getParkeeAccountCode() {
        return parkeeAccountCode;
    }

    public ParkedCallTimeOutEvent setParkeeAccountCode(String parkeeAccountCode) {
        this.parkeeAccountCode = parkeeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the parked channel.
     */
    public String getParkeeContext() {
        return parkeeContext;
    }

    public ParkedCallTimeOutEvent setParkeeContext(String parkeeContext) {
        this.parkeeContext = parkeeContext;
        return this;
    }

    /**
     * Dialplan extension of the parked channel.
     */
    public String getParkeeExtension() {
        return parkeeExtension;
    }

    public ParkedCallTimeOutEvent setParkeeExtension(String parkeeExtension) {
        this.parkeeExtension = parkeeExtension;
        return this;
    }

    /**
     * Dialplan priority of the parked channel.
     */
    public Integer getParkeePriority() {
        return parkeePriority;
    }

    public ParkedCallTimeOutEvent setParkeePriority(Integer parkeePriority) {
        this.parkeePriority = parkeePriority;
        return this;
    }

    /**
     * Unique id of the parked channel.
     */
    public String getParkeeUniqueId() {
        return parkeeUniqueId;
    }

    public ParkedCallTimeOutEvent setParkeeUniqueId(String parkeeUniqueId) {
        this.parkeeUniqueId = parkeeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the parked channel.
     */
    public String getParkeeLinkedId() {
        return parkeeLinkedId;
    }

    public ParkedCallTimeOutEvent setParkeeLinkedId(String parkeeLinkedId) {
        this.parkeeLinkedId = parkeeLinkedId;
        return this;
    }

    /**
     * Tenant id of the parked channel, present when set.
     */
    public String getParkeeTenantId() {
        return parkeeTenantId;
    }

    public ParkedCallTimeOutEvent setParkeeTenantId(String parkeeTenantId) {
        this.parkeeTenantId = parkeeTenantId;
        return this;
    }

    /**
     * Variables of the parked channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getParkeeChannelVariables() {
        return parkeeChannelVariables;
    }

    public ParkedCallTimeOutEvent setParkeeChannelVariables(Map<String, String> parkeeChannelVariables) {
        this.parkeeChannelVariables = parkeeChannelVariables;
        return this;
    }

    /**
     * Name of the channel that parked the call.
     */
    public String getParkerChannel() {
        return parkerChannel;
    }

    public ParkedCallTimeOutEvent setParkerChannel(String parkerChannel) {
        this.parkerChannel = parkerChannel;
        return this;
    }

    /**
     * State of the channel that parked the call.
     */
    public ChannelState getParkerChannelState() {
        return parkerChannelState;
    }

    public ParkedCallTimeOutEvent setParkerChannelState(ChannelState parkerChannelState) {
        this.parkerChannelState = parkerChannelState;
        return this;
    }

    /**
     * State of the channel that parked the call as text, e.g. {@code Up}.
     */
    public String getParkerChannelStateDescription() {
        return parkerChannelStateDescription;
    }

    public ParkedCallTimeOutEvent setParkerChannelStateDescription(String parkerChannelStateDescription) {
        this.parkerChannelStateDescription = parkerChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that parked the call, {@code <unknown>} when not set.
     */
    public String getParkerCallerIdNum() {
        return parkerCallerIdNum;
    }

    public ParkedCallTimeOutEvent setParkerCallerIdNum(String parkerCallerIdNum) {
        this.parkerCallerIdNum = parkerCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that parked the call, {@code <unknown>} when not set.
     */
    public String getParkerCallerIdName() {
        return parkerCallerIdName;
    }

    public ParkedCallTimeOutEvent setParkerCallerIdName(String parkerCallerIdName) {
        this.parkerCallerIdName = parkerCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that parked the call, {@code <unknown>} when not set.
     */
    public String getParkerConnectedLineNum() {
        return parkerConnectedLineNum;
    }

    public ParkedCallTimeOutEvent setParkerConnectedLineNum(String parkerConnectedLineNum) {
        this.parkerConnectedLineNum = parkerConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that parked the call, {@code <unknown>} when not set.
     */
    public String getParkerConnectedLineName() {
        return parkerConnectedLineName;
    }

    public ParkedCallTimeOutEvent setParkerConnectedLineName(String parkerConnectedLineName) {
        this.parkerConnectedLineName = parkerConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that parked the call.
     */
    public String getParkerLanguage() {
        return parkerLanguage;
    }

    public ParkedCallTimeOutEvent setParkerLanguage(String parkerLanguage) {
        this.parkerLanguage = parkerLanguage;
        return this;
    }

    /**
     * Account code of the channel that parked the call.
     */
    public String getParkerAccountCode() {
        return parkerAccountCode;
    }

    public ParkedCallTimeOutEvent setParkerAccountCode(String parkerAccountCode) {
        this.parkerAccountCode = parkerAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that parked the call.
     */
    public String getParkerContext() {
        return parkerContext;
    }

    public ParkedCallTimeOutEvent setParkerContext(String parkerContext) {
        this.parkerContext = parkerContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that parked the call.
     */
    public String getParkerExtension() {
        return parkerExtension;
    }

    public ParkedCallTimeOutEvent setParkerExtension(String parkerExtension) {
        this.parkerExtension = parkerExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that parked the call.
     */
    public Integer getParkerPriority() {
        return parkerPriority;
    }

    public ParkedCallTimeOutEvent setParkerPriority(Integer parkerPriority) {
        this.parkerPriority = parkerPriority;
        return this;
    }

    /**
     * Unique id of the channel that parked the call.
     */
    public String getParkerUniqueId() {
        return parkerUniqueId;
    }

    public ParkedCallTimeOutEvent setParkerUniqueId(String parkerUniqueId) {
        this.parkerUniqueId = parkerUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that parked the call.
     */
    public String getParkerLinkedId() {
        return parkerLinkedId;
    }

    public ParkedCallTimeOutEvent setParkerLinkedId(String parkerLinkedId) {
        this.parkerLinkedId = parkerLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that parked the call, present when set.
     */
    public String getParkerTenantId() {
        return parkerTenantId;
    }

    public ParkedCallTimeOutEvent setParkerTenantId(String parkerTenantId) {
        this.parkerTenantId = parkerTenantId;
        return this;
    }

    /**
     * Variables of the channel that parked the call listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getParkerChannelVariables() {
        return parkerChannelVariables;
    }

    public ParkedCallTimeOutEvent setParkerChannelVariables(Map<String, String> parkerChannelVariables) {
        this.parkerChannelVariables = parkerChannelVariables;
        return this;
    }

    /**
     * Dial String that can be used to call back the parker on ParkingTimeout.
     */
    public String getParkerDialString() {
        return parkerDialString;
    }

    public ParkedCallTimeOutEvent setParkerDialString(String parkerDialString) {
        this.parkerDialString = parkerDialString;
        return this;
    }

    /**
     * Name of the parking lot that the parkee is parked in.
     */
    public String getParkingLot() {
        return parkingLot;
    }

    public ParkedCallTimeOutEvent setParkingLot(String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    /**
     * Parking Space that the parkee is parked in.
     */
    public String getParkingSpace() {
        return parkingSpace;
    }

    public ParkedCallTimeOutEvent setParkingSpace(String parkingSpace) {
        this.parkingSpace = parkingSpace;
        return this;
    }

    /**
     * Time remaining until the parkee is forcefully removed from parking in seconds.
     */
    public Duration getParkingTimeout() {
        return parkingTimeout;
    }

    public ParkedCallTimeOutEvent setParkingTimeout(Duration parkingTimeout) {
        this.parkingTimeout = parkingTimeout;
        return this;
    }

    /**
     * Time the parkee has been in the parking bridge (in seconds).
     */
    public Duration getParkingDuration() {
        return parkingDuration;
    }

    public ParkedCallTimeOutEvent setParkingDuration(Duration parkingDuration) {
        this.parkingDuration = parkingDuration;
        return this;
    }
}
