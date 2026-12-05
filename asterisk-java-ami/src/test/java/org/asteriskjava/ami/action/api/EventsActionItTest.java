/*
 * Copyright 2004-2023 Asterisk Java contributors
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

import org.asteriskjava.ami.action.api.response.EventsActionResponse;
import org.asteriskjava.ami.test.AmiTestClient;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.EventMask.command;
import static org.asteriskjava.ami.action.api.EventMask.off;
import static org.asteriskjava.ami.action.api.EventMask.on;
import static org.asteriskjava.ami.action.api.EventMask.security;
import static org.asteriskjava.ami.action.api.response.ResponseType.success;

class EventsActionItTest extends BaseActionItTest {
    @Test
    void shouldHandleOffEvent() {
        //given
        AmiTestClient client = connectAndLogin();

        EventsAction eventsAction = new EventsAction();
        eventsAction.setActionId("id-1");
        eventsAction.setEventMask(EnumSet.of(off));

        //when
        EventsActionResponse actual = client.send(eventsAction).response(EventsActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getEvents()).isEqualTo(off);
    }

    @Test
    void shouldHandleMultipleEvents() {
        //given
        AmiTestClient client = connectAndLogin();

        EventsAction eventsAction = new EventsAction();
        eventsAction.setActionId("id-1");
        eventsAction.setEventMask(EnumSet.of(security, command));

        //when
        EventsActionResponse actual = client.send(eventsAction).response(EventsActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getEvents()).isEqualTo(on);
    }
}
