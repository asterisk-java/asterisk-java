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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.CoreSettingsActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static java.time.Instant.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class CoreSettingsActionItTest extends BaseActionItTest {
    @Test
    void shouldGetCoreSettings() throws InterruptedException {
        //given
        Instant now = now();

        CoreSettingsAction coreSettingsAction = new CoreSettingsAction()
                .setActionId("id-1");

        ActionsRunner actionsRunner = actionRunner()
                .withFixedTime(now)
                .registerLoginSequence()
                .registerAction(CoreSettingsAction.class, coreSettingsAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        CoreSettingsActionResponse actual = responseRecorder.getRecorderResponse("id-1", CoreSettingsActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getAmiVersion()).isEqualTo(responseRecorder.getAmiVersion());
        assertThat(actual.getAsteriskVersion()).isEqualTo(asteriskDocker.series().version());
        assertThat(actual.getSystemName()).isEmpty();
        assertThat(actual.getCoreMaxCalls()).isZero();
        assertThat(actual.getCoreRunUser()).isEmpty();
        assertThat(actual.getCoreRunGroup()).isEmpty();
        assertThat(actual.getCoreMaxFilehandles()).isZero();
        assertThat(actual.isCoreRealtimeEnabled()).isFalse();
        assertThat(actual.isCoreCdrEnabled()).isTrue();
        assertThat(actual.isCoreHttpEnabled()).isFalse();
    }
}
