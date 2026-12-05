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

class DbDelTreeActionItTest extends BaseActionItTest {
    @Test
    void shouldDeleteSpecifiedKey() {
        //given
        asterisk.cli("database put it-db-del-tree-key key1 value1");
        asterisk.cli("database put it-db-del-tree-key key2 value2");

        AmiTestClient client = connectAndLogin();

        DbDelTreeAction dbDelTreeAction = new DbDelTreeAction();
        dbDelTreeAction.setActionId("id-1");
        dbDelTreeAction.setFamily("it-db-del-tree-key");
        dbDelTreeAction.setKey("key1");

        //when
        DefaultActionResponse actual = client.send(dbDelTreeAction).response(DefaultActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getMessage()).isEqualTo("Key tree deleted successfully");

        assertThat(asterisk.cli("database get it-db-del-tree-key key1").trim()).isEqualTo("Database entry not found.");
        assertThat(asterisk.cli("database get it-db-del-tree-key key2").trim()).isEqualTo("Value: value2");
    }

    @Test
    void shouldDeleteKeysForFamily() {
        //given
        asterisk.cli("database put it-db-del-tree-family key1 value1");
        asterisk.cli("database put it-db-del-tree-family key2 value2");
        asterisk.cli("database put it-db-del-tree-other key1 another-family-value1");

        AmiTestClient client = connectAndLogin();

        DbDelTreeAction dbDelTreeAction = new DbDelTreeAction();
        dbDelTreeAction.setActionId("id-1");
        dbDelTreeAction.setFamily("it-db-del-tree-family");

        //when
        DefaultActionResponse actual = client.send(dbDelTreeAction).response(DefaultActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getMessage()).isEqualTo("Key tree deleted successfully");

        assertThat(asterisk.cli("database get it-db-del-tree-family key1").trim()).
                isEqualTo("Database entry not found.");
        assertThat(asterisk.cli("database get it-db-del-tree-family key2").trim()).
                isEqualTo("Database entry not found.");
        assertThat(asterisk.cli("database get it-db-del-tree-other key1").trim()).
                isEqualTo("Value: another-family-value1");
    }
}
