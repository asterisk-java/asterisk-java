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
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class SuccessfulAuthEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveSuccessfulAuth() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .perform(() -> onAnotherConnection(new LoginAction("asterisk-java-it-limited", "123qwe")))
                .awaitEvent(SuccessfulAuthEvent.class, "AccountID", "asterisk-java-it-limited");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        SuccessfulAuthEvent actual = responseRecorder.getEvent(SuccessfulAuthEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SECURITY, EventMask.ALL);
        assertThat(actual.getEventTime()).isNotNull();
        assertThat(actual.getSeverity()).isEqualTo(SecurityEventSeverity.INFORMATIONAL);
        assertThat(actual.getService()).isEqualTo("AMI");
        assertThat(actual.getEventVersion()).isEqualTo(1);
        assertThat(actual.getSessionId()).isNotEmpty();
        assertThat(actual.getLocalAddress()).startsWith("IPV4/TCP/");
        assertThat(actual.getRemoteAddress()).startsWith("IPV4/TCP/");
        assertThat(actual.getAccountId()).isEqualTo("asterisk-java-it-limited");
        assertThat(actual.getSessionTime()).isNotNull();
        assertThat(actual.getUsingPassword()).isFalse();
    }
}
