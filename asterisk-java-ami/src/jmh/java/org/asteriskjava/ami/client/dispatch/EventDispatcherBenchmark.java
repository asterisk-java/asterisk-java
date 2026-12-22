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

import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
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

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

import static java.util.concurrent.Executors.newSingleThreadExecutor;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * Handing an event from the I/O thread to its handler, per event, with the default executor (a virtual thread on Java
 * 21 and later) and with one platform thread: {@code eventDispatcher} dispatches it with an {@link EventDispatcher}
 * (the limit, the time it was received and its age when it is delivered), {@code task} hands it over as a task of its
 * own on the {@link CallbackExecutor}, without a limit. The event is already decoded, so the difference is the cost of
 * the dispatcher. {@link #single} sends one event and waits until the handler got it, {@link #burst} sends
 * {@value #BURST} events and waits for the last.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class EventDispatcherBenchmark {
    private static final int BURST = 1000;

    @Param({"default", "platform"})
    public String executor = "";

    @Param({"task", "eventDispatcher"})
    public String handOff = "";

    private final HangupEvent hangup = new HangupEvent();
    private final Supplier<ManagerEvent> decoded = () -> hangup;
    private final AtomicLong done = new AtomicLong();
    private long handled;
    private CallbackExecutor callbacks;
    private @Nullable ExecutorService platformThread;
    private EventSubscriptions subscriptions;
    private EventDispatcher<ManagerEvent> dispatcher;
    private boolean viaDispatcher;

    @Setup
    public void setUp() {
        if (executor.equals("platform")) {
            platformThread = newSingleThreadExecutor();
            callbacks = CallbackExecutor.create(platformThread);
        } else {
            callbacks = CallbackExecutor.create();
        }
        subscriptions = new EventSubscriptions();
        subscriptions.add(List.of(handler()), null);
        dispatcher = new EventDispatcher<>("benchmark", callbacks, Integer.MAX_VALUE, new Decoded());
        dispatcher.add(List.of(handler()), null);
        viaDispatcher = handOff.equals("eventDispatcher");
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
        handOver();
        return awaitDone(target);
    }

    @Benchmark
    @OperationsPerInvocation(BURST)
    public long burst() {
        long target = done.get() + BURST;
        for (int i = 0; i < BURST; i++) {
            handOver();
        }
        return awaitDone(target);
    }

    private void handOver() {
        if (viaDispatcher) {
            dispatcher.offer(hangup);
        } else {
            callbacks.execute(() -> subscriptions.deliver(HangupEvent.class, decoded));
        }
    }

    private EventHandler<HangupEvent> handler() {
        return new EventHandler<>(HangupEvent.class, event -> done.lazySet(++handled));
    }

    private long awaitDone(long target) {
        long current;
        while ((current = done.get()) < target) {
            Thread.onSpinWait();
        }
        return current;
    }

    private static final class Decoded implements EventDecoder<ManagerEvent> {
        @Override
        public @NonNull Class<? extends ManagerEvent> type(ManagerEvent event) {
            return event.getClass();
        }

        @Override
        public ManagerEvent decode(@NonNull ManagerEvent event) {
            return event;
        }
    }
}
