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
import org.asteriskjava.ami.action.api.response.GetVarActionResponse;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelMapCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelMapEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class CoreShowChannelMapActionItTest extends BaseActionItTest {
    @Test
    void shouldListConnectedChannels() throws Exception {
        //given
        GetVarAction getVarAction = new GetVarAction()
                .setActionId("id-2")
                .setChannel("core-show-channel-map-2")
                .setVariable("CHANNEL(name)");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "core-show-channel-map", "bridged"))
                .awaitEvent("BridgeEnter", "Uniqueid", "core-show-channel-map-2")
                .registerAction(getVarAction)
                .registerAction(CoreShowChannelMapAction.class, previousResponse -> {
                    return new CoreShowChannelMapAction()
                            .setActionId("id-3")
                            .setChannel(((GetVarActionResponse) previousResponse).getValue());
                });

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        String channel = responseRecorder.getRecorderResponse("id-2", GetVarActionResponse.class).getValue();
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Channel map will follow");

        assertThat(response.getResponseEvents(CoreShowChannelMapEvent.class))
                .isNotEmpty()
                .allSatisfy(event -> {
                    assertThat(event.getChannel()).isEqualTo(channel);
                    assertThat(event.getConnectedChannel()).startsWith("Local/");
                });
        assertThat(response.getResponseEvents(CoreShowChannelMapCompleteEvent.class))
                .extracting(CoreShowChannelMapCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
