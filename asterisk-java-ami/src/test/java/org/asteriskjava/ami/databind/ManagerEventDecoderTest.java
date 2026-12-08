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
package org.asteriskjava.ami.databind;

import org.asteriskjava.ami.event.api.CdrEvent;
import org.asteriskjava.ami.event.api.DeviceStateChangeEvent;
import org.asteriskjava.ami.event.api.DialBeginEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.SuccessfulAuthEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.DeviceState;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;

import static org.asteriskjava.ami.action.api.EventMask.ALL;
import static org.asteriskjava.ami.action.api.EventMask.CALL;
import static org.asteriskjava.ami.action.api.EventMask.SYSTEM;
import static org.asteriskjava.ami.action.api.EventMask.UNKNOWN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

/**
 * @author Piotr Olaszewski
 */
class ManagerEventDecoderTest {
    private final AsteriskDecoder asteriskDecoder = new AsteriskDecoder();

    @Test
    void shouldDecodeHeadersThatAsteriskAddsToEveryEvent() {
        //given
        String content = """
                Event: Newchannel
                Privilege: call,all
                Timestamp: 1796512345.123456
                SequenceNumber: 42
                File: manager_channels.c
                Line: 610
                Func: channel_new_cb
                SystemName: asterisk-java-it
                Channel: Local/wait@asterisk-java-it-00000001;1
                ChannelState: 0
                Uniqueid: new-channel
                """;

        //when
        NewChannelEvent actual = asteriskDecoder.decode(content, NewChannelEvent.class);

        //then
        assertThat(actual.getEvent()).isEqualTo("Newchannel");
        assertThat(actual.getPrivilege()).containsExactly(CALL, ALL);
        assertThat(actual.getTimestamp()).isEqualTo(Instant.ofEpochSecond(1796512345L, 123456000L));
        assertThat(actual.getSequenceNumber()).isEqualTo(42);
        assertThat(actual.getFile()).isEqualTo("manager_channels.c");
        assertThat(actual.getLine()).isEqualTo(610);
        assertThat(actual.getFunc()).isEqualTo("channel_new_cb");
        assertThat(actual.getSystemName()).isEqualTo("asterisk-java-it");
        assertThat(actual.getChannelState()).isEqualTo(ChannelState.DOWN);
        assertThat(actual.getUniqueId()).isEqualTo("new-channel");
        assertThat(actual.getActionId()).isNull();
        assertThat(actual.getAttributes()).isNull();
    }

    @Test
    void shouldPutHeadersWithoutFieldIntoAttributes() {
        //given
        String content = """
                Event: Newchannel
                Privilege: call,all
                Uniqueid: new-channel
                AddedInNewerAsterisk: yes
                """;

        //when
        NewChannelEvent actual = asteriskDecoder.decode(content, NewChannelEvent.class);

        //then
        assertThat(actual.getUniqueId()).isEqualTo("new-channel");
        assertThat(actual.getAttributes()).containsExactly(entry("AddedInNewerAsterisk", "yes"));
    }

    @Test
    void shouldDecodePrivilegeNoneAndUnknownClass() {
        //given
        String none = "Event: Shutdown\nPrivilege: <none>\n";
        String unknown = "Event: Shutdown\nPrivilege: system,asterisk-java-it,ALL\n";

        //when
        UnknownEvent actualNone = asteriskDecoder.decode(none, UnknownEvent.class);
        UnknownEvent actualUnknown = asteriskDecoder.decode(unknown, UnknownEvent.class);

        //then
        assertThat(actualNone.getPrivilege()).isEmpty();
        assertThat(actualUnknown.getPrivilege()).containsExactly(SYSTEM, ALL, UNKNOWN);
    }

    @Test
    void shouldKeepEveryHeaderOfUnknownEvent() {
        //given
        String content = """
                Event: AsteriskJavaItNoSuchEvent
                Privilege: user,all
                First: 1
                Second: two
                """;

        //when
        UnknownEvent actual = asteriskDecoder.decode(content, UnknownEvent.class);

        //then
        assertThat(actual.getEvent()).isEqualTo("AsteriskJavaItNoSuchEvent");
        assertThat(actual.getAttributes()).containsExactly(entry("First", "1"), entry("Second", "two"));
    }

