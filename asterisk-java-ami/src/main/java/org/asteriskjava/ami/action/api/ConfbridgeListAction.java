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
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListEvent;

/**
 * List participants in a conference.
 * <p>
 * Lists all users in a particular ConfBridge conference. ConfbridgeList will follow as separate events, followed by a
 * final event called ConfbridgeListComplete.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/ConfbridgeList/">ConfbridgeList</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/ConfbridgeList/">ConfbridgeList</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/ConfbridgeList/">ConfbridgeList</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/ConfbridgeList/">ConfbridgeList</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "ConfbridgeList", value = ConfbridgeListEvent.class),
        @GeneratedEvents.Event(name = "ConfbridgeListComplete", value = ConfbridgeListCompleteEvent.class, complete = true)
})
public class ConfbridgeListAction extends AbstractManagerAction {
    private String conference;

    @Override
    public String getAction() {
        return "ConfbridgeList";
    }

    @Override
    public ConfbridgeListAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getConference() {
        return conference;
    }

    /**
     * Conference number.
     */
    public ConfbridgeListAction setConference(String conference) {
        this.conference = conference;
        return this;
    }
}
