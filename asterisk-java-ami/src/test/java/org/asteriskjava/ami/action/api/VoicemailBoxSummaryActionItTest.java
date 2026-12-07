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
import org.asteriskjava.ami.action.api.response.event.VoicemailBoxDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailBoxDetailEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class VoicemailBoxSummaryActionItTest extends BaseActionItTest {
    @Test
    void shouldListMessages() throws Exception {
        //given
        createVoicemailMessage("1000", "INBOX", "1796500000-00001000");

        VoicemailBoxSummaryAction voicemailBoxSummaryAction = new VoicemailBoxSummaryAction()
                .setActionId("id-1")
                .setContext(CONTEXT)
                .setMailbox("1000");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(voicemailBoxSummaryAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Voicemail box detail will follow");

        assertThat(response.getResponseEvents(VoicemailBoxDetailEvent.class))
                .extracting(VoicemailBoxDetailEvent::getFolder, VoicemailBoxDetailEvent::getId,
                        VoicemailBoxDetailEvent::getCallerId, VoicemailBoxDetailEvent::getDuration)
                .contains(tuple("INBOX", "1796500000-00001000", "\"Asterisk Java\" <100>", Duration.ofSeconds(5)));
        assertThat(response.getResponseEvents(VoicemailBoxDetailCompleteEvent.class))
                .extracting(VoicemailBoxDetailCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
