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
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ConfbridgeRecordEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveConfbridgeRecord() throws Exception {
        //given
        ConfbridgeStartRecordAction confbridgeStartRecordAction = new ConfbridgeStartRecordAction()
                .setActionId("id-2")
                .setConference("asterisk-java-it-events");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-confbridge-record", "confbridge-record", "confbridge-events"))
                .awaitEvent(ConfbridgeJoinEvent.class, "Uniqueid", "confbridge-record-2")
                .registerAction(confbridgeStartRecordAction)
                .awaitEvent(ConfbridgeRecordEvent.class, "Conference", "asterisk-java-it-events");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ConfbridgeRecordEvent actual = responseRecorder.getEvent(ConfbridgeRecordEvent.class);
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
