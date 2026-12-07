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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.GetVarActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ConfbridgeSetSingleVideoSrcActionItTest extends BaseActionItTest {
    @Test
    void shouldSetVideoSource() throws Exception {
        //given
        GetVarAction getVarAction = new GetVarAction()
                .setActionId("id-3")
                .setChannel("confbridge-video-src-a-2")
                .setVariable("CHANNEL(name)");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "confbridge-video-src-a", "confbridge"))
                .awaitEvent("ConfbridgeJoin", "Uniqueid", "confbridge-video-src-a-2")
                .registerAction(originate("id-2", "confbridge-video-src-b", "confbridge"))
                .awaitEvent("ConfbridgeJoin", "Uniqueid", "confbridge-video-src-b-2")
                .registerAction(getVarAction)
                .registerAction(ConfbridgeSetSingleVideoSrcAction.class, previousResponse -> {
                    return new ConfbridgeSetSingleVideoSrcAction()
                            .setActionId("id-4")
                            .setConference("asterisk-java-it-conference")
                            .setChannel(((GetVarActionResponse) previousResponse).getValue());
                });

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-4", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Conference single video source set.");
    }
}
