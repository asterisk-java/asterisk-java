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
import org.asteriskjava.ami.action.api.response.event.RegistrationsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.RegistryEntryEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * Show SIP registrations (text format).
 * <p>
 * Lists all registration requests and status. Registrations will follow as separate events followed by a final event
 * called RegistrationsComplete.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SIPshowregistry/">SIPshowregistry</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "RegistryEntry", value = RegistryEntryEvent.class),
        @GeneratedEvents.Event(name = "RegistrationsComplete", value = RegistrationsCompleteEvent.class, complete = true)
})
public class SipShowRegistryAction extends AbstractManagerAction {
    @Override
    public String getAction() {
        return "SIPshowregistry";
    }

    @Override
    public SipShowRegistryAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }
}
