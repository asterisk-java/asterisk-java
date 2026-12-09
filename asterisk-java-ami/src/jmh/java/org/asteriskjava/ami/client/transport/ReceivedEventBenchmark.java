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

import org.asteriskjava.ami.databind.AsteriskDecoder;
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
import org.openjdk.jmh.infra.Blackhole;

import java.util.List;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.Fixtures.callSetup;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * An event that belongs to no pending action, per frame of the call setup: {@link #classify} is the work on the I/O
 * thread (frame type, {@code ActionID}, event class), {@link #decode} the work on the callback thread (the fields of
 * the frame and the event decoded from them).
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class ReceivedEventBenchmark {
    private static final int FRAMES = 43;

    private final AsteriskDecoder decoder = new AsteriskDecoder();
    private List<AmiFrame> frames = List.of();
    private List<ReceivedEvent> events = List.of();

    @Setup
    public void setUp() {
        frames = callSetup().stream().map(AmiFrame::new).toList();
        if (frames.size() != FRAMES) {
            throw new IllegalStateException("Expected %d frames, got %d".formatted(FRAMES, frames.size()));
        }
        events = frames.stream().map(ReceivedEvent::new).toList();
    }

    @Benchmark
    @OperationsPerInvocation(FRAMES)
    public void classify(Blackhole blackhole) {
        for (AmiFrame frame : frames) {
            blackhole.consume(frame.isResponse());
            blackhole.consume(frame.isEvent());
            blackhole.consume(frame.actionId());
            blackhole.consume(new ReceivedEvent(frame).type());
        }
    }

    @Benchmark
    @OperationsPerInvocation(FRAMES)
    public void decode(Blackhole blackhole) {
        for (ReceivedEvent event : events) {
            blackhole.consume(event.decode(decoder));
        }
    }
}
