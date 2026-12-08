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
import org.asteriskjava.ami.action.api.VoicemailRefreshAction;
import org.asteriskjava.ami.action.api.VoicemailRemoveAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class MessageWaitingEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveMessageWaiting() throws Exception {
        //given
        createVoicemailMessage("1006", "INBOX", "1796500000-00001006");
        VoicemailRefreshAction voicemailRefreshAction = new VoicemailRefreshAction()
                .setActionId("id-1")
                .setContext(CONTEXT)
                .setMailbox("1006");

        VoicemailRemoveAction voicemailRemoveAction = new VoicemailRemoveAction()
                .setActionId("id-2")
                .setContext(CONTEXT)
                .setMailbox("1006")
                .setFolder("INBOX")
                .setId("1796500000-00001006");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(voicemailRefreshAction)
                .awaitEvent(MessageWaitingEvent.class, "Mailbox", "1006@asterisk-java-it", "New", "1")
                .registerAction(voicemailRemoveAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        MessageWaitingEvent actual = responseRecorder.getEvent(MessageWaitingEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getMailbox()).isEqualTo("1006@asterisk-java-it");
        assertThat(actual.getWaiting()).isTrue();
        assertThat(actual.getNewMessages()).isEqualTo(1);
        assertThat(actual.getOldMessages()).isZero();
        assertThat(actual.getChannel()).isNull();
    }
}
