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
package org.asteriskjava.ami.client;

import org.asteriskjava.ami.test.AsteriskContainer;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSED;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSING;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTED;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTING;
import static org.asteriskjava.ami.test.AmiTestClient.SECRET;
import static org.asteriskjava.ami.test.AmiTestClient.USERNAME;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Piotr Olaszewski
 */
class AmiClientItTest {
    private static final AsteriskContainer asteriskDocker = AsteriskContainer.shared();
    private static final Duration CONNECT_WAIT = Duration.ofSeconds(10);

    @Test
    void shouldConnectWithMd5ChallengeAndClose() throws InterruptedException {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        AmiClient client = clientBuilder().build();
        client.addStateListener(stateRecorder);

        //when
        client.start();
        client.awaitConnected(CONNECT_WAIT);
        AmiConnectionState connected = client.state();
        client.close();

        //then
        assertThat(connected).isEqualTo(CONNECTED);
        stateRecorder.await(CLOSED);
        assertThat(stateRecorder.states()).containsExactly(CONNECTING, CONNECTED, CLOSING, CLOSED);
    }

    @Test
    @SuppressWarnings("deprecation")
    void shouldConnectWithPlainSecret() {
        try (AmiClient client = clientBuilder().plainLogin().build()) {
            //when
            client.start();
            client.awaitConnected(CONNECT_WAIT);

            //then
            assertThat(client.state()).isEqualTo(CONNECTED);
        }
    }

    @Test
    void shouldIgnoreSecondStart() throws InterruptedException {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(stateRecorder);
            client.start();

            //when
            client.start();
            client.awaitConnected(CONNECT_WAIT);
            client.start();

            //then
            stateRecorder.await(CONNECTED);
            assertThat(stateRecorder.states()).containsExactly(CONNECTING, CONNECTED);
        }
    }

    @Test
    void shouldCallStateListenersOutsideOfIoThread() throws Exception {
        //given
        CompletableFuture<String> listenerThread = new CompletableFuture<>();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(change -> {
                if (change.current() == CONNECTED) {
                    listenerThread.complete(Thread.currentThread().getName());
                }
            });

            //when
            client.start();

            //then
            assertThat(listenerThread.get(10, SECONDS)).startsWith("asterisk-java-ami-callback-");
        }
    }

    @Test
    void shouldAwaitConnectionFromStateListener() throws Exception {
        //given
        CompletableFuture<AmiConnectionState> awaited = new CompletableFuture<>();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(change -> {
                if (change.current() == CONNECTING) {
                    client.awaitConnected(CONNECT_WAIT);
                    awaited.complete(client.state());
                }
            });

            //when
            client.start();

            //then
            assertThat(awaited.get(10, SECONDS)).isEqualTo(CONNECTED);
        }
    }

    @Test
    void shouldFailFastWhenSecretIsWrong() {
        try (AmiClient client = clientBuilder().credentials(USERNAME, "wrong").build()) {
            //given
            client.start();

            //when/then
            assertThatThrownBy(() -> client.awaitConnected(CONNECT_WAIT))
                    .isInstanceOf(AmiAuthenticationException.class)
                    .hasMessage("Asterisk at %s:%d rejected the login of %s: Authentication failed"
                            .formatted(asteriskDocker.getHost(), asteriskDocker.amiPort(), USERNAME));
            assertThat(client.state()).isEqualTo(CONNECTING);
        }
    }

    @Test
    void shouldFailWhenUserMayNotConnectFromAddress() {
        try (AmiClient client = clientBuilder().credentials("asterisk-java-it-denied", SECRET).build()) {
            //given
            client.start();

            //when/then
            assertThatThrownBy(() -> client.awaitConnected(CONNECT_WAIT))
                    .isInstanceOf(AmiAuthenticationException.class)
                    .hasMessageEndingWith("rejected the login of asterisk-java-it-denied: Authentication failed");
        }
    }

    @Test
    void shouldStayConnectedWhenAsteriskAnswersPing() throws InterruptedException {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = clientBuilder().keepAlive(Duration.ofMillis(100), Duration.ofSeconds(2)).build()) {
            client.addStateListener(stateRecorder);
            client.start();
            client.awaitConnected(CONNECT_WAIT);

            //when
            Thread.sleep(1000);

            //then
            assertThat(client.state()).isEqualTo(CONNECTED);
            assertThat(stateRecorder.states()).containsExactly(CONNECTING, CONNECTED);
        }
    }

    private static AmiClient.Builder clientBuilder() {
        return AmiClient.builder()
                .host(asteriskDocker.getHost())
                .port(asteriskDocker.amiPort())
                .credentials(USERNAME, SECRET);
    }
}
