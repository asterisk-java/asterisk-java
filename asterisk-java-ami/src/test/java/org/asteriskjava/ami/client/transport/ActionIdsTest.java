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

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class ActionIdsTest {
    @Test
    void shouldNumberActionIdsAfterRandomPartOfClient() {
        //given
        ActionIds actionIds = new ActionIds();

        //when
        String first = actionIds.next();
        String second = actionIds.next();

        //then
        assertThat(first).matches("asterisk-java-ami-[0-9a-f]{8}-1");
        assertThat(second).isEqualTo(first.substring(0, first.length() - 1) + "2");
    }

    @Test
    void shouldGiveClientsDifferentActionIds() {
        //when
        String first = new ActionIds().next();
        String second = new ActionIds().next();

        //then
        assertThat(first).isNotEqualTo(second);
    }
}
