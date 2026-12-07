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
package org.asteriskjava.core;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class StatesTest {
    @Test
    void shouldFindChannelStateByCodeAndDescription() {
        assertThat(ChannelState.fromCode(6)).isEqualTo(ChannelState.UP);
        assertThat(ChannelState.fromText("dialing offhook")).isEqualTo(ChannelState.DIALING_OFFHOOK);
        assertThat(ChannelState.fromCode(42)).isEqualTo(ChannelState.UNKNOWN);
        assertThat(ChannelState.fromText("Unknown (42)")).isEqualTo(ChannelState.UNKNOWN);
    }

    @Test
    void shouldFindHangupCauseByCode() {
        assertThat(HangupCause.fromCode(16)).isEqualTo(HangupCause.NORMAL_CLEARING);
        assertThat(HangupCause.fromCode(16).description()).isEqualTo("Normal Clearing");
        assertThat(HangupCause.fromCode(200)).isEqualTo(HangupCause.UNKNOWN);
        assertThat(HangupCause.fromText("USER_BUSY")).isEqualTo(HangupCause.USER_BUSY);
    }

    @Test
    void shouldFindDeviceStateByNameDescriptionAndCode() {
        assertThat(DeviceState.fromText("NOT_INUSE")).isEqualTo(DeviceState.NOT_INUSE);
        assertThat(DeviceState.fromText("Not in use")).isEqualTo(DeviceState.NOT_INUSE);
        assertThat(DeviceState.fromCode(7)).isEqualTo(DeviceState.RINGINUSE);
        assertThat(DeviceState.fromText("SOMETHING_NEW")).isEqualTo(DeviceState.UNKNOWN);
    }

    @Test
    void shouldFindExtensionStateByCodeAndText() {
        assertThat(ExtensionState.fromCode(9)).isEqualTo(ExtensionState.INUSE_RINGING);
        assertThat(ExtensionState.fromText("InUse&Hold")).isEqualTo(ExtensionState.INUSE_ONHOLD);
        assertThat(ExtensionState.fromCode(32)).isEqualTo(ExtensionState.UNKNOWN);
    }
}
