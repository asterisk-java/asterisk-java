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
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class IaxPeerListActionItTest extends BaseActionItTest {
    @Test
    void shouldListPeers() throws Exception {
        //given
        IaxPeerListAction iaxPeerListAction = new IaxPeerListAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(iaxPeerListAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("IAX Peer status list will follow");

        assertThat(response.getResponseEvents(PeerEntryEvent.class))
                .extracting(PeerEntryEvent::getChannelType, PeerEntryEvent::getObjectName, PeerEntryEvent::getChannelObjectType,
                        PeerEntryEvent::getIpAddress, PeerEntryEvent::getPort, PeerEntryEvent::getDynamic, PeerEntryEvent::getTrunk,
                        PeerEntryEvent::getStatus)
                .containsExactly(tuple("IAX", "asterisk-java-it-peer", "peer", "127.0.0.1", 4570, false, false, "Unmonitored"));
        assertThat(response.getResponseEvents(PeerListCompleteEvent.class))
                .extracting(PeerListCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
