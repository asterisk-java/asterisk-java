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
import org.asteriskjava.ami.action.api.BlindTransferAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class BlindTransferEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveBlindTransfer() throws Exception {
        //given
        BlindTransferAction blindTransferAction = new BlindTransferAction()
                .setActionId("id-2")
                .setChannel("blind-transfer-event-2")
                .setExtension("wait")
                .setContext(CONTEXT);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "blind-transfer-event", "bridged"))
                .awaitEvent(BridgeEnterEvent.class, "Uniqueid", "blind-transfer-event-2")
                .registerAction(blindTransferAction)
                .awaitEvent(BlindTransferEvent.class, "TransfererUniqueid", "blind-transfer-event-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        BlindTransferEvent actual = responseRecorder.getEvent(BlindTransferEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getResult()).isEqualTo(TransferResult.SUCCESS);
        assertThat(actual.getTransfererChannel()).startsWith("Local/bridged@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getTransfererChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getTransfereeChannel()).startsWith("Local/wait@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getTransfereeLinkedId()).isEqualTo("blind-transfer-event");
        assertThat(actual.getBridgeUniqueId()).isNotEmpty();
        assertThat(actual.getBridgeType()).isEqualTo("basic");
        assertThat(actual.getBridgeTechnology()).isEqualTo("simple_bridge");
        assertThat(actual.getBridgeCreator()).isEqualTo("<unknown>");
        assertThat(actual.getBridgeName()).isEqualTo("<unknown>");
        assertThat(actual.getBridgeVideoSourceMode()).isEqualTo("none");
        assertThat(actual.getBridgeNumChannels()).isEqualTo(2);
        assertThat(actual.getIsExternal()).isTrue();
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getExtension()).isEqualTo("wait");
    }
}
