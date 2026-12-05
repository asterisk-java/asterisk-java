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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.test.AmiTestClient;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.success;

class DbDelActionItTest extends BaseActionItTest {
    @Test
    void shouldDeleteDatabaseEntry() {
        //given
        asterisk.cli("database put it-db-del key some-value-to-delete");

        AmiTestClient client = connectAndLogin();

        DbDelAction dbDelAction = new DbDelAction();
        dbDelAction.setActionId("id-1");
        dbDelAction.setFamily("it-db-del");
        dbDelAction.setKey("key");

        //when
        DefaultActionResponse actual = client.send(dbDelAction).response(DefaultActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getMessage()).isEqualTo("Key deleted successfully");

        assertThat(asterisk.cli("database get it-db-del key").trim()).isEqualTo("Database entry not found.");
    }
}
