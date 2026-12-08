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

import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.PjsipMaintenanceStatusCompleteEvent;
import org.asteriskjava.ami.event.api.PjsipMaintenanceStatusEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class PjsipShowMaintenanceActionItTest extends BaseActionItTest {
    @Test
    void shouldListEndpointsInMaintenance() throws Exception {
        //given
        PjsipSetMaintenanceAction enableAction = new PjsipSetMaintenanceAction()
                .setActionId("id-1")
                .setEndpoint("asterisk-java-it")
                .setState(true);

        PjsipShowMaintenanceAction pjsipShowMaintenanceAction = new PjsipShowMaintenanceAction()
                .setActionId("id-2");

        PjsipSetMaintenanceAction disableAction = new PjsipSetMaintenanceAction()
                .setActionId("id-3")
                .setEndpoint("asterisk-java-it")
                .setState(false);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(enableAction)
                .registerAction(pjsipShowMaintenanceAction)
                .registerAction(disableAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Maintenance status events follow");

        assertThat(response.getResponseEvents(PjsipMaintenanceStatusEvent.class))
                .extracting(PjsipMaintenanceStatusEvent::getEndpoint, PjsipMaintenanceStatusEvent::getStatus)
                .containsExactly(tuple("asterisk-java-it", PjsipMaintenanceStatusEvent.MaintenanceStatus.ENABLED));
        assertThat(response.getResponseEvents(PjsipMaintenanceStatusCompleteEvent.class))
                .extracting(PjsipMaintenanceStatusCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
