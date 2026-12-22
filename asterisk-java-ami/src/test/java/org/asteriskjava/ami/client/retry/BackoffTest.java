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

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Piotr Olaszewski
 */
class BackoffTest {
    private final Backoff backoff = new Backoff(Duration.ofSeconds(1), Duration.ofSeconds(30));

    @Test
    void shouldDoubleDelayUpToMaximum() {
        //when/then
        assertThat(backoff.delay(0, 0)).isEqualTo(Duration.ofMillis(500));
        assertThat(backoff.delay(1, 0)).isEqualTo(Duration.ofSeconds(1));
        assertThat(backoff.delay(2, 0)).isEqualTo(Duration.ofSeconds(2));
        assertThat(backoff.delay(4, 0)).isEqualTo(Duration.ofSeconds(8));
        assertThat(backoff.delay(5, 0)).isEqualTo(Duration.ofSeconds(15));
        assertThat(backoff.delay(Integer.MAX_VALUE, 0)).isEqualTo(Duration.ofSeconds(15));
    }

    @Test
    void shouldRandomizeDelayBetweenHalfAndAllOfIt() {
        //when/then
        assertThat(backoff.delay(0, 0.5)).isEqualTo(Duration.ofMillis(750));
        assertThat(backoff.delay(0, 0.999_999)).isBetween(Duration.ofMillis(999), Duration.ofSeconds(1));
        assertThat(backoff.delay(10, 0.999_999)).isBetween(Duration.ofMillis(29_999), Duration.ofSeconds(30));
    }

    @Test
    void shouldLimitDelaysTooLongForNanosecondsToLongestDelay() {
        //given
        Duration forever = ChronoUnit.FOREVER.getDuration();

        //when/then
        assertThat(new Backoff(Duration.ofSeconds(1), forever).delay(100, 0))
                .isEqualTo(Duration.ofNanos(Long.MAX_VALUE / 2));
        assertThat(new Backoff(forever, forever).delay(0, 0)).isEqualTo(Duration.ofNanos(Long.MAX_VALUE / 2));
    }
}
