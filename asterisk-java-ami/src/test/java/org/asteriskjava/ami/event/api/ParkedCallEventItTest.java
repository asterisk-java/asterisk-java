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
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ParkedCallEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveParkedCall() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "parked-call", "park-retrieve"))
                .awaitEvent(ParkedCallEvent.class, "ParkeeUniqueid", "parked-call-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ParkedCallEvent actual = responseRecorder.getEvent(ParkedCallEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getParkeeChannel()).startsWith("Local/park-retrieve@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getParkeeChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getParkeeLinkedId()).isEqualTo("parked-call");
        assertThat(actual.getParkerDialString()).isEqualTo("Local/park-retrieve@asterisk-java-it");
        assertThat(actual.getParkingLot()).isEqualTo("default");
        assertThat(actual.getParkingSpace()).isEqualTo("701");
        assertThat(actual.getParkingTimeout()).isEqualTo(Duration.ofSeconds(45));
        assertThat(actual.getParkingDuration()).isEqualTo(Duration.ZERO);
        assertThat(actual.getActionId()).isNull();
    }
}
