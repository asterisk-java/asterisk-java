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
import org.asteriskjava.ami.action.api.CommandAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.action.api.response.PresenceState;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class PresenceStatusEventItTest extends BaseActionItTest {
    @Test
    void shouldReceivePresenceStatus() throws Exception {
        //given
        CommandAction availableAction = new CommandAction()
                .setActionId("id-1")
                .setCommand("presencestate change CustomPresence:asterisk-java-it-101 available");

        CommandAction dndAction = new CommandAction()
                .setActionId("id-2")
                .setCommand("presencestate change CustomPresence:asterisk-java-it-101 dnd,meeting,later");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(availableAction)
                .registerAction(dndAction)
                .awaitEvent(PresenceStatusEvent.class, "Exten", "101", "Status", "dnd");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        PresenceStatusEvent actual = responseRecorder.getEvent(PresenceStatusEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getExtension()).isEqualTo("101");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getHint()).isEqualTo("Custom:asterisk-java-it-101,CustomPresence:asterisk-java-it-101");
        assertThat(actual.getStatus()).isEqualTo(PresenceState.DND);
        assertThat(actual.getSubtype()).isEqualTo("meeting");
        assertThat(actual.getMessage()).isEqualTo("later");
    }
}
