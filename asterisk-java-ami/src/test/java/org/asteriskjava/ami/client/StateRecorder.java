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

import java.time.Duration;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Records the state changes of a client and lets a test wait for one.
 *
 * @author Piotr Olaszewski
 */
final class StateRecorder implements AmiConnectionStateListener {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private final List<AmiConnectionStateChange> changes = new CopyOnWriteArrayList<>();
    private final BlockingQueue<AmiConnectionStateChange> pending = new LinkedBlockingQueue<>();

    @Override
    public void stateChanged(AmiConnectionStateChange change) {
        changes.add(change);
        pending.add(change);
    }

    /**
     * Waits for the next change to the given state, skipping changes to other states.
     */
    AmiConnectionStateChange await(AmiConnectionState state) throws InterruptedException {
        long deadline = System.nanoTime() + TIMEOUT.toNanos();
        while (true) {
            AmiConnectionStateChange change = pending.poll(deadline - System.nanoTime(), TimeUnit.NANOSECONDS);
            if (change == null) {
                throw new AssertionError("No change to %s within %s, changes: %s".formatted(state, TIMEOUT, changes));
            }
            if (change.current() == state) {
                return change;
            }
        }
    }

    List<AmiConnectionState> states() {
        return changes.stream().map(AmiConnectionStateChange::current).toList();
    }
}
