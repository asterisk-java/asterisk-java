/*
 * Copyright 2004-2023 Asterisk Java contributors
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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.ParkedCallsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ChannelState;

import java.time.Duration;

/**
 * Event {@code ParkedCall}, sent in response to {@link ParkedCallsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class ParkedCallEvent extends ResponseEvent {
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
    private String parkerDialString;
    @AsteriskName("Parkinglot")
    private String parkingLot;
    private String parkingSpace;
    @AsteriskDuration
    private Duration parkingTimeout;
    @AsteriskDuration
    private Duration parkingDuration;

    public String getParkeeChannel() {
        return parkeeChannel;
    }

    public ParkedCallEvent setParkeeChannel(String parkeeChannel) {
        this.parkeeChannel = parkeeChannel;
        return this;
    }

    /**
     * A numeric code for the channel's current state, related to ParkeeChannelStateDesc.
     */
    public ChannelState getParkeeChannelState() {
        return parkeeChannelState;
    }

    public ParkedCallEvent setParkeeChannelState(ChannelState parkeeChannelState) {
        this.parkeeChannelState = parkeeChannelState;
        return this;
    }

    public String getParkeeChannelStateDescription() {
        return parkeeChannelStateDescription;
    }

    public ParkedCallEvent setParkeeChannelStateDescription(String parkeeChannelStateDescription) {
        this.parkeeChannelStateDescription = parkeeChannelStateDescription;
        return this;
    }

    public String getParkeeCallerIdNum() {
        return parkeeCallerIdNum;
    }

    public ParkedCallEvent setParkeeCallerIdNum(String parkeeCallerIdNum) {
        this.parkeeCallerIdNum = parkeeCallerIdNum;
        return this;
    }

    public String getParkeeCallerIdName() {
        return parkeeCallerIdName;
    }

    public ParkedCallEvent setParkeeCallerIdName(String parkeeCallerIdName) {
        this.parkeeCallerIdName = parkeeCallerIdName;
        return this;
    }

    public String getParkeeConnectedLineNum() {
        return parkeeConnectedLineNum;
    }

    public ParkedCallEvent setParkeeConnectedLineNum(String parkeeConnectedLineNum) {
        this.parkeeConnectedLineNum = parkeeConnectedLineNum;
        return this;
    }

    public String getParkeeConnectedLineName() {
        return parkeeConnectedLineName;
    }

    public ParkedCallEvent setParkeeConnectedLineName(String parkeeConnectedLineName) {
        this.parkeeConnectedLineName = parkeeConnectedLineName;
        return this;
    }

    public String getParkeeLanguage() {
        return parkeeLanguage;
    }

    public ParkedCallEvent setParkeeLanguage(String parkeeLanguage) {
        this.parkeeLanguage = parkeeLanguage;
        return this;
    }

    public String getParkeeAccountCode() {
        return parkeeAccountCode;
    }

    public ParkedCallEvent setParkeeAccountCode(String parkeeAccountCode) {
        this.parkeeAccountCode = parkeeAccountCode;
        return this;
    }

    public String getParkeeContext() {
        return parkeeContext;
    }

    public ParkedCallEvent setParkeeContext(String parkeeContext) {
        this.parkeeContext = parkeeContext;
        return this;
    }

    public String getParkeeExtension() {
        return parkeeExtension;
    }

    public ParkedCallEvent setParkeeExtension(String parkeeExtension) {
        this.parkeeExtension = parkeeExtension;
        return this;
    }

    public Integer getParkeePriority() {
        return parkeePriority;
    }

    public ParkedCallEvent setParkeePriority(Integer parkeePriority) {
        this.parkeePriority = parkeePriority;
        return this;
    }

    public String getParkeeUniqueId() {
        return parkeeUniqueId;
    }

    public ParkedCallEvent setParkeeUniqueId(String parkeeUniqueId) {
        this.parkeeUniqueId = parkeeUniqueId;
        return this;
    }

    /**
     * Uniqueid of the oldest channel associated with this channel.
     */
    public String getParkeeLinkedId() {
        return parkeeLinkedId;
    }

    public ParkedCallEvent setParkeeLinkedId(String parkeeLinkedId) {
        this.parkeeLinkedId = parkeeLinkedId;
        return this;
    }

    /**
     * Dial String that can be used to call back the parker on ParkingTimeout.
     */
    public String getParkerDialString() {
        return parkerDialString;
    }

    public ParkedCallEvent setParkerDialString(String parkerDialString) {
        this.parkerDialString = parkerDialString;
        return this;
    }

    /**
     * Name of the parking lot that the parkee is parked in.
     */
    public String getParkingLot() {
        return parkingLot;
    }

    public ParkedCallEvent setParkingLot(String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    /**
     * Parking Space that the parkee is parked in.
     */
    public String getParkingSpace() {
        return parkingSpace;
    }

    public ParkedCallEvent setParkingSpace(String parkingSpace) {
        this.parkingSpace = parkingSpace;
        return this;
    }

    /**
     * Time remaining until the parkee is forcefully removed from parking in seconds.
     */
    public Duration getParkingTimeout() {
        return parkingTimeout;
    }

    public ParkedCallEvent setParkingTimeout(Duration parkingTimeout) {
        this.parkingTimeout = parkingTimeout;
        return this;
    }

    /**
     * Time the parkee has been in the parking bridge (in seconds).
     */
    public Duration getParkingDuration() {
        return parkingDuration;
    }

    public ParkedCallEvent setParkingDuration(Duration parkingDuration) {
        this.parkingDuration = parkingDuration;
        return this;
    }
}
