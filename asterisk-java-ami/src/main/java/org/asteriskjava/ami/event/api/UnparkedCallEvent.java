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
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.Map;

/**
 * Raised when a channel leaves a parking lot because it was retrieved from the parking lot and reconnected.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/UnParkedCall/">UnParkedCall</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/UnParkedCall/">UnParkedCall</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/UnParkedCall/">UnParkedCall</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/UnParkedCall/">UnParkedCall</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author enro
 * @author Sebastian Gutierrez
 * @since 1.0.0
 */
@AsteriskName("UnParkedCall")
public class UnparkedCallEvent extends ManagerEvent {
    private @Nullable String parkeeChannel;
    private @Nullable ChannelState parkeeChannelState;
    @AsteriskName("ParkeeChannelStateDesc")
    private @Nullable String parkeeChannelStateDescription;
    @AsteriskName("ParkeeCallerIDNum")
    private @Nullable String parkeeCallerIdNum;
    @AsteriskName("ParkeeCallerIDName")
    private @Nullable String parkeeCallerIdName;
    private @Nullable String parkeeConnectedLineNum;
    private @Nullable String parkeeConnectedLineName;
    private @Nullable String parkeeLanguage;
    private @Nullable String parkeeAccountCode;
    private @Nullable String parkeeContext;
    @AsteriskName("ParkeeExten")
    private @Nullable String parkeeExtension;
    private @Nullable Integer parkeePriority;
    @AsteriskName("ParkeeUniqueid")
    private @Nullable String parkeeUniqueId;
    @AsteriskName("ParkeeLinkedid")
    private @Nullable String parkeeLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("ParkeeTenantid")
    private @Nullable String parkeeTenantId;
    @AsteriskName("ParkeeChanVariable")
    private @Nullable Map<String, String> parkeeChannelVariables;
    private @Nullable String parkerChannel;
    private @Nullable ChannelState parkerChannelState;
    @AsteriskName("ParkerChannelStateDesc")
    private @Nullable String parkerChannelStateDescription;
    @AsteriskName("ParkerCallerIDNum")
    private @Nullable String parkerCallerIdNum;
    @AsteriskName("ParkerCallerIDName")
    private @Nullable String parkerCallerIdName;
    private @Nullable String parkerConnectedLineNum;
    private @Nullable String parkerConnectedLineName;
    private @Nullable String parkerLanguage;
    private @Nullable String parkerAccountCode;
    private @Nullable String parkerContext;
    @AsteriskName("ParkerExten")
    private @Nullable String parkerExtension;
    private @Nullable Integer parkerPriority;
    @AsteriskName("ParkerUniqueid")
    private @Nullable String parkerUniqueId;
    @AsteriskName("ParkerLinkedid")
    private @Nullable String parkerLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("ParkerTenantid")
    private @Nullable String parkerTenantId;
    @AsteriskName("ParkerChanVariable")
    private @Nullable Map<String, String> parkerChannelVariables;
    private @Nullable String parkerDialString;
    @AsteriskName("Parkinglot")
    private @Nullable String parkingLot;
    private @Nullable String parkingSpace;
    @AsteriskDuration
    private @Nullable Duration parkingTimeout;
    @AsteriskDuration
    private @Nullable Duration parkingDuration;
    private @Nullable String retrieverChannel;
    private @Nullable ChannelState retrieverChannelState;
    @AsteriskName("RetrieverChannelStateDesc")
    private @Nullable String retrieverChannelStateDescription;
    @AsteriskName("RetrieverCallerIDNum")
    private @Nullable String retrieverCallerIdNum;
    @AsteriskName("RetrieverCallerIDName")
    private @Nullable String retrieverCallerIdName;
    private @Nullable String retrieverConnectedLineNum;
    private @Nullable String retrieverConnectedLineName;
    private @Nullable String retrieverLanguage;
    private @Nullable String retrieverAccountCode;
    private @Nullable String retrieverContext;
    @AsteriskName("RetrieverExten")
    private @Nullable String retrieverExtension;
    private @Nullable Integer retrieverPriority;
    @AsteriskName("RetrieverUniqueid")
    private @Nullable String retrieverUniqueId;
    @AsteriskName("RetrieverLinkedid")
    private @Nullable String retrieverLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("RetrieverTenantid")
    private @Nullable String retrieverTenantId;
    @AsteriskName("RetrieverChanVariable")
    private @Nullable Map<String, String> retrieverChannelVariables;

