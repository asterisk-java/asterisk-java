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
import org.asteriskjava.ami.action.api.response.ContactStatus;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ContactStatusEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveContactStatus() throws Exception {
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
                .awaitEvent(ContactStatusEvent.class, "ContactStatus", "Removed")
                .registerAction(pjsipRegisterAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ContactStatusEvent actual = responseRecorder.getEvent(ContactStatusEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SYSTEM, EventMask.ALL);
        assertThat(actual.getUri()).isEqualTo("sip:s@127.0.0.1:5060");
        assertThat(actual.getContactStatus()).isEqualTo(ContactStatus.REMOVED);
        assertThat(actual.getAor()).isEqualTo("asterisk-java-it");
        assertThat(actual.getEndpointName()).isEqualTo("asterisk-java-it");
        assertThat(actual.getRoundtripUsec()).isEqualTo(Duration.ZERO);
    }
}
