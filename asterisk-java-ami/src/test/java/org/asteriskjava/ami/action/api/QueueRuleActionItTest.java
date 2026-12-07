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

import org.asteriskjava.ami.action.api.response.QueueRuleActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class QueueRuleActionItTest extends BaseActionItTest {
    @Test
    void shouldListRule() throws Exception {
        //given
        QueueRuleAction queueRuleAction = new QueueRuleAction()
                .setActionId("id-1")
                .setRule("asterisk-java-it-rule");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(queueRuleAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        QueueRuleActionResponse actual = responseRecorder.getRecorderResponse("id-1", QueueRuleActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getRuleList()).containsExactly("asterisk-java-it-rule");
        assertThat(actual.getRule()).containsExactly("30,+3,+0", "60,10,5");
    }
}
