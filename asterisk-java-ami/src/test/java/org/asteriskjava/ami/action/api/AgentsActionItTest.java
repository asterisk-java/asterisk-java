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
import org.asteriskjava.ami.action.api.response.event.AgentsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.AgentsEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class AgentsActionItTest extends BaseActionItTest {
    @Test
    void shouldListLoggedInAgent() throws Exception {
        //given
        AgentsAction agentsAction = new AgentsAction()
                .setActionId("id-2");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "agents", "agent"))
                .awaitEvent("AgentLogin", "Agent", "asterisk-java-it-agent")
                .registerAction(agentsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Agents will follow");

        assertThat(response.getResponseEvents(AgentsEvent.class))
                .extracting(AgentsEvent::getAgent, AgentsEvent::getName, AgentsEvent::getStatus, AgentsEvent::getUniqueId)
                .containsExactly(tuple("asterisk-java-it-agent", "Asterisk Java Agent", AgentsEvent.AgentStatus.AGENT_IDLE,
                        "agents-2"));
        assertThat(response.getResponseEvents(AgentsEvent.class).get(0).getLoggedInTime()).isNotNull();
        assertThat(response.getResponseEvents(AgentsCompleteEvent.class))
                .extracting(AgentsCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
