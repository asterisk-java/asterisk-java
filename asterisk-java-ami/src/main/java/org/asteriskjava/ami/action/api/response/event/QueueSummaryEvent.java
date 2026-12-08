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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.QueueSummaryAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code QueueSummary}, sent in response to {@link QueueSummaryAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class QueueSummaryEvent extends ManagerEvent {
    private @Nullable String queue;
    private @Nullable Integer loggedIn;
    private @Nullable Integer available;
    private @Nullable Integer callers;
    @AsteriskDuration
    private @Nullable Duration holdTime;
    @AsteriskDuration
    private @Nullable Duration talkTime;
    @AsteriskDuration
    private @Nullable Duration longestHoldTime;

    public @Nullable String getQueue() {
        return queue;
    }

    public QueueSummaryEvent setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    public @Nullable Integer getLoggedIn() {
        return loggedIn;
    }

    public QueueSummaryEvent setLoggedIn(@Nullable Integer loggedIn) {
        this.loggedIn = loggedIn;
        return this;
    }

    public @Nullable Integer getAvailable() {
        return available;
    }

    public QueueSummaryEvent setAvailable(@Nullable Integer available) {
        this.available = available;
        return this;
    }

    public @Nullable Integer getCallers() {
        return callers;
    }

    public QueueSummaryEvent setCallers(@Nullable Integer callers) {
        this.callers = callers;
        return this;
    }

    public @Nullable Duration getHoldTime() {
        return holdTime;
    }

    public QueueSummaryEvent setHoldTime(@Nullable Duration holdTime) {
        this.holdTime = holdTime;
        return this;
    }

    public @Nullable Duration getTalkTime() {
        return talkTime;
    }

    public QueueSummaryEvent setTalkTime(@Nullable Duration talkTime) {
        this.talkTime = talkTime;
        return this;
    }

    public @Nullable Duration getLongestHoldTime() {
        return longestHoldTime;
    }

    public QueueSummaryEvent setLongestHoldTime(@Nullable Duration longestHoldTime) {
        this.longestHoldTime = longestHoldTime;
        return this;
    }
}
