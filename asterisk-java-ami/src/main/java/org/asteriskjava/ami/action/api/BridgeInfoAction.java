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
import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.BridgeInfoChannelEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeInfoCompleteEvent;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Get information about a bridge.
 * <p>
 * Returns detailed information about a bridge and the channels in it.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/BridgeInfo/">BridgeInfo</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/BridgeInfo/">BridgeInfo</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/BridgeInfo/">BridgeInfo</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/BridgeInfo/">BridgeInfo</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "BridgeInfoChannel", value = BridgeInfoChannelEvent.class),
        @GeneratedEvents.Event(name = "BridgeInfoComplete", value = BridgeInfoCompleteEvent.class, complete = true)
})
public class BridgeInfoAction extends AbstractManagerAction {
    @AsteriskName("BridgeUniqueid")
    private String bridgeUniqueId;

    @Override
    public String getAction() {
        return "BridgeInfo";
    }

    @Override
    public BridgeInfoAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    /**
     * The unique ID of the bridge about which to retrieve information.
     */
    public BridgeInfoAction setBridgeUniqueId(String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }
}
