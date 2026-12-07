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

import org.asteriskjava.ami.action.api.response.MailboxStatusActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class MailboxStatusActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnWhetherMessagesAreWaiting() throws Exception {
        //given
        createVoicemailMessage("1002", "INBOX", "1796500000-00001002");
        MailboxStatusAction mailboxStatusAction = new MailboxStatusAction()
                .setActionId("id-1")
                .setMailbox("1002@asterisk-java-it");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(mailboxStatusAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        MailboxStatusActionResponse actual = responseRecorder.getRecorderResponse("id-1", MailboxStatusActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Mailbox Status");
        assertThat(actual.getMailbox()).isEqualTo("1002@asterisk-java-it");
        assertThat(actual.getWaiting()).isTrue();
    }
}
