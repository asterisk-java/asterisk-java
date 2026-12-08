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
class LocalOptimizationBeginEventItTest extends BaseActionItTest {
    @Test
    void shouldReceiveLocalOptimizationBegin() throws Exception {
        //given
        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(originateToExtension("id-1", "optimization-begin", "optimize", "bridged"))
                .awaitEvent(LocalOptimizationBeginEvent.class, "LocalOneUniqueid", "optimization-begin");

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        LocalOptimizationBeginEvent actual = responseRecorder.getEvent(LocalOptimizationBeginEvent.class);
        assertThat(actual.getPrivilege()).containsExactly(EventMask.CALL, EventMask.ALL);
        assertThat(actual.getLocalOneChannel()).startsWith("Local/optimize@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getLocalOneUniqueId()).isEqualTo("optimization-begin");
        assertThat(actual.getLocalTwoChannel()).startsWith("Local/optimize@asterisk-java-it-").endsWith(";2");
        assertThat(actual.getLocalTwoUniqueId()).isEqualTo("optimization-begin-2");
        assertThat(actual.getId()).isNotNull();

        assertThat(actual.getSourceChannel()).startsWith("Local/tone@asterisk-java-it-").endsWith(";1");
        assertThat(actual.getDestUniqueId()).isEqualTo("optimization-begin-2");
    }
}
