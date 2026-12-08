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
import org.asteriskjava.ami.action.api.response.event.MeetMeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.MeetMeListEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class MeetMeListActionItTest extends BaseActionItTest {
    @Disabled("app_meetme is not in the andrius/asterisk images (needs DAHDI timing)")
    @Test
    void shouldListParticipants() throws Exception {
        //given
        MeetMeListAction meetMeListAction = new MeetMeListAction()
                .setActionId("id-1")
                .setConference("100");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(meetMeListAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Meetme user list will follow");

        assertThat(response.getResponseEvents(MeetMeListEvent.class)).isNotEmpty();
        assertThat(response.getResponseEvents(MeetMeListCompleteEvent.class))
                .extracting(MeetMeListCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
