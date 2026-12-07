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
import org.asteriskjava.ami.action.api.response.event.EndpointListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointListEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class PjsipShowEndpointsActionItTest extends BaseActionItTest {
    @Test
    void shouldListEndpoints() throws Exception {
        //given
        PjsipShowEndpointsAction pjsipShowEndpointsAction = new PjsipShowEndpointsAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(pjsipShowEndpointsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("A listing of Endpoints follows, presented as EndpointList events");

        assertThat(response.getResponseEvents(EndpointListEvent.class))
                .extracting(EndpointListEvent::getObjectType, EndpointListEvent::getObjectName, EndpointListEvent::getTransport,
                        EndpointListEvent::getAor, EndpointListEvent::getAuths, EndpointListEvent::getActiveChannels)
                .containsExactly(tuple("endpoint", "asterisk-java-it", "transport-udp", "asterisk-java-it", "asterisk-java-it-auth", 0));
        assertThat(response.getResponseEvents(EndpointListEvent.class).get(0).getDeviceState()).isNotNull();
        assertThat(response.getResponseEvents(EndpointListCompleteEvent.class))
                .extracting(EndpointListCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
