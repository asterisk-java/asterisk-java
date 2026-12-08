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
import org.asteriskjava.ami.action.api.response.event.ParkedCallsCompleteEvent;
import org.asteriskjava.ami.event.api.ParkedCallEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ParkedCallsActionItTest extends BaseActionItTest {
    @Test
    void shouldListParkedCalls() throws Exception {
        //given
        ParkAction parkAction = new ParkAction()
                .setActionId("id-2")
                .setChannel("parked-calls-2")
                .setParkingLot("default");

        ParkedCallsAction parkedCallsAction = new ParkedCallsAction()
                .setActionId("id-3")
                .setParkingLot("default");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "parked-calls", "bridged"))
                .awaitEvent("BridgeEnter", "Uniqueid", "parked-calls-2")
                .registerAction(parkAction)
                .registerAction(parkedCallsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Parked calls will follow");

        assertThat(response.getResponseEvents(ParkedCallEvent.class))
                .extracting(ParkedCallEvent::getParkeeUniqueId, ParkedCallEvent::getParkeeChannelState,
                        ParkedCallEvent::getParkingLot, ParkedCallEvent::getParkingSpace, ParkedCallEvent::getParkingTimeout)
                .containsExactly(tuple("parked-calls-2", ChannelState.UP, "default", "701", Duration.ofSeconds(45)));
        assertThat(response.getResponseEvents(ParkedCallsCompleteEvent.class))
                .extracting(ParkedCallsCompleteEvent::getListItems, ParkedCallsCompleteEvent::getTotal)
                .containsExactly(tuple(1, 1));
    }
}
