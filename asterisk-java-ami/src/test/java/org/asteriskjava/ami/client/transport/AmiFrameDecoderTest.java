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

import io.netty.buffer.Unpooled;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.TooLongFrameException;
import org.junit.jupiter.api.Test;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Piotr Olaszewski
 */
class AmiFrameDecoderTest {
    private static final String BANNER = "Asterisk Call Manager/13.0.0\r\n";

    @Test
    void shouldDecodeBannerAndFrame() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder());

        //when
        receive(channel, BANNER + "Response: Success\r\nActionID: ami-1\r\nPing: Pong\r\n\r\n");

        //then
        AmiBanner banner = channel.readInbound();
        assertThat(banner.isAsterisk()).isTrue();
        assertThat(banner.version()).isEqualTo("13.0.0");
        AmiFrame frame = channel.readInbound();
        assertThat(frame.lines()).containsExactly("Response: Success", "ActionID: ami-1", "Ping: Pong");
        assertThat((Object) channel.readInbound()).isNull();
    }

    @Test
    void shouldDecodeFrameSplitAcrossReads() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder());
        receive(channel, BANNER);
        channel.readInbound();

        //when
        receive(channel, "Response: Succ");
        receive(channel, "ess\r");
        receive(channel, "\nActionID: ami-1\r\n\r");
        receive(channel, "\n");

        //then
        AmiFrame frame = channel.readInbound();
        assertThat(frame.lines()).containsExactly("Response: Success", "ActionID: ami-1");
    }

    @Test
    void shouldDecodeSeveralFramesFromOneRead() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder());

        //when
        receive(channel, BANNER + "Event: FullyBooted\r\nStatus: Fully Booted\r\n\r\nResponse: Goodbye\r\n\r\n");

        //then
        channel.readInbound();
        assertThat(((AmiFrame) channel.readInbound()).lines()).containsExactly("Event: FullyBooted",
                "Status: Fully Booted");
        assertThat(((AmiFrame) channel.readInbound()).lines()).containsExactly("Response: Goodbye");
    }

    @Test
    void shouldAcceptLinesEndingWithLineFeedOnly() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder());

        //when
        receive(channel, "Asterisk Call Manager/13.0.0\nResponse: Success\nMessage: a\r value\n\n");

        //then
        assertThat(((AmiBanner) channel.readInbound()).version()).isEqualTo("13.0.0");
        assertThat(((AmiFrame) channel.readInbound()).lines()).containsExactly("Response: Success",
                "Message: a\r value");
    }

    @Test
    void shouldSkipEmptyLinesBetweenFrames() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder());

        //when
        receive(channel, BANNER + "\r\n\r\nResponse: Success\r\n\r\n\r\n");

        //then
        channel.readInbound();
        assertThat(((AmiFrame) channel.readInbound()).lines()).containsExactly("Response: Success");
        assertThat((Object) channel.readInbound()).isNull();
    }

    @Test
    void shouldReadNonAsciiValuesAsUtf8() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder());

        //when
        receive(channel, BANNER + "Event: Newchannel\r\nCallerIDName: Zażółć gęślą jaźń\r\n\r\n");

        //then
        channel.readInbound();
        assertThat(((AmiFrame) channel.readInbound()).get("CallerIDName")).isEqualTo("Zażółć gęślą jaźń");
    }

    @Test
    void shouldFailWhenFrameExceedsLimit() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder(64));
        receive(channel, BANNER);

        //when/then
        assertThatThrownBy(() -> receive(channel, "Output: %s\r\n".formatted("x".repeat(30)).repeat(3)))
                .isInstanceOf(TooLongFrameException.class)
                .hasMessage("AMI frame exceeds 64 bytes");
    }

    @Test
    void shouldFailWhenLineWithoutEndExceedsLimit() {
        //given
        EmbeddedChannel channel = new EmbeddedChannel(new AmiFrameDecoder(64));
        receive(channel, BANNER);

        //when/then
        assertThatThrownBy(() -> receive(channel, "Output: %s".formatted("x".repeat(100))))
                .isInstanceOf(TooLongFrameException.class);
    }

    private static void receive(EmbeddedChannel channel, String text) {
        channel.writeInbound(Unpooled.copiedBuffer(text, UTF_8));
    }
}
