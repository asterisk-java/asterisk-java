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
package org.asteriskjava.ami.test;

import org.asteriskjava.ami.action.api.LogoffAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Piotr Olaszewski
 */
class AmiTestClientItTest {
    private static final AsteriskContainer asteriskDocker = AsteriskContainer.shared();

    @Test
    void shouldKeepEventsThatDoNotBelongToAnAction() {
        try (AmiTestClient client = AmiTestClient.connect(asteriskDocker)) {
            //given
            client.login();

            //when
            AmiFrame actual = client.awaitEvent("FullyBooted");

            //then
            assertThat(actual.get("Status")).isEqualTo("Fully Booted");
        }
    }

    @Test
    void shouldFailWithTrafficWhenTimedOut() {
        try (AmiTestClient client = AmiTestClient.connect(asteriskDocker).withTimeout(Duration.ofMillis(500))) {
            //given
            client.login();

            //when/then
            assertThatThrownBy(() -> client.awaitEvent("AsteriskJavaNoSuchEvent"))
                    .isInstanceOf(AssertionError.class)
                    .hasMessageContaining("Timed out after PT0.5S waiting for event AsteriskJavaNoSuchEvent")
                    .hasMessageContaining("Action: Login");
        }
    }

    @Test
    void shouldFailWhenConnectionIsClosed() {
        try (AmiTestClient client = AmiTestClient.connect(asteriskDocker)) {
            //given
            client.login();
            client.send(new LogoffAction());

            //when/then
            assertThatThrownBy(() -> client.send(new PingAction()))
                    .isInstanceOf(AssertionError.class)
                    .hasMessageContaining("PingAction")
                    .hasMessageContaining("Response: Goodbye");
        }
    }
}
