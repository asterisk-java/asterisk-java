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

import eu.rekawek.toxiproxy.Proxy;
import eu.rekawek.toxiproxy.ToxiproxyClient;
import eu.rekawek.toxiproxy.model.ToxicDirection;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.action.api.UserEventAction;
import org.asteriskjava.ami.event.api.UserEvent;
import org.asteriskjava.ami.test.AsteriskContainer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.Network;
import org.testcontainers.toxiproxy.ToxiproxyContainer;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSED;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTED;
import static org.asteriskjava.ami.client.AmiConnectionState.DISCONNECTED;
import static org.asteriskjava.ami.client.AmiConnectionState.RECONNECTING;
import static org.asteriskjava.ami.client.AmiReconnects.onConnected;
import static org.asteriskjava.ami.test.AmiTestClient.SECRET;
import static org.asteriskjava.ami.test.AmiTestClient.USERNAME;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.catchThrowable;

/**
 * Breaks the connection between the client and Asterisk with Toxiproxy (a TCP proxy that can cut, freeze or delay
 * connections) to check keepalive and reconnect.
 *
 * @author Piotr Olaszewski
 */
class AmiClientReconnectItTest {
    private static final ToxiproxyContainer toxiproxyDocker = new ToxiproxyContainer("ghcr.io/shopify/toxiproxy:2.12.0")
            .withNetwork(Network.SHARED);
    private static final int PROXY_PORT = 8666;
    private static final Duration CONNECT_WAIT = Duration.ofSeconds(10);

    private static ToxiproxyClient toxiproxyClient;

    private Proxy proxy;

    @BeforeAll
    static void startContainers() {
        AsteriskContainer.shared();
        toxiproxyDocker.start();
        toxiproxyClient = new ToxiproxyClient(toxiproxyDocker.getHost(), toxiproxyDocker.getControlPort());
    }

    @AfterAll
    static void stopToxiproxy() {
        toxiproxyDocker.stop();
    }

    @BeforeEach
    void createProxy() throws IOException {
        proxy = toxiproxyClient.createProxy("ami", "0.0.0.0:%d".formatted(PROXY_PORT),
                "%s:%d".formatted(AsteriskContainer.NETWORK_ALIAS, AsteriskContainer.AMI_PORT));
    }

    @AfterEach
    void deleteProxy() throws IOException {
        proxy.delete();
    }

    @Test
    void shouldConnectWhenAsteriskBecomesReachable() throws Exception {
        //given
        proxy.disable();
        try (AmiClient client = clientBuilder().build()) {
            client.start();
            assertThatCode(() -> client.awaitConnected(Duration.ofMillis(500)))
                    .isInstanceOf(AmiConnectException.class);

            //when
            proxy.enable();

            //then
            client.awaitConnected(CONNECT_WAIT);
            assertThat(client.state()).isEqualTo(CONNECTED);
        }
    }

