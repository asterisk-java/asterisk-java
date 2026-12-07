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

import org.asteriskjava.ami.action.api.BaseActionItTest;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class AgentRingNoAnswerEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveAgentRingNoAnswer() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "agent-ring-no-answer", "queue-no-answer-caller"))
                .awaitEvent(AgentRingNoAnswerEvent.class, "Uniqueid", "agent-ring-no-answer-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        AgentRingNoAnswerEvent actual = responseRecorder.getEvent(AgentRingNoAnswerEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.AGENT, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/queue-no-answer-caller@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("agent-ring-no-answer-2");
        assertThat(actual.getQueue()).isEqualTo("asterisk-java-it-no-answer-queue");
        assertThat(actual.getInterface()).isEqualTo("Local/queue-no-answer@asterisk-java-it/n");
        assertThat(actual.getMemberName()).isEqualTo("Local/queue-no-answer@asterisk-java-it/n");
        assertThat(actual.getDestChannel()).startsWith("Local/queue-no-answer@asterisk-java-it-");
        assertThat(actual.getDestContext()).isEqualTo(CONTEXT);
        assertThat(actual.getRingTime()).isBetween(Duration.ofMillis(500), Duration.ofSeconds(3));
    }
}
