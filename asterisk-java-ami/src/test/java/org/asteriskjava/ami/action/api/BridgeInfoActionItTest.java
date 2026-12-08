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
import org.asteriskjava.ami.action.api.response.event.BridgeInfoChannelEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeInfoCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeListItemEvent;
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
class BridgeInfoActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnChannelsOfBridge() throws Exception {
        //given
        BridgeListAction bridgeListAction = new BridgeListAction()
                .setActionId("id-2")
                .setBridgeType("simple_bridge");

        ResponseRecorder givenRecorder = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "bridge-info", "bridged"))
                .awaitEvent("BridgeEnter", "Uniqueid", "bridge-info-2")
                .registerAction(bridgeListAction)
                .run();
        String bridgeUniqueid = givenRecorder.getForAction("id-2")
                .getResponseEvents(BridgeListItemEvent.class)
                .get(0)
                .getBridgeUniqueId();

        BridgeInfoAction bridgeInfoAction = new BridgeInfoAction()
                .setActionId("id-3")
                .setBridgeUniqueId(bridgeUniqueid);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(bridgeInfoAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Bridge channel listing will follow");

        assertThat(response.getResponseEvents(BridgeInfoChannelEvent.class))
                .extracting(BridgeInfoChannelEvent::getChannelState, BridgeInfoChannelEvent::getContext)
                .containsExactly(tuple(ChannelState.UP, CONTEXT), tuple(ChannelState.UP, CONTEXT));
        assertThat(response.getResponseEvents(BridgeInfoChannelEvent.class))
                .extracting(BridgeInfoChannelEvent::getUniqueId)
                .contains("bridge-info-2");
        assertThat(response.getResponseEvents(BridgeInfoCompleteEvent.class))
                .extracting(BridgeInfoCompleteEvent::getBridgeUniqueId, BridgeInfoCompleteEvent::getBridgeType,
                        BridgeInfoCompleteEvent::getBridgeNumChannels, BridgeInfoCompleteEvent::getListItems)
                .containsExactly(tuple(bridgeUniqueid, "basic", 2, 2));
    }
}
