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
import org.asteriskjava.ami.action.api.response.event.BridgeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeListItemEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class BridgeListActionItTest extends BaseActionItTest {
    @Test
    void shouldListBridges() throws Exception {
        //given
        BridgeListAction bridgeListAction = new BridgeListAction()
                .setActionId("id-2")
                .setBridgeType("simple_bridge");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "bridge-list", "bridged"))
                .awaitEvent("BridgeEnter", "Uniqueid", "bridge-list-2")
                .registerAction(bridgeListAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Bridge listing will follow");

        assertThat(response.getResponseEvents(BridgeListItemEvent.class))
                .extracting(BridgeListItemEvent::getBridgeType, BridgeListItemEvent::getBridgeTechnology,
                        BridgeListItemEvent::getBridgeNumChannels)
                .containsExactly(tuple("basic", "simple_bridge", 2));
        assertThat(response.getResponseEvents(BridgeListCompleteEvent.class))
                .extracting(BridgeListCompleteEvent::getEventList, BridgeListCompleteEvent::getListItems)
                .containsExactly(tuple(COMPLETE, 1));
    }
}
