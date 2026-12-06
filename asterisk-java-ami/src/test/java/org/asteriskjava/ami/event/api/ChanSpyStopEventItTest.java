/*
 * Copyright 2004-2023 Asterisk Java contributors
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

class ChanSpyStopEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveChanSpyStop() throws Exception {
        //given
        HangupAction hangupAction = new HangupAction()
                .setActionId("id-3")
                .setChannel("spy-target-chan-spy-stop");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "spy-target-chan-spy-stop", "spy-target"))
                .registerAction(originate("id-2", "chan-spy-stop", "chanspy"))
                .awaitEvent(ChanSpyStartEvent.class, "SpyerUniqueid", "chan-spy-stop-2")
                .registerAction(hangupAction)
                .awaitEvent(ChanSpyStopEvent.class, "SpyerUniqueid", "chan-spy-stop-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ChanSpyStopEvent actual = responseRecorder.getEvent(ChanSpyStopEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getSpyerChannel()).startsWith("Local/chanspy@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getSpyerUniqueId()).isEqualTo("chan-spy-stop-2");
        assertThat(actual.getSpyerChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getSpyeeChannel()).startsWith("Local/spy-target@asterisk-java-it-");
        assertThat(actual.getSpyeeContext()).isEqualTo(CONTEXT);
    }
}