    @Test
    void shouldDecodePrefixedChannelSnapshot() {
        //given
        String content = """
                Event: DialBegin
                DestChannel: Local/ringing@asterisk-java-it-00000002;1
                DestChannelState: 5
                DestUniqueid: dest
                DestTenantid: tenant
                DestChanVariable: A=b=c
                DestChanVariable: D=e
                DialString: ringing@asterisk-java-it/n
                """;

        //when
        DialBeginEvent actual = asteriskDecoder.decode(content, DialBeginEvent.class);

        //then
        assertThat(actual.getChannel()).isNull();
        assertThat(actual.getDestChannel()).isEqualTo("Local/ringing@asterisk-java-it-00000002;1");
        assertThat(actual.getDestChannelState()).isEqualTo(ChannelState.RINGING);
        assertThat(actual.getDestUniqueId()).isEqualTo("dest");
        assertThat(actual.getDestTenantId()).isEqualTo("tenant");
        assertThat(actual.getDestChannelVariables()).containsExactly(entry("A", "b=c"), entry("D", "e"));
        assertThat(actual.getDialString()).isEqualTo("ringing@asterisk-java-it/n");
    }

    @Test
    void shouldDecodeTimeOfSecurityEventWithOffsetWithoutColon() {
        //given
        String content = """
                Event: SuccessfulAuth
                EventTV: 2026-12-05T21:13:43.257+0100
                SessionTV: 1970-01-01T00:00:00.000+0000
                """;

        //when
        SuccessfulAuthEvent actual = asteriskDecoder.decode(content, SuccessfulAuthEvent.class);

        //then
        assertThat(actual.getEventTime()).isEqualTo(Instant.parse("2026-12-05T20:13:43.257Z"));
        assertThat(actual.getSessionTime()).isEqualTo(Instant.EPOCH);
    }

    @Test
    void shouldReadLocalTimeOfCdrInUtcByDefault() {
        //given
        String content = """
                Event: Cdr
                StartTime: 2026-12-05 23:50:58
                AnswerTime:\s
                """;

        //when
        CdrEvent actual = asteriskDecoder.decode(content, CdrEvent.class);

        //then
        assertThat(actual.getStartTime()).isEqualTo(Instant.parse("2026-12-05T23:50:58Z"));
        assertThat(actual.getAnswerTime()).isNull();
    }

    @Test
    void shouldReadLocalTimeOfCdrInTimeZoneOfAsterisk() {
        //given
        AsteriskDecoder warsawDecoder = new AsteriskDecoder(ZoneId.of("Europe/Warsaw"));
        String content = """
                Event: Cdr
                StartTime: 2026-12-05 23:50:58
                EndTime: 2026-07-05 23:50:58
                """;

        //when
        CdrEvent actual = warsawDecoder.decode(content, CdrEvent.class);

        //then
        assertThat(actual.getStartTime()).isEqualTo(Instant.parse("2026-12-05T22:50:58Z"));
        assertThat(actual.getEndTime()).isEqualTo(Instant.parse("2026-07-05T21:50:58Z"));
    }

    @Test
    void shouldDecodeEventIntoRegisteredClass() {
        //given
        String content = """
                Event: Newchannel
                Privilege: call,all
                Uniqueid: new-channel
                """;

        //when
        ManagerEvent actual = asteriskDecoder.decodeEvent(content);

        //then
        assertThat(actual).isInstanceOf(NewChannelEvent.class);
        assertThat(((NewChannelEvent) actual).getUniqueId()).isEqualTo("new-channel");
    }

    @Test
    void shouldDecodeEventThatIsAlsoListItem() {
        //given
        String content = """
                Event: DeviceStateChange
                ActionID: id-1
                Device: Custom:asterisk-java-it
                State: INUSE
                """;

        //when
        ManagerEvent actual = asteriskDecoder.decodeEvent(content);

        //then
        assertThat(actual).isInstanceOf(DeviceStateChangeEvent.class);
        assertThat(actual.getActionId()).isEqualTo("id-1");
        assertThat(((DeviceStateChangeEvent) actual).getState()).isEqualTo(DeviceState.INUSE);
    }

    @Test
    void shouldDecodeEventWithoutClassAsUnknownEvent() {
        //given
        String content = """
                Event: AsteriskJavaItNoSuchEvent
                Privilege: user,all
                First: 1
                """;
        String withoutName = "Privilege: user,all\nFirst: 1\n";

        //when
        ManagerEvent actual = asteriskDecoder.decodeEvent(content);
        ManagerEvent actualWithoutName = asteriskDecoder.decodeEvent(withoutName);

        //then
        assertThat(actual).isInstanceOf(UnknownEvent.class);
        assertThat(actual.getEvent()).isEqualTo("AsteriskJavaItNoSuchEvent");
        assertThat(actual.getAttributes()).containsExactly(entry("First", "1"));
        assertThat(actualWithoutName).isInstanceOf(UnknownEvent.class);
        assertThat(actualWithoutName.getEvent()).isNull();
    }
}
