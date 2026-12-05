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
import org.asteriskjava.ami.action.api.response.event.PeerEntryEvent;
import org.asteriskjava.ami.action.api.response.event.PeerListCompleteEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * List SIP peers (text format).
 * <p>
 * Lists SIP peers in text format with details on current status. Peerlist will follow as separate events, followed by a
 * final event called PeerlistComplete.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SIPpeers/">SIPpeers</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "PeerEntry", value = PeerEntryEvent.class),
        @GeneratedEvents.Event(name = "PeerlistComplete", value = PeerListCompleteEvent.class, complete = true)
})
public class SipPeersAction extends AbstractManagerAction {
    @Override
    public String getAction() {
        return "SIPpeers";
    }

    @Override
    public SipPeersAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }
}
