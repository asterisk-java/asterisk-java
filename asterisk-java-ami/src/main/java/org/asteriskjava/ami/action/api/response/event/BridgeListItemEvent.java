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

import org.asteriskjava.ami.action.api.BridgeListAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * Event {@code BridgeListItem}, sent in response to {@link BridgeListAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class BridgeListItemEvent extends ManagerEvent {
    @AsteriskName("BridgeUniqueid")
    private String bridgeUniqueId;
    private String bridgeType;
    private String bridgeTechnology;
    private String bridgeCreator;
    private String bridgeName;
    private Integer bridgeNumChannels;
    private String bridgeVideoSourceMode;

    public String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    public BridgeListItemEvent setBridgeUniqueId(String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    public String getBridgeType() {
        return bridgeType;
    }

    public BridgeListItemEvent setBridgeType(String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    public String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BridgeListItemEvent setBridgeTechnology(String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    public String getBridgeCreator() {
        return bridgeCreator;
    }

    public BridgeListItemEvent setBridgeCreator(String bridgeCreator) {
        this.bridgeCreator = bridgeCreator;
        return this;
    }

    public String getBridgeName() {
        return bridgeName;
    }

    public BridgeListItemEvent setBridgeName(String bridgeName) {
        this.bridgeName = bridgeName;
        return this;
    }

    public Integer getBridgeNumChannels() {
        return bridgeNumChannels;
    }

    public BridgeListItemEvent setBridgeNumChannels(Integer bridgeNumChannels) {
        this.bridgeNumChannels = bridgeNumChannels;
        return this;
    }

    public String getBridgeVideoSourceMode() {
        return bridgeVideoSourceMode;
    }

    public BridgeListItemEvent setBridgeVideoSourceMode(String bridgeVideoSourceMode) {
        this.bridgeVideoSourceMode = bridgeVideoSourceMode;
        return this;
    }
}
