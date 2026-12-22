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
package org.asteriskjava.ami.client.retry;

import java.time.Duration;

import static java.util.concurrent.TimeUnit.NANOSECONDS;

/**
 * Delays between attempts, e.g. to reconnect: doubled after each failed attempt up to the maximum, each randomized
 * between half and all of its value so that many clients do not try again at the same moment.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public record Backoff(Duration initialDelay, Duration maxDelay) {
    /**
     * @param attempt number of failed attempts so far, from 0
     * @param jitter  a random number from {@code [0, 1)}
     */
    public Duration delay(int attempt, double jitter) {
        long maxNanos = NANOSECONDS.convert(maxDelay);
        long base = NANOSECONDS.convert(initialDelay);
        for (int i = 0; i < attempt && base < maxNanos; i++) {
            base = base > maxNanos / 2 ? maxNanos : base * 2;
        }
        long half = base / 2;
        return Duration.ofNanos(half + (long) ((base - half) * jitter));
    }
}
