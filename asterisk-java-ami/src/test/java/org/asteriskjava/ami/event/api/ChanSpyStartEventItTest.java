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

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ChanSpyStartEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveChanSpyStart() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "spy-target-chan-spy-start", "spy-target"))
                .registerAction(originate("id-2", "chan-spy-start", "chanspy"))
                .awaitEvent(ChanSpyStartEvent.class, "SpyerUniqueid", "chan-spy-start-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ChanSpyStartEvent actual = responseRecorder.getEvent(ChanSpyStartEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getSpyerChannel()).startsWith("Local/chanspy@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getSpyerUniqueId()).isEqualTo("chan-spy-start-2");
        assertThat(actual.getSpyerChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getSpyeeChannel()).startsWith("Local/spy-target@asterisk-java-it-");
        assertThat(actual.getSpyeeContext()).isEqualTo(CONTEXT);
    }
}
