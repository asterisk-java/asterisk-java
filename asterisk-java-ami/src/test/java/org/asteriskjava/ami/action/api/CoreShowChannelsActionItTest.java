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
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelsCompleteEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class CoreShowChannelsActionItTest extends BaseActionItTest {
    @Test
    void shouldListChannels() throws Exception {
        //given
        CoreShowChannelsAction coreShowChannelsAction = new CoreShowChannelsAction()
                .setActionId("id-2");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "core-show-channels", "wait"))
                .awaitEvent("Newexten", "Uniqueid", "core-show-channels-2", "Application", "Wait")
                .registerAction(coreShowChannelsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Channels will follow");

        assertThat(response.getResponseEvents(CoreShowChannelEvent.class))
                .extracting(CoreShowChannelEvent::getUniqueId, CoreShowChannelEvent::getChannelState,
                        CoreShowChannelEvent::getChannelStateDescription, CoreShowChannelEvent::getApplication,
                        CoreShowChannelEvent::getApplicationData, CoreShowChannelEvent::getLinkedId)
                .containsExactlyInAnyOrder(
                        tuple("core-show-channels", ChannelState.UP, "Up", "Wait", "30", "core-show-channels"),
                        tuple("core-show-channels-2", ChannelState.UP, "Up", "Wait", "60", "core-show-channels")
                );
        assertThat(response.getResponseEvents(CoreShowChannelEvent.class))
                .allSatisfy(event -> assertThat(event.getDuration()).isNotNull());
        assertThat(response.getResponseEvents(CoreShowChannelsCompleteEvent.class))
                .extracting(CoreShowChannelsCompleteEvent::getEventList, CoreShowChannelsCompleteEvent::getListItems)
                .containsExactly(tuple(COMPLETE, 2));
    }
}
