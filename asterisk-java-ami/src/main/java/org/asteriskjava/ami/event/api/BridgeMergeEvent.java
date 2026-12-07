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
 * Raised when two bridges are merged.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/BridgeMerge/">BridgeMerge</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/BridgeMerge/">BridgeMerge</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/BridgeMerge/">BridgeMerge</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/BridgeMerge/">BridgeMerge</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class BridgeMergeEvent extends ManagerEvent {
    @AsteriskName("ToBridgeUniqueid")
    private String toBridgeUniqueId;
    private String toBridgeType;
    private String toBridgeTechnology;
    private String toBridgeCreator;
    private String toBridgeName;
    private Integer toBridgeNumChannels;
    private String toBridgeVideoSourceMode;
    private String toBridgeVideoSource;
    @AsteriskName("FromBridgeUniqueid")
    private String fromBridgeUniqueId;
    private String fromBridgeType;
    private String fromBridgeTechnology;
    private String fromBridgeCreator;
    private String fromBridgeName;
    private Integer fromBridgeNumChannels;
    private String fromBridgeVideoSourceMode;
    private String fromBridgeVideoSource;

    /**
     * Unique id of the bridge that the other bridge is merged into.
     */
    public String getToBridgeUniqueId() {
        return toBridgeUniqueId;
    }

    public BridgeMergeEvent setToBridgeUniqueId(String toBridgeUniqueId) {
        this.toBridgeUniqueId = toBridgeUniqueId;
        return this;
    }

    /**
     * Type of the bridge that the other bridge is merged into, e.g. {@code basic}.
     */
    public String getToBridgeType() {
        return toBridgeType;
    }

    public BridgeMergeEvent setToBridgeType(String toBridgeType) {
        this.toBridgeType = toBridgeType;
        return this;
    }

    /**
     * Technology of the bridge that the other bridge is merged into, e.g. {@code simple_bridge}.
     */
    public String getToBridgeTechnology() {
        return toBridgeTechnology;
    }

    public BridgeMergeEvent setToBridgeTechnology(String toBridgeTechnology) {
        this.toBridgeTechnology = toBridgeTechnology;
        return this;
    }

    /**
     * Creator of the bridge that the other bridge is merged into, {@code <unknown>} when not set.
     */
    public String getToBridgeCreator() {
        return toBridgeCreator;
    }

    public BridgeMergeEvent setToBridgeCreator(String toBridgeCreator) {
        this.toBridgeCreator = toBridgeCreator;
        return this;
    }

    /**
     * Name of the bridge that the other bridge is merged into, {@code <unknown>} when not set.
     */
    public String getToBridgeName() {
        return toBridgeName;
    }

    public BridgeMergeEvent setToBridgeName(String toBridgeName) {
        this.toBridgeName = toBridgeName;
        return this;
    }

    /**
     * Number of channels in the bridge that the other bridge is merged into.
     */
    public Integer getToBridgeNumChannels() {
        return toBridgeNumChannels;
    }

    public BridgeMergeEvent setToBridgeNumChannels(Integer toBridgeNumChannels) {
        this.toBridgeNumChannels = toBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the bridge that the other bridge is merged into: {@code none}, {@code talker},
     * {@code single} or {@code sfu}.
     */
    public String getToBridgeVideoSourceMode() {
        return toBridgeVideoSourceMode;
    }

    public BridgeMergeEvent setToBridgeVideoSourceMode(String toBridgeVideoSourceMode) {
        this.toBridgeVideoSourceMode = toBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the bridge that the other bridge is merged into, present in
     * a video mode with a source.
     */
    public String getToBridgeVideoSource() {
        return toBridgeVideoSource;
    }

    public BridgeMergeEvent setToBridgeVideoSource(String toBridgeVideoSource) {
        this.toBridgeVideoSource = toBridgeVideoSource;
        return this;
    }

    /**
     * Unique id of the bridge that is merged into the other bridge.
     */
    public String getFromBridgeUniqueId() {
        return fromBridgeUniqueId;
    }

    public BridgeMergeEvent setFromBridgeUniqueId(String fromBridgeUniqueId) {
        this.fromBridgeUniqueId = fromBridgeUniqueId;
        return this;
    }

    /**
     * Type of the bridge that is merged into the other bridge, e.g. {@code basic}.
     */
    public String getFromBridgeType() {
        return fromBridgeType;
    }

    public BridgeMergeEvent setFromBridgeType(String fromBridgeType) {
        this.fromBridgeType = fromBridgeType;
        return this;
    }

    /**
     * Technology of the bridge that is merged into the other bridge, e.g. {@code simple_bridge}.
     */
    public String getFromBridgeTechnology() {
        return fromBridgeTechnology;
    }

    public BridgeMergeEvent setFromBridgeTechnology(String fromBridgeTechnology) {
        this.fromBridgeTechnology = fromBridgeTechnology;
        return this;
    }

    /**
     * Creator of the bridge that is merged into the other bridge, {@code <unknown>} when not set.
     */
    public String getFromBridgeCreator() {
        return fromBridgeCreator;
    }

    public BridgeMergeEvent setFromBridgeCreator(String fromBridgeCreator) {
        this.fromBridgeCreator = fromBridgeCreator;
        return this;
    }

    /**
     * Name of the bridge that is merged into the other bridge, {@code <unknown>} when not set.
     */
    public String getFromBridgeName() {
        return fromBridgeName;
    }

    public BridgeMergeEvent setFromBridgeName(String fromBridgeName) {
        this.fromBridgeName = fromBridgeName;
        return this;
    }

    /**
     * Number of channels in the bridge that is merged into the other bridge.
     */
    public Integer getFromBridgeNumChannels() {
        return fromBridgeNumChannels;
    }

    public BridgeMergeEvent setFromBridgeNumChannels(Integer fromBridgeNumChannels) {
        this.fromBridgeNumChannels = fromBridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the bridge that is merged into the other bridge: {@code none}, {@code talker},
     * {@code single} or {@code sfu}.
     */
    public String getFromBridgeVideoSourceMode() {
        return fromBridgeVideoSourceMode;
    }

    public BridgeMergeEvent setFromBridgeVideoSourceMode(String fromBridgeVideoSourceMode) {
        this.fromBridgeVideoSourceMode = fromBridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the bridge that is merged into the other bridge, present in
     * a video mode with a source.
     */
    public String getFromBridgeVideoSource() {
        return fromBridgeVideoSource;
    }

    public BridgeMergeEvent setFromBridgeVideoSource(String fromBridgeVideoSource) {
        this.fromBridgeVideoSource = fromBridgeVideoSource;
        return this;
    }
}
