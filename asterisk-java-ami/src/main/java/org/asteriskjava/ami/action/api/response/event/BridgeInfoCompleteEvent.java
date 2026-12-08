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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.BridgeInfoAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code BridgeInfoComplete}, completes the event list of {@link BridgeInfoAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class BridgeInfoCompleteEvent extends ListCompleteEvent {
    @AsteriskName("BridgeUniqueid")
    private @Nullable String bridgeUniqueId;
    private @Nullable String bridgeType;
    private @Nullable String bridgeTechnology;
    private @Nullable String bridgeCreator;
    private @Nullable String bridgeName;
    private @Nullable Integer bridgeNumChannels;
    private @Nullable String bridgeVideoSourceMode;
    private @Nullable String bridgeVideoSource;

    public @Nullable String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public BridgeInfoCompleteEvent setBridgeUniqueId(@Nullable String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    public @Nullable String getBridgeType() {
        return bridgeType;
    }

    public BridgeInfoCompleteEvent setBridgeType(@Nullable String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    public @Nullable String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BridgeInfoCompleteEvent setBridgeTechnology(@Nullable String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    public @Nullable String getBridgeCreator() {
        return bridgeCreator;
    }

    public BridgeInfoCompleteEvent setBridgeCreator(@Nullable String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    public @Nullable String getBridgeName() {
        return bridgeName;
    }

    public BridgeInfoCompleteEvent setBridgeName(@Nullable String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    public @Nullable Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public BridgeInfoCompleteEvent setBridgeNumChannels(@Nullable Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    public @Nullable String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public BridgeInfoCompleteEvent setBridgeVideoSourceMode(@Nullable String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }

    public @Nullable String getBridgeVideoSource() {
        return bridgeVideoSource;
    }

    public BridgeInfoCompleteEvent setBridgeVideoSource(@Nullable String bridgeVideoSource) {
        this.bridgeVideoSource = bridgeVideoSource;
        return this;
    }
}
