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

/**
 * Raised when a confbridge participant begins or ends talking.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ConfbridgeTalking/">ConfbridgeTalking</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ConfbridgeTalking/">ConfbridgeTalking</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ConfbridgeTalking/">ConfbridgeTalking</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ConfbridgeTalking/">ConfbridgeTalking</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ConfbridgeTalkingEvent extends AbstractChannelEvent {
    private String conference;
    @AsteriskName("BridgeUniqueid")
    private String bridgeUniqueId;
    private String bridgeType;
    private String bridgeTechnology;
    private String bridgeCreator;
    private String bridgeName;
    private Integer bridgeNumChannels;
    private String bridgeVideoSourceMode;
    private String bridgeVideoSource;
    @AsteriskName("TalkingStatus")
    private Boolean talking;
    private Boolean admin;

    /**
     * The name of the Confbridge conference.
     */
    public String getConference() {
        return conference;
    }

    public ConfbridgeTalkingEvent setConference(String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * Unique id of the bridge.
     */
    public String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public ConfbridgeTalkingEvent setBridgeUniqueId(String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    /**
     * Type of the bridge, e.g. {@code basic}.
     */
    public String getBridgeType() {
        return bridgeType;
    }

    public ConfbridgeTalkingEvent setBridgeType(String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    /**
     * Technology of the bridge, e.g. {@code simple_bridge}.
     */
    public String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public ConfbridgeTalkingEvent setBridgeTechnology(String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    /**
     * Creator of the bridge, {@code <unknown>} when not set.
     */
    public String getBridgeCreator() {
        return bridgeCreator;
    }

    public ConfbridgeTalkingEvent setBridgeCreator(String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    /**
     * Name of the bridge, {@code <unknown>} when not set.
     */
    public String getBridgeName() {
        return bridgeName;
    }

    public ConfbridgeTalkingEvent setBridgeName(String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    /**
     * Number of channels in the bridge.
     */
    public Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public ConfbridgeTalkingEvent setBridgeNumChannels(Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the bridge: {@code none}, {@code talker}, {@code single} or {@code sfu}.
     */
    public String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public ConfbridgeTalkingEvent setBridgeVideoSourceMode(String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the bridge, present in a video mode with a source.
     */
    public String getBridgeVideoSource() {
        return bridgeVideoSource;
    }

    public ConfbridgeTalkingEvent setBridgeVideoSource(String bridgeVideoSource) {
        this.bridgeVideoSource = bridgeVideoSource;
        return this;
    }

    public Boolean getTalking() {
        return talking;
    }

    public ConfbridgeTalkingEvent setTalking(Boolean talking) {
        this.talking = talking;
        return this;
    }

    /**
     * Identifies this user as an admin user.
     */
    public Boolean getAdmin() {
        return admin;
    }

    public ConfbridgeTalkingEvent setAdmin(Boolean admin) {
        this.admin = admin;
        return this;
    }
}
