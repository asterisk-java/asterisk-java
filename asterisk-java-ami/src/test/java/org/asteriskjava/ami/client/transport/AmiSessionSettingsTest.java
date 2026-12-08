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

import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.EventMask;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.EnumSet;
import java.util.Set;

import static org.asteriskjava.ami.action.api.EventMask.AGENT;
import static org.asteriskjava.ami.action.api.EventMask.ALL;
import static org.asteriskjava.ami.action.api.EventMask.CALL;
import static org.asteriskjava.ami.action.api.EventMask.OFF;
import static org.asteriskjava.ami.action.api.EventMask.ON;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * @author Piotr Olaszewski
 */
class AmiSessionSettingsTest {
    @Test
    void shouldNotShowSecret() {
        //given
        AmiSessionSettings settings = new AmiSessionSettings("pbx:5038", "admin", "top-secret", AuthType.MD5,
                EnumSet.of(ON), Duration.ofSeconds(20), Duration.ofSeconds(10));

        //when/then
        assertThat(settings.toString()).contains("username=admin").doesNotContain("top-secret");
    }

    @Test
    void shouldShowPlainLoginWithoutAuthType() {
        //given
        AmiSessionSettings settings = new AmiSessionSettings("pbx:5038", "admin", "top-secret", null,
                EnumSet.of(ON), null, null);

        //when/then
        assertThat(settings.toString()).contains("authType=plain").doesNotContain("top-secret");
    }

    @Test
    void shouldReceiveCallEventsWhenMaskCoversCall() {
        //when/then
        assertThat(settings(ON).receivesCallEvents()).isTrue();
        assertThat(settings(ALL).receivesCallEvents()).isTrue();
        assertThat(settings(AGENT, CALL).receivesCallEvents()).isTrue();
        assertThat(settings(AGENT).receivesCallEvents()).isFalse();
        assertThat(settings(OFF).receivesCallEvents()).isFalse();
    }

    @Test
    void shouldRejectEmptyEventMask() {
        //when/then
        assertThatCode(() -> new AmiSessionSettings("pbx:5038", "admin", "secret", null, Set.of(), null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("events must not be empty");
    }

    private static AmiSessionSettings settings(EventMask... events) {
        return new AmiSessionSettings("pbx:5038", "admin", "secret", null, Set.of(events), null, null);
    }
}
