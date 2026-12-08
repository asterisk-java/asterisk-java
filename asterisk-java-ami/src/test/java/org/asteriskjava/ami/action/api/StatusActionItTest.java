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
import org.asteriskjava.ami.action.api.response.event.StatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.StatusEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class StatusActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnStatusOfChannel() throws Exception {
        //given
        SetVarAction setVarAction = new SetVarAction()
                .setActionId("id-2")
                .setChannel("status")
                .setVariable("ASTERISK_JAVA_IT")
                .setValue("a=b");

        StatusAction statusAction = new StatusAction()
                .setActionId("id-3")
                .setChannel("status")
                .setVariables(List.of("ASTERISK_JAVA_IT"));

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "status", "wait"))
                .registerAction(setVarAction)
                .registerAction(statusAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Channel status will follow");

        List<StatusEvent> events = response.getResponseEvents(StatusEvent.class);
        assertThat(events)
                .extracting(StatusEvent::getUniqueId, StatusEvent::getChannelState, StatusEvent::getType,
                        StatusEvent::getApplication, StatusEvent::getData, StatusEvent::getContext, StatusEvent::getPriority)
                .containsExactly(tuple("status", ChannelState.UP, "Local", "Wait", "30", CONTEXT, 1));
        assertThat(events.get(0).getVariables()).containsExactly(entry("ASTERISK_JAVA_IT", "a=b"));
        assertThat(events.get(0).getSeconds()).isNotNull();
        assertThat(events.get(0).getAccountCode()).isEmpty();
        assertThat(response.getResponseEvents(StatusCompleteEvent.class))
                .extracting(StatusCompleteEvent::getEventList, StatusCompleteEvent::getListItems, StatusCompleteEvent::getItems)
                .containsExactly(tuple(COMPLETE, 1, 1));
    }
}
