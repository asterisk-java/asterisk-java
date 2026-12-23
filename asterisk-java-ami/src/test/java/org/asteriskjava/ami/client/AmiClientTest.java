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

import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.LogoffAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.action.api.response.PingActionResponse;
import org.asteriskjava.ami.event.api.UserEvent;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.Duration;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.EnumSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.asteriskjava.ami.action.api.EventMask.CALL;
import static org.asteriskjava.ami.action.api.EventMask.OFF;
import static org.asteriskjava.ami.action.api.EventMask.ON;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSED;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSING;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTING;
import static org.asteriskjava.ami.client.AmiConnectionState.DISCONNECTED;
import static org.asteriskjava.ami.client.AmiReconnects.ignore;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * @author Piotr Olaszewski
 */
class AmiClientTest {
    @Test
    void shouldRequireHostAndCredentials() {
        //when/then
        assertThatCode(() -> AmiClient.builder().credentials("admin", "secret").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("host is required");
        assertThatCode(() -> AmiClient.builder().host("pbx").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("credentials are required");
    }

    @Test
    void shouldRejectInvalidSettings() {
        //given
        AmiClient.Builder builder = AmiClient.builder();

        //when/then
        assertThatCode(() -> builder.port(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> builder.connectTimeout(Duration.ZERO)).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> builder.actionTimeout(Duration.ofSeconds(-1)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> builder.shutdownTimeout(Duration.ZERO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("shutdownTimeout must be positive, was PT0S");
        assertThatCode(() -> builder.keepAlive(Duration.ofSeconds(1), Duration.ofSeconds(-1)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> builder.reconnect(Duration.ofSeconds(10), Duration.ofSeconds(1)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("maxDelay PT1S is shorter than initialDelay PT10S");
        assertThatCode(builder::eventMask)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("eventMask must not be empty");
        assertThatCode(() -> builder.eventMask(ON, CALL))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("ON and OFF cannot be combined with other masks, was [CALL, ON]");
        assertThatCode(() -> builder.eventMask(OFF, CALL)).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> builder.maxPendingEvents(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("maxPendingEvents must be positive, was 0");
    }

    @Test
    void shouldRequireHandlerInEventHandlers() {
        //given
        AmiEventHandlers.Builder builder = AmiEventHandlers.builder(ignore());

        //when/then
        assertThatCode(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("at least one handler is required");
    }

    @Test
    void shouldNotShowSecret() {
        //given
        AmiClientConfig config = new AmiClientConfig("pbx", 5038, "admin", "top-secret", AuthType.MD5,
                EnumSet.of(ON), ZoneOffset.UTC, Duration.ofSeconds(10), Duration.ofSeconds(10), Duration.ofSeconds(10),
                null, null, null, null, 1000);

        //when/then
        assertThat(config.toString()).contains("username=admin").doesNotContain("top-secret");
    }

    @Test
    void shouldRequireStartBeforeAwaitingConnection() {
        try (AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build()) {
            //when/then
            assertThatCode(() -> client.awaitConnected(Duration.ofSeconds(1)))
                    .isInstanceOf(IllegalStateException.class)
                    .hasMessageEndingWith("is not started");
        }
    }

    @Test
    void shouldNotSendWhenNotConnected() {
        try (AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build()) {
            //when
            CompletableFuture<PingActionResponse> async = client.actions()
                    .sendAsync(new PingAction().setActionId("a-2"));

            //then
            assertThatCode(() -> client.actions().send(new PingAction().setActionId("a-1")))
                    .isInstanceOf(AmiNotConnectedException.class)
                    .hasMessage("Ping (ActionID a-1) was not sent, not connected to localhost:5038 (DISCONNECTED)");
            assertThat(async).failsWithin(Duration.ZERO)
                    .withThrowableOfType(Exception.class)
                    .havingCause()
                    .isInstanceOf(AmiNotConnectedException.class);
        }
    }

    @Test
    void shouldRunAsyncStagesOutsideOfCallbackThreadWhenNotConnected() throws Exception {
        try (AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build()) {
            //when
            CompletableFuture<String> thread = client.actions().sendAsync(new PingAction())
                    .handleAsync((response, error) -> Thread.currentThread().getName());

            //then
            assertThat(thread.get(10, SECONDS)).doesNotStartWith("asterisk-java-ami-callback-");
        }
    }

    @Test
    @SuppressWarnings("deprecation")
    void shouldRejectActionsOfSession() {
        try (AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build()) {
            //when
            CompletableFuture<?> login = client.actions().sendAsync(new LoginAction("admin", "secret"));

            //then
            assertThatCode(() -> client.actions().send(new LogoffAction()))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Logoff is sent by the client itself");
            assertThat(login).failsWithin(Duration.ZERO)
                    .withThrowableOfType(Exception.class)
                    .havingCause()
                    .isInstanceOf(IllegalArgumentException.class)
                    .withMessage("Login is sent by the client itself");
        }
    }

    @Test
    void shouldCloseWithoutStarting() throws InterruptedException {
        //given
        StateRecorder stateRecorder = new StateRecorder();
        AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build();
        client.addStateListener(stateRecorder);

        //when
        client.close();
        client.close();

        //then
        stateRecorder.await(CLOSED);
        assertThat(stateRecorder.states()).containsExactly(CLOSING, CLOSED);
        assertThat(client.state()).isEqualTo(CLOSED);
        assertThatCode(client::start)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageEndingWith("is closed");
    }

    @Test
    void shouldStopStateChangesWhenSubscriptionIsClosed() throws InterruptedException {
        //given
        StateRecorder closed = new StateRecorder();
        StateRecorder open = new StateRecorder();
        AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build();
        AmiSubscription subscription = client.addStateListener(closed);
        client.addStateListener(open);

        //when
        subscription.close();
        client.close();

        //then
        open.await(CLOSED);
        assertThat(closed.states()).isEmpty();
    }

    @Test
    void shouldRejectSubscriptionsWhenClosed() {
        //given
        AmiClient client = AmiClient.builder().host("localhost").credentials("admin", "secret").build();
        client.close();

        //when/then
        assertThatCode(() -> client.events().subscribe(UserEvent.class, new EventRecorder()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("AmiEvents[admin@localhost:5038] is closed");
        assertThatCode(() -> client.addStateListener(new StateRecorder()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("AmiClient[admin@localhost:5038, CLOSED] is closed");
    }

    @Test
    void shouldKeepTryingWhenNothingListens() throws IOException, InterruptedException {
        //given
        int port = freePort();
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = AmiClient.builder().host("localhost").port(port).credentials("admin", "secret")
                .reconnect(Duration.ofMillis(20), Duration.ofMillis(50)).build()) {
            client.addStateListener(stateRecorder);

            //when
            client.start();

            //then
            assertThatCode(() -> client.awaitConnected(Duration.ofMillis(500)))
                    .isInstanceOf(AmiConnectException.class)
                    .hasMessage("Not connected to localhost:%d within PT0.5S".formatted(port))
                    .cause()
                    .hasMessage("Could not connect to localhost:%d".formatted(port));
            assertThat(client.state()).isEqualTo(CONNECTING);
            assertThat(stateRecorder.states()).containsExactly(CONNECTING);
        }
    }

    @Test
    void shouldMakeOneAttemptWhenReconnectIsOff() throws IOException, InterruptedException {
        //given
        int port = freePort();
        StateRecorder stateRecorder = new StateRecorder();
        try (AmiClient client = AmiClient.builder().host("localhost").port(port).credentials("admin", "secret")
                .noReconnect().build()) {
            client.addStateListener(stateRecorder);

            //when
            client.start();

            //then
            assertThat(stateRecorder.await(DISCONNECTED).cause()).isInstanceOf(AmiConnectException.class);
            assertThat(stateRecorder.states()).containsExactly(CONNECTING, DISCONNECTED);
            assertThatCode(() -> client.awaitConnected(Duration.ofSeconds(5)))
                    .isInstanceOf(AmiConnectException.class)
                    .hasMessage("Not connected to localhost:%d".formatted(port))
                    .cause()
                    .hasMessage("Could not connect to localhost:%d".formatted(port));
        }
    }

    @Test
    void shouldGiveUpAttemptWhenPeerSendsNothing() throws Exception {
        //given
        CompletableFuture<Socket> accepted = new CompletableFuture<>();
        try (ServerSocket server = new ServerSocket(0);
             AmiClient client = AmiClient.builder().host("localhost").port(server.getLocalPort())
                     .credentials("admin", "secret").connectTimeout(Duration.ofMillis(300)).noReconnect().build()) {
            CompletableFuture.runAsync(() -> accept(server, accepted));

            //when
            client.start();

            //then
            assertThatCode(() -> client.awaitConnected(Duration.ofSeconds(5)))
                    .isInstanceOf(AmiConnectException.class)
                    .cause()
                    .hasMessage("Could not connect to localhost:%d and log in within PT0.3S"
                            .formatted(server.getLocalPort()));
            assertThat(client.state()).isEqualTo(DISCONNECTED);
        } finally {
            accepted.get(5, SECONDS).close();
        }
    }

    @Test
    void shouldRetryWithTimesTooLongForNanoseconds() throws Exception {
        //given
        Duration forever = ChronoUnit.FOREVER.getDuration();
        CountDownLatch attempts = new CountDownLatch(2);
        try (ServerSocket server = new ServerSocket(0);
             AmiClient client = AmiClient.builder().host("localhost").port(server.getLocalPort())
                     .credentials("admin", "secret").connectTimeout(forever)
                     .reconnect(Duration.ofMillis(20), forever).build()) {
            CompletableFuture.runAsync(() -> closeEach(server, attempts));

            //when
            client.start();

            //then
            assertThat(attempts.await(5, SECONDS)).isTrue();
        }
    }

    private static int freePort() throws IOException {
        try (ServerSocket socket = new ServerSocket(0)) {
            return socket.getLocalPort();
        }
    }

    private static void closeEach(ServerSocket server, CountDownLatch accepted) {
        while (true) {
            try {
                server.accept().close();
                accepted.countDown();
            } catch (IOException e) {
                return;
            }
        }
    }

    private static void accept(ServerSocket server, CompletableFuture<Socket> accepted) {
        try {
            accepted.complete(server.accept());
        } catch (IOException e) {
            accepted.completeExceptionally(e);
        }
    }
}
