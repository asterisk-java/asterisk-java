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

import org.asteriskjava.ami.action.api.response.CoreSettingsActionResponse;
import org.asteriskjava.ami.test.AmiTestClient;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.success;

class CoreSettingsActionItTest extends BaseActionItTest {
    @Test
    void shouldGetCoreSettings() {
        //given
        AmiTestClient client = connectAndLogin();

        CoreSettingsAction coreSettingsAction = new CoreSettingsAction();
        coreSettingsAction.setActionId("id-1");

        //when
        CoreSettingsActionResponse actual = client.send(coreSettingsAction).response(CoreSettingsActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getAmiVersion()).isEqualTo(client.amiVersion());
        assertThat(actual.getAsteriskVersion()).isEqualTo(asterisk.series().version());
        assertThat(actual.getSystemName()).isNull();
        assertThat(actual.getCoreMaxCalls()).isZero();
        assertThat(actual.getCoreRunUser()).isNull();
        assertThat(actual.getCoreRunGroup()).isNull();
        assertThat(actual.getCoreMaxFilehandles()).isZero();
        assertThat(actual.isCoreRealtimeEnabled()).isFalse();
        assertThat(actual.isCoreCdrEnabled()).isTrue();
        assertThat(actual.isCoreHttpEnabled()).isFalse();
    }
}
