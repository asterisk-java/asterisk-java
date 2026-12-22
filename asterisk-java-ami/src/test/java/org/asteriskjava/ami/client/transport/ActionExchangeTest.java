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

import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelsCompleteEvent;
import org.asteriskjava.ami.client.AmiException;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * @author Piotr Olaszewski
 */
class ActionExchangeTest {
    private final RecordingDecoder decoder = new RecordingDecoder();
    private final ActionExchange exchange = new ActionExchange(
            new AmiFrame(List.of("Response: Success", "ActionID: a-1", "EventList: start")),
            Instant.EPOCH,
            List.of(new AmiFrame(List.of("Event: CoreShowChannel", "ActionID: a-1", "Channel: PJSIP/100-00000001")),
                    new AmiFrame(List.of("Event: CoreShowChannel", "ActionID: a-1", "Channel: PJSIP/200-00000002")),
                    new AmiFrame(List.of("Event: CoreShowChannelsComplete", "ActionID: a-1", "ListItems: 2"))));

    @Test
    void shouldDecodeEventsOnlyWhenRead() {
        //when
        EventListActionResponse actual = exchange.decode(decoder, EventListActionResponse.class);

        //then
        assertThat(actual.getActionId()).isEqualTo("a-1");
        assertThat(actual.getDateReceived()).isEqualTo(Instant.EPOCH);
        assertThat(decoder.decoded).isEmpty();
        assertThat(actual.events()).hasExactlyElementsOfTypes(CoreShowChannelEvent.class, CoreShowChannelEvent.class,
                CoreShowChannelsCompleteEvent.class);
        assertThat(decoder.decoded).hasSize(3);
    }

    @Test
    void shouldDecodeOnlyEventsOfReadClass() {
        //given
        EventListActionResponse response = exchange.decode(decoder, EventListActionResponse.class);

        //when
        List<CoreShowChannelsCompleteEvent> actual = response.events(CoreShowChannelsCompleteEvent.class);

        //then
        assertThat(actual).singleElement().extracting(CoreShowChannelsCompleteEvent::getListItems).isEqualTo(2);
        assertThat(decoder.decoded).containsExactly("CoreShowChannelsComplete");
    }

    @Test
    void shouldDecodeEveryEventOnce() {
        //given
        EventListActionResponse response = exchange.decode(decoder, EventListActionResponse.class);

        //when
        List<CoreShowChannelEvent> channels = response.events(CoreShowChannelEvent.class);
        List<ManagerEvent> all = response.events();

        //then
        assertThat(all.get(0)).isSameAs(channels.get(0));
        assertThat(all.get(1)).isSameAs(channels.get(1));
        assertThat(response.events()).isSameAs(all);
        assertThat(response.events(ManagerEvent.class)).containsExactlyElementsOf(all);
        assertThat(decoder.decoded).hasSize(3);
    }

    @Test
    void shouldThrowWhenReadEventCannotBeDecoded() {
        //given
        decoder.failing = "CoreShowChannel";
        EventListActionResponse response = exchange.decode(decoder, EventListActionResponse.class);

        //when/then
        assertThatCode(response::events)
                .isInstanceOf(AmiException.class)
                .hasMessage("Could not decode CoreShowChannelEvent of the answer with ActionID a-1")
                .hasCauseInstanceOf(IllegalArgumentException.class);
        assertThat(response.events(CoreShowChannelsCompleteEvent.class)).hasSize(1);
    }

    private static class RecordingDecoder extends AsteriskDecoder {
        private final List<Object> decoded = new ArrayList<>();
        private String failing = "";

        @Override
        public ManagerEvent decodeEvent(Map<String, ? extends @Nullable Object> source) {
            Object name = source.get("Event");
            if (failing.equals(name)) {
                throw new IllegalArgumentException("decoding failed");
            }
            decoded.add(name);
            return super.decodeEvent(source);
        }
    }
}
