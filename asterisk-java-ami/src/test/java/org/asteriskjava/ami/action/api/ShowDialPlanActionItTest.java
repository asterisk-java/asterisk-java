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

import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.ListDialplanEvent;
import org.asteriskjava.ami.action.api.response.event.ShowDialPlanCompleteEvent;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.asteriskjava.ami.action.api.response.EventList.START;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class ShowDialPlanActionItTest extends BaseActionItTest {
    @Test
    void shouldListExtension() throws Exception {
        //given
        ShowDialPlanAction showDialPlanAction = new ShowDialPlanAction()
                .setActionId("id-1")
                .setContext(CONTEXT)
                .setExtension("100");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(showDialPlanAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        ResponseRecorder.Provider response = responseRecorder.getForAction("id-1");

        EventListActionResponse actual = response.getResponse(EventListActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getEventList()).isEqualTo(START);
        assertThat(actual.getMessage()).isEqualTo("DialPlan list will follow");

        assertThat(response.getResponseEvents(ListDialplanEvent.class))
                .extracting(ListDialplanEvent::getContext, ListDialplanEvent::getExtension, ListDialplanEvent::getPriority,
                        ListDialplanEvent::getApplication, ListDialplanEvent::getRegistrar)
                .containsExactly(
                        tuple(CONTEXT, "100", "hint", "Custom:asterisk-java-it-100", "pbx_config"),
                        tuple(CONTEXT, "100", "1", "Answer", "pbx_config"),
                        tuple(CONTEXT, "100", "2", "Wait", "pbx_config")
                );
        assertThat(response.getResponseEvents(ShowDialPlanCompleteEvent.class))
                .extracting(ShowDialPlanCompleteEvent::getListItems, ShowDialPlanCompleteEvent::getListExtensions,
                        ShowDialPlanCompleteEvent::getListPriorities, ShowDialPlanCompleteEvent::getListContexts)
                .containsExactly(tuple(3, 1, 3, 1));
    }
}
