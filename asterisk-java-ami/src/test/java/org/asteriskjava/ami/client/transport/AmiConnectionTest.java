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
package org.asteriskjava.ami.client.transport;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalIoHandler;
import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.action.api.CoreShowChannelsAction;
import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.action.api.FaxStatsAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.OriginateAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.action.api.response.PingActionResponse;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.FaxStatsEvent;
import org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent;
import org.asteriskjava.ami.client.AmiAuthenticationException;
import org.asteriskjava.ami.client.AmiConnectException;
import org.asteriskjava.ami.client.AmiConnectionLostException;
import org.asteriskjava.ami.client.AmiTimeoutException;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;
import static org.asteriskjava.ami.action.api.EventMask.AGENT;
import static org.asteriskjava.ami.action.api.EventMask.CALL;
import static org.asteriskjava.ami.action.api.EventMask.ON;
import static org.asteriskjava.ami.action.api.response.ResponseType.ERROR;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * @author Piotr Olaszewski
 */
class AmiConnectionTest {
    private static final String BANNER = "Asterisk Call Manager/13.0.0\r\n";
    private static final Duration KEEP_ALIVE_INTERVAL = Duration.ofSeconds(20);
    private static final Duration KEEP_ALIVE_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration ACTION_TIMEOUT = Duration.ofSeconds(5);
    private static final String CORE_SHOW_CHANNELS_STARTED = """
            Response: Success\r
            ActionID: a-1\r
            EventList: start\r
            Message: Channels will follow\r
            \r
            """;
    private static final String CORE_SHOW_CHANNELS_COMPLETE = """
            Event: CoreShowChannelsComplete\r
            ActionID: a-1\r
            EventList: Complete\r
            ListItems: 1\r
            \r
            """;

    private final RecordingListener listener = new RecordingListener();
    private final AsteriskEncoder encoder = new AsteriskEncoder();

    private EmbeddedChannel channel;
    private AmiConnection connection;

    @Test
    void shouldLogInWithMd5Challenge() {
        //given
        open(KEEP_ALIVE_INTERVAL);

        //when
        receive(BANNER);
        String challenge = sent();
        receive("Response: Success\r\nActionID: %s\r\nChallenge: 840212355\r\n\r\n".formatted(actionId(challenge)));
        String login = sent();
        receive("Response: Success\r\nActionID: %s\r\nMessage: Authentication accepted\r\n\r\n"
                .formatted(actionId(login)));

        //then
        assertThat(challenge).isEqualTo("Action: Challenge\r\nActionID: asterisk-java-ami-1\r\nAuthType: MD5\r\n\r\n");
        assertThat(login).isEqualTo("""
                Action: Login\r
                ActionID: asterisk-java-ami-2\r
                Username: admin\r
                AuthType: MD5\r
                Key: %s\r
                Events: on\r
                \r
                """.formatted(md5Hex("840212355" + "secret")));
        assertThat(connection.loggedIn()).isCompleted();
        assertThat(channel.isOpen()).isTrue();
    }

    @Test
    void shouldLogInWithPlainSecret() {
        //given
        open(null, KEEP_ALIVE_INTERVAL, KEEP_ALIVE_TIMEOUT);

        //when
        receive(BANNER);
        String login = sent();
        receive("Response: Success\r\nActionID: asterisk-java-ami-1\r\nMessage: Authentication accepted\r\n\r\n");

        //then
        assertThat(login).isEqualTo("""
                Action: Login\r
                ActionID: asterisk-java-ami-1\r
                Username: admin\r
                Secret: secret\r
                Events: on\r
                \r
                """);
        assertThat(connection.loggedIn()).isCompleted();
    }

    @Test
    void shouldLogInWithEventMask() {
        //given
        openWithEvents(EnumSet.of(AGENT, CALL));

        //when
        receive(BANNER);
        receive("Response: Success\r\nActionID: asterisk-java-ami-1\r\nChallenge: 840212355\r\n\r\n");
        sent();
        String login = sent();

        //then
        assertThat(login).contains("\r\nEvents: call,agent\r\n");
    }

