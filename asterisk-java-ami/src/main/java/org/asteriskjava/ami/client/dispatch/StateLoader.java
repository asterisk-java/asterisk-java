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

import org.asteriskjava.ami.client.retry.Backoff;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.function.DoubleSupplier;
import java.util.function.LongSupplier;

/**
 * The action on connect of one subscription, which loads the state that the subscription builds from events. When the
 * action throws, it is logged and the action runs again, from {@link #retryIfDue(Object)}, once the delay of the
 * backoff after the failure has passed. Used only on the thread of the dispatcher.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class StateLoader {
    private static final Logger logger = LoggerFactory.getLogger(StateLoader.class);

    private final Runnable action;
    private final Backoff retries;
    private final LongSupplier clock;
    private final DoubleSupplier jitter;

    private int failures;
    private boolean retryPending;
    private long retryAt;

    /**
     * @param clock  the current time in nanoseconds, like {@link System#nanoTime()}
     * @param jitter a random number from {@code [0, 1)} for {@link Backoff#delay(int, double)}
     */
    StateLoader(Runnable action, Backoff retries, LongSupplier clock, DoubleSupplier jitter) {
        this.action = action;
        this.retries = retries;
        this.clock = clock;
        this.jitter = jitter;
    }

    /**
     * Runs the action for a new connection: the delays of the retries start again from the first one.
     *
     * @param subscription the subscription in the log
     */
    void loadForConnection(Object subscription) {
        failures = 0;
        load(subscription);
    }

    /**
     * Runs the action.
     *
     * @param subscription the subscription in the log
     */
    void load(Object subscription) {
        retryPending = false;
        try {
            action.run();
            failures = 0;
        } catch (RuntimeException e) {
            Duration delay = retries.delay(failures++, jitter.getAsDouble());
            retryPending = true;
            retryAt = clock.getAsLong() + delay.toNanos();
            logger.warn("Action on connect of {} failed; it runs again before the first event that comes {} ms later",
                    subscription, delay.toMillis(), e);
        }
    }

    /**
     * Runs the action again when it failed last time and the delay after that failure has passed.
     *
     * @param subscription the subscription in the log
     */
    void retryIfDue(Object subscription) {
        if (retryPending && clock.getAsLong() - retryAt >= 0) {
            load(subscription);
        }
    }
}
