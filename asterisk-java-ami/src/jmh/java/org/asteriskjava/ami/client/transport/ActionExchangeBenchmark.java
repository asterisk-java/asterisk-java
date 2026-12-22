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

import org.asteriskjava.ami.action.api.CoreShowChannelsAction;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.databind.AsteriskDecoder;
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
import org.openjdk.jmh.infra.Blackhole;

import java.time.Instant;
import java.util.List;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static org.asteriskjava.ami.Fixtures.coreShowChannels;
import static org.openjdk.jmh.annotations.Mode.AverageTime;

/**
 * The exchange of an action whose response is followed by a list of events ({@code CoreShowChannels}), per whole
 * exchange: {@link #correlate} is the work on the I/O thread (the response starts a list, each event is matched by its
 * {@code ActionID} and checked for the end of the list), {@link #decode} the work on the callback thread (the response
 * decoded, its events not yet), {@link #decodeAndReadEvents} the same with all events read.
 *
 * @author Piotr Olaszewski
 */
@BenchmarkMode(AverageTime)
@OutputTimeUnit(NANOSECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Thread)
public class ActionExchangeBenchmark {
    @Param({"10", "1000"})
    public int channels;

    private final AsteriskDecoder decoder = new AsteriskDecoder();
    private final ExchangeRules rules = ExchangeRules.of(CoreShowChannelsAction.class);
    private AmiFrame response = new AmiFrame(List.of());
    private List<AmiFrame> events = List.of();
    private ActionExchange exchange = new ActionExchange(response, Instant.EPOCH, events);

    @Setup
    public void setUp() {
        List<AmiFrame> frames = coreShowChannels(channels).stream().map(AmiFrame::new).toList();
        response = frames.get(0);
        events = frames.subList(1, frames.size());
        exchange = new ActionExchange(response, Instant.EPOCH, events);
    }

    @Benchmark
    public void correlate(Blackhole blackhole) {
        blackhole.consume(response.actionId());
        blackhole.consume(rules.followedByEvents(response, false));
        for (AmiFrame event : events) {
            blackhole.consume(event.isEvent());
            blackhole.consume(event.actionId());
            blackhole.consume(rules.isLast(event));
        }
    }

    @Benchmark
    public EventListActionResponse decode() {
        return exchange.decode(decoder, EventListActionResponse.class);
    }

    @Benchmark
    public List<ManagerEvent> decodeAndReadEvents() {
        return exchange.decode(decoder, EventListActionResponse.class).events();
    }
}
