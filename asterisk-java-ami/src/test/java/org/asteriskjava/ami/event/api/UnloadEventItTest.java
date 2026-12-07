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
import org.asteriskjava.ami.action.api.ModuleLoadAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class UnloadEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveUnload() throws Exception {
        //given
        ModuleLoadAction unloadAction = new ModuleLoadAction()
                .setActionId("id-1")
                .setModule("app_morsecode.so")
                .setLoadType(ModuleLoadAction.LoadType.UNLOAD);

        ModuleLoadAction loadAction = new ModuleLoadAction()
                .setActionId("id-2")
                .setModule("app_morsecode.so")
                .setLoadType(ModuleLoadAction.LoadType.LOAD);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(unloadAction)
                .awaitEvent(UnloadEvent.class, "Module", "app_morsecode.so")
                .registerAction(loadAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        UnloadEvent actual = responseRecorder.getEvent(UnloadEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SYSTEM, EventMask.ALL);
        assertThat(actual.getModule()).isEqualTo("app_morsecode.so");
        assertThat(actual.getStatus()).isEqualTo(UnloadEvent.Status.SUCCESS);
    }
}
