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
import org.asteriskjava.ami.action.api.HangupAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class CdrEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveCdr() throws Exception {
        //given
        HangupAction hangupAction = new HangupAction()
                .setActionId("id-2")
                .setChannel("cdr-event");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "cdr-event", "wait"))
                .registerAction(hangupAction)
                .awaitEvent(CdrEvent.class, "UniqueID", "cdr-event");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        CdrEvent actual = responseRecorder.getEvent(CdrEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CDR, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/wait@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getUniqueId()).isEqualTo("cdr-event");
        assertThat(actual.getDestination()).isEqualTo("wait");
        assertThat(actual.getDestinationContext()).isEqualTo(CONTEXT);
        assertThat(actual.getLastApplication()).isEqualTo("Wait");
        assertThat(actual.getLastData()).isEqualTo("30");
        assertThat(actual.getStartTime()).isNotNull();
        assertThat(actual.getAnswerTime()).isNotNull();
        assertThat(actual.getEndTime()).isNotNull();
        assertThat(actual.getDuration()).isGreaterThanOrEqualTo(Duration.ZERO);
        assertThat(actual.getBillableSeconds()).isGreaterThanOrEqualTo(Duration.ZERO);
        assertThat(actual.getDisposition()).isEqualTo(CdrEvent.Disposition.ANSWERED);
        assertThat(actual.getAmaFlags()).isEqualTo(AmaFlags.DOCUMENTATION);
    }
}
