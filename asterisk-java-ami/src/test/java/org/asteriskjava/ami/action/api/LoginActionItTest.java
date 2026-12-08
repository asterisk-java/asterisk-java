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

import org.asteriskjava.ami.action.api.response.ChallengeActionResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.asteriskjava.ami.utils.ActionsRunner.ResponseRecorder;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.function.Function;

import static java.time.Instant.now;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;
import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.AuthType.MD5;
import static org.asteriskjava.ami.action.api.response.ResponseType.ERROR;
import static org.asteriskjava.ami.action.api.response.ResponseType.SUCCESS;

/**
 * @author Piotr Olaszewski
 */
class LoginActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnFailedWhenLoginIsNotSuccessful() throws InterruptedException {
        //given
        Instant now = now();

        ChallengeAction challengeAction = new ChallengeAction()
                .setActionId("id-1")
                .setAuthType(MD5);

        LoginAction loginAction = new LoginAction("asterisk-java-it-tests", MD5, "invalid")
                .setActionId("id-2");

        ActionsRunner actionsRunner = actionRunner()
                .withFixedTime(now)
                .registerAction(ChallengeAction.class, challengeAction)
                .registerAction(LoginAction.class, loginAction);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-2", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(ERROR);
        assertThat(actual.getMessage()).isEqualTo("Authentication failed");
        assertThat(actual.getDateReceived()).isEqualTo(now);
    }

    @Test
    void shouldLoginSuccessfully() throws InterruptedException {
        //given
        Instant now = now();

        ChallengeAction challengeAction = new ChallengeAction()
                .setActionId("id-1")
                .setAuthType(MD5);

        Function<ManagerActionResponse, ManagerAction<?>> loginActionProvider = prevResponse -> {
            ChallengeActionResponse challengeActionResponse = (ChallengeActionResponse) prevResponse;

            String challenge = challengeActionResponse.getChallenge();
            String bytes = md5Hex(challenge + "123qwe");

            return new LoginAction("asterisk-java-it-tests", MD5, bytes)
                    .setActionId("id-2");
        };

        ActionsRunner actionsRunner = actionRunner()
                .withFixedTime(now)
                .registerAction(ChallengeAction.class, challengeAction)
                .registerAction(LoginAction.class, loginActionProvider);

        //when
        ResponseRecorder responseRecorder = actionsRunner.run();

        //then
        DefaultActionResponse actual = responseRecorder.getRecorderResponse("id-2", DefaultActionResponse.class);
        assertThat(actual.getResponse()).isEqualTo(SUCCESS);
        assertThat(actual.getMessage()).isEqualTo("Authentication accepted");
        assertThat(actual.getDateReceived()).isEqualTo(now);
    }
}
