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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.action.api.BaseActionItTest;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class LocalBridgeEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveLocalBridge() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "local-bridge", "wait"))
                .awaitEvent(LocalBridgeEvent.class, "LocalOneUniqueid", "local-bridge");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        LocalBridgeEvent actual = responseRecorder.getEvent(LocalBridgeEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getLocalOneChannel()).startsWith("Local/wait@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getLocalOneUniqueId()).isEqualTo("local-bridge");
        assertThat(actual.getLocalTwoChannel()).startsWith("Local/wait@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getLocalTwoUniqueId()).isEqualTo("local-bridge-2");
        assertThat(actual.getContext()).isEqualTo(CONTEXT);
        assertThat(actual.getExtension()).isEqualTo("wait");
        assertThat(actual.getLocalOptimization()).isFalse();
    }
}
