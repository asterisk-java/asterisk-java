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
import org.asteriskjava.ami.action.api.response.event.AuthDetailEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundRegistrationDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundRegistrationDetailEvent;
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
class PjsipShowRegistrationsOutboundActionItTest extends BaseActionItTest {
    @Test
    void shouldListOutboundRegistrations() throws Exception {
        //given
        PjsipShowRegistrationsOutboundAction pjsipShowRegistrationsOutboundAction = new PjsipShowRegistrationsOutboundAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(pjsipShowRegistrationsOutboundAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Following are Events for each Outbound registration");

        assertThat(response.getResponseEvents(OutboundRegistrationDetailEvent.class))
                .extracting(OutboundRegistrationDetailEvent::getObjectType, OutboundRegistrationDetailEvent::getObjectName,
                        OutboundRegistrationDetailEvent::getServerUri, OutboundRegistrationDetailEvent::getClientUri,
                        OutboundRegistrationDetailEvent::getRetryInterval, OutboundRegistrationDetailEvent::getOutboundAuth)
                .containsExactly(tuple("registration", "asterisk-java-it-registration", "sip:127.0.0.1:5060", "sip:asterisk-java-it@127.0.0.1:5060",
                        Duration.ofSeconds(60), "asterisk-java-it-auth"));
        assertThat(response.getResponseEvents(OutboundRegistrationDetailEvent.class).get(0).getStatus()).isNotNull();
        assertThat(response.getResponseEvents(AuthDetailEvent.class))
                .extracting(AuthDetailEvent::getObjectName)
                .containsExactly("asterisk-java-it-auth");
        assertThat(response.getResponseEvents(OutboundRegistrationDetailCompleteEvent.class))
                .extracting(OutboundRegistrationDetailCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
