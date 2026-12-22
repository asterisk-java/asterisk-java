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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;

/**
 * What one subscription lost because its queue was full, logged at most once every 10 s: the events it lost since the
 * last warning, how many times its action on connect loaded the state again, and how many of those times events were
 * dropped again while the action ran. The last is an error: the queue cannot hold the events that come while the state
 * loads, so the subscription loads it over and over. Used only on the thread of the dispatcher.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class LossReport {
    private static final Logger logger = LoggerFactory.getLogger(LossReport.class);
    private static final long INTERVAL = SECONDS.toNanos(10);

    private boolean warned;
    private long lastWarning;
    private long lostEvents;
    private int loads;
    private int overruns;
    private long lastOverrun;

    void lost(long events) {
        lostEvents += events;
    }

    /**
     * @param lostAgain whether events were dropped again while the action ran
     * @param took      how long the action ran, in nanoseconds
     */
    void loaded(boolean lostAgain, long took) {
        loads++;
        if (lostAgain) {
            overruns++;
            lastOverrun = took;
        }
    }

    /**
     * Logs what was lost since the last warning, unless that was less than 10 s ago.
     *
     * @param subscription the subscription in the log
     * @param now          the current time in nanoseconds, like {@link System#nanoTime()}
     */
    void warnIfDue(Object subscription, long now) {
        if (warned && now - lastWarning < INTERVAL) {
            return;
        }
        if (overruns > 0) {
            logger.error("""
                    {} lost {} events: its handlers did not keep up and the events were dropped; its action on \
                    connect ran {} times to load the state again, and {} times events were dropped again while it \
                    ran, the last time for {} ms: maxPendingEvents has to hold the events that come while the state \
                    loads""", subscription, lostEvents, loads, overruns, NANOSECONDS.toMillis(lastOverrun));
        } else if (loads > 0) {
            logger.warn("""
                    {} lost {} events: its handlers did not keep up and the events were dropped; its action on \
                    connect ran {} times to load the state again""", subscription, lostEvents, loads);
        } else {
            logger.warn("{} lost {} events: its handlers did not keep up and the events were dropped", subscription,
                    lostEvents);
        }
        warned = true;
        lastWarning = now;
        lostEvents = 0;
        loads = 0;
        overruns = 0;
    }
}
