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

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class AmiFrameTest {
    @Test
    void shouldGetFirstValueOfFieldIgnoringCase() {
        //given
        AmiFrame frame = new AmiFrame(List.of("Response: Success", "actionid: ami-1", "ActionID: ami-2"));

        //when/then
        assertThat(frame.isResponse()).isTrue();
        assertThat(frame.actionId()).isEqualTo("ami-1");
        assertThat(frame.get("Message")).isNull();
    }

    @Test
    void shouldKeepValueVerbatim() {
        //given
        AmiFrame frame = new AmiFrame(List.of("Event: VarSet", "Value: a: b ", "Empty:", "NoSpace:x"));

        //when/then
        assertThat(frame.isResponse()).isFalse();
        assertThat(frame.get("Value")).isEqualTo("a: b ");
        assertThat(frame.get("Empty")).isEmpty();
        assertThat(frame.get("NoSpace")).isEqualTo("x");
        assertThat(frame.get("Val")).isNull();
    }

    @Test
    void shouldTellResponseFromEventByFirstField() {
        //given
        AmiFrame response = new AmiFrame(List.of("Response: Success", "ActionID: ami-1"));
        AmiFrame event = new AmiFrame(List.of("Event: OriginateResponse", "ActionID: ami-1", "Response: Success"));

        //when/then
        assertThat(response.isResponse()).isTrue();
        assertThat(response.isEvent()).isFalse();
        assertThat(event.isResponse()).isFalse();
        assertThat(event.isEvent()).isTrue();
    }

    @Test
    void shouldGiveFieldsForDecoder() {
        //given
        AmiFrame frame = new AmiFrame(List.of("Response: Success", "Category-000000: general",
                "Category-000001: users"));

        //when/then
        assertThat(frame.fields()).containsEntry("Response", "Success")
                .containsEntry("Category", List.of("general", "users"));
    }
}
