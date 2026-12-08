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

import org.asteriskjava.ami.action.api.UpdateConfigAction.Append;
import org.asteriskjava.ami.action.api.UpdateConfigAction.NewCat;
import org.asteriskjava.ami.action.api.response.GetConfigJsonActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class GetConfigJsonActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnWholeConfig() throws InterruptedException, JSONException {
        //given
        String filename = "asterisk-java-sample-config.conf";

        CreateConfigAction createConfigAction = createConfigAction(filename);
        UpdateConfigAction updateConfigAction = updateConfigAction(filename);

        GetConfigJsonAction getConfigJsonAction = new GetConfigJsonAction()
                .setActionId("id-1")
                .setFilename(filename);

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(createConfigAction)
                .registerAction(updateConfigAction)
                .registerAction(getConfigJsonAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        GetConfigJsonActionResponse actual = responseRecorder.getRecorderResponse("id-1", GetConfigJsonActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        String expectedStr = """
                {
                    "brand-new-category":{
                        "some-variable":"some-value",
                        "another-variable":"another-value"
                    },
                    "again-new-category":{
                        "var":"value"
                    }
                }
                """;
        JSONAssert.assertEquals(expectedStr, actual.getJson(), false);
    }

    @Test
    void shouldReturnConfigForCategory() throws InterruptedException, JSONException {
        //given
        String filename = "asterisk-java-sample-config.conf";

        CreateConfigAction createConfigAction = createConfigAction(filename);
        UpdateConfigAction updateConfigAction = updateConfigAction(filename);

        GetConfigJsonAction getConfigJsonAction = new GetConfigJsonAction()
                .setActionId("id-1")
                .setFilename(filename)
                .setCategory("brand-new-category");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(createConfigAction)
                .registerAction(updateConfigAction)
                .registerAction(getConfigJsonAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        GetConfigJsonActionResponse actual = responseRecorder.getRecorderResponse("id-1", GetConfigJsonActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        String expectedStr = """
                {
                    "brand-new-category":{
                        "some-variable":"some-value",
                        "another-variable":"another-value"
                    }
                }
                """;
        JSONAssert.assertEquals(expectedStr, actual.getJson(), false);
    }

    @Test
    void shouldReturnConfigWhereVariablesMatchingToFilter() throws InterruptedException, JSONException {
        //given
        String filename = "asterisk-java-sample-config.conf";

        CreateConfigAction createConfigAction = createConfigAction(filename);
        UpdateConfigAction updateConfigAction = updateConfigAction(filename);

        GetConfigJsonAction getConfigJsonAction = new GetConfigJsonAction()
                .setActionId("id-1")
                .setFilename(filename)
                .setFilter("var=value");

        ActionsRunner actionsRunner = actionRunner()
                .registerLoginSequence()
                .registerAction(createConfigAction)
                .registerAction(updateConfigAction)
                .registerAction(getConfigJsonAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        GetConfigJsonActionResponse actual = responseRecorder.getRecorderResponse("id-1", GetConfigJsonActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        String expectedStr = """
                {
                    "again-new-category":{
                        "var":"value"
                    }
                }
                """;
        JSONAssert.assertEquals(expectedStr, actual.getJson(), false);
    }

    private static CreateConfigAction createConfigAction(String filename) {
        return new CreateConfigAction()
                .setActionId("config-1")
                .setFilename(filename);
    }

    private static UpdateConfigAction updateConfigAction(String filename) {
        NewCat config1 = new NewCat()
                .setCat("brand-new-category");

        Append config2 = new Append()
                .setCat("brand-new-category")
                .setVar("some-variable")
                .setValue("some-value");

        Append config3 = new Append()
                .setCat("brand-new-category")
                .setVar("another-variable")
                .setValue("another-value");

        NewCat config4 = new NewCat()
                .setCat("again-new-category");

        Append config5 = new Append()
                .setCat("again-new-category")
                .setVar("var")
                .setValue("value");

        return new UpdateConfigAction()
                .setActionId("config-2")
                .setSourceFilename(filename)
                .setDestinationFilename(filename)
                .setConfigs(List.of(config1, config2, config3, config4, config5));
    }
}
