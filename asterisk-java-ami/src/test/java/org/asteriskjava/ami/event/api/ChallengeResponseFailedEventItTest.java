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

import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.BaseActionItTest;
import org.asteriskjava.ami.action.api.ChallengeAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ChallengeResponseFailedEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveChallengeResponseFailed() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .perform(() -> onAnotherConnection(new ChallengeAction().setAuthType(AuthType.MD5), new LoginAction("asterisk-java-it-limited", AuthType.MD5, "0".repeat(32))))
                .awaitEvent(ChallengeResponseFailedEvent.class, "Response", "00000000000000000000000000000000");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ChallengeResponseFailedEvent actual = responseRecorder.getEvent(ChallengeResponseFailedEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.SECURITY, EventMask.ALL);
        assertThat(actual.getEventTime()).isNotNull();
        assertThat(actual.getSeverity()).isEqualTo(SecurityEventSeverity.ERROR);
        assertThat(actual.getService()).isEqualTo("AMI");
        assertThat(actual.getEventVersion()).isEqualTo(1);
        assertThat(actual.getSessionId()).isNotEmpty();
        assertThat(actual.getLocalAddress()).startsWith("IPV4/TCP/");
        assertThat(actual.getRemoteAddress()).startsWith("IPV4/TCP/");
        assertThat(actual.getSessionTime()).isNotNull();
        assertThat(actual.getChallenge()).isNotEmpty();
        assertThat(actual.getResponse()).isEqualTo("00000000000000000000000000000000");
        assertThat(actual.getExpectedResponse()).hasSize(32);
    }
}
