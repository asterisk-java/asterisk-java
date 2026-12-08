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

import org.asteriskjava.ami.action.api.response.SipShowPeerActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class SipShowPeerActionItTest extends BaseActionItTest {
    @Disabled("the andrius/asterisk:20 image is built without chan_sip (needs it and sip.conf with peer asterisk-java-it)")
    @Test
    void shouldShowPeer() throws Exception {
        //given
        SipShowPeerAction sipShowPeerAction = new SipShowPeerAction()
                .setActionId("id-1")
                .setPeer("asterisk-java-it");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(sipShowPeerAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        SipShowPeerActionResponse actual = responseRecorder.getRecorderResponse("id-1", SipShowPeerActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getChannelType()).isEqualTo("SIP");
        assertThat(actual.getObjectName()).isEqualTo("asterisk-java-it");
        assertThat(actual.getChannelObjectType()).isEqualTo("peer");
    }
}
