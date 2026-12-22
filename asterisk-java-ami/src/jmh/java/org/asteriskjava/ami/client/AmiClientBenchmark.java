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
package org.asteriskjava.ami.client;

import org.asteriskjava.ami.FakeAsterisk;
import org.asteriskjava.ami.action.api.PingAction;
import org.asteriskjava.ami.event.api.DialEndEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.OperationsPerInvocation;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.annotations.Warmup;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.concurrent.CompletableFuture.allOf;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.Fixtures.callSetup;
import static org.asteriskjava.ami.Fixtures.wire;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * The whole client against a {@link FakeAsterisk} over a loopback socket: {@link #pipelinedPings} is the cost of one
 * action when {@value #PIPELINED} are pending at once, {@link #events} the time per event of a burst of
 * {@value #CALLS} call setups, from the write of the server to the last handler. The allocated bytes include the
 * thread of the server that reads the actions.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
public class AmiClientBenchmark {
    private static final int PIPELINED = 100;
    private static final int CALLS = 100;
    private static final int FRAMES = 43;

    @State(Scope.Thread)
    public static class Connected {
        FakeAsterisk asterisk;
        AmiClient client;

        @Setup
        public void setUp() {
            asterisk = new FakeAsterisk();
            client = AmiClient.builder().host(asterisk.host()).port(asterisk.port())
                    .credentials("admin", "secret").noKeepAlive().noReconnect().build();
            client.start();
            client.awaitConnected(Duration.ofSeconds(10));
        }

        @TearDown
        public void tearDown() throws IOException {
            client.close();
            asterisk.close();
        }
    }

    /**
     * {@code all}: a handler takes every event; {@code dialEnd}: a handler takes one of the {@value #FRAMES} events of
     * a call setup, the others are dropped on the I/O thread.
     */
    @State(Scope.Thread)
    public static class Subscribed extends Connected {
        @Param({"all", "dialEnd"})
        public String subscription = "";

        private final AtomicLong done = new AtomicLong();
        private byte[] burst = new byte[0];
        private int handledPerBurst;
        private long handled;

        @Setup
        public void subscribe() {
            List<List<String>> frames = new ArrayList<>();
            for (int i = 0; i < CALLS; i++) {
                frames.addAll(callSetup());
            }
            if (frames.size() != CALLS * FRAMES) {
                throw new IllegalStateException("Expected %d frames, got %d".formatted(CALLS * FRAMES, frames.size()));
            }
            burst = wire(frames);
            boolean all = subscription.equals("all");
            handledPerBurst = all ? CALLS * FRAMES : CALLS;
            Class<? extends ManagerEvent> type = all ? ManagerEvent.class : DialEndEvent.class;
            client.events().subscribe(type, event -> done.lazySet(++handled));
        }
    }

    @Benchmark
    @OperationsPerInvocation(PIPELINED)
    public void pipelinedPings(Connected connected) {
        CompletableFuture<?>[] responses = new CompletableFuture<?>[PIPELINED];
        for (int i = 0; i < PIPELINED; i++) {
            responses[i] = connected.client.actions().sendAsync(new PingAction());
        }
        allOf(responses).join();
    }

    @Benchmark
    @OperationsPerInvocation(CALLS * FRAMES)
    public long events(Subscribed subscribed) {
        long target = subscribed.done.get() + subscribed.handledPerBurst;
        subscribed.asterisk.send(subscribed.burst);
        long current;
        while ((current = subscribed.done.get()) < target) {
            Thread.onSpinWait();
        }
        return current;
    }
}
