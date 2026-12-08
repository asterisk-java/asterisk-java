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

import org.asteriskjava.ami.action.api.response.PresenceState;
import org.asteriskjava.ami.action.api.response.PresenceStateActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class PresenceStateActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnPresenceState() throws Exception {
        //given
        cli("presencestate change CustomPresence:asterisk-java-it-presence AWAY,lunch,back-soon");
        PresenceStateAction presenceStateAction = new PresenceStateAction()
                .setActionId("id-1")
                .setProvider("CustomPresence:asterisk-java-it-presence");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(presenceStateAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        PresenceStateActionResponse actual = responseRecorder.getRecorderResponse("id-1", PresenceStateActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Presence State");
        assertThat(actual.getState()).isEqualTo(PresenceState.AWAY);
        assertThat(actual.getSubtype()).isEqualTo("lunch");
        assertThat(actual.getPresenceMessage()).isEqualTo("back-soon");
    }
}
