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
import org.asteriskjava.ami.action.api.response.event.PeerStatusEvent;
import org.asteriskjava.ami.action.api.response.event.SipPeerStatusCompleteEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * Show the status of one or all of the sip peers.
 * <p>
 * Retrieves the status of one or all of the sip peers. If no peer name is specified, status for all of the sip peers
 * will be retrieved.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SIPpeerstatus/">SIPpeerstatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "PeerStatus", value = PeerStatusEvent.class),
        @GeneratedEvents.Event(name = "SIPpeerstatusComplete", value = SipPeerStatusCompleteEvent.class, complete = true)
})
public class SipPeerStatusAction extends AbstractManagerAction {
    private String peer;

    @Override
    public String getAction() {
        return "SIPpeerstatus";
    }

    @Override
    public SipPeerStatusAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getPeer() {
        return peer;
    }

    /**
     * The peer name you want to check.
     */
    public SipPeerStatusAction setPeer(String peer) {
        this.peer = peer;
        return this;
    }
}
