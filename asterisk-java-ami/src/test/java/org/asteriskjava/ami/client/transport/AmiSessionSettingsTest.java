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
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class AmiSessionSettingsTest {
    @Test
    void shouldNotShowSecret() {
        //given
        AmiSessionSettings settings = new AmiSessionSettings("pbx:5038", "admin", "top-secret", AuthType.MD5,
                Duration.ofSeconds(20), Duration.ofSeconds(10));

        //when/then
        assertThat(settings.toString()).contains("username=admin").doesNotContain("top-secret");
    }

    @Test
    void shouldShowPlainLoginWithoutAuthType() {
        //given
        AmiSessionSettings settings = new AmiSessionSettings("pbx:5038", "admin", "top-secret", null, null, null);

        //when/then
        assertThat(settings.toString()).contains("authType=plain").doesNotContain("top-secret");
    }
}
