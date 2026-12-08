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
import org.asteriskjava.ami.action.api.UserEventAction;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.asteriskjava.core.ChannelState;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

/**
 * @author Piotr Olaszewski
 */
class UserEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveUserEventOfDialplan() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "user-event", "user-event"))
                .awaitEvent(UserEvent.class, "Uniqueid", "user-event-2");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        UserEvent actual = responseRecorder.getEvent(UserEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.USER, EventMask.ALL);
        assertThat(actual.getChannel()).startsWith("Local/user-event@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.UP);
        assertThat(actual.getChannelStateDescription()).isEqualTo("Up");
        assertThat(actual.getLanguage()).isEqualTo("en");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getUniqueId()).isEqualTo("user-event-2");
        assertThat(actual.getUserEvent()).isEqualTo("AsteriskJavaIt");
        assertThat(actual.getAttributes()).isNull();
    }

    @Test
    void shouldReceiveUserEventOfAction() throws Exception {
        //given
        UserEventAction userEventAction = new UserEventAction()
                .setActionId("id-1")
                .setUserEvent("AsteriskJavaItAction")
                .setHeaders(Map.of("Header1", "value1"));

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(userEventAction)
                .awaitEvent(UserEvent.class, "UserEvent", "AsteriskJavaItAction");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        UserEvent actual = responseRecorder.getEvent(UserEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.USER, EventMask.ALL);
        assertThat(actual.getUserEvent()).isEqualTo("AsteriskJavaItAction");
        assertThat(actual.getChannel()).isNull();
        assertThat(actual.getAttributes()).containsExactly(entry("Header1", "value1"));
    }
}
