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

import org.asteriskjava.ami.action.api.AgiAction;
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
class AgiExecStartEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveAgiExecStart() throws Exception {
        //given
        AgiAction agiAction = new AgiAction()
                .setActionId("id-2")
                .setChannel("agi-exec-start-2")
                .setCommand("GET VARIABLE CHANNEL")
                .setCommandId("command-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "agi-exec-start", "agi"))
                .awaitEvent(AsyncAgiStartEvent.class, "Uniqueid", "agi-exec-start-2")
                .registerAction(agiAction)
                .awaitEvent(AgiExecStartEvent.class, "Uniqueid", "agi-exec-start-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        AgiExecStartEvent actual = responseRecorder.getEvent(AgiExecStartEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.AGI, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/agi@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("agi-exec-start-2");
        assertThat(actual.getCommand()).isEqualTo("GET VARIABLE CHANNEL");
        assertThat(actual.getCommandId()).isNotEmpty();
    }
}
