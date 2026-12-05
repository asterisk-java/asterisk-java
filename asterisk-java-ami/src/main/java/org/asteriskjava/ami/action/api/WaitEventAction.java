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
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.WaitEventCompleteEvent;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;

import java.time.Duration;

import static org.asteriskjava.ami.action.annotation.GeneratedEvents.Trigger.SUCCESS;

/**
 * Wait for an event to occur.
 * <p>
 * This action will elicit a Success response. Whenever a manager event is queued. Once WaitEvent has been called on an
 * HTTP manager session, events will be generated and queued.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/WaitEvent/">WaitEvent</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/WaitEvent/">WaitEvent</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/WaitEvent/">WaitEvent</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/WaitEvent/">WaitEvent</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
@GeneratedEvents(value = {
        @GeneratedEvents.Event(name = "WaitEventComplete", value = WaitEventCompleteEvent.class, complete = true)
}, trigger = SUCCESS)
public class WaitEventAction extends AbstractManagerAction {
    @AsteriskDuration
    private Duration timeout;

    @Override
    public String getAction() {
        return "WaitEvent";
    }

    @Override
    public WaitEventAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public Duration getTimeout() {
        return timeout;
    }

    /**
     * Maximum time (in seconds) to wait for events, -1 means forever.
     */
    public WaitEventAction setTimeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }
}
