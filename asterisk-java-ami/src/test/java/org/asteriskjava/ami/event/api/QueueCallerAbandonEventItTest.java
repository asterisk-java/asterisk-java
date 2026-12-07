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
import org.asteriskjava.ami.action.api.HangupAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class QueueCallerAbandonEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveQueueCallerAbandon() throws Exception {
        //given
        HangupAction hangupAction = new HangupAction()
                .setActionId("id-2")
                .setChannel("queue-caller-abandon");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "queue-caller-abandon", "queue-no-answer-caller"))
                .awaitEvent(AgentCalledEvent.class, "Uniqueid", "queue-caller-abandon-2")
                .registerAction(hangupAction)
                .awaitEvent(QueueCallerAbandonEvent.class, "Uniqueid", "queue-caller-abandon-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        QueueCallerAbandonEvent actual = responseRecorder.getEvent(QueueCallerAbandonEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.AGENT, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/queue-no-answer-caller@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("queue-caller-abandon-2");
        assertThat(actual.getQueue()).isEqualTo("asterisk-java-it-no-answer-queue");
        assertThat(actual.getPosition()).isEqualTo(1);
        assertThat(actual.getOriginalPosition()).isEqualTo(1);
        assertThat(actual.getHoldTime()).isNotNull();
    }
}
