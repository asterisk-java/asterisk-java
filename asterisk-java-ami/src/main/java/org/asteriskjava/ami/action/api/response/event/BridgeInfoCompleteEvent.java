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

import org.asteriskjava.ami.action.api.BridgeInfoAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Event {@code BridgeInfoComplete}, completes the event list of {@link BridgeInfoAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class BridgeInfoCompleteEvent extends ListCompleteEvent {
    @AsteriskName("BridgeUniqueid")
    private String bridgeUniqueId;
    private String bridgeType;
    private String bridgeTechnology;
    private String bridgeCreator;
    private String bridgeName;
    private Integer bridgeNumChannels;
    private String bridgeVideoSourceMode;
    private String bridgeVideoSource;

    public String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public BridgeInfoCompleteEvent setBridgeUniqueId(String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    public String getBridgeType() {
        return bridgeType;
    }

    public BridgeInfoCompleteEvent setBridgeType(String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    public String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BridgeInfoCompleteEvent setBridgeTechnology(String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    public String getBridgeCreator() {
        return bridgeCreator;
    }

    public BridgeInfoCompleteEvent setBridgeCreator(String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    public String getBridgeName() {
        return bridgeName;
    }

    public BridgeInfoCompleteEvent setBridgeName(String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    public Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public BridgeInfoCompleteEvent setBridgeNumChannels(Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    public String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public BridgeInfoCompleteEvent setBridgeVideoSourceMode(String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }

    public String getBridgeVideoSource() {
        return bridgeVideoSource;
    }

    public BridgeInfoCompleteEvent setBridgeVideoSource(String bridgeVideoSource) {
        this.bridgeVideoSource = bridgeVideoSource;
        return this;
    }
}
