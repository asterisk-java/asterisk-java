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

import org.asteriskjava.ami.action.api.response.CommandActionResponse;
import org.asteriskjava.ami.test.AmiTestClient;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.error;
import static org.asteriskjava.ami.action.api.response.ResponseType.success;

class CommandActionItTest extends BaseActionItTest {
    @Test
    void shouldHandleInvalidCommand() {
        //given
        AmiTestClient client = connectAndLogin();

        CommandAction commandAction = new CommandAction();
        commandAction.setActionId("id-1");
        commandAction.setCommand("invalid command");

        //when
        CommandActionResponse actual = client.send(commandAction).response(CommandActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(error);
        assertThat(actual.getMessage()).isEqualTo("Command output follows");
        assertThat(actual.getOutput()).containsExactly("No such command 'invalid command' (type 'core show help invalid command' for other possible commands)");
    }

    @Test
    void shouldReturnCommandWithOutput() {
        //given
        AmiTestClient client = connectAndLogin();

        CommandAction commandAction = new CommandAction();
        commandAction.setActionId("id-1");
        commandAction.setCommand("core show applications");

        //when
        CommandActionResponse actual = client.send(commandAction).response(CommandActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getMessage()).isEqualTo("Command output follows");
        assertThat(actual.getOutput())
                .contains("VoiceMailPlayMsg: Play a single voice mail msg from a mailbox by msg id.")
                .anyMatch(line -> line.matches("-= \\d+ Applications Registered =-"));
    }
}
