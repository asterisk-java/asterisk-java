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
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class SipNotifyActionItTest extends BaseActionItTest {
    @Disabled("the andrius/asterisk:20 image is built without chan_sip (needs it and sip.conf with peer asterisk-java-it)")
    @Test
    void shouldSendNotify() throws Exception {
        //given
        SipNotifyAction sipNotifyAction = new SipNotifyAction()
                .setActionId("id-1")
                .setChannel("asterisk-java-it")
                .setVariables(Map.of("Event", "check-sync"));

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(sipNotifyAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-1", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Notify Sent");
    }
}