    @Test
    void shouldReconnectWhenConnectionIsCut() throws Exception {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(stateRecorder);
            client.start();
            client.awaitConnected(CONNECT_WAIT);

            //when
            proxy.disable();
            AmiConnectionStateChange lost = stateRecorder.await(RECONNECTING);
            proxy.enable();

            //then
            assertThat(lost.cause()).isInstanceOf(AmiConnectionLostException.class);
            assertThat(stateRecorder.await(CONNECTED).previous()).isEqualTo(RECONNECTING);
            assertThat(client.state()).isEqualTo(CONNECTED);
        }
    }

    @Test
    void shouldReconnectWhenAsteriskStopsAnswering() throws Exception {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(stateRecorder);
            client.start();
            client.awaitConnected(CONNECT_WAIT);

            //when
            proxy.toxics().timeout("freeze", ToxicDirection.DOWNSTREAM, 0);
            AmiConnectionStateChange lost = stateRecorder.await(RECONNECTING);
            proxy.toxics().get("freeze").remove();

            //then
            assertThat(lost.cause())
                    .isInstanceOf(AmiConnectionLostException.class)
                    .hasMessageContaining("did not answer Ping within PT0.5S");
            stateRecorder.await(CONNECTED);
            assertThat(client.state()).isEqualTo(CONNECTED);
        }
    }

    @Test
    void shouldThrowOwnExceptionInEveryThreadWaitingWhenConnectionIsLost() throws Exception {
        //given
        ExecutorService senders = Executors.newFixedThreadPool(2);
        try (AmiClient client = clientBuilder().build()) {
            client.start();
            client.awaitConnected(CONNECT_WAIT);
            proxy.toxics().timeout("freeze", ToxicDirection.DOWNSTREAM, 0);
            AmiActions actions = client.actions();

            //when
            Future<Throwable> first = senders.submit(() -> catchThrowable(() -> actions.send(new PingAction())));
            Future<Throwable> second = senders.submit(() -> catchThrowable(() -> actions.send(new PingAction())));

            //then
            Throwable firstFailure = first.get(10, SECONDS);
            Throwable secondFailure = second.get(10, SECONDS);
            assertThat(firstFailure).isInstanceOf(AmiConnectionLostException.class).isNotSameAs(secondFailure);
            assertThat(secondFailure).isInstanceOf(AmiConnectionLostException.class);
            assertThat(firstFailure.getCause())
                    .isSameAs(secondFailure.getCause())
                    .hasMessageContaining("did not answer Ping within PT0.5S");
            assertThat(firstFailure.getStackTrace())
                    .anyMatch(frame -> frame.getClassName().equals(AmiClientReconnectItTest.class.getName()));
        } finally {
            senders.shutdownNow();
        }
    }

    @Test
    void shouldBecomeDisconnectedWhenReconnectIsOff() throws Exception {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = clientBuilder().noReconnect().build()) {
            client.addStateListener(stateRecorder);
            client.start();
            client.awaitConnected(CONNECT_WAIT);

            //when
            proxy.disable();

            //then
            assertThat(stateRecorder.await(DISCONNECTED).cause()).isInstanceOf(AmiConnectionLostException.class);
            assertThat(client.state()).isEqualTo(DISCONNECTED);
        }
    }

    @Test
    void shouldStopReconnectingWhenClosed() throws Exception {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        AmiClient client = clientBuilder().build();
        client.addStateListener(stateRecorder);
        client.start();
        client.awaitConnected(CONNECT_WAIT);
        proxy.disable();
        stateRecorder.await(RECONNECTING);

        //when
        client.close();
        proxy.enable();
        Thread.sleep(500);

        //then
        stateRecorder.await(CLOSED);
        assertThat(stateRecorder.states()).endsWith(RECONNECTING, AmiConnectionState.CLOSING, CLOSED);
    }

    @Test
    void shouldKeepSubscriptionsAfterReconnect() throws Exception {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        EventRecorder eventRecorder = new EventRecorder();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(stateRecorder);
            client.events().subscribe(UserEvent.class, eventRecorder);
            client.start();
            client.awaitConnected(CONNECT_WAIT);
            proxy.disable();
            stateRecorder.await(RECONNECTING);
            proxy.enable();
            stateRecorder.await(CONNECTED);

            //when
            client.actions().send(new UserEventAction().setUserEvent("AsteriskJavaItAfterReconnect"));

            //then
            eventRecorder.await(UserEvent.class, event -> "AsteriskJavaItAfterReconnect".equals(event.getUserEvent()));
        }
    }

    @Test
    void shouldRunActionOnConnectAgainBeforeEventsAfterReconnect() throws Exception {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        EventRecorder eventRecorder = new EventRecorder();
        List<String> calls = new CopyOnWriteArrayList<>();
        try (AmiClient client = clientBuilder().build()) {
            client.addStateListener(stateRecorder);
            client.events().subscribe(AmiEventHandlers.builder(onConnected(() -> calls.add("connected")))
                    .on(UserEvent.class, event -> calls.add(event.getUserEvent()))
                    .on(UserEvent.class, eventRecorder)
                    .build());
            client.start();
            client.awaitConnected(CONNECT_WAIT);
            proxy.disable();
            stateRecorder.await(RECONNECTING);
            proxy.enable();
            stateRecorder.await(CONNECTED);

            //when
            client.actions().send(new UserEventAction().setUserEvent("AsteriskJavaItResync"));

            //then
            eventRecorder.await(UserEvent.class, event -> "AsteriskJavaItResync".equals(event.getUserEvent()));
            assertThat(calls).filteredOn("connected"::equals).hasSize(2);
            assertThat(calls.lastIndexOf("connected")).isLessThan(calls.indexOf("AsteriskJavaItResync"));
        }
    }

    private static AmiClient.Builder clientBuilder() {
        return AmiClient.builder()
                .host(toxiproxyDocker.getHost())
                .port(toxiproxyDocker.getMappedPort(PROXY_PORT))
                .credentials(USERNAME, SECRET)
                .connectTimeout(Duration.ofSeconds(1))
                .keepAlive(Duration.ofMillis(200), Duration.ofMillis(500))
                .reconnect(Duration.ofMillis(100), Duration.ofMillis(400));
    }
}
