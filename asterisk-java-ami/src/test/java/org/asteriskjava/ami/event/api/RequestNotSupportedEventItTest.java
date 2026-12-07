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
class RequestNotSupportedEventItTest extends BaseActionItTest {
    @Disabled("PJSIP sends it for a REGISTER to an AOR that the endpoint does not have; the test PJSIP configuration has a single endpoint and the PJSIP list tests depend on it")
    @Test
    void shouldReceiveRequestNotSupported() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .awaitEvent(RequestNotSupportedEvent.class);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        RequestNotSupportedEvent actual = responseRecorder.getEvent(RequestNotSupportedEvent.class);
        assertThat(actual.getEvent()).isNotEmpty();
    }
}
