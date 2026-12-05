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
import org.asteriskjava.ami.action.api.response.event.DahdiShowStatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DahdiShowStatusEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * Show status of DAHDI spans.
 * <p>
 * Similar to the CLI command "dahdi show status".
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/DAHDIShowStatus/">DAHDIShowStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/DAHDIShowStatus/">DAHDIShowStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/DAHDIShowStatus/">DAHDIShowStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/DAHDIShowStatus/">DAHDIShowStatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "DAHDIShowStatus", value = DahdiShowStatusEvent.class),
        @GeneratedEvents.Event(name = "DAHDIShowStatusComplete", value = DahdiShowStatusCompleteEvent.class, complete = true)
})
public class DahdiShowStatusAction extends AbstractManagerAction {
    @Override
    public String getAction() {
        return "DAHDIShowStatus";
    }

    @Override
    public DahdiShowStatusAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }
}
