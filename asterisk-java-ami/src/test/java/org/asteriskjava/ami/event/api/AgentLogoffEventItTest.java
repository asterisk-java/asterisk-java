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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.action.api.AgentLogoffAction;
import org.asteriskjava.ami.action.api.BaseActionItTest;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class AgentLogoffEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveAgentLogoff() throws Exception {
        //given
        AgentLogoffAction agentLogoffAction = new AgentLogoffAction()
                .setActionId("id-2")
                .setAgent("asterisk-java-it-agent")
                .setSoft(true);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "agent-logoff-event", "agent"))
                .awaitEvent(AgentLoginEvent.class, "Uniqueid", "agent-logoff-event-2")
                .registerAction(agentLogoffAction)
                .awaitEvent(AgentLogoffEvent.class, "Uniqueid", "agent-logoff-event-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        AgentLogoffEvent actual = responseRecorder.getEvent(AgentLogoffEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.AGENT, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/agent@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("agent-logoff-event-2");
        assertThat(actual.getAgent()).isEqualTo("asterisk-java-it-agent");
        assertThat(actual.getLoginTime()).isNotNull();
    }
}
