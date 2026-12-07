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
import org.asteriskjava.ami.action.api.QueueAddAction;
import org.asteriskjava.ami.action.api.QueuePenaltyAction;
import org.asteriskjava.ami.action.api.QueueRemoveAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class QueueMemberPenaltyEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveQueueMemberPenalty() throws Exception {
        //given
        QueueAddAction queueAddAction = new QueueAddAction()
                .setActionId("id-1")
                .setQueue("asterisk-java-it-members-queue")
                .setInterface("Local/queue-member-penalty@asterisk-java-it")
                .setMemberName("Asterisk Java")
                .setPenalty(2);

            QueuePenaltyAction queuePenaltyAction = new QueuePenaltyAction()
                    .setActionId("id-2")
                    .setQueue("asterisk-java-it-members-queue")
                    .setInterface("Local/queue-member-penalty@asterisk-java-it")
                    .setPenalty(5);

        QueueRemoveAction queueRemoveAction = new QueueRemoveAction()
                .setActionId("id-3")
                .setQueue("asterisk-java-it-members-queue")
                .setInterface("Local/queue-member-penalty@asterisk-java-it");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(queueAddAction)
                .registerAction(queuePenaltyAction)
                .awaitEvent(QueueMemberPenaltyEvent.class, "Interface", "Local/queue-member-penalty@asterisk-java-it")
                .registerAction(queueRemoveAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        QueueMemberPenaltyEvent actual = responseRecorder.getEvent(QueueMemberPenaltyEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.AGENT, EventMask.ALL);
        assertThat(actual.getQueue()).isEqualTo("asterisk-java-it-members-queue");
        assertThat(actual.getMemberName()).isEqualTo("Asterisk Java");
        assertThat(actual.getInterface()).isEqualTo("Local/queue-member-penalty@asterisk-java-it");
        assertThat(actual.getStateInterface()).isEqualTo("Local/queue-member-penalty@asterisk-java-it");
        assertThat(actual.getMembership()).isEqualTo(QueueMembership.DYNAMIC);
        assertThat(actual.getPenalty()).isEqualTo(5);
        assertThat(actual.getCallsTaken()).isZero();
        assertThat(actual.getLastCall()).isEqualTo(Instant.EPOCH);
        assertThat(actual.getLoginTime()).isAfter(Instant.EPOCH);
        assertThat(actual.getInCall()).isFalse();
        assertThat(actual.getStatus()).isNotNull();
        assertThat(actual.getPaused()).isFalse();
        assertThat(actual.getWrapupTime()).isEqualTo(Duration.ZERO);
    }
}
