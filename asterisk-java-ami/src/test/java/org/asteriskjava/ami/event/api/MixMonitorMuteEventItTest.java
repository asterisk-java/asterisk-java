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
import org.asteriskjava.ami.action.api.MixMonitorAction;
import org.asteriskjava.ami.action.api.MixMonitorMuteAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class MixMonitorMuteEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveMixMonitorMute() throws Exception {
        //given
        MixMonitorAction mixMonitorAction = new MixMonitorAction()
                .setActionId("id-2")
                .setChannel("mix-monitor-mute-event")
                .setFile("asterisk-java-it-mix-monitor-mute-event.wav");

            MixMonitorMuteAction mixMonitorMuteAction = new MixMonitorMuteAction()
                    .setActionId("id-3")
                    .setChannel("mix-monitor-mute-event")
                    .setDirection(MixMonitorMuteAction.Direction.BOTH)
                    .setState(true);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "mix-monitor-mute-event", "wait"))
                .registerAction(mixMonitorAction)
                .registerAction(mixMonitorMuteAction)
                .awaitEvent(MixMonitorMuteEvent.class, "Uniqueid", "mix-monitor-mute-event");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        MixMonitorMuteEvent actual = responseRecorder.getEvent(MixMonitorMuteEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/wait@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("mix-monitor-mute-event");
        assertThat(actual.getDirection()).isEqualTo(MixMonitorMuteEvent.Direction.BOTH);
        assertThat(actual.getState()).isTrue();
    }
}
