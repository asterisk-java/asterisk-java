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
class ReloadEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveReload() throws Exception {
        //given
        ModuleLoadAction moduleLoadAction = new ModuleLoadAction()
                .setActionId("id-1")
                .setModule("res_parking.so")
                .setLoadType(ModuleLoadAction.LoadType.RELOAD);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(moduleLoadAction)
                .awaitEvent(ReloadEvent.class, "Module", "res_parking.so");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ReloadEvent actual = responseRecorder.getEvent(ReloadEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SYSTEM, EventMask.ALL);
        assertThat(actual.getModule()).isEqualTo("res_parking.so");
        assertThat(actual.getStatus()).isEqualTo(ReloadEvent.Status.SUCCESS);
    }
}
