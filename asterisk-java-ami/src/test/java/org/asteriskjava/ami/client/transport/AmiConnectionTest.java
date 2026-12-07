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
import io.netty.channel.embedded.EmbeddedChannel;
import org.asteriskjava.ami.action.api.AuthType;
import org.asteriskjava.ami.client.AmiAuthenticationException;
import org.asteriskjava.ami.client.AmiConnectException;
import org.asteriskjava.ami.client.AmiConnectionLostException;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;
import static org.assertj.core.api.Assertions.assertThat;

class AmiConnectionTest {
    private static final String BANNER = "Asterisk Call Manager/13.0.0\r\n";
    private static final Duration KEEP_ALIVE_INTERVAL = Duration.ofSeconds(20);
    private static final Duration KEEP_ALIVE_TIMEOUT = Duration.ofSeconds(10);

    private final RecordingListener listener = new RecordingListener();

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
        assertThat(challenge).isEqualTo("Action: Challenge\r\nActionID: ami-1\r\nAuthType: MD5\r\n\r\n");
        assertThat(login).isEqualTo("Action: Login\r\nActionID: ami-2\r\nUsername: admin\r\nAuthType: MD5\r\n"
                + "Key: %s\r\nEvents: off\r\n\r\n".formatted(md5Hex("840212355" + "secret")));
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
        receive("Response: Success\r\nActionID: ami-1\r\nMessage: Authentication accepted\r\n\r\n");

        //then
        assertThat(login).isEqualTo("Action: Login\r\nActionID: ami-1\r\nUsername: admin\r\nSecret: secret\r\n"
                + "Events: off\r\n\r\n");
        assertThat(connection.loggedIn()).isCompleted();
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
        receive("Response: Success\r\nActionID: ami-1\r\nChallenge: 840212355\r\n\r\n");

        //when
        receive("Response: Error\r\nActionID: ami-2\r\nMessage: Authentication failed\r\n\r\n");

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
        receive("Response: Success\r\nActionID: ami-3\r\nPing: Pong\r\nTimestamp: 1796557850.542174\r\n\r\n");
        elapse(KEEP_ALIVE_TIMEOUT);

        //then
        assertThat(ping).isEqualTo("Action: Ping\r\nActionID: ami-3\r\n\r\n");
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
        receive("Response: Success\r\nActionID: ami-3\r\nPing: Pong\r\n\r\n");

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
    void shouldLogOff() {
        //given
        open(KEEP_ALIVE_INTERVAL);
        logIn();

        //when
        CompletableFuture<Void> loggedOff = connection.logoff(Duration.ofSeconds(5));
        String logoff = sent();
        receive("Response: Goodbye\r\nActionID: ami-3\r\nMessage: Thanks for all the fish.\r\n\r\n");

        //then
        assertThat(logoff).isEqualTo("Action: Logoff\r\nActionID: ami-3\r\n\r\n");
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

    private void open(Duration keepAliveInterval) {
        open(keepAliveInterval, keepAliveInterval == null ? null : KEEP_ALIVE_TIMEOUT);
    }

    private void open(Duration keepAliveInterval, Duration keepAliveTimeout) {
        open(AuthType.MD5, keepAliveInterval, keepAliveTimeout);
    }

    private void open(AuthType authType, Duration keepAliveInterval, Duration keepAliveTimeout) {
        AmiSessionSettings settings = new AmiSessionSettings("pbx:5038", "admin", "secret", authType,
                keepAliveInterval, keepAliveTimeout);
        connection = new AmiConnection(settings, new AsteriskEncoder(), listener);
        channel = new EmbeddedChannel(new AmiFrameDecoder(), connection);
    }

    private void logIn() {
        receive(BANNER);
        sent();
        receive("Response: Success\r\nActionID: ami-1\r\nChallenge: 840212355\r\n\r\n");
        sent();
        receive("Response: Success\r\nActionID: ami-2\r\nMessage: Authentication accepted\r\n\r\n");
        assertThat(connection.loggedIn()).isCompleted();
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

    private static final class RecordingListener implements AmiConnection.Listener {
        private Throwable closedCause;

        @Override
        public void closed(AmiConnection connection, Throwable cause) {
            closedCause = cause;
        }
    }
}
