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
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListRoomsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListRoomsEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ConfbridgeListRoomsActionItTest extends BaseActionItTest {
    @Test
    void shouldListConferences() throws Exception {
        //given
        ConfbridgeListRoomsAction confbridgeListRoomsAction = new ConfbridgeListRoomsAction()
                .setActionId("id-3");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "confbridge-list-rooms-a", "confbridge"))
                .awaitEvent("ConfbridgeJoin", "Uniqueid", "confbridge-list-rooms-a-2")
                .registerAction(originate("id-2", "confbridge-list-rooms-b", "confbridge"))
                .awaitEvent("ConfbridgeJoin", "Uniqueid", "confbridge-list-rooms-b-2")
                .registerAction(confbridgeListRoomsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Confbridge conferences will follow");

        assertThat(response.getResponseEvents(ConfbridgeListRoomsEvent.class))
                .extracting(ConfbridgeListRoomsEvent::getConference, ConfbridgeListRoomsEvent::getParties,
                        ConfbridgeListRoomsEvent::getMarked, ConfbridgeListRoomsEvent::getLocked, ConfbridgeListRoomsEvent::getMuted)
                .containsExactly(tuple("asterisk-java-it-conference", 2, 0, false, false));
        assertThat(response.getResponseEvents(ConfbridgeListRoomsCompleteEvent.class))
                .extracting(ConfbridgeListRoomsCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
