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
import org.asteriskjava.ami.action.api.response.event.AorDetailEvent;
import org.asteriskjava.ami.action.api.response.event.AuthDetailEvent;
import org.asteriskjava.ami.action.api.response.event.ContactStatusDetailEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointDetailEvent;
import org.asteriskjava.ami.action.api.response.event.IdentifyDetailEvent;
import org.asteriskjava.ami.action.api.response.event.TransportDetailEvent;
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
class PjsipShowEndpointActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnObjectsOfEndpoint() throws Exception {
        //given
        PjsipShowEndpointAction pjsipShowEndpointAction = new PjsipShowEndpointAction()
                .setActionId("id-1")
                .setEndpoint("asterisk-java-it");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(pjsipShowEndpointAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Following are Events for each object associated with the Endpoint");

        assertThat(response.getResponseEvents(EndpointDetailEvent.class))
                .extracting(EndpointDetailEvent::getObjectName, EndpointDetailEvent::getContext, EndpointDetailEvent::getTransport,
                        EndpointDetailEvent::getAors, EndpointDetailEvent::getAuth, EndpointDetailEvent::getDirectMedia,
                        EndpointDetailEvent::getTimersSessExpires)
                .containsExactly(tuple("asterisk-java-it", CONTEXT, "transport-udp", "asterisk-java-it", "asterisk-java-it-auth", true, Duration.ofSeconds(1800)));
        assertThat(response.getResponseEvents(AuthDetailEvent.class))
                .extracting(AuthDetailEvent::getObjectName, AuthDetailEvent::getUsername, AuthDetailEvent::getAuthType,
                        AuthDetailEvent::getEndpointName)
                .containsExactly(tuple("asterisk-java-it-auth", "asterisk-java-it", "userpass", "asterisk-java-it"));
        assertThat(response.getResponseEvents(TransportDetailEvent.class))
                .extracting(TransportDetailEvent::getObjectName, TransportDetailEvent::getProtocol, TransportDetailEvent::getBind)
                .containsExactly(tuple("transport-udp", "udp", "0.0.0.0:5060"));
        assertThat(response.getResponseEvents(AorDetailEvent.class))
                .extracting(AorDetailEvent::getObjectName, AorDetailEvent::getMaxContacts, AorDetailEvent::getQualifyTimeout)
                .containsExactly(tuple("asterisk-java-it", 5, Duration.ofSeconds(3)));
        assertThat(response.getResponseEvents(IdentifyDetailEvent.class))
                .extracting(IdentifyDetailEvent::getObjectName, IdentifyDetailEvent::getMatch, IdentifyDetailEvent::getEndpoint)
                .containsExactly(tuple("asterisk-java-it", "192.0.2.1/255.255.255.255", "asterisk-java-it"));
        assertThat(response.getResponseEvents(ContactStatusDetailEvent.class))
                .isNotEmpty()
                .allSatisfy(event -> assertThat(event.getAor()).isEqualTo("asterisk-java-it"));
        assertThat(response.getResponseEvents(EndpointDetailCompleteEvent.class))
                .extracting(EndpointDetailCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
