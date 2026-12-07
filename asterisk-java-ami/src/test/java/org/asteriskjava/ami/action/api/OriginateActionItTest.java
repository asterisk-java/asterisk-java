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
import org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class OriginateActionItTest extends BaseActionItTest {
    @Test
    void shouldOriginateCall() throws Exception {
        //given
        OriginateAction originateAction = originate("id-1", "originate", "wait");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originateAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-1", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Originate successfully queued");
    }

    @Test
    void shouldOriginateCallToPriorityLabel() throws Exception {
        //given
        OriginateAction originateAction = originate("id-1", "originate-label", "wait")
                .setApplication(null)
                .setData(null)
                .setContext(CONTEXT)
                .setExtension("wait")
                .setPriority("start");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originateAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-1", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Originate successfully queued");
    }

    @Test
    void shouldSendOriginateResponseForAsyncOriginate() throws Exception {
        //given
        OriginateAction originateAction = originate("id-1", "originate-async", "wait")
                .setAsync(true)
                .setTimeout(Duration.ofSeconds(5))
                .setCallerId("Asterisk Java <100>")
                .setVariables(Map.of("ASTERISK_JAVA_IT", "a=b"))
                .setCodecs(List.of("ulaw", "alaw"));

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originateAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        DefaultActionResponse actual = response.getResponse(DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Originate successfully queued");

        assertThat(response.getResponseEvents(OriginateResponseEvent.class))
                .extracting(OriginateResponseEvent::getResponse, OriginateResponseEvent::getUniqueId,
                        OriginateResponseEvent::getApplication, OriginateResponseEvent::getData, OriginateResponseEvent::getReason,
                        OriginateResponseEvent::getCallerIdNum, OriginateResponseEvent::getCallerIdName)
                .containsExactly(tuple(OriginateResponseEvent.OriginateResult.SUCCESS, "originate-async", "Wait", "30", 4, "100",
                        "Asterisk Java"));
    }

    @Test
    void shouldSendFailureForAsyncOriginateToMissingExtension() throws Exception {
        //given
        OriginateAction originateAction = originate("id-1", "originate-failure", "asterisk-java-it-no-such-extension")
                .setAsync(true);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originateAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        assertThat(response.getResponseEvents(OriginateResponseEvent.class))
                .extracting(OriginateResponseEvent::getResponse, OriginateResponseEvent::getReason)
                .containsExactly(tuple(OriginateResponseEvent.OriginateResult.FAILURE, 0));
    }
}
