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
import org.asteriskjava.ami.action.api.PjsipRegisterAction;
import org.asteriskjava.ami.action.api.PjsipUnregisterAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class RegistryEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveRegistry() throws Exception {
        //given
        PjsipUnregisterAction pjsipUnregisterAction = new PjsipUnregisterAction()
                .setActionId("id-1")
                .setRegistration("asterisk-java-it-registration");

        PjsipRegisterAction pjsipRegisterAction = new PjsipRegisterAction()
                .setActionId("id-2")
                .setRegistration("asterisk-java-it-registration");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(pjsipUnregisterAction)
                .awaitEvent(RegistryEvent.class, "Status", "Unregistered")
                .registerAction(pjsipRegisterAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        RegistryEvent actual = responseRecorder.getEvent(RegistryEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SYSTEM, EventMask.ALL);
        assertThat(actual.getChannelType()).isEqualTo("PJSIP");
        assertThat(actual.getUsername()).isEqualTo("sip:asterisk-java-it@127.0.0.1:5060");
        assertThat(actual.getDomain()).isEqualTo("sip:127.0.0.1:5060");
        assertThat(actual.getStatus()).isEqualTo(RegistryEvent.Status.UNREGISTERED);
    }
}
