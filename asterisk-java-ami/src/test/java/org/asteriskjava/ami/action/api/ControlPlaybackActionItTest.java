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
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ControlPlaybackActionItTest extends BaseActionItTest {
    @Test
    void shouldPausePlayback() throws Exception {
        //given
        asteriskDocker.execInContainer("sh", "-c", "head -c 960000 /dev/zero > /var/lib/asterisk/sounds/asterisk-java-it-silence.sln");

        ControlPlaybackAction controlPlaybackAction = new ControlPlaybackAction()
                .setActionId("id-2")
                .setChannel("control-playback-2")
                .setControl(ControlPlaybackAction.Control.PAUSE);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "control-playback", "playback"))
                .awaitEvent("Newexten", "Uniqueid", "control-playback-2", "Application", "ControlPlayback")
                .registerAction(controlPlaybackAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-2", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
    }
}
