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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.WaitEventCompleteEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class WaitEventActionItTest extends BaseActionItTest {
    @Test
    void shouldWaitForEvents() throws Exception {
        //given
        WaitEventAction waitEventAction = new WaitEventAction()
                .setActionId("id-1")
                .setTimeout(Duration.ofSeconds(1));

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(waitEventAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        DefaultActionResponse actual = response.getResponse(DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Waiting for Event completed.");

        assertThat(response.getResponseEvents(WaitEventCompleteEvent.class))
                .extracting(WaitEventCompleteEvent::getEvent, WaitEventCompleteEvent::getActionId)
                .containsExactly(tuple("WaitEventComplete", "id-1"));
    }
}
