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

class QueueAddActionItTest extends BaseActionItTest {
    @Test
    void shouldAddInterface() {
        //given
        AmiTestClient client = connectAndLogin();

        QueueAddAction queueAddAction = new QueueAddAction();
        queueAddAction.setActionId("id-1");
        queueAddAction.setQueue("asterisk-java-test-queue");
        queueAddAction.setInterface("PJSIP/it-queue-add");
        queueAddAction.setPenalty(10);
        queueAddAction.setPaused(false);
        queueAddAction.setMemberName("Jon Doe");
        queueAddAction.setStateInterface("state");

        //when
        DefaultActionResponse actual = client.send(queueAddAction).response(DefaultActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getMessage()).isEqualTo("Added interface to queue");
    }
}
