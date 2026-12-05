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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

import java.time.Duration;

import static java.time.temporal.ChronoUnit.MILLIS;

/**
 * Park a channel.
 * <p>
 * Park an arbitrary channel with optional arguments for specifying the parking lot used, how long the channel should
 * remain parked, and what dial string to use as the parker if the call times out.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Park/">Park</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Park/">Park</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Park/">Park</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Park/">Park</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class ParkAction extends AbstractManagerAction {
    private String channel;
    private String timeoutChannel;
    private String announceChannel;
    @AsteriskDuration(MILLIS)
    private Duration timeout;
    @AsteriskName("Parkinglot")
    private String parkingLot;
    @Since({"20.4.0", "22.0.0", "23.0.0", "24.0.0"})
    private String parkingSpace;

    @Override
    public String getAction() {
        return "Park";
    }

    @Override
    public ParkAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel name to park.
     */
    public ParkAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getTimeoutChannel() {
        return timeoutChannel;
    }

    /**
     * Channel name to use when constructing the dial string that will be dialed if the parked channel times out.
     */
    public ParkAction setTimeoutChannel(String timeoutChannel) {
        this.timeoutChannel = timeoutChannel;
        return this;
    }

    public String getAnnounceChannel() {
        return announceChannel;
    }

    /**
     * If specified, then this channel will receive an announcement when Channel is parked if AnnounceChannel is in a
     * state where it can receive announcements (Announc.
     */
    public ParkAction setAnnounceChannel(String announceChannel) {
        this.announceChannel = announceChannel;
        return this;
    }

    public Duration getTimeout() {
        return timeout;
    }

    /**
     * Overrides the timeout of the parking lot for this park action.
     */
    public ParkAction setTimeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }

    public String getParkingLot() {
        return parkingLot;
    }

    /**
     * The parking lot to use when parking the channel.
     */
    public ParkAction setParkingLot(String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    public String getParkingSpace() {
        return parkingSpace;
    }

    /**
     * The parking space extension in the parking lot.
     */
    public ParkAction setParkingSpace(String parkingSpace) {
        this.parkingSpace = parkingSpace;
        return this;
    }
}
