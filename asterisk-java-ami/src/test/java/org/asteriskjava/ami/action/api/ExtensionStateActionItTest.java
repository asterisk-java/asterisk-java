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

import org.asteriskjava.ami.action.api.response.ExtensionStateActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ExtensionState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ExtensionStateActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnStateOfExtension() throws Exception {
        //given
        cli("devstate change Custom:asterisk-java-it-102 INUSE");
        ExtensionStateAction extensionStateAction = new ExtensionStateAction()
                .setActionId("id-1")
                .setExtension("102")
                .setContext(CONTEXT);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(extensionStateAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ExtensionStateActionResponse actual = responseRecorder.getRecorderResponse("id-1", ExtensionStateActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Extension Status");
        assertThat(actual.getExtension()).isEqualTo("102");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getHint()).isEqualTo("Custom:asterisk-java-it-102");
        assertThat(actual.getStatus()).isEqualTo(ExtensionState.INUSE);
        assertThat(actual.getStatusText()).isEqualTo("InUse");
    }
}
