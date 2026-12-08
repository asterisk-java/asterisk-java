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
import org.jspecify.annotations.Nullable;

/**
 * Raised when the channel that is the source of video in a bridge changes.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/BridgeVideoSourceUpdate/">BridgeVideoSourceUpdate</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/BridgeVideoSourceUpdate/">BridgeVideoSourceUpdate</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/BridgeVideoSourceUpdate/">BridgeVideoSourceUpdate</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/BridgeVideoSourceUpdate/">BridgeVideoSourceUpdate</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @author Hector Espert
 * @since 1.0.0
 */
public class BridgeVideoSourceUpdateEvent extends ManagerEvent {
    @AsteriskName("BridgeUniqueid")
    private @Nullable String bridgeUniqueId;
    private @Nullable String bridgeType;
    private @Nullable String bridgeTechnology;
    private @Nullable String bridgeCreator;
    private @Nullable String bridgeName;
    private @Nullable Integer bridgeNumChannels;
    private @Nullable String bridgeVideoSourceMode;
    private @Nullable String bridgeVideoSource;
    private @Nullable String bridgePreviousVideoSource;

    /**
     * Unique id of the bridge.
     */
    public @Nullable String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public BridgeVideoSourceUpdateEvent setBridgeUniqueId(@Nullable String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    /**
     * Type of the bridge, e.g. {@code basic}.
     */
    public @Nullable String getBridgeType() {
        return bridgeType;
    }

    public BridgeVideoSourceUpdateEvent setBridgeType(@Nullable String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    /**
     * Technology of the bridge, e.g. {@code simple_bridge}.
     */
    public @Nullable String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BridgeVideoSourceUpdateEvent setBridgeTechnology(@Nullable String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    /**
     * Creator of the bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getBridgeCreator() {
        return bridgeCreator;
    }

    public BridgeVideoSourceUpdateEvent setBridgeCreator(@Nullable String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    /**
     * Name of the bridge, {@code <unknown>} when not set.
     */
    public @Nullable String getBridgeName() {
        return bridgeName;
    }

    public BridgeVideoSourceUpdateEvent setBridgeName(@Nullable String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    /**
     * Number of channels in the bridge.
     */
    public @Nullable Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public BridgeVideoSourceUpdateEvent setBridgeNumChannels(@Nullable Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    /**
     * Video source mode of the bridge: {@code none}, {@code talker}, {@code single} or {@code sfu}.
     */
    public @Nullable String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public BridgeVideoSourceUpdateEvent setBridgeVideoSourceMode(@Nullable String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }

    /**
     * Unique id of the channel that is the video source of the bridge, present in a video mode with a source.
     */
    public @Nullable String getBridgeVideoSource() {
        return bridgeVideoSource;
    }

    public BridgeVideoSourceUpdateEvent setBridgeVideoSource(@Nullable String bridgeVideoSource) {
        this.bridgeVideoSource = bridgeVideoSource;
        return this;
    }

    /**
     * The unique ID of the channel that was the video source.
     */
    public @Nullable String getBridgePreviousVideoSource() {
        return bridgePreviousVideoSource;
    }

    public BridgeVideoSourceUpdateEvent setBridgePreviousVideoSource(@Nullable String bridgePreviousVideoSource) {
        this.bridgePreviousVideoSource = bridgePreviousVideoSource;
        return this;
    }
}
