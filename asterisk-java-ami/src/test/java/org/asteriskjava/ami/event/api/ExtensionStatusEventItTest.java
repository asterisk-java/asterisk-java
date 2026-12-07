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
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ExtensionState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ExtensionStatusEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveExtensionStatus() throws Exception {
        //given
        CommandAction notInUseAction = new CommandAction()
                .setActionId("id-1")
                .setCommand("devstate change Custom:asterisk-java-it-102 NOT_INUSE");

        CommandAction inUseAction = new CommandAction()
                .setActionId("id-2")
                .setCommand("devstate change Custom:asterisk-java-it-102 INUSE");

        CommandAction resetAction = new CommandAction()
                .setActionId("id-3")
                .setCommand("devstate change Custom:asterisk-java-it-102 NOT_INUSE");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(notInUseAction)
                .registerAction(inUseAction)
                .awaitEvent(ExtensionStatusEvent.class, "Exten", "102", "Status", "1")
                .registerAction(resetAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ExtensionStatusEvent actual = responseRecorder.getEvent(ExtensionStatusEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getExtension()).isEqualTo("102");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getHint()).isEqualTo("Custom:asterisk-java-it-102");
        assertThat(actual.getStatus()).isEqualTo(ExtensionState.INUSE);
        assertThat(actual.getStatusText()).isEqualTo("InUse");
    }
}
