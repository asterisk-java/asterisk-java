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

import org.asteriskjava.ami.action.api.AbstractManagerAction;
import org.asteriskjava.ami.action.api.CommandAction;
import org.asteriskjava.ami.action.api.DbGetAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.action.api.PjsipShowEndpointsAction;
import org.asteriskjava.ami.action.api.WaitEventAction;
import org.asteriskjava.ami.action.api.response.CommandActionResponse;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.action.api.response.PingActionResponse;
import org.asteriskjava.ami.action.api.response.event.EndpointListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointListEvent;
import org.asteriskjava.ami.test.AsteriskContainer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.asteriskjava.ami.action.api.response.ResponseType.ERROR;
import static org.asteriskjava.ami.test.AmiTestClient.SECRET;
import static org.asteriskjava.ami.test.AmiTestClient.USERNAME;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

/**
 * @author Piotr Olaszewski
 */
class AmiClientActionsItTest {
    private static final AsteriskContainer asteriskDocker = AsteriskContainer.shared();
    private static final Duration CONNECT_WAIT = Duration.ofSeconds(10);

    private AmiClient client;

    @BeforeEach
    void connect() {
        client = AmiClient.builder()
                .host(asteriskDocker.getHost())
                .port(asteriskDocker.amiPort())
                .credentials(USERNAME, SECRET)
                .build();
        client.start();
        client.awaitConnected(CONNECT_WAIT);
    }

    @AfterEach
    void close() {
        client.close();
    }

    @Test
    void shouldReturnResponseOfActionClass() {
        //when
        PingActionResponse actual = client.actions().send(new PingAction());

        //then
        assertThat(actual.getPing()).isEqualTo("Pong");
        assertThat(actual.getActionId()).startsWith("asterisk-java-ami-");
        assertThat(actual.getDateReceived()).isNotNull();
        assertThat(actual.events()).isEmpty();
    }

    @Test
    void shouldSendActionWithItsOwnActionId() {
        //given
        PingAction ping = new PingAction().setActionId("it-own-action-id");

        //when
        PingActionResponse actual = client.actions().send(ping);

        //then
        assertThat(actual.getActionId()).isEqualTo("it-own-action-id");
        assertThat(ping.getActionId()).isEqualTo("it-own-action-id");
    }

    @Test
    void shouldReturnEventsOfListInResponse() {
        //when
        EventListActionResponse actual = client.actions().send(new PjsipShowEndpointsAction());

        //then
        assertThat(actual.events(EndpointListEvent.class)).isNotEmpty()
                .allSatisfy(event -> assertThat(event.getActionId()).isEqualTo(actual.getActionId()));
        assertThat(actual.events().get(actual.events().size() - 1)).isInstanceOf(EndpointListCompleteEvent.class);
        assertThat(actual.events(EndpointListCompleteEvent.class)).singleElement()
                .extracting(EndpointListCompleteEvent::getListItems)
                .isEqualTo(actual.events(EndpointListEvent.class).size());
    }

    @Test
    void shouldReturnLongCommandOutput() {
        //when
        CommandActionResponse actual = client.actions().send(new CommandAction("core show applications"));

        //then
        assertThat(actual.getOutput()).hasSizeGreaterThan(50);
    }

    @Test
    void shouldThrowWhenAsteriskAnswersWithError() {
        //given
        DbGetAction dbGet = new DbGetAction().setFamily("asterisk-java-it").setKey("no-such-key");

        //when/then
        assertThatCode(() -> client.actions().send(dbGet))
                .isInstanceOfSatisfying(AmiActionException.class, e -> {
                    assertThat(e.response().getResponse()).isEqualTo(ERROR);
                    assertThat(e.response().getMessage()).isEqualTo("Database entry not found");
                })
                .hasMessageContaining("answered DBGet (ActionID asterisk-java-ami-")
                .hasMessageEndingWith("with an error: Database entry not found");
    }

    @Test
    void shouldTimeOutWhenExchangeIsNotCompleteInTime() {
        //given
        WaitEventAction waitEvent = new WaitEventAction().setTimeout(Duration.ofSeconds(2));

        //when/then
        assertThatCode(() -> client.actions().send(waitEvent, Duration.ofMillis(300)))
                .isInstanceOf(AmiTimeoutException.class)
                .hasMessageStartingWith("No complete answer to WaitEvent (ActionID asterisk-java-ami-")
                .hasMessageEndingWith("within PT0.3S")
                .hasCauseInstanceOf(AmiTimeoutException.class)
                .satisfies(e -> assertThat(e.getStackTrace())
                        .anyMatch(frame -> frame.getClassName().equals(AmiClientActionsItTest.class.getName())));
    }

