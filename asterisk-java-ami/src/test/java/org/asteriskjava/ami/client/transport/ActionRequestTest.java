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
package org.asteriskjava.ami.client.transport;

import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.junit.jupiter.api.Test;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ActionRequestTest {
    private final AsteriskEncoder encoder = new AsteriskEncoder();

    @Test
    @SuppressWarnings("deprecation")
    void shouldMaskSecretInLoggableText() {
        //given
        ActionRequest request = ActionRequest.of(new LoginAction("admin", "s3cret"), "a-1", encoder, null);

        //when
        String actual = request.loggableText();

        //then
        assertThat(actual)
                .startsWith("Action: Login\r\nActionID: a-1\r\n")
                .contains("\r\nUsername: admin\r\n", "\r\nSecret: ***\r\n")
                .doesNotContain("s3cret")
                .endsWith("\r\n\r\n");
        assertThat(new String(request.encoded(), UTF_8)).contains("\r\nSecret: s3cret\r\n");
    }

    @Test
    void shouldLogActionWithoutSecretAsSent() {
        //given
        ActionRequest request = ActionRequest.of(new PingAction(), "a-1", encoder, null);

        //when
        String actual = request.loggableText();

        //then
        assertThat(actual).isEqualTo("Action: Ping\r\nActionID: a-1\r\n\r\n");
    }
}