    /**
     * Name of the parked channel.
     */
    public @Nullable String getParkeeChannel() {
        return parkeeChannel;
    }

    public UnparkedCallEvent setParkeeChannel(@Nullable String parkeeChannel) {
        this.parkeeChannel = parkeeChannel;
        return this;
    }

    /**
     * State of the parked channel.
     */
    public @Nullable ChannelState getParkeeChannelState() {
        return parkeeChannelState;
    }

    public UnparkedCallEvent setParkeeChannelState(@Nullable ChannelState parkeeChannelState) {
        this.parkeeChannelState = parkeeChannelState;
        return this;
    }

    /**
     * State of the parked channel as text, e.g. {@code Up}.
     */
    public @Nullable String getParkeeChannelStateDescription() {
        return parkeeChannelStateDescription;
    }

    public UnparkedCallEvent setParkeeChannelStateDescription(@Nullable String parkeeChannelStateDescription) {
        this.parkeeChannelStateDescription = parkeeChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the parked channel, {@code <unknown>} when not set.
     */
    public @Nullable String getParkeeCallerIdNum() {
        return parkeeCallerIdNum;
    }

    public UnparkedCallEvent setParkeeCallerIdNum(@Nullable String parkeeCallerIdNum) {
        this.parkeeCallerIdNum = parkeeCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the parked channel, {@code <unknown>} when not set.
     */
    public @Nullable String getParkeeCallerIdName() {
        return parkeeCallerIdName;
    }

    public UnparkedCallEvent setParkeeCallerIdName(@Nullable String parkeeCallerIdName) {
        this.parkeeCallerIdName = parkeeCallerIdName;
        return this;
    }

    /**
     * Connected line number of the parked channel, {@code <unknown>} when not set.
     */
    public @Nullable String getParkeeConnectedLineNum() {
        return parkeeConnectedLineNum;
    }

    public UnparkedCallEvent setParkeeConnectedLineNum(@Nullable String parkeeConnectedLineNum) {
        this.parkeeConnectedLineNum = parkeeConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the parked channel, {@code <unknown>} when not set.
     */
    public @Nullable String getParkeeConnectedLineName() {
        return parkeeConnectedLineName;
    }

    public UnparkedCallEvent setParkeeConnectedLineName(@Nullable String parkeeConnectedLineName) {
        this.parkeeConnectedLineName = parkeeConnectedLineName;
        return this;
    }

    /**
     * Language of the parked channel.
     */
    public @Nullable String getParkeeLanguage() {
        return parkeeLanguage;
    }

    public UnparkedCallEvent setParkeeLanguage(@Nullable String parkeeLanguage) {
        this.parkeeLanguage = parkeeLanguage;
        return this;
    }

    /**
     * Account code of the parked channel.
     */
    public @Nullable String getParkeeAccountCode() {
        return parkeeAccountCode;
    }

    public UnparkedCallEvent setParkeeAccountCode(@Nullable String parkeeAccountCode) {
        this.parkeeAccountCode = parkeeAccountCode;
        return this;
    }

    /**
     * Dialplan context of the parked channel.
     */
    public @Nullable String getParkeeContext() {
        return parkeeContext;
    }

    public UnparkedCallEvent setParkeeContext(@Nullable String parkeeContext) {
        this.parkeeContext = parkeeContext;
        return this;
    }

    /**
     * Dialplan extension of the parked channel.
     */
    public @Nullable String getParkeeExtension() {
        return parkeeExtension;
    }

    public UnparkedCallEvent setParkeeExtension(@Nullable String parkeeExtension) {
        this.parkeeExtension = parkeeExtension;
        return this;
    }

    /**
     * Dialplan priority of the parked channel.
     */
    public @Nullable Integer getParkeePriority() {
        return parkeePriority;
    }

    public UnparkedCallEvent setParkeePriority(@Nullable Integer parkeePriority) {
        this.parkeePriority = parkeePriority;
        return this;
    }

    /**
     * Unique id of the parked channel.
     */
    public @Nullable String getParkeeUniqueId() {
        return parkeeUniqueId;
    }

    public UnparkedCallEvent setParkeeUniqueId(@Nullable String parkeeUniqueId) {
        this.parkeeUniqueId = parkeeUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the parked channel.
     */
    public @Nullable String getParkeeLinkedId() {
        return parkeeLinkedId;
    }

    public UnparkedCallEvent setParkeeLinkedId(@Nullable String parkeeLinkedId) {
        this.parkeeLinkedId = parkeeLinkedId;
        return this;
    }

    /**
     * Tenant id of the parked channel, present when set.
     */
    public @Nullable String getParkeeTenantId() {
        return parkeeTenantId;
    }

    public UnparkedCallEvent setParkeeTenantId(@Nullable String parkeeTenantId) {
        this.parkeeTenantId = parkeeTenantId;
        return this;
    }

    /**
     * Variables of the parked channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getParkeeChannelVariables() {
        return parkeeChannelVariables;
    }

    public UnparkedCallEvent setParkeeChannelVariables(@Nullable Map<String, String> parkeeChannelVariables) {
        this.parkeeChannelVariables = parkeeChannelVariables;
        return this;
    }

    /**
     * Name of the channel that parked the call.
     */
    public @Nullable String getParkerChannel() {
        return parkerChannel;
    }

    public UnparkedCallEvent setParkerChannel(@Nullable String parkerChannel) {
        this.parkerChannel = parkerChannel;
        return this;
    }

    /**
     * State of the channel that parked the call.
     */
    public @Nullable ChannelState getParkerChannelState() {
        return parkerChannelState;
    }

    public UnparkedCallEvent setParkerChannelState(@Nullable ChannelState parkerChannelState) {
        this.parkerChannelState = parkerChannelState;
        return this;
    }

    /**
     * State of the channel that parked the call as text, e.g. {@code Up}.
     */
    public @Nullable String getParkerChannelStateDescription() {
        return parkerChannelStateDescription;
    }

    public UnparkedCallEvent setParkerChannelStateDescription(@Nullable String parkerChannelStateDescription) {
        this.parkerChannelStateDescription = parkerChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that parked the call, {@code <unknown>} when not set.
     */
    public @Nullable String getParkerCallerIdNum() {
        return parkerCallerIdNum;
    }

    public UnparkedCallEvent setParkerCallerIdNum(@Nullable String parkerCallerIdNum) {
        this.parkerCallerIdNum = parkerCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that parked the call, {@code <unknown>} when not set.
     */
    public @Nullable String getParkerCallerIdName() {
        return parkerCallerIdName;
    }

    public UnparkedCallEvent setParkerCallerIdName(@Nullable String parkerCallerIdName) {
        this.parkerCallerIdName = parkerCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that parked the call, {@code <unknown>} when not set.
     */
    public @Nullable String getParkerConnectedLineNum() {
        return parkerConnectedLineNum;
    }

    public UnparkedCallEvent setParkerConnectedLineNum(@Nullable String parkerConnectedLineNum) {
        this.parkerConnectedLineNum = parkerConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that parked the call, {@code <unknown>} when not set.
     */
    public @Nullable String getParkerConnectedLineName() {
        return parkerConnectedLineName;
    }

    public UnparkedCallEvent setParkerConnectedLineName(@Nullable String parkerConnectedLineName) {
        this.parkerConnectedLineName = parkerConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that parked the call.
     */
    public @Nullable String getParkerLanguage() {
        return parkerLanguage;
    }

    public UnparkedCallEvent setParkerLanguage(@Nullable String parkerLanguage) {
        this.parkerLanguage = parkerLanguage;
        return this;
    }

    /**
     * Account code of the channel that parked the call.
     */
    public @Nullable String getParkerAccountCode() {
        return parkerAccountCode;
    }

    public UnparkedCallEvent setParkerAccountCode(@Nullable String parkerAccountCode) {
        this.parkerAccountCode = parkerAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that parked the call.
     */
    public @Nullable String getParkerContext() {
        return parkerContext;
    }

    public UnparkedCallEvent setParkerContext(@Nullable String parkerContext) {
        this.parkerContext = parkerContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that parked the call.
     */
    public @Nullable String getParkerExtension() {
        return parkerExtension;
    }

    public UnparkedCallEvent setParkerExtension(@Nullable String parkerExtension) {
        this.parkerExtension = parkerExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that parked the call.
     */
    public @Nullable Integer getParkerPriority() {
        return parkerPriority;
    }

    public UnparkedCallEvent setParkerPriority(@Nullable Integer parkerPriority) {
        this.parkerPriority = parkerPriority;
        return this;
    }

    /**
     * Unique id of the channel that parked the call.
     */
    public @Nullable String getParkerUniqueId() {
        return parkerUniqueId;
    }

    public UnparkedCallEvent setParkerUniqueId(@Nullable String parkerUniqueId) {
        this.parkerUniqueId = parkerUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that parked the call.
     */
    public @Nullable String getParkerLinkedId() {
        return parkerLinkedId;
    }

    public UnparkedCallEvent setParkerLinkedId(@Nullable String parkerLinkedId) {
        this.parkerLinkedId = parkerLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that parked the call, present when set.
     */
    public @Nullable String getParkerTenantId() {
        return parkerTenantId;
    }

    public UnparkedCallEvent setParkerTenantId(@Nullable String parkerTenantId) {
        this.parkerTenantId = parkerTenantId;
        return this;
    }

    /**
     * Variables of the channel that parked the call listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getParkerChannelVariables() {
        return parkerChannelVariables;
    }

    public UnparkedCallEvent setParkerChannelVariables(@Nullable Map<String, String> parkerChannelVariables) {
        this.parkerChannelVariables = parkerChannelVariables;
        return this;
    }

    /**
     * Dial String that can be used to call back the parker on ParkingTimeout.
     */
    public @Nullable String getParkerDialString() {
        return parkerDialString;
    }

    public UnparkedCallEvent setParkerDialString(@Nullable String parkerDialString) {
        this.parkerDialString = parkerDialString;
        return this;
    }

    /**
     * Name of the parking lot that the parkee is parked in.
     */
    public @Nullable String getParkingLot() {
        return parkingLot;
    }

    public UnparkedCallEvent setParkingLot(@Nullable String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    /**
     * Parking Space that the parkee is parked in.
     */
    public @Nullable String getParkingSpace() {
        return parkingSpace;
    }

    public UnparkedCallEvent setParkingSpace(@Nullable String parkingSpace) {
        this.parkingSpace = parkingSpace;
        return this;
    }

    /**
     * Time remaining until the parkee is forcefully removed from parking in seconds.
     */
    public @Nullable Duration getParkingTimeout() {
        return parkingTimeout;
    }

    public UnparkedCallEvent setParkingTimeout(@Nullable Duration parkingTimeout) {
        this.parkingTimeout = parkingTimeout;
        return this;
    }

    /**
     * Time the parkee has been in the parking bridge (in seconds).
     */
    public @Nullable Duration getParkingDuration() {
        return parkingDuration;
    }

    public UnparkedCallEvent setParkingDuration(@Nullable Duration parkingDuration) {
        this.parkingDuration = parkingDuration;
        return this;
    }

    /**
     * Name of the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverChannel() {
        return retrieverChannel;
    }

    public UnparkedCallEvent setRetrieverChannel(@Nullable String retrieverChannel) {
        this.retrieverChannel = retrieverChannel;
        return this;
    }

    /**
     * State of the channel that retrieved the parked call.
     */
    public @Nullable ChannelState getRetrieverChannelState() {
        return retrieverChannelState;
    }

    public UnparkedCallEvent setRetrieverChannelState(@Nullable ChannelState retrieverChannelState) {
        this.retrieverChannelState = retrieverChannelState;
        return this;
    }

    /**
     * State of the channel that retrieved the parked call as text, e.g. {@code Up}.
     */
    public @Nullable String getRetrieverChannelStateDescription() {
        return retrieverChannelStateDescription;
    }

    public UnparkedCallEvent setRetrieverChannelStateDescription(@Nullable String retrieverChannelStateDescription) {
        this.retrieverChannelStateDescription = retrieverChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that retrieved the parked call, {@code <unknown>} when not set.
     */
    public @Nullable String getRetrieverCallerIdNum() {
        return retrieverCallerIdNum;
    }

    public UnparkedCallEvent setRetrieverCallerIdNum(@Nullable String retrieverCallerIdNum) {
        this.retrieverCallerIdNum = retrieverCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that retrieved the parked call, {@code <unknown>} when not set.
     */
    public @Nullable String getRetrieverCallerIdName() {
        return retrieverCallerIdName;
    }

    public UnparkedCallEvent setRetrieverCallerIdName(@Nullable String retrieverCallerIdName) {
        this.retrieverCallerIdName = retrieverCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that retrieved the parked call, {@code <unknown>} when not set.
     */
    public @Nullable String getRetrieverConnectedLineNum() {
        return retrieverConnectedLineNum;
    }

    public UnparkedCallEvent setRetrieverConnectedLineNum(@Nullable String retrieverConnectedLineNum) {
        this.retrieverConnectedLineNum = retrieverConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that retrieved the parked call, {@code <unknown>} when not set.
     */
    public @Nullable String getRetrieverConnectedLineName() {
        return retrieverConnectedLineName;
    }

    public UnparkedCallEvent setRetrieverConnectedLineName(@Nullable String retrieverConnectedLineName) {
        this.retrieverConnectedLineName = retrieverConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverLanguage() {
        return retrieverLanguage;
    }

    public UnparkedCallEvent setRetrieverLanguage(@Nullable String retrieverLanguage) {
        this.retrieverLanguage = retrieverLanguage;
        return this;
    }

    /**
     * Account code of the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverAccountCode() {
        return retrieverAccountCode;
    }

    public UnparkedCallEvent setRetrieverAccountCode(@Nullable String retrieverAccountCode) {
        this.retrieverAccountCode = retrieverAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverContext() {
        return retrieverContext;
    }

    public UnparkedCallEvent setRetrieverContext(@Nullable String retrieverContext) {
        this.retrieverContext = retrieverContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverExtension() {
        return retrieverExtension;
    }

    public UnparkedCallEvent setRetrieverExtension(@Nullable String retrieverExtension) {
        this.retrieverExtension = retrieverExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that retrieved the parked call.
     */
    public @Nullable Integer getRetrieverPriority() {
        return retrieverPriority;
    }

    public UnparkedCallEvent setRetrieverPriority(@Nullable Integer retrieverPriority) {
        this.retrieverPriority = retrieverPriority;
        return this;
    }

    /**
     * Unique id of the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverUniqueId() {
        return retrieverUniqueId;
    }

    public UnparkedCallEvent setRetrieverUniqueId(@Nullable String retrieverUniqueId) {
        this.retrieverUniqueId = retrieverUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that retrieved the parked call.
     */
    public @Nullable String getRetrieverLinkedId() {
        return retrieverLinkedId;
    }

    public UnparkedCallEvent setRetrieverLinkedId(@Nullable String retrieverLinkedId) {
        this.retrieverLinkedId = retrieverLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that retrieved the parked call, present when set.
     */
    public @Nullable String getRetrieverTenantId() {
        return retrieverTenantId;
    }

    public UnparkedCallEvent setRetrieverTenantId(@Nullable String retrieverTenantId) {
        this.retrieverTenantId = retrieverTenantId;
        return this;
    }

    /**
     * Variables of the channel that retrieved the parked call listed in {@code channelvars} of {@code manager.conf}, by
     * name.
     */
    public @Nullable Map<String, String> getRetrieverChannelVariables() {
        return retrieverChannelVariables;
    }

    public UnparkedCallEvent setRetrieverChannelVariables(@Nullable Map<String, String> retrieverChannelVariables) {
        this.retrieverChannelVariables = retrieverChannelVariables;
        return this;
    }
}
