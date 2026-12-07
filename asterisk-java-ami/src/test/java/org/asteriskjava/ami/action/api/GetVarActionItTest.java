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

import org.asteriskjava.ami.action.api.response.GetVarActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class GetVarActionItTest extends BaseActionItTest {
    @Test
    void shouldGetChannelVariable() throws Exception {
        //given
        GetVarAction getVarAction = new GetVarAction()
                .setActionId("id-2")
                .setChannel("get-var")
                .setVariable("CHANNEL(name)");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "get-var", "wait"))
                .registerAction(getVarAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        GetVarActionResponse actual = responseRecorder.getRecorderResponse("id-2", GetVarActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getVariable()).isEqualTo("CHANNEL(name)");
        assertThat(actual.getValue()).startsWith("Local/wait@asterisk-java-it-").endsWith(";1");
    }

    @Test
    void shouldGetEmptyValueOfUnknownGlobalVariable() throws Exception {
        //given
        GetVarAction getVarAction = new GetVarAction()
                .setActionId("id-1")
                .setVariable("ASTERISK_JAVA_IT_NO_SUCH_VARIABLE");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(getVarAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        GetVarActionResponse actual = responseRecorder.getRecorderResponse("id-1", GetVarActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getVariable()).isEqualTo("ASTERISK_JAVA_IT_NO_SUCH_VARIABLE");
        assertThat(actual.getValue()).isEmpty();
    }
}
