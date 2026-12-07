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

import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.DahdiShowChannelsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DahdiShowChannelsEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class DahdiShowChannelsActionItTest extends BaseActionItTest {
    @Disabled("chan_dahdi is not in the andrius/asterisk images (needs DAHDI with a span, e.g. dahdi_dummy, and chan_dahdi.conf)")
    @Test
    void shouldListChannels() throws Exception {
        //given
        DahdiShowChannelsAction dahdiShowChannelsAction = new DahdiShowChannelsAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(dahdiShowChannelsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("DAHDI channel status will follow");

        assertThat(response.getResponseEvents(DahdiShowChannelsEvent.class)).isNotEmpty();
        assertThat(response.getResponseEvents(DahdiShowChannelsCompleteEvent.class))
                .extracting(DahdiShowChannelsCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
