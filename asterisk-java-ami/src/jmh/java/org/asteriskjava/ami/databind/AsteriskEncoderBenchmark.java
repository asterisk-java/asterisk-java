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

import org.asteriskjava.ami.action.api.OriginateAction;
import org.asteriskjava.ami.action.api.PingAction;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.time.Duration;
import java.util.Map;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * Encoding an action into the text of its frame, with the {@code ActionID} the client gives it: a {@code Ping}
 * without fields and an {@code Originate} with typical ones.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class AsteriskEncoderBenchmark {
    private static final String ACTION_ID = "asterisk-java-ami-1a2b3c4d-1";

    private final AsteriskEncoder encoder = new AsteriskEncoder();
    private final PingAction ping = new PingAction();
    private final OriginateAction originate = new OriginateAction()
            .setChannel("PJSIP/1001")
            .setContext("default")
            .setExtension("1002")
            .setPriority(1)
            .setCallerId("Asterisk-Java <1001>")
            .setTimeout(Duration.ofSeconds(30))
            .setVariables(Map.of("CAMPAIGN", "42", "LANGUAGE", "en"))
            .setAsync(true);

    @Benchmark
    public String encodePing() {
        return encoder.encode(ping, ACTION_ID);
    }

    @Benchmark
    public String encodeOriginate() {
        return encoder.encode(originate, ACTION_ID);
    }
}
