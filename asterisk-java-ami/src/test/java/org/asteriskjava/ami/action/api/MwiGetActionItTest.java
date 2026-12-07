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
import org.asteriskjava.ami.action.api.response.event.MwiGetCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.MwiGetEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class MwiGetActionItTest extends BaseActionItTest {
    @Disabled("res_mwi_external_ami is not loaded in the andrius/asterisk images (needs res_mwi_external and res_mwi_external_ami loaded)")
    @Test
    void shouldReturnMailbox() throws Exception {
        //given
        MwiUpdateAction mwiUpdateAction = new MwiUpdateAction()
                .setActionId("id-1")
                .setMailbox("asterisk-java-it-get")
                .setOldMessages(1)
                .setNewMessages(2);

        MwiGetAction mwiGetAction = new MwiGetAction()
                .setActionId("id-2")
                .setMailbox("asterisk-java-it-get");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(mwiUpdateAction)
                .registerAction(mwiGetAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Mailboxes will follow");

        assertThat(response.getResponseEvents(MwiGetEvent.class))
                .extracting(MwiGetEvent::getMailbox, MwiGetEvent::getOldMessages, MwiGetEvent::getNewMessages)
                .containsExactly(tuple("asterisk-java-it-get", 1, 2));
        assertThat(response.getResponseEvents(MwiGetCompleteEvent.class))
                .extracting(MwiGetCompleteEvent::getListItems)
                .containsExactly(1);
    }
}
