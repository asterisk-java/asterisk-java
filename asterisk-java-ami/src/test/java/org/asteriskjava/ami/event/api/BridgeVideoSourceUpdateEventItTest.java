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
import org.asteriskjava.ami.action.api.ConfbridgeSetSingleVideoSrcAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.action.api.GetVarAction;
import org.asteriskjava.ami.action.api.response.GetVarActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class BridgeVideoSourceUpdateEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveBridgeVideoSourceUpdate() throws Exception {
        //given
        GetVarAction getVarAction = new GetVarAction()
                .setActionId("id-2")
                .setChannel("video-source-update-2")
                .setVariable("CHANNEL(name)");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-video-source-update", "video-source-update", "confbridge-events"))
                .awaitEvent(ConfbridgeJoinEvent.class, "Uniqueid", "video-source-update-2")
                .registerAction(getVarAction)
                .registerAction(ConfbridgeSetSingleVideoSrcAction.class, previousResponse -> {
            return new ConfbridgeSetSingleVideoSrcAction()
                    .setActionId("id-3")
                    .setConference("asterisk-java-it-events")
                    .setChannel(((GetVarActionResponse) previousResponse).getValue());
        })
                .awaitEvent(BridgeVideoSourceUpdateEvent.class, "BridgeVideoSource", "video-source-update-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        BridgeVideoSourceUpdateEvent actual = responseRecorder.getEvent(BridgeVideoSourceUpdateEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getBridgeUniqueId()).isNotEmpty();
        assertThat(actual.getBridgeType()).isEqualTo("base");
        assertThat(actual.getBridgeTechnology()).isEqualTo("softmix");
        assertThat(actual.getBridgeName()).isEqualTo("asterisk-java-it-events");
        assertThat(actual.getBridgeVideoSourceMode()).isEqualTo("single");
        assertThat(actual.getBridgeVideoSource()).isEqualTo("video-source-update-2");
        assertThat(actual.getBridgePreviousVideoSource()).isEmpty();
    }
}
