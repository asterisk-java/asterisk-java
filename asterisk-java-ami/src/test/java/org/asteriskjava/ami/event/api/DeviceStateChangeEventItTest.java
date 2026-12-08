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
import org.asteriskjava.ami.action.api.CommandAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.DeviceState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class DeviceStateChangeEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveDeviceStateChange() throws Exception {
        //given
        CommandAction commandAction = new CommandAction()
                .setActionId("id-1")
                .setCommand("devstate change Custom:asterisk-java-it-device-event BUSY");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(commandAction)
                .awaitEvent(DeviceStateChangeEvent.class, "Device", "Custom:asterisk-java-it-device-event");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DeviceStateChangeEvent actual = responseRecorder.getEvent(DeviceStateChangeEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getDevice()).isEqualTo("Custom:asterisk-java-it-device-event");
        assertThat(actual.getState()).isEqualTo(DeviceState.BUSY);
        assertThat(actual.getActionId()).isNull();
    }
}
