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

import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * @author Piotr Olaszewski
 */
final class EventRecorder implements Consumer<ManagerEvent> {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private final List<ManagerEvent> events = new CopyOnWriteArrayList<>();
    private final List<String> threads = new CopyOnWriteArrayList<>();
    private final BlockingQueue<ManagerEvent> pending = new LinkedBlockingQueue<>();

    @Override
    public void accept(ManagerEvent event) {
        threads.add(Thread.currentThread().getName());
        events.add(event);
        pending.add(event);
    }

    /**
     * Waits for the next event of the given class that matches the condition, skipping other events.
     */
    <E extends ManagerEvent> E await(Class<E> type, Predicate<? super E> condition) throws InterruptedException {
        long deadline = System.nanoTime() + TIMEOUT.toNanos();
        while (true) {
            ManagerEvent event = pending.poll(deadline - System.nanoTime(), TimeUnit.NANOSECONDS);
            if (event == null) {
                throw new AssertionError("No matching %s within %s, events: %s".formatted(type.getSimpleName(),
                        TIMEOUT, events.stream().map(ManagerEvent::getEvent).toList()));
            }
            if (type.isInstance(event) && condition.test(type.cast(event))) {
                return type.cast(event);
            }
        }
    }

    List<ManagerEvent> events() {
        return events;
    }

    List<String> threads() {
        return threads;
    }
}
