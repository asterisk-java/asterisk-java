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
package org.asteriskjava.ami.client.dispatch;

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

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.concurrent.Executors.newSingleThreadExecutor;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * Handing callbacks from the I/O thread to the callback thread ({@link CallbackExecutor}), per callback, with the
 * default executor (a virtual thread on Java 21 and later) and with one platform thread: {@link #single} submits one
 * callback and waits until it has run, as with events that come one by one (the queue is empty each time and a new
 * thread starts the drain), {@link #burst} submits {@value #BURST} callbacks and waits for the last, as with events
 * that come faster than they are handled.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class CallbackExecutorBenchmark {
    private static final int BURST = 1000;

    @Param({"default", "platform"})
    public String executor = "";

    private final AtomicLong done = new AtomicLong();
    private final Runnable callback = done::incrementAndGet;
    private CallbackExecutor callbacks;
    private ExecutorService platformThread;

    @Setup
    public void setUp() {
        if (executor.equals("platform")) {
            platformThread = newSingleThreadExecutor();
            callbacks = CallbackExecutor.create(platformThread);
        } else {
            callbacks = CallbackExecutor.create();
        }
    }

    @TearDown
    public void tearDown() {
        callbacks.shutdown();
        if (platformThread != null) {
            platformThread.shutdownNow();
        }
    }

    @Benchmark
    public long single() {
        long target = done.get() + 1;
        callbacks.execute(callback);
        return awaitDone(target);
    }

    @Benchmark
    @OperationsPerInvocation(BURST)
    public long burst() {
        long target = done.get() + BURST;
        for (int i = 0; i < BURST; i++) {
            callbacks.execute(callback);
        }
        return awaitDone(target);
    }

    private long awaitDone(long target) {
        long current;
        while ((current = done.get()) < target) {
            Thread.onSpinWait();
        }
        return current;
    }
}
