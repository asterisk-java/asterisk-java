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
import org.asteriskjava.ami.action.api.response.event.AorListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.AorListEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class PjsipShowAorsActionItTest extends BaseActionItTest {
    @Test
    void shouldListAors() throws Exception {
        //given
        PjsipShowAorsAction pjsipShowAorsAction = new PjsipShowAorsAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(pjsipShowAorsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("A listing of AORs follows, presented as AorList events");

        assertThat(response.getResponseEvents(AorListEvent.class))
                .extracting(AorListEvent::getObjectType, AorListEvent::getObjectName, AorListEvent::getMaxContacts,
                        AorListEvent::getQualifyFrequency, AorListEvent::getDefaultExpiration, AorListEvent::getRemoveExisting)
                .containsExactly(tuple("aor", "asterisk-java-it", 5, Duration.ZERO, Duration.ofSeconds(3600), false));
        assertThat(response.getResponseEvents(AorListCompleteEvent.class))
                .extracting(AorListCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
