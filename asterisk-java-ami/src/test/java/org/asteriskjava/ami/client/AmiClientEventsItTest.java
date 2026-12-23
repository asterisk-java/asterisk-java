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

import org.asteriskjava.ami.action.api.CommandAction;
import org.asteriskjava.ami.action.api.OriginateAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.action.api.PjsipShowEndpointsAction;
import org.asteriskjava.ami.action.api.UserEventAction;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.EndpointListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointListEvent;
import org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent;
import org.asteriskjava.ami.event.api.FullyBootedEvent;
import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.UserEvent;
import org.asteriskjava.ami.test.AsteriskContainer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.asteriskjava.ami.action.api.EventMask.OFF;
import static org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent.OriginateResult.FAILURE;
import static org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent.OriginateResult.SUCCESS;
import static org.asteriskjava.ami.client.AmiConnectionState.CLOSED;
import static org.asteriskjava.ami.client.AmiReconnects.ignore;
import static org.asteriskjava.ami.client.AmiReconnects.onConnected;
import static org.asteriskjava.ami.test.AmiTestClient.SECRET;
import static org.asteriskjava.ami.test.AmiTestClient.USERNAME;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

/**
 * @author Piotr Olaszewski
 */
class AmiClientEventsItTest {
    private static final AsteriskContainer asteriskDocker = AsteriskContainer.shared();
    private static final Duration CONNECT_WAIT = Duration.ofSeconds(10);
    private static final String CONTEXT = "asterisk-java-it";

    private final EventRecorder recorder = new EventRecorder();

    private AmiClient client;
    private boolean channelsCreated;

    @BeforeEach
    void connect() {
        client = clientBuilder().build();
        client.start();
        client.awaitConnected(CONNECT_WAIT);
    }

    @AfterEach
    void close() throws InterruptedException {
        try {
            if (channelsCreated) {
                hangupChannels();
            }
        } finally {
            client.close();
        }
    }

    @Test
    void shouldDeliverSubscribedEventOnCallbackThread() throws Exception {
        //given
        client.events().subscribe(UserEvent.class, recorder);

        //when
        client.actions().send(userEvent("AsteriskJavaItSubscribed").setHeaders(Map.of("Header1", "value1")));

        //then
        UserEvent actual = recorder.await(UserEvent.class,
                event -> "AsteriskJavaItSubscribed".equals(event.getUserEvent()));
        assertThat(actual.getAttributes()).containsExactly(entry("Header1", "value1"));
        assertThat(recorder.threads()).allMatch(name -> name.startsWith("asterisk-java-ami-callback-"));
    }

