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
import org.asteriskjava.ami.action.api.response.event.DbGetTreeCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DbGetTreeResponseEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.COMPLETE;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class DbGetTreeActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnEntriesOfFamily() throws Exception {
        //given
        cli("database put asterisk-java-it-tree key1 value1");
        cli("database put asterisk-java-it-tree key2 value2");

        DbGetTreeAction dbGetTreeAction = new DbGetTreeAction()
                .setActionId("id-1")
                .setFamily("asterisk-java-it-tree");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(dbGetTreeAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("Result will follow");

        assertThat(response.getResponseEvents(DbGetTreeResponseEvent.class))
                .extracting(DbGetTreeResponseEvent::getKey, DbGetTreeResponseEvent::getValue)
                .containsExactly(
                        tuple("/asterisk-java-it-tree/key1", "value1"),
                        tuple("/asterisk-java-it-tree/key2", "value2")
                );
        assertThat(response.getResponseEvents(DbGetTreeCompleteEvent.class))
                .extracting(DbGetTreeCompleteEvent::getEventList, DbGetTreeCompleteEvent::getListItems)
                .containsExactly(tuple(COMPLETE, 2));
    }
}
