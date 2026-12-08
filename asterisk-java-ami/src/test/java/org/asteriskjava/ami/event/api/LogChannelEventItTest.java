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
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class LogChannelEventItTest extends BaseActionItTest {
    @Disabled("Asterisk sends it only when writing to a log file fails or such a log channel is enabled again")
    @Test
    void shouldReceiveLogChannel() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .awaitEvent(LogChannelEvent.class);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        LogChannelEvent actual = responseRecorder.getEvent(LogChannelEvent.class);
        assertThat(actual.getEvent()).isNotEmpty();
    }
}
