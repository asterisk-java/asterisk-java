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
import org.asteriskjava.ami.action.api.response.event.BridgeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeListItemEvent;

/**
 * Get a list of bridges in the system.
 * <p>
 * Returns a list of bridges, optionally filtering on a bridge type.
 * <p>
 * Asterisk compares {@code BridgeType} with the technology of a bridge (e.g. {@code simple_bridge}), not with its type
 * (e.g. {@code basic}).
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/BridgeList/">BridgeList</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/BridgeList/">BridgeList</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/BridgeList/">BridgeList</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/BridgeList/">BridgeList</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "BridgeListItem", value = BridgeListItemEvent.class),
        @GeneratedEvents.Event(name = "BridgeListComplete", value = BridgeListCompleteEvent.class, complete = true)
})
public class BridgeListAction extends AbstractManagerAction {
    private String bridgeType;

    @Override
    public String getAction() {
        return "BridgeList";
    }

    @Override
    public BridgeListAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getBridgeType() {
        return bridgeType;
    }

    /**
     * Optional type for filtering the resulting list of bridges.
     */
    public BridgeListAction setBridgeType(String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }
}
