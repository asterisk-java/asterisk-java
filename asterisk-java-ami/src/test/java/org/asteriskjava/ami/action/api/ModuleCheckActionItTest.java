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

import org.asteriskjava.ami.action.api.response.ModuleCheckActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.ERROR;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ModuleCheckActionItTest extends BaseActionItTest {
    @Test
    void shouldCheckLoadedModule() throws Exception {
        //given
        ModuleCheckAction moduleCheckAction = new ModuleCheckAction()
                .setActionId("id-1")
                .setModule("res_parking");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(moduleCheckAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ModuleCheckActionResponse actual = responseRecorder.getRecorderResponse("id-1", ModuleCheckActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getVersion()).isEmpty();
    }

    @Test
    void shouldReturnErrorForModuleNotLoaded() throws Exception {
        //given
        ModuleCheckAction moduleCheckAction = new ModuleCheckAction()
                .setActionId("id-1")
                .setModule("asterisk_java_no_such_module");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(moduleCheckAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ModuleCheckActionResponse actual = responseRecorder.getRecorderResponse("id-1", ModuleCheckActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(ERROR);
        assertThat(actual.getMessage()).isEqualTo("Module not loaded");
    }
}
