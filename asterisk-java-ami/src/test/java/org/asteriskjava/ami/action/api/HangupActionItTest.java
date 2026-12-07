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
import org.asteriskjava.ami.action.api.response.event.ChannelHungupEvent;
import org.asteriskjava.ami.action.api.response.event.ChannelsHungupListCompleteEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.HangupCause;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class HangupActionItTest extends BaseActionItTest {
    @Test
    void shouldHangupChannel() throws Exception {
        //given
        HangupAction hangupAction = new HangupAction()
                .setActionId("id-2")
                .setChannel("hangup")
                .setCause(HangupCause.NORMAL_CLEARING);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "hangup", "wait"))
                .registerAction(hangupAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        EventListActionResponse actual = responseRecorder.getRecorderResponse("id-2", EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Channel Hungup");
        assertThat(responseRecorder.getForAction("id-2").getExchange().request().get("Cause")).isEqualTo("16");
    }

    @Test
    void shouldHangupChannelsMatchingRegex() throws Exception {
        //given
        HangupAction hangupAction = new HangupAction()
                .setActionId("id-3")
                .setChannel("/^Local\\/wait@asterisk-java-it-.*;1$/");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "hangup-regex-1", "wait"))
                .registerAction(originate("id-2", "hangup-regex-2", "wait"))
                .registerAction(hangupAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Channels hung up will follow");

        assertThat(response.getResponseEvents(ChannelHungupEvent.class))
                .hasSize(2)
                .allSatisfy(event -> assertThat(event.getChannel()).startsWith("Local/wait@asterisk-java-it-").endsWith(";1"));
        assertThat(response.getResponseEvents(ChannelsHungupListCompleteEvent.class))
                .extracting(ChannelsHungupListCompleteEvent::getEventList, ChannelsHungupListCompleteEvent::getListItems)
                .containsExactly(tuple(COMPLETE, 2));
    }
}
