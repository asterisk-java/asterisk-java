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
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ConfbridgeListActionItTest extends BaseActionItTest {
    @Test
    void shouldListParticipants() throws Exception {
        //given
        ConfbridgeListAction confbridgeListAction = new ConfbridgeListAction()
                .setActionId("id-3")
                .setConference("asterisk-java-it-conference");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "confbridge-list-a", "confbridge"))
                .awaitEvent("ConfbridgeJoin", "Uniqueid", "confbridge-list-a-2")
                .registerAction(originate("id-2", "confbridge-list-b", "confbridge"))
                .awaitEvent("ConfbridgeJoin", "Uniqueid", "confbridge-list-b-2")
                .registerAction(confbridgeListAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Confbridge user list will follow");

        assertThat(response.getResponseEvents(ConfbridgeListEvent.class))
                .extracting(ConfbridgeListEvent::getConference, ConfbridgeListEvent::getUniqueId, ConfbridgeListEvent::getAdmin,
                        ConfbridgeListEvent::getMuted, ConfbridgeListEvent::getChannelState)
                .containsExactlyInAnyOrder(
                        tuple("asterisk-java-it-conference", "confbridge-list-a-2", false, false, ChannelState.UP),
                        tuple("asterisk-java-it-conference", "confbridge-list-b-2", false, false, ChannelState.UP)
                );
        assertThat(response.getResponseEvents(ConfbridgeListCompleteEvent.class))
                .extracting(ConfbridgeListCompleteEvent::getListItems)
                .containsExactly(2);
    }
}
