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
import org.asteriskjava.ami.action.api.response.GetVarActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class QueueChangePriorityCallerActionItTest extends BaseActionItTest {
    @Test
    void shouldChangePriorityOfCaller() throws Exception {
        //given
        GetVarAction getVarAction = new GetVarAction()
                .setActionId("id-2")
                .setChannel("queue-change-priority-2")
                .setVariable("CHANNEL(name)");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "queue-change-priority", "queue"))
                .awaitEvent("QueueCallerJoin", "Uniqueid", "queue-change-priority-2")
                .registerAction(getVarAction)
                .registerAction(QueueChangePriorityCallerAction.class, previousResponse -> {
                    return new QueueChangePriorityCallerAction()
                            .setActionId("id-3")
                            .setQueue("asterisk-java-test-queue")
                            .setCaller(((GetVarActionResponse) previousResponse).getValue())
                            .setPriority(5)
                            .setImmediate(true);
                });

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-3", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Priority change for caller on queue");
    }
}
