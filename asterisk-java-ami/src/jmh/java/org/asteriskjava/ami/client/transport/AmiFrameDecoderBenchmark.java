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

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.OperationsPerInvocation;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.util.ArrayList;
import java.util.List;

import static io.netty.buffer.Unpooled.copiedBuffer;
import static io.netty.buffer.Unpooled.wrappedBuffer;
import static java.nio.charset.StandardCharsets.US_ASCII;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.Fixtures.callSetup;
import static org.asteriskjava.ami.Fixtures.wire;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * Splitting the bytes from Asterisk into frames ({@link AmiFrameDecoder}, on the I/O thread), per frame of the call
 * setup.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class AmiFrameDecoderBenchmark {
    private static final int FRAMES = 43;

    private final AmiFrameDecoder decoder = new AmiFrameDecoder();
    private final List<Object> out = new ArrayList<>(FRAMES);
    private byte[] bytes = new byte[0];

    @Setup
    public void setUp() {
        List<List<String>> frames = callSetup();
        if (frames.size() != FRAMES) {
            throw new IllegalStateException("Expected %d frames, got %d".formatted(FRAMES, frames.size()));
        }
        bytes = wire(frames);
        decoder.decode(null, copiedBuffer("Asterisk Call Manager/13.0.0\r\n", US_ASCII), out);
        out.clear();
    }

    @Benchmark
    @OperationsPerInvocation(FRAMES)
    public List<Object> decode() {
        out.clear();
        decoder.decode(null, wrappedBuffer(bytes), out);
        return out;
    }
}
