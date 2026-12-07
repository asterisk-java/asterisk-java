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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.BridgeListItemEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.ERROR;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class BridgeDestroyActionItTest extends BaseActionItTest {
    @Test
    void shouldDestroyBridge() throws Exception {
        //given
        BridgeListAction bridgeListAction = new BridgeListAction()
                .setActionId("id-2")
                .setBridgeType("simple_bridge");

        ResponseRecorder givenRecorder = actionRunner()
                .registerLoginSequence()
                .registerAction(originate("id-1", "bridge-destroy", "bridged"))
                .awaitEvent("BridgeEnter", "Uniqueid", "bridge-destroy-2")
                .registerAction(bridgeListAction)
                .run();
        String bridgeUniqueid = givenRecorder.getForAction("id-2")
                .getResponseEvents(BridgeListItemEvent.class)
                .get(0)
                .getBridgeUniqueId();

        BridgeDestroyAction bridgeDestroyAction = new BridgeDestroyAction()
                .setActionId("id-3")
                .setBridgeUniqueId(bridgeUniqueid);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(bridgeDestroyAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-3", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Bridge has been destroyed");
    }

    @Test
    void shouldReturnErrorWhenBridgeDoesNotExist() throws Exception {
        //given
        BridgeDestroyAction bridgeDestroyAction = new BridgeDestroyAction()
                .setActionId("id-1")
                .setBridgeUniqueId("asterisk-java-no-such-bridge");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(bridgeDestroyAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-1", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(ERROR);
        assertThat(actual.getMessage()).isEqualTo("Specified BridgeUniqueid not found");
    }
}
