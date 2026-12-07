/*
 * Copyright 2004-2026 Asterisk Java contributors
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

import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.PeerEntryEvent;
import org.asteriskjava.ami.action.api.response.event.PeerListCompleteEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class SipPeersActionItTest extends BaseActionItTest {
    @Disabled("the andrius/asterisk:20 image is built without chan_sip (needs it and sip.conf with peer asterisk-java-it)")
    @Test
    void shouldListPeers() throws Exception {
        //given
        SipPeersAction sipPeersAction = new SipPeersAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(sipPeersAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Peer status list will follow");

        assertThat(response.getResponseEvents(PeerEntryEvent.class))
                .extracting(PeerEntryEvent::getChannelType, PeerEntryEvent::getObjectName, PeerEntryEvent::getChannelObjectType)
                .contains(tuple("SIP", "asterisk-java-it", "peer"));
        assertThat(response.getResponseEvents(PeerListCompleteEvent.class))
                .extracting(PeerListCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