    @Test
    void shouldMatchManyActionsSentAtOnce() throws Exception {
        //given
        List<CompletableFuture<PingActionResponse>> responses = new ArrayList<>();

        //when
        for (int i = 0; i < 500; i++) {
            responses.add(client.actions().sendAsync(new PingAction().setActionId("it-ping-%d".formatted(i))));
        }
        CompletableFuture.allOf(responses.toArray(CompletableFuture[]::new)).get(10, SECONDS);

        //then
        for (int i = 0; i < responses.size(); i++) {
            PingActionResponse response = responses.get(i).join();
            assertThat(response.getActionId()).isEqualTo("it-ping-%d".formatted(i));
            assertThat(response.getPing()).isEqualTo("Pong");
        }
    }

    @Test
    void shouldCompleteAsyncResponseOutsideOfIoThread() throws Exception {
        //when
        CompletableFuture<String> thread = client.actions().sendAsync(answeredAfterOneSecond())
                .thenApply(response -> Thread.currentThread().getName());

        //then
        assertThat(thread.get(10, SECONDS)).startsWith("asterisk-java-ami-callback-");
    }

    @Test
    void shouldRejectWaitingForAsyncResponseOnCallbackThread() {
        //when
        CompletableFuture<PingActionResponse> nested = client.actions().sendAsync(answeredAfterOneSecond())
                .thenApply(response -> client.actions().sendAsync(new PingAction()).join());

        //then
        assertThatCode(() -> nested.get(10, SECONDS))
                .isInstanceOf(ExecutionException.class)
                .hasCauseInstanceOf(IllegalStateException.class);
    }

    @Test
    void shouldSendBlockingOnCallbackThread() throws Exception {
        //when
        CompletableFuture<PingActionResponse> nested = client.actions().sendAsync(answeredAfterOneSecond())
                .thenApply(response -> client.actions().send(new PingAction()));

        //then
        assertThat(nested.get(10, SECONDS).getPing()).isEqualTo("Pong");
    }

    @Test
    void shouldSendWithTimesTooLongForNanoseconds() {
        //given
        Duration forever = ChronoUnit.FOREVER.getDuration();
        try (AmiClient foreverClient = AmiClient.builder()
                .host(asteriskDocker.getHost())
                .port(asteriskDocker.amiPort())
                .credentials(USERNAME, SECRET)
                .connectTimeout(forever)
                .actionTimeout(forever)
                .keepAlive(forever, forever)
                .reconnect(forever, forever)
                .build()) {
            foreverClient.start();

            //when
            PingActionResponse actual = assertTimeoutPreemptively(Duration.ofSeconds(10), () -> {
                foreverClient.awaitConnected(forever);
                return foreverClient.actions().send(new PingAction());
            });

            //then
            assertThat(actual.getPing()).isEqualTo("Pong");
        }
    }

    @Test
    void shouldFailAsyncResponseWhenDecodingThrowsError() {
        //when
        CompletableFuture<FailingPingResponse> response = client.actions().sendAsync(new FailingPingAction());

        //then
        assertThat(response).failsWithin(Duration.ofSeconds(10))
                .withThrowableOfType(ExecutionException.class)
                .havingCause()
                .isInstanceOf(AssertionError.class)
                .withMessage("decoding failed");
    }

    @Test
    void shouldNotSendAfterClose() {
        //given
        client.close();

        //when/then
        assertThatCode(() -> client.actions().send(new PingAction()))
                .isInstanceOf(AmiNotConnectedException.class)
                .hasMessageEndingWith(" (CLOSED)");
    }

    private static WaitEventAction answeredAfterOneSecond() {
        return new WaitEventAction().setTimeout(Duration.ofSeconds(1));
    }

    static class FailingPingAction extends AbstractManagerAction<FailingPingResponse> {
        @Override
        public String getAction() {
            return "Ping";
        }
    }

    public static class FailingPingResponse extends ManagerActionResponse {
        public FailingPingResponse setPing(String ping) {
            throw new AssertionError("decoding failed");
        }
    }
}
