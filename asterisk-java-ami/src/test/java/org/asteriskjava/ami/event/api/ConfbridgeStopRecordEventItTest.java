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
import org.asteriskjava.ami.action.api.ConfbridgeStartRecordAction;
import org.asteriskjava.ami.action.api.ConfbridgeStopRecordAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ConfbridgeStopRecordEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveConfbridgeStopRecord() throws Exception {
        //given
        ConfbridgeStartRecordAction confbridgeStartRecordAction = new ConfbridgeStartRecordAction()
                .setActionId("id-2")
                .setConference("asterisk-java-it-events");

            ConfbridgeStopRecordAction confbridgeStopRecordAction = new ConfbridgeStopRecordAction()
                    .setActionId("id-3")
                    .setConference("asterisk-java-it-events");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-confbridge-stop-record-event", "confbridge-stop-record-event", "confbridge-events"))
                .awaitEvent(ConfbridgeJoinEvent.class, "Uniqueid", "confbridge-stop-record-event-2")
                .registerAction(confbridgeStartRecordAction)
                .registerAction(confbridgeStopRecordAction)
                .awaitEvent(ConfbridgeStopRecordEvent.class, "Conference", "asterisk-java-it-events");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ConfbridgeStopRecordEvent actual = responseRecorder.getEvent(ConfbridgeStopRecordEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getConference()).isEqualTo("asterisk-java-it-events");
        assertThat(actual.getBridgeUniqueId()).isNotEmpty();
        assertThat(actual.getBridgeType()).isEqualTo("base");
        assertThat(actual.getBridgeTechnology()).isEqualTo("softmix");
        assertThat(actual.getBridgeCreator()).isEqualTo("ConfBridge");
        assertThat(actual.getBridgeName()).isEqualTo("asterisk-java-it-events");
        assertThat(actual.getBridgeVideoSourceMode()).isEqualTo("none");
    }
}
