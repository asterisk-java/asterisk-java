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

import org.asteriskjava.ami.action.api.response.ChallengeActionResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.test.AmiTestClient;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static java.time.Clock.fixed;
import static java.time.Instant.now;
import static java.time.ZoneOffset.UTC;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;
import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.action.api.AuthType.MD5;
import static org.asteriskjava.ami.action.api.response.ResponseType.error;
import static org.asteriskjava.ami.action.api.response.ResponseType.success;
import static org.asteriskjava.ami.test.AmiTestClient.SECRET;
import static org.asteriskjava.ami.test.AmiTestClient.USERNAME;

class LoginActionItTest extends BaseActionItTest {
    @Test
    void shouldReturnFailedWhenLoginIsNotSuccessful() {
        //given
        Instant now = now();
        AmiTestClient client = connect().withClock(fixed(now, UTC));

        ChallengeAction challengeAction = new ChallengeAction();
        challengeAction.setActionId("id-1");
        challengeAction.setAuthType(MD5);
        client.send(challengeAction);

        LoginAction loginAction = new LoginAction(USERNAME, MD5, "invalid");
        loginAction.setActionId("id-2");

        //when
        DefaultActionResponse actual = client.send(loginAction).response(DefaultActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(error);
        assertThat(actual.getMessage()).isEqualTo("Authentication failed");
        assertThat(actual.getDateReceived()).isEqualTo(now);
    }

    @Test
    void shouldLoginSuccessfully() {
        //given
        Instant now = now();
        AmiTestClient client = connect().withClock(fixed(now, UTC));

        ChallengeAction challengeAction = new ChallengeAction();
        challengeAction.setActionId("id-1");
        challengeAction.setAuthType(MD5);
        String challenge = client.send(challengeAction).response(ChallengeActionResponse.class).getChallenge();

        LoginAction loginAction = new LoginAction(USERNAME, MD5, md5Hex(challenge + SECRET));
        loginAction.setActionId("id-2");

        //when
        DefaultActionResponse actual = client.send(loginAction).response(DefaultActionResponse.class);

        //then
        assertThat(actual.getResponse()).isEqualTo(success);
        assertThat(actual.getMessage()).isEqualTo("Authentication accepted");
        assertThat(actual.getDateReceived()).isEqualTo(now);
    }
}
