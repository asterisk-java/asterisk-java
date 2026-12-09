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

import org.asteriskjava.ami.event.api.ManagerEvent;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.util.Map;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.Fixtures.callSetupEvent;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * Decoding one event of the call setup in its two steps: {@link #toMap} reads the lines of the frame into a map of
 * fields, {@link #decodeEvent} turns the map into the event class (Jackson).
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class AsteriskDecoderBenchmark {
    @Param({"VarSet", "Newexten", "Newchannel", "DeviceStateChange", "LocalBridge"})
    public String event = "";

    private final AsteriskDecoder decoder = new AsteriskDecoder();
    private String[] lines = new String[0];
    private Map<String, Object> fields = Map.of();

    @Setup
    public void setUp() {
        lines = callSetupEvent(event).toArray(String[]::new);
        fields = AsteriskDecoder.toMap(lines);
    }

    @Benchmark
    public Map<String, Object> toMap() {
        return AsteriskDecoder.toMap(lines);
    }

    @Benchmark
    public ManagerEvent decodeEvent() {
        return decoder.decodeEvent(fields);
    }
}