    @Test
    void shouldDeliverEventsToSubscriptionOfSuperclass() throws Exception {
        //given
        client.events().subscribe(ManagerEvent.class, recorder);

        //when
        client.actions().send(userEvent("AsteriskJavaItSuperclass"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItSuperclass".equals(event.getUserEvent()));
    }

    @Test
    void shouldDeliverEventsToGroupOfHandlers() throws Exception {
        //given
        EventRecorder newChannels = new EventRecorder();
        EventRecorder hangups = new EventRecorder();
        client.events().subscribe(AmiEventHandlers.builder(ignore())
                .on(NewChannelEvent.class, newChannels)
                .on(HangupEvent.class, hangups)
                .build());

        //when
        client.actions().send(originate("events-group", "wait").setApplication("Hangup"));

        //then
        newChannels.await(NewChannelEvent.class, event -> "events-group".equals(event.getUniqueId()));
        hangups.await(HangupEvent.class, event -> "events-group".equals(event.getUniqueId()));
        assertThat(newChannels.events()).allMatch(NewChannelEvent.class::isInstance);
        assertThat(hangups.events()).allMatch(HangupEvent.class::isInstance);
    }

    @Test
    void shouldReturnOriginateResponseInResponseOfAsyncOriginate() throws Exception {
        //given
        client.events().subscribe(ManagerEvent.class, recorder);

        //when
        DefaultActionResponse actual = client.actions()
                .send(originate("events-originate", "wait").setApplication("Hangup"));

        //then
        assertThat(actual.events(OriginateResponseEvent.class)).singleElement()
                .satisfies(event -> {
                    assertThat(event.getResponse()).isEqualTo(SUCCESS);
                    assertThat(event.getActionId()).isEqualTo(actual.getActionId());
                    assertThat(event.getUniqueId()).isEqualTo("events-originate");
                });
        recorder.await(HangupEvent.class, event -> "events-originate".equals(event.getUniqueId()));
        assertThat(recorder.events()).noneMatch(OriginateResponseEvent.class::isInstance);
    }

    @Test
    void shouldWaitForOriginateResponseLongerThanActionTimeout() {
        //given
        try (AmiClient shortTimeout = clientBuilder().actionTimeout(Duration.ofSeconds(1)).build()) {
            shortTimeout.start();
            shortTimeout.awaitConnected(CONNECT_WAIT);
            OriginateAction unanswered = originate("events-unanswered", "ringing")
                    .setApplication("Wait")
                    .setData("1")
                    .setTimeout(Duration.ofSeconds(2));

            //when
            DefaultActionResponse actual = shortTimeout.actions().send(unanswered);

            //then
            assertThat(actual.events(OriginateResponseEvent.class)).singleElement()
                    .extracting(OriginateResponseEvent::getResponse)
                    .isEqualTo(FAILURE);
        }
    }

    @Test
    void shouldNotWaitForOriginateResponseWithEventsOff() {
        //given
        try (AmiClient eventsOff = clientBuilder().eventMask(OFF).build()) {
            eventsOff.start();
            eventsOff.awaitConnected(CONNECT_WAIT);

            //when
            DefaultActionResponse actual = eventsOff.actions()
                    .send(originate("events-off", "wait").setApplication("Hangup"));

            //then
            assertThat(actual.getMessage()).isEqualTo("Originate successfully queued");
            assertThat(actual.events()).isEmpty();
        }
    }

    @Test
    void shouldNotDeliverEventsOfOwnActions() throws Exception {
        //given
        client.events().subscribe(ManagerEvent.class, recorder);

        //when
        client.actions().send(new PjsipShowEndpointsAction());
        client.actions().send(userEvent("AsteriskJavaItAfterList"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItAfterList".equals(event.getUserEvent()));
        assertThat(recorder.events())
                .noneMatch(event -> event instanceof EndpointListEvent || event instanceof EndpointListCompleteEvent);
    }

    @Test
    void shouldStopDeliveringAfterClose() throws Exception {
        //given
        EventRecorder closed = new EventRecorder();
        AmiSubscription subscription = client.events().subscribe(UserEvent.class, closed);
        client.events().subscribe(UserEvent.class, recorder);

        //when
        subscription.close();
        client.actions().send(userEvent("AsteriskJavaItAfterClose"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItAfterClose".equals(event.getUserEvent()));
        assertThat(closed.events()).isEmpty();
    }

    @Test
    void shouldDeliverEventsOfLoginToSubscriptionMadeBeforeStart() throws Exception {
        //given
        try (AmiClient notStarted = clientBuilder().build()) {
            notStarted.events().subscribe(FullyBootedEvent.class, recorder);

            //when
            notStarted.start();

            //then
            FullyBootedEvent actual = recorder.await(FullyBootedEvent.class, event -> true);
            assertThat(actual.getStatus()).isEqualTo("Fully Booted");
        }
    }

    @Test
    void shouldRunActionOnConnectBeforeEventsOfLogin() throws Exception {
        //given
        List<String> calls = new CopyOnWriteArrayList<>();
        try (AmiClient notStarted = clientBuilder().build()) {
            notStarted.events().subscribe(AmiEventHandlers.builder(onConnected(() -> calls.add("connected")))
                    .on(FullyBootedEvent.class, event -> calls.add("FullyBooted"))
                    .on(FullyBootedEvent.class, recorder)
                    .build());

            //when
            notStarted.start();

            //then
            recorder.await(FullyBootedEvent.class, event -> true);
            assertThat(calls).containsExactly("connected", "FullyBooted");
        }
    }

    @Test
    void shouldRunActionOnConnectAtOnceWhenSubscribedWhileConnected() throws Exception {
        //given
        List<String> calls = new CopyOnWriteArrayList<>();
        Runnable pingOnConnect = () -> calls.add("connected " + client.actions().send(new PingAction()).getPing());
        client.events().subscribe(AmiEventHandlers.builder(onConnected(pingOnConnect))
                .on(UserEvent.class, event -> calls.add(event.getUserEvent()))
                .on(UserEvent.class, recorder)
                .build());

        //when
        client.actions().send(userEvent("AsteriskJavaItSubscribedWhileConnected"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItSubscribedWhileConnected".equals(event.getUserEvent()));
        assertThat(calls).first().isEqualTo("connected Pong");
        assertThat(calls).filteredOn(call -> call.startsWith("connected")).hasSize(1);
    }

    @Test
    void shouldDeliverEventsOnOwnThreadWhileCallbackThreadOfClientIsBusy() throws Exception {
        //given
        CountDownLatch release = new CountDownLatch(1);
        client.events().subscribe(UserEvent.class, event -> awaitQuietly(release));
        client.events().subscribe(AmiEventHandlers.builder(ignore())
                .on(UserEvent.class, recorder)
                .ownThread()
                .build());

        try {
            //when
            client.actions().send(userEvent("AsteriskJavaItOwnThread"));

            //then
            recorder.await(UserEvent.class, event -> "AsteriskJavaItOwnThread".equals(event.getUserEvent()));
        } finally {
            release.countDown();
        }
    }

    @Test
    void shouldLoadStateAgainAndSkipQueuedEventsWhenEventsWereDropped() throws Exception {
        //given
        CountDownLatch release = new CountDownLatch(1);
        CountDownLatch loadedTwice = new CountDownLatch(2);
        AtomicInteger loads = new AtomicInteger();
        EventRecorder observer = new EventRecorder();
        try (AmiClient smallQueue = clientBuilder().maxPendingEvents(2).build()) {
            smallQueue.events().subscribe(AmiEventHandlers.builder(onConnected(() -> {
                        loads.incrementAndGet();
                        loadedTwice.countDown();
                    }))
                    .on(UserEvent.class, recorder)
                    .on(UserEvent.class, event -> {
                        if ("AsteriskJavaItBlocking".equals(event.getUserEvent())) {
                            awaitQuietly(release);
                        }
                    })
                    .build());
            smallQueue.events().subscribe(AmiEventHandlers.builder(ignore())
                    .on(UserEvent.class, observer)
                    .ownThread()
                    .build());
            smallQueue.start();
            smallQueue.awaitConnected(CONNECT_WAIT);
            smallQueue.actions().send(userEvent("AsteriskJavaItBlocking"));
            recorder.await(UserEvent.class, event -> "AsteriskJavaItBlocking".equals(event.getUserEvent()));

            //when
            for (int i = 1; i <= 5; i++) {
                smallQueue.actions().send(userEvent("AsteriskJavaItQueued" + i));
            }
            observer.await(UserEvent.class, event -> "AsteriskJavaItQueued5".equals(event.getUserEvent()));
            release.countDown();
            assertThat(loadedTwice.await(10, SECONDS)).isTrue();
            smallQueue.actions().send(userEvent("AsteriskJavaItAfterLoad"));

            //then
            recorder.await(UserEvent.class, event -> "AsteriskJavaItAfterLoad".equals(event.getUserEvent()));
            assertThat(recorder.events())
                    .extracting(event -> ((UserEvent) event).getUserEvent())
                    .containsExactly("AsteriskJavaItBlocking", "AsteriskJavaItAfterLoad");
            assertThat(loads).hasValue(2);
        } finally {
            release.countDown();
        }
    }

    @Test
    void shouldWaitForRunningHandlerWhenClosing() throws Exception {
        //given
        CountDownLatch handling = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        List<String> handled = new CopyOnWriteArrayList<>();
        try (AmiClient closing = clientBuilder().build()) {
            closing.events().subscribe(AmiEventHandlers.builder(ignore())
                    .on(UserEvent.class, event -> {
                        handled.add(event.getUserEvent());
                        handling.countDown();
                        awaitQuietly(release);
                        handled.add("finished");
                    })
                    .ownThread()
                    .build());
            closing.addStateListener(change -> {
                if (change.current() == CLOSED) {
                    release.countDown();
                }
            });
            closing.start();
            closing.awaitConnected(CONNECT_WAIT);
            closing.actions().send(userEvent("AsteriskJavaItRunning"));
            assertThat(handling.await(10, SECONDS)).isTrue();

            //when
            closing.close();

            //then
            assertThat(handled).startsWith("AsteriskJavaItRunning", "finished");
        } finally {
            release.countDown();
        }
    }

    @Test
    void shouldHandleQueuedEventsWhenClosing() throws Exception {
        //given
        CountDownLatch release = new CountDownLatch(1);
        List<String> handled = new CopyOnWriteArrayList<>();
        List<Throwable> failures = new CopyOnWriteArrayList<>();
        EventRecorder observer = new EventRecorder();
        try (AmiClient closing = clientBuilder().build()) {
            closing.events().subscribe(AmiEventHandlers.builder(ignore())
                    .on(UserEvent.class, event -> {
                        awaitQuietly(release);
                        handled.add(event.getUserEvent());
                        try {
                            closing.actions().send(new PingAction());
                        } catch (AmiException e) {
                            failures.add(e);
                        }
                    })
                    .ownThread()
                    .build());
            closing.events().subscribe(UserEvent.class, observer);
            closing.addStateListener(change -> {
                if (change.current() == CLOSED) {
                    release.countDown();
                }
            });
            closing.start();
            closing.awaitConnected(CONNECT_WAIT);
            for (int i = 1; i <= 3; i++) {
                closing.actions().send(userEvent("AsteriskJavaItQueued" + i));
            }
            observer.await(UserEvent.class, event -> "AsteriskJavaItQueued3".equals(event.getUserEvent()));

            //when
            closing.close();

            //then
            assertThat(handled).containsExactly("AsteriskJavaItQueued1", "AsteriskJavaItQueued2",
                    "AsteriskJavaItQueued3");
            assertThat(failures).hasSize(3).allMatch(AmiNotConnectedException.class::isInstance);
        } finally {
            release.countDown();
        }
    }

    @Test
    void shouldDropQueuedEventsAfterShutdownTimeout() throws Exception {
        //given
        CountDownLatch release = new CountDownLatch(1);
        CountDownLatch finished = new CountDownLatch(1);
        List<String> handled = new CopyOnWriteArrayList<>();
        EventRecorder observer = new EventRecorder();
        try (AmiClient closing = clientBuilder().shutdownTimeout(Duration.ofMillis(500)).build()) {
            closing.events().subscribe(AmiEventHandlers.builder(ignore())
                    .on(UserEvent.class, event -> {
                        handled.add(event.getUserEvent());
                        awaitQuietly(release);
                        finished.countDown();
                    })
                    .ownThread()
                    .build());
            closing.events().subscribe(UserEvent.class, observer);
            closing.start();
            closing.awaitConnected(CONNECT_WAIT);
            closing.actions().send(userEvent("AsteriskJavaItRunning"));
            closing.actions().send(userEvent("AsteriskJavaItDropped"));
            observer.await(UserEvent.class, event -> "AsteriskJavaItDropped".equals(event.getUserEvent()));

            //when
            Instant started = Instant.now();
            closing.close();
            Duration closed = Duration.between(started, Instant.now());
            release.countDown();

            //then
            assertThat(closed).isLessThan(Duration.ofSeconds(5));
            assertThat(finished.await(10, SECONDS)).isTrue();
            Thread.sleep(200);
            assertThat(handled).containsExactly("AsteriskJavaItRunning");
        } finally {
            release.countDown();
        }
    }

    @Test
    void shouldCompletePendingActionWhenClosing() {
        //given
        try (AmiClient closing = clientBuilder().build()) {
            closing.start();
            closing.awaitConnected(CONNECT_WAIT);
            CompletableFuture<DefaultActionResponse> pending = closing.actions()
                    .sendAsync(originate("events-closing", "ringing")
                            .setApplication("Wait")
                            .setData("1")
                            .setTimeout(Duration.ofSeconds(1)));

            //when
            closing.close();

            //then
            assertThat(pending).isCompleted();
            assertThat(pending.join().events(OriginateResponseEvent.class)).singleElement()
                    .extracting(OriginateResponseEvent::getResponse)
                    .isEqualTo(FAILURE);
        }
    }

    @Test
    void shouldFailPendingActionThatTakesTooLongWhenClosing() {
        //given
        try (AmiClient closing = clientBuilder().shutdownTimeout(Duration.ofSeconds(1)).build()) {
            closing.start();
            closing.awaitConnected(CONNECT_WAIT);
            CompletableFuture<DefaultActionResponse> pending = closing.actions()
                    .sendAsync(originate("events-closing-late", "ringing")
                            .setApplication("Wait")
                            .setData("1")
                            .setTimeout(Duration.ofSeconds(5)));

            //when
            closing.close();

            //then
            assertThat(pending).failsWithin(Duration.ZERO)
                    .withThrowableOfType(ExecutionException.class)
                    .withCauseInstanceOf(AmiConnectionLostException.class);
        }
    }

    private static void awaitQuietly(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static AmiClient.Builder clientBuilder() {
        return AmiClient.builder()
                .host(asteriskDocker.getHost())
                .port(asteriskDocker.amiPort())
                .credentials(USERNAME, SECRET);
    }

    private static UserEventAction userEvent(String name) {
        return new UserEventAction().setUserEvent(name);
    }

    private OriginateAction originate(String channelId, String exten) {
        channelsCreated = true;
        return new OriginateAction()
                .setChannel("Local/%s@%s/n".formatted(exten, CONTEXT))
                .setChannelId(channelId)
                .setOtherChannelId(channelId + "-2")
                .setAsync(true);
    }

    private void hangupChannels() throws InterruptedException {
        Instant deadline = Instant.now().plus(Duration.ofSeconds(10));
        while (!String.join("\n", client.actions().send(new CommandAction("core show channels count")).getOutput())
                .contains("0 active channels")) {
            assertThat(Instant.now()).as("channels hung up").isBefore(deadline);
            client.actions().send(new CommandAction("channel request hangup all"));
            Thread.sleep(100);
        }
    }
}
