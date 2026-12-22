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

import org.asteriskjava.ami.event.api.AgentConnectEvent;
import org.asteriskjava.ami.event.api.BridgeEnterEvent;
import org.asteriskjava.ami.event.api.DeviceStateChangeEvent;
import org.asteriskjava.ami.event.api.DialBeginEvent;
import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.HoldEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.NewStateEvent;
import org.asteriskjava.ami.event.api.QueueCallerJoinEvent;
import org.asteriskjava.ami.event.api.VarSetEvent;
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

import java.util.List;
import java.util.function.Supplier;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * Matching an event against the subscriptions of a client, each with one handler: {@link #acceptsNothing} is the
 * filter on the I/O thread for a {@code VarSet} no handler takes (every handler is checked), {@link #deliver} the
 * delivery of a {@code Hangup} that the first subscription takes.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class EventSubscriptionsBenchmark {
    private static final List<Class<? extends ManagerEvent>> OTHER_TYPES = List.of(NewChannelEvent.class,
            NewStateEvent.class, DialBeginEvent.class, BridgeEnterEvent.class, DeviceStateChangeEvent.class,
            HoldEvent.class, QueueCallerJoinEvent.class, AgentConnectEvent.class);

    @Param({"1", "10", "100"})
    public int subscriptions;

    private final EventSubscriptions eventSubscriptions = new EventSubscriptions();
    private final HangupEvent hangup = new HangupEvent();
    private final Supplier<ManagerEvent> decoded = () -> hangup;
    private int handled;

    @Setup
    public void setUp() {
        eventSubscriptions.add(List.of(handler(HangupEvent.class)), null);
        for (int i = 1; i < subscriptions; i++) {
            eventSubscriptions.add(List.of(handler(OTHER_TYPES.get(i % OTHER_TYPES.size()))), null);
        }
    }

    @Benchmark
    public boolean acceptsNothing() {
        return eventSubscriptions.accepts(VarSetEvent.class);
    }

    @Benchmark
    public int deliver() {
        eventSubscriptions.deliver(HangupEvent.class, decoded);
        return handled;
    }

    private <E extends ManagerEvent> EventHandler<E> handler(Class<E> type) {
        return new EventHandler<>(type, event -> handled++);
    }
}
