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
import java.util.Map;

import static org.asteriskjava.ami.action.api.EventMask.OFF;
import static org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent.OriginateResult.FAILURE;
import static org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent.OriginateResult.SUCCESS;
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
        client.subscribe(UserEvent.class, recorder);

        //when
        client.send(userEvent("AsteriskJavaItSubscribed").setHeaders(Map.of("Header1", "value1")));

        //then
        UserEvent actual = recorder.await(UserEvent.class,
                event -> "AsteriskJavaItSubscribed".equals(event.getUserEvent()));
        assertThat(actual.getAttributes()).containsExactly(entry("Header1", "value1"));
        assertThat(recorder.threads()).allMatch(name -> name.startsWith("asterisk-java-ami-callback-"));
    }

    @Test
    void shouldDeliverEventsToSubscriptionOfSuperclass() throws Exception {
        //given
        client.subscribe(ManagerEvent.class, recorder);

        //when
        client.send(userEvent("AsteriskJavaItSuperclass"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItSuperclass".equals(event.getUserEvent()));
    }

    @Test
    void shouldDeliverEventsToGroupOfHandlers() throws Exception {
        //given
        EventRecorder newChannels = new EventRecorder();
        EventRecorder hangups = new EventRecorder();
        client.subscribe(AmiEventHandlers.builder()
                .on(NewChannelEvent.class, newChannels)
                .on(HangupEvent.class, hangups)
                .build());

        //when
        client.send(originate("events-group", "wait").setApplication("Hangup"));

        //then
        newChannels.await(NewChannelEvent.class, event -> "events-group".equals(event.getUniqueId()));
        hangups.await(HangupEvent.class, event -> "events-group".equals(event.getUniqueId()));
        assertThat(newChannels.events()).allMatch(NewChannelEvent.class::isInstance);
        assertThat(hangups.events()).allMatch(HangupEvent.class::isInstance);
    }

    @Test
    void shouldReturnOriginateResponseInResponseOfAsyncOriginate() throws Exception {
        //given
        client.subscribe(ManagerEvent.class, recorder);

        //when
        DefaultActionResponse actual = client.send(originate("events-originate", "wait").setApplication("Hangup"));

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
            DefaultActionResponse actual = shortTimeout.send(unanswered);

            //then
            assertThat(actual.events(OriginateResponseEvent.class)).singleElement()
                    .extracting(OriginateResponseEvent::getResponse)
                    .isEqualTo(FAILURE);
        }
    }

    @Test
    void shouldNotWaitForOriginateResponseWithEventsOff() {
        //given
        try (AmiClient eventsOff = clientBuilder().events(OFF).build()) {
            eventsOff.start();
            eventsOff.awaitConnected(CONNECT_WAIT);

            //when
            DefaultActionResponse actual = eventsOff.send(originate("events-off", "wait").setApplication("Hangup"));

            //then
            assertThat(actual.getMessage()).isEqualTo("Originate successfully queued");
            assertThat(actual.events()).isEmpty();
        }
    }

    @Test
    void shouldNotDeliverEventsOfOwnActions() throws Exception {
        //given
        client.subscribe(ManagerEvent.class, recorder);

        //when
        client.send(new PjsipShowEndpointsAction());
        client.send(userEvent("AsteriskJavaItAfterList"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItAfterList".equals(event.getUserEvent()));
        assertThat(recorder.events())
                .noneMatch(event -> event instanceof EndpointListEvent || event instanceof EndpointListCompleteEvent);
    }

    @Test
    void shouldStopDeliveringAfterClose() throws Exception {
        //given
        EventRecorder closed = new EventRecorder();
        AmiSubscription subscription = client.subscribe(UserEvent.class, closed);
        client.subscribe(UserEvent.class, recorder);

        //when
        subscription.close();
        client.send(userEvent("AsteriskJavaItAfterClose"));

        //then
        recorder.await(UserEvent.class, event -> "AsteriskJavaItAfterClose".equals(event.getUserEvent()));
        assertThat(closed.events()).isEmpty();
    }

    @Test
    void shouldDeliverEventsOfLoginToSubscriptionMadeBeforeStart() throws Exception {
        //given
        try (AmiClient notStarted = clientBuilder().build()) {
            notStarted.subscribe(FullyBootedEvent.class, recorder);

            //when
            notStarted.start();

            //then
            FullyBootedEvent actual = recorder.await(FullyBootedEvent.class, event -> true);
            assertThat(actual.getStatus()).isEqualTo("Fully Booted");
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
        while (!String.join("\n", client.send(new CommandAction("core show channels count")).getOutput())
                .contains("0 active channels")) {
            assertThat(Instant.now()).as("channels hung up").isBefore(deadline);
            client.send(new CommandAction("channel request hangup all"));
            Thread.sleep(100);
        }
    }
}
