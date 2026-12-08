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

import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.QueueSummaryCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.QueueSummaryEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class QueueSummaryActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnSummaryOfQueue() throws Exception {
        //given
        QueueSummaryAction queueSummaryAction = new QueueSummaryAction()
                .setActionId("id-2")
                .setQueue("asterisk-java-test-queue");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "queue-summary", "queue"))
                .awaitEvent("QueueCallerJoin", "Uniqueid", "queue-summary-2")
                .registerAction(queueSummaryAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Queue summary will follow");

        assertThat(response.getResponseEvents(QueueSummaryEvent.class))
                .extracting(QueueSummaryEvent::getQueue, QueueSummaryEvent::getCallers)
                .containsExactly(tuple("asterisk-java-test-queue", 1));
        assertThat(response.getResponseEvents(QueueSummaryCompleteEvent.class))
                .extracting(QueueSummaryCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
