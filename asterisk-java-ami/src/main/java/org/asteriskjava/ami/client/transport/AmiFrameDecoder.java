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
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.TooLongFrameException;

import java.util.ArrayList;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * Splits the bytes from Asterisk into an {@link AmiBanner} (the first line of the connection) followed by
 * {@link AmiFrame}s (lines up to an empty line). Lines may end with {@code \r\n} or a bare {@code \n}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class AmiFrameDecoder extends ByteToMessageDecoder {
    static final int DEFAULT_MAX_FRAME_SIZE = 8 * 1024 * 1024;

    private final int maxFrameSize;

    private List<String> lines = new ArrayList<>();
    private int frameSize;
    private boolean bannerReceived;

    AmiFrameDecoder() {
        this(DEFAULT_MAX_FRAME_SIZE);
    }

    AmiFrameDecoder(int maxFrameSize) {
        this.maxFrameSize = maxFrameSize;
    }

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) {
        while (true) {
            int lineEnd = in.indexOf(in.readerIndex(), in.writerIndex(), (byte) '\n');
            int lineSize = (lineEnd < 0 ? in.writerIndex() : lineEnd + 1) - in.readerIndex();
            if (frameSize + lineSize > maxFrameSize) {
                in.skipBytes(in.readableBytes());
                lines = new ArrayList<>();
                frameSize = 0;
                throw new TooLongFrameException("AMI frame exceeds %d bytes".formatted(maxFrameSize));
            }
            if (lineEnd < 0) {
                return;
            }

            int contentEnd = lineEnd > in.readerIndex() && in.getByte(lineEnd - 1) == '\r' ? lineEnd - 1 : lineEnd;
            String line = in.toString(in.readerIndex(), contentEnd - in.readerIndex(), UTF_8);
            in.readerIndex(lineEnd + 1);

            if (!bannerReceived) {
                bannerReceived = true;
                out.add(new AmiBanner(line));
            } else if (!line.isEmpty()) {
                lines.add(line);
                frameSize += lineSize;
            } else if (!lines.isEmpty()) {
                out.add(new AmiFrame(lines));
                lines = new ArrayList<>();
                frameSize = 0;
            }
        }
    }
}
