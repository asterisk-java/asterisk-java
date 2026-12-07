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
class DialBeginEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveDialBegin() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "dial-begin", "dial-ringing"))
                .awaitEvent(DialBeginEvent.class, "Uniqueid", "dial-begin-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DialBeginEvent actual = responseRecorder.getEvent(DialBeginEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/dial-ringing@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("dial-begin-2");
        assertThat(actual.getDestChannel()).startsWith("Local/ringing@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getDestChannelState()).isIn(ChannelState.DOWN, ChannelState.RINGING);
        assertThat(actual.getDestContext()).isEqualTo(CONTEXT);
        assertThat(actual.getDestLinkedId()).isEqualTo("dial-begin");
        assertThat(actual.getDialString()).isEqualTo("ringing@asterisk-java-it/n");
    }
}
