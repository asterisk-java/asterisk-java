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
import org.asteriskjava.ami.action.api.response.event.ContactListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ContactListEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class PjsipShowContactsActionItTest extends BaseActionItTest {
    @Test
    void shouldListContacts() throws Exception {
        //given
        DbPutAction dbPutAction = new DbPutAction()
                .setActionId("id-1")
                .setFamily("registrar/contact")
                .setKey("asterisk-java-it;@asterisk-java-it-contact")
                .setValue("""
                        {"endpoint":"asterisk-java-it","uri":"sip:asterisk-java-it@192.0.2.10:5060",\
                        "expiration_time":"4102444800","qualify_frequency":"0","qualify_timeout":"3.000000",\
                        "user_agent":"Asterisk-Java"}""");

        PjsipShowContactsAction pjsipShowContactsAction = new PjsipShowContactsAction()
                .setActionId("id-2");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(dbPutAction)
                .registerAction(pjsipShowContactsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-2");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("A listing of Contacts follows, presented as ContactList events");

        assertThat(response.getResponseEvents(ContactListEvent.class))
                .extracting(ContactListEvent::getObjectType, ContactListEvent::getObjectName, ContactListEvent::getEndpoint,
                        ContactListEvent::getUri, ContactListEvent::getUserAgent, ContactListEvent::getQualifyTimeout,
                        ContactListEvent::getExpirationTime)
                .contains(tuple("contact", "asterisk-java-it;@asterisk-java-it-contact", "asterisk-java-it", "sip:asterisk-java-it@192.0.2.10:5060", "Asterisk-Java",
                        Duration.ofSeconds(3), Instant.ofEpochSecond(4102444800L)));
        assertThat(response.getResponseEvents(ContactListCompleteEvent.class))
                .extracting(ContactListCompleteEvent::getEventList)
                .containsExactly(COMPLETE);
    }
}
