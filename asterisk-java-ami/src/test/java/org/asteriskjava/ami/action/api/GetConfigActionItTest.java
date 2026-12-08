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

import org.asteriskjava.ami.action.api.response.GetConfigActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class GetConfigActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnCategoryWithLines() throws Exception {
        //given
        GetConfigAction getConfigAction = new GetConfigAction()
                .setActionId("id-1")
                .setFilename("voicemail.conf")
                .setCategory(CONTEXT);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(getConfigAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        GetConfigActionResponse actual = responseRecorder.getRecorderResponse("id-1", GetConfigActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getCategories()).containsExactly(CONTEXT);
        assertThat(actual.getLines(0)).contains("1000=1234,Asterisk Java,,,attach=no", "1001=1234,Asterisk Java Second,,,attach=no");
        assertThat(actual.getLines(1)).isEmpty();
    }
}