    @Test
    void shouldMatchResponseWithoutActionIdToOldestAction() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        receive(BANNER);
        sent();

        //when
        receive("Response: Success\r\nChallenge: 840212355\r\n\r\n");

        //then
        assertThat(sent()).startsWith("Action: Login\r\n");
    }

    @Test
    void shouldFailWhenAsteriskRejectsLogin() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        receive(BANNER);
        receive("Response: Success\r\nActionID: asterisk-java-ami-1\r\nChallenge: 840212355\r\n\r\n");

        //when
        receive("Response: Error\r\nActionID: asterisk-java-ami-2\r\nMessage: Authentication failed\r\n\r\n");

        //then
        assertThat(connection.loggedIn()).failsWithin(Duration.ZERO)
                .withThrowableOfType(Exception.class)
                .havingCause()
                .isInstanceOf(AmiAuthenticationException.class)
                .withMessage("Asterisk at pbx:5038 rejected the login of admin: Authentication failed");
        assertThat(channel.isOpen()).isFalse();
        assertThat(listener.closedCause).isInstanceOf(AmiAuthenticationException.class);
    }

    @Test
    void shouldFailWhenPeerIsNotAsterisk() {
        //given
        open(KEEP_ALIVE_INTERVAL);

        //when
        receive("SSH-2.0-OpenSSH_9.6\r\n");

        //then
        assertThat(connection.loggedIn()).failsWithin(Duration.ZERO)
                .withThrowableOfType(Exception.class)
                .havingCause()
                .isInstanceOf(AmiConnectException.class)
                .withMessage("pbx:5038 is not the Asterisk Manager Interface, it greeted with: SSH-2.0-OpenSSH_9.6");
        assertThat(channel.isOpen()).isFalse();
    }

    @Test
    void shouldFailWhenConnectionClosesBeforeLogin() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        receive(BANNER);

        //when
        channel.close();

        //then
        assertThat(connection.loggedIn()).failsWithin(Duration.ZERO)
                .withThrowableOfType(Exception.class)
                .havingCause()
                .isInstanceOf(AmiConnectException.class)
                .withMessage("Connection to pbx:5038 closed before the login completed");
        assertThat(listener.closedCause).isInstanceOf(AmiConnectionLostException.class);
    }

    @Test
    void shouldPingWhenAsteriskIsSilent() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when
        elapse(KEEP_ALIVE_INTERVAL);
        String ping = sent();
        receive("""
                Response: Success\r
                ActionID: asterisk-java-ami-3\r
                Ping: Pong\r
                Timestamp: 1796557850.542174\r
                \r
                """);
        elapse(KEEP_ALIVE_TIMEOUT);

        //then
        assertThat(ping).isEqualTo("Action: Ping\r\nActionID: asterisk-java-ami-3\r\n\r\n");
        assertThat(channel.isOpen()).isTrue();
    }

    @Test
    void shouldNotPingWhileAsteriskIsSending() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when
        elapse(KEEP_ALIVE_INTERVAL.dividedBy(2));
        receive("Event: FullyBooted\r\nStatus: Fully Booted\r\n\r\n");
        elapse(KEEP_ALIVE_INTERVAL.dividedBy(2));

        //then
        assertThat((Object) channel.readOutbound()).isNull();
    }

    @Test
    void shouldCloseWhenPingIsNotAnswered() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when
        elapse(KEEP_ALIVE_INTERVAL);
        sent();
        elapse(KEEP_ALIVE_TIMEOUT);

        //then
        assertThat(channel.isOpen()).isFalse();
        assertThat(listener.closedCause)
                .isInstanceOf(AmiConnectionLostException.class)
                .hasMessage("Asterisk at pbx:5038 did not answer Ping within PT10S");
    }

    @Test
    void shouldSendOnePingAtATime() {
        //given
        open(KEEP_ALIVE_INTERVAL, KEEP_ALIVE_INTERVAL.multipliedBy(3));
        logIn();
        elapse(KEEP_ALIVE_INTERVAL);
        sent();

        //when
        elapse(KEEP_ALIVE_INTERVAL);
        elapse(KEEP_ALIVE_INTERVAL);
        receive("Response: Success\r\nActionID: asterisk-java-ami-3\r\nPing: Pong\r\n\r\n");

        //then
        assertThat((Object) channel.readOutbound()).isNull();
        assertThat(channel.isOpen()).isTrue();
    }

    @Test
    void shouldNotPingWithoutKeepAlive() {
        //given
        open(null);
        logIn();

        //when
        elapse(Duration.ofHours(1));

        //then
        assertThat((Object) channel.readOutbound()).isNull();
        assertThat(channel.isOpen()).isTrue();
    }

    @Test
    void shouldBeIdleAtOnceWhenNoActionIsPending() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when/then
        assertThat(connection.whenIdle()).isCompleted();
    }

    @Test
    void shouldBeIdleWhenLastPendingActionCompletes() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        send(new PingAction(), "a-1");
        send(new PingAction(), "a-2");

        //when
        CompletableFuture<Void> idle = connection.whenIdle();
        receive("Response: Success\r\nActionID: a-1\r\nPing: Pong\r\n\r\n");
        boolean idleAfterFirst = idle.isDone();
        receive("Response: Success\r\nActionID: a-2\r\nPing: Pong\r\n\r\n");

        //then
        assertThat(idleAfterFirst).isFalse();
        assertThat(idle).isCompleted();
    }

    @Test
    void shouldBeIdleWhenPendingActionTimesOut() {
        //given
        open(null);
        logIn();
        send(new PingAction(), "a-1");

        //when
        CompletableFuture<Void> idle = connection.whenIdle();
        elapse(ACTION_TIMEOUT);

        //then
        assertThat(idle).isCompleted();
    }

    @Test
    void shouldBeIdleWhenPendingActionIsCancelled() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new PingAction(), "a-1");

        //when
        CompletableFuture<Void> idle = connection.whenIdle();
        exchange.cancel(false);
        channel.runPendingTasks();

        //then
        assertThat(idle).isCompleted();
    }

    @Test
    void shouldBeIdleWhenConnectionCloses() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        send(new PingAction(), "a-1");

        //when
        CompletableFuture<Void> idle = connection.whenIdle();
        channel.close();

        //then
        assertThat(idle).isCompleted();
    }

    @Test
    void shouldLogOff() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when
        CompletableFuture<Void> loggedOff = connection.logoff(Duration.ofSeconds(5));
        String logoff = sent();
        receive("Response: Goodbye\r\nActionID: asterisk-java-ami-3\r\nMessage: Thanks for all the fish.\r\n\r\n");

        //then
        assertThat(logoff).isEqualTo("Action: Logoff\r\nActionID: asterisk-java-ami-3\r\n\r\n");
        assertThat(loggedOff).isCompleted();
        assertThat(channel.isOpen()).isFalse();
    }

    @Test
    void shouldCloseWhenLogoffIsNotAnswered() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when
        CompletableFuture<Void> loggedOff = connection.logoff(Duration.ofSeconds(5));
        elapse(Duration.ofSeconds(5));

        //then
        assertThat(loggedOff).isCompleted();
        assertThat(channel.isOpen()).isFalse();
    }

    @Test
    void shouldSendActionWithGivenActionIdAndCompleteOnResponse() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        PingAction ping = new PingAction();

        //when
        CompletableFuture<ActionExchange> exchange = send(ping, "a-1");
        String sent = sent();
        receive("Response: Success\r\nActionID: a-1\r\nPing: Pong\r\nTimestamp: 1796557850.542174\r\n\r\n");

        //then
        assertThat(sent).isEqualTo("Action: Ping\r\nActionID: a-1\r\n\r\n");
        assertThat(ping.getActionId()).isNull();
        PingActionResponse response = decode(exchange, PingActionResponse.class);
        assertThat(response.getPing()).isEqualTo("Pong");
        assertThat(response.getActionId()).isEqualTo("a-1");
        assertThat(response.getDateReceived()).isNotNull();
        assertThat(response.events()).isEmpty();
    }

    @Test
    void shouldMatchResponsesByActionIdInAnyOrder() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> first = send(new PingAction(), "a-1");
        CompletableFuture<ActionExchange> second = send(new PingAction(), "a-2");

        //when
        receive("Response: Success\r\nActionID: a-2\r\nPing: Pong\r\n\r\n");
        boolean firstDoneEarly = first.isDone();
        receive("Response: Success\r\nActionID: a-1\r\nPing: Pong\r\n\r\n");

        //then
        assertThat(firstDoneEarly).isFalse();
        assertThat(decode(first, PingActionResponse.class).getActionId()).isEqualTo("a-1");
        assertThat(decode(second, PingActionResponse.class).getActionId()).isEqualTo("a-2");
    }

    @Test
    void shouldMatchResponseWithoutActionIdToOldestActionAwaitingResponse() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> list = send(new CoreShowChannelsAction(), "a-1");
        receive(CORE_SHOW_CHANNELS_STARTED);
        CompletableFuture<ActionExchange> ping = send(new PingAction(), "a-2");

        //when
        receive("Response: Success\r\nPing: Pong\r\n\r\n");

        //then
        assertThat(list).isNotDone();
        assertThat(decode(ping, PingActionResponse.class).getPing()).isEqualTo("Pong");
    }

    @Test
    void shouldCollectEventsOfListUntilItIsComplete() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new CoreShowChannelsAction(), "a-1");

        //when
        receive(CORE_SHOW_CHANNELS_STARTED);
        receive("Event: CoreShowChannel\r\nActionID: a-1\r\nChannel: PJSIP/100-00000001\r\n\r\n");
        receive("Event: Newchannel\r\nChannel: PJSIP/200-00000002\r\n\r\n");
        receive("Event: CoreShowChannel\r\nActionID: other\r\nChannel: PJSIP/300-00000003\r\n\r\n");
        boolean doneBeforeComplete = exchange.isDone();
        receive(CORE_SHOW_CHANNELS_COMPLETE);

        //then
        assertThat(doneBeforeComplete).isFalse();
        EventListActionResponse response = decode(exchange, EventListActionResponse.class);
        assertThat(response.events()).extracting(ManagerEvent::getClass)
                .containsExactly(CoreShowChannelEvent.class, CoreShowChannelsCompleteEvent.class);
        assertThat(response.events(CoreShowChannelEvent.class)).singleElement()
                .extracting(CoreShowChannelEvent::getChannel)
                .isEqualTo("PJSIP/100-00000001");
        assertThat(response.events(CoreShowChannelsCompleteEvent.class)).singleElement()
                .extracting(CoreShowChannelsCompleteEvent::getListItems)
                .isEqualTo(1);
    }

    @Test
    void shouldEndEventsAfterSuccessOnDeclaredLastEvent() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new FaxStatsAction(), "a-1");

        //when
        receive("Response: Success\r\nActionID: a-1\r\n\r\n");
        boolean doneAfterResponse = exchange.isDone();
        receive("Event: FAXStats\r\nActionID: a-1\r\nCurrentSessions: 0\r\n\r\n");

        //then
        assertThat(doneAfterResponse).isFalse();
        assertThat(decode(exchange, DefaultActionResponse.class).events()).singleElement()
                .isInstanceOf(FaxStatsEvent.class);
    }

    @Test
    void shouldCompleteOnResponseWhenLastEventCameFirst() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new FaxStatsAction(), "a-1");

        //when
        receive("Event: FAXStats\r\nActionID: a-1\r\nCurrentSessions: 0\r\n\r\n");
        boolean doneAfterEvent = exchange.isDone();
        receive("Response: Success\r\nActionID: a-1\r\n\r\n");

        //then
        assertThat(doneAfterEvent).isFalse();
        assertThat(decode(exchange, DefaultActionResponse.class).events()).singleElement()
                .isInstanceOf(FaxStatsEvent.class);
    }

    @Test
    void shouldWaitForOriginateResponseOfAsyncOriginate() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        OriginateAction originate = new OriginateAction().setChannel("PJSIP/100").setAsync(true);

        //when
        CompletableFuture<ActionExchange> exchange = send(originate, "a-1");
        receive("Response: Success\r\nActionID: a-1\r\nMessage: Originate successfully queued\r\n\r\n");
        boolean doneAfterResponse = exchange.isDone();
        receive("Event: OriginateResponse\r\nActionID: a-1\r\nResponse: Success\r\nReason: 4\r\n\r\n");

        //then
        assertThat(doneAfterResponse).isFalse();
        assertThat(decode(exchange, DefaultActionResponse.class).events()).singleElement()
                .isInstanceOf(OriginateResponseEvent.class);
        assertThat(listener.events).isEmpty();
    }

    @Test
    void shouldNotWaitForOriginateResponseWithoutCallEvents() {
        //given
        openWithEvents(EnumSet.of(AGENT));
        logIn();
        OriginateAction originate = new OriginateAction().setChannel("PJSIP/100").setAsync(true);

        //when
        CompletableFuture<ActionExchange> exchange = send(originate, "a-1");
        receive("Response: Success\r\nActionID: a-1\r\nMessage: Originate successfully queued\r\n\r\n");

        //then
        assertThat(decode(exchange, DefaultActionResponse.class).events()).isEmpty();
    }

    @Test
    void shouldNotWaitForOriginateResponseOfSyncOriginate() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        OriginateAction originate = new OriginateAction().setChannel("PJSIP/100").setAsync(false);

        //when
        CompletableFuture<ActionExchange> exchange = send(originate, "a-1");
        receive("Response: Success\r\nActionID: a-1\r\nMessage: Originate successfully queued\r\n\r\n");

        //then
        assertThat(decode(exchange, DefaultActionResponse.class).events()).isEmpty();
    }

    @Test
    void shouldNotWaitForOriginateResponseAfterFailedOriginate() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        OriginateAction originate = new OriginateAction().setChannel("PJSIP/100").setAsync(true);

        //when
        CompletableFuture<ActionExchange> exchange = send(originate, "a-1");
        receive("Response: Error\r\nActionID: a-1\r\nMessage: Permission denied\r\n\r\n");

        //then
        assertThat(decode(exchange, DefaultActionResponse.class).getResponse()).isEqualTo(ERROR);
    }

    @Test
    void shouldPassEventsOfNoPendingActionToListener() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        send(new CoreShowChannelsAction(), "a-1");
        receive(CORE_SHOW_CHANNELS_STARTED);

        //when
        receive("Event: CoreShowChannel\r\nActionID: a-1\r\nChannel: PJSIP/100-00000001\r\n\r\n");
        receive("Event: Newchannel\r\nChannel: PJSIP/200-00000002\r\n\r\n");
        receive("Event: Hangup\r\nActionID: other\r\nChannel: PJSIP/300-00000003\r\n\r\n");
        receive("Event: AsteriskJavaUnknown\r\nHeader: value\r\n\r\n");

        //then
        assertThat(listener.events).extracting(ReceivedEvent::type)
                .containsExactly(NewChannelEvent.class, HangupEvent.class, UnknownEvent.class);
        ManagerEvent newChannel = listener.events.get(0).decode(new AsteriskDecoder());
        assertThat(newChannel).isInstanceOfSatisfying(NewChannelEvent.class,
                event -> assertThat(event.getChannel()).isEqualTo("PJSIP/200-00000002"));
    }

    @Test
    void shouldCompleteOnErrorWithoutWaitingForEvents() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new CoreShowChannelsAction(), "a-1");

        //when
        receive("Response: Error\r\nActionID: a-1\r\nMessage: Permission denied\r\n\r\n");

        //then
        EventListActionResponse response = decode(exchange, EventListActionResponse.class);
        assertThat(response.getResponse()).isEqualTo(ERROR);
        assertThat(response.getMessage()).isEqualTo("Permission denied");
    }

    @Test
    void shouldTimeOutWhenEventsDoNotComplete() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new CoreShowChannelsAction(), "a-1");
        receive(CORE_SHOW_CHANNELS_STARTED);

        //when
        elapse(ACTION_TIMEOUT);
        receive(CORE_SHOW_CHANNELS_COMPLETE);

        //then
        assertThat(exchange).failsWithin(Duration.ZERO)
                .withThrowableOfType(Exception.class)
                .havingCause()
                .isInstanceOf(AmiTimeoutException.class)
                .withMessage("No complete answer to CoreShowChannels (ActionID a-1) from pbx:5038 within PT5S");
        assertThat(channel.isOpen()).isTrue();
    }

    @Test
    void shouldForgetCancelledAction() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> cancelled = send(new PingAction(), "a-1");
        CompletableFuture<ActionExchange> next = send(new PingAction(), "a-2");

        //when
        cancelled.cancel(false);
        channel.runPendingTasks();
        receive("Response: Success\r\nPing: Pong\r\n\r\n");

        //then
        assertThat(decode(next, PingActionResponse.class).getPing()).isEqualTo("Pong");
    }

    @Test
    void shouldNotSendActionThatIsAlreadyCancelled() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = new CompletableFuture<>();
        exchange.cancel(false);

        //when
        connection.send(ActionRequest.of(new PingAction(), "a-1", encoder, ACTION_TIMEOUT), exchange);

        //then
        assertThat((Object) channel.readOutbound()).isNull();
    }

    @Test
    void shouldRejectActionIdOfPendingAction() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        send(new PingAction(), "a-1");
        sent();

        //when
        CompletableFuture<ActionExchange> duplicate = send(new PingAction(), "a-1");

        //then
        assertThat(duplicate).failsWithin(Duration.ZERO)
                .withThrowableOfType(Exception.class)
                .havingCause()
                .isInstanceOf(IllegalArgumentException.class)
                .withMessage("ActionID a-1 is used by another pending action");
        assertThat((Object) channel.readOutbound()).isNull();
    }

    @Test
    void shouldFailPendingActionsWhenConnectionCloses() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();
        CompletableFuture<ActionExchange> exchange = send(new PingAction(), "a-1");

        //when
        channel.close();

        //then
        assertThat(exchange).failsWithin(Duration.ZERO)
                .withThrowableOfType(Exception.class)
                .havingCause()
                .isInstanceOf(AmiConnectionLostException.class);
    }

    @Test
    void shouldRejectUseOutsideOfEventLoop() throws Exception {
        EventLoopGroup group = new MultiThreadIoEventLoopGroup(1, LocalIoHandler.newFactory());
        try {
            //given
            LocalChannel localChannel = new LocalChannel();
            group.register(localChannel).sync();
            connection = new AmiConnection(new AmiSessionSettings("pbx:5038", "admin", "secret", AuthType.MD5,
                    EnumSet.of(ON), KEEP_ALIVE_INTERVAL, KEEP_ALIVE_TIMEOUT), encoder, actionIds(),
                    listener::eventReceived, listener::closed);
            localChannel.pipeline().addLast(connection);
            localChannel.eventLoop().submit(() -> { }).sync();
            ActionRequest request = ActionRequest.of(new PingAction(), "a-1", encoder, ACTION_TIMEOUT);
            CompletableFuture<ActionExchange> exchange = new CompletableFuture<>();

            //when/then
            assertThatCode(() -> connection.send(request, exchange))
                    .isInstanceOf(IllegalStateException.class)
                    .hasMessage("AmiConnection to pbx:5038 used outside of the event loop of its channel");
            assertThatCode(connection::whenIdle).isInstanceOf(IllegalStateException.class);
            assertThatCode(() -> connection.logoff(ACTION_TIMEOUT)).isInstanceOf(IllegalStateException.class);
            assertThatCode(connection::close).isInstanceOf(IllegalStateException.class);
            assertThat(exchange).isNotDone();
            localChannel.eventLoop().submit(() -> connection.send(request, exchange)).sync();
            assertThat(exchange).isCompletedExceptionally();
        } finally {
            group.shutdownGracefully(0, 0, SECONDS).sync();
        }
    }

    private void open(Duration keepAliveInterval) {
        open(keepAliveInterval, keepAliveInterval == null ? null : KEEP_ALIVE_TIMEOUT);
    }

    private void open(Duration keepAliveInterval, Duration keepAliveTimeout) {
        open(AuthType.MD5, keepAliveInterval, keepAliveTimeout);
    }

    private void openWithEvents(Set<EventMask> events) {
        open(AuthType.MD5, events, KEEP_ALIVE_INTERVAL, KEEP_ALIVE_TIMEOUT);
    }

    private void open(AuthType authType, Duration keepAliveInterval, Duration keepAliveTimeout) {
        open(authType, EnumSet.of(ON), keepAliveInterval, keepAliveTimeout);
    }

    private void open(AuthType authType, Set<EventMask> events, Duration keepAliveInterval,
            Duration keepAliveTimeout) {
        AmiSessionSettings settings = new AmiSessionSettings("pbx:5038", "admin", "secret", authType, events,
                keepAliveInterval, keepAliveTimeout);
        connection = new AmiConnection(settings, encoder, actionIds(), listener::eventReceived, listener::closed);
        channel = new EmbeddedChannel(new AmiFrameDecoder(), connection);
    }

    private static ActionIds actionIds() {
        return new ActionIds(ActionIds.LIBRARY_PREFIX);
    }

    private void logIn() {
        receive(BANNER);
        sent();
        receive("Response: Success\r\nActionID: asterisk-java-ami-1\r\nChallenge: 840212355\r\n\r\n");
        sent();
        receive("Response: Success\r\nActionID: asterisk-java-ami-2\r\nMessage: Authentication accepted\r\n\r\n");
        assertThat(connection.loggedIn()).isCompleted();
    }

    private CompletableFuture<ActionExchange> send(ManagerAction<?> action, String actionId) {
        CompletableFuture<ActionExchange> exchange = new CompletableFuture<>();
        connection.send(ActionRequest.of(action, actionId, encoder, ACTION_TIMEOUT), exchange);
        return exchange;
    }

    private static <R extends ManagerActionResponse> R decode(CompletableFuture<ActionExchange> exchange,
            Class<R> responseType) {
        assertThat(exchange).isCompleted();
        return exchange.join().decode(new AsteriskDecoder(), responseType);
    }

    private void receive(String text) {
        channel.writeInbound(Unpooled.copiedBuffer(text, UTF_8));
    }

    private String sent() {
        ByteBuf buffer = channel.readOutbound();
        assertThat(buffer).as("frame sent to Asterisk").isNotNull();
        try {
            return buffer.toString(UTF_8);
        } finally {
            buffer.release();
        }
    }

    private void elapse(Duration duration) {
        channel.advanceTimeBy(duration.toNanos(), NANOSECONDS);
        channel.runScheduledPendingTasks();
    }

    private static String actionId(String frame) {
        return new AmiFrame(frame.lines().toList()).actionId();
    }

    private static final class RecordingListener {
        private final List<ReceivedEvent> events = new ArrayList<>();
        private Throwable closedCause;

        void eventReceived(AmiConnection connection, ReceivedEvent event) {
            events.add(event);
        }

        void closed(AmiConnection connection, Throwable cause) {
            closedCause = cause;
        }
    }
}
