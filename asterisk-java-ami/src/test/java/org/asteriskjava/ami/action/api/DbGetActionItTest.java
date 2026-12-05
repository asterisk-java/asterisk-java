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

import org.asteriskjava.ami.action.api.response.DbGetActionResponse;
import org.asteriskjava.ami.action.api.response.event.DbGetCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DbGetResponseEvent;
import org.asteriskjava.ami.test.AmiExchange;
import org.asteriskjava.ami.test.AmiTestClient;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.complete;
import static org.asteriskjava.ami.action.api.response.EventList.start;
import static org.asteriskjava.ami.action.api.response.ResponseType.success;

class DbGetActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnEventsWithResponse() {
        //given
        asterisk.cli("database put it-db-get key1 value1");
        asterisk.cli("database put it-db-get key2 value2");

        AmiTestClient client = connectAndLogin();

        DbGetAction dbGetAction = new DbGetAction();
        dbGetAction.setActionId("id-1");
        dbGetAction.setFamily("it-db-get");
        dbGetAction.setKey("key1");

        //when
        AmiExchange exchange = client.send(dbGetAction);

        //then
        DbGetActionResponse actual = exchange.response(DbGetActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getEventList()).isEqualTo(start);
        assertThat(actual.getMessage()).isEqualTo("Result will follow");

        assertThat(exchange.events(DbGetResponseEvent.class))
                .extracting(DbGetResponseEvent::getEvent, DbGetResponseEvent::getFamily, DbGetResponseEvent::getKey, DbGetResponseEvent::getVal)
                .containsExactly(
                        tuple("DBGetResponse", "it-db-get", "key1", "value1")
                );
        assertThat(exchange.events(DbGetCompleteEvent.class))
                .extracting(DbGetCompleteEvent::getEvent, DbGetCompleteEvent::getListItems, DbGetCompleteEvent::getEventList)
                .containsExactly(
                        tuple("DBGetComplete", 1, complete)
                );
    }
}
