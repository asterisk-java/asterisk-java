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
import org.asteriskjava.ami.action.api.response.event.QueueEntryEvent;
import org.asteriskjava.ami.action.api.response.event.QueueMemberEvent;
import org.asteriskjava.ami.action.api.response.event.QueueParamsEvent;
import org.asteriskjava.ami.action.api.response.event.QueueStatusCompleteEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class QueueStatusActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnStatusOfQueue() throws Exception {
        //given
        QueueAddAction queueAddAction = new QueueAddAction()
                .setActionId("id-1")
                .setQueue("asterisk-java-test-queue")
                .setInterface("Local/queue-status@asterisk-java-it")
                .setMemberName("Asterisk Java")
                .setPenalty(2)
                .setPaused(true);

        QueueStatusAction queueStatusAction = new QueueStatusAction()
                .setActionId("id-3")
                .setQueue("asterisk-java-test-queue");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(queueAddAction)
                .registerAction(originate("id-2", "queue-status", "queue"))
                .awaitEvent("QueueCallerJoin", "Uniqueid", "queue-status-2")
                .registerAction(queueStatusAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-3");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Queue status will follow");

        assertThat(response.getResponseEvents(QueueParamsEvent.class))
                .extracting(QueueParamsEvent::getQueue, QueueParamsEvent::getStrategy, QueueParamsEvent::getCalls)
                .containsExactly(tuple("asterisk-java-test-queue", QueueParamsEvent.Strategy.LEAST_RECENT, 1));
        assertThat(response.getResponseEvents(QueueMemberEvent.class))
                .extracting(QueueMemberEvent::getName, QueueMemberEvent::getLocation, QueueMemberEvent::getMembership,
                        QueueMemberEvent::getPenalty, QueueMemberEvent::getPaused)
                .contains(tuple("Asterisk Java", "Local/queue-status@asterisk-java-it", "dynamic", 2, true));
        assertThat(response.getResponseEvents(QueueEntryEvent.class))
                .extracting(QueueEntryEvent::getQueue, QueueEntryEvent::getPosition, QueueEntryEvent::getUniqueId)
                .containsExactly(tuple("asterisk-java-test-queue", 1, "queue-status-2"));
        assertThat(response.getResponseEvents(QueueStatusCompleteEvent.class))
                .extracting(QueueStatusCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
