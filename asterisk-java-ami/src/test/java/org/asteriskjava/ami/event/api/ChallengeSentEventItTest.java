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
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ChallengeSentEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveChallengeSent() throws Exception {
        //given
        PjsipRegisterAction pjsipRegisterAction = new PjsipRegisterAction()
                .setActionId("id-1")
                .setRegistration("asterisk-java-it-registration");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(pjsipRegisterAction)
                .awaitEvent(ChallengeSentEvent.class, "Service", "PJSIP");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ChallengeSentEvent actual = responseRecorder.getEvent(ChallengeSentEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SECURITY, EventMask.ALL);
        assertThat(actual.getEventTime()).isNotNull();
        assertThat(actual.getSeverity()).isEqualTo(SecurityEventSeverity.INFORMATIONAL);
        assertThat(actual.getService()).isEqualTo("PJSIP");
        assertThat(actual.getEventVersion()).isEqualTo(1);
        assertThat(actual.getSessionId()).isNotEmpty();
        assertThat(actual.getLocalAddress()).startsWith("IPV4/UDP/");
        assertThat(actual.getRemoteAddress()).startsWith("IPV4/UDP/");
        assertThat(actual.getAccountId()).isEqualTo("asterisk-java-it");
        assertThat(actual.getChallenge()).isEmpty();
    }
}
