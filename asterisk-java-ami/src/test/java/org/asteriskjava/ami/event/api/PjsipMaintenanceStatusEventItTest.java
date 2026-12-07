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
import org.asteriskjava.ami.action.api.PjsipSetMaintenanceAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class PjsipMaintenanceStatusEventItTest extends BaseActionItTest {
    @Test
    void shouldReceivePjsipMaintenanceStatus() throws Exception {
        //given
        PjsipSetMaintenanceAction enableAction = new PjsipSetMaintenanceAction()
                .setActionId("id-1")
                .setEndpoint("asterisk-java-it")
                .setState(true);

        PjsipSetMaintenanceAction disableAction = new PjsipSetMaintenanceAction()
                .setActionId("id-2")
                .setEndpoint("asterisk-java-it")
                .setState(false);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(enableAction)
                .awaitEvent(PjsipMaintenanceStatusEvent.class, "Endpoint", "asterisk-java-it", "Status", "enabled")
                .registerAction(disableAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        PjsipMaintenanceStatusEvent actual = responseRecorder.getEvent(PjsipMaintenanceStatusEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SYSTEM, EventMask.ALL);
        assertThat(actual.getEndpoint()).isEqualTo("asterisk-java-it");
        assertThat(actual.getStatus()).isEqualTo(PjsipMaintenanceStatusEvent.MaintenanceStatus.ENABLED);
        assertThat(actual.getActionId()).isNull();
    }
}
