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

import java.time.Duration;

/**
 * Event {@code QueueSummary}, sent in response to {@link QueueSummaryAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class QueueSummaryEvent extends ManagerEvent {
    private String queue;
    private Integer loggedIn;
    private Integer available;
    private Integer callers;
    @AsteriskDuration
    private Duration holdTime;
    @AsteriskDuration
    private Duration talkTime;
    @AsteriskDuration
    private Duration longestHoldTime;

    public String getQueue() {
        return queue;
    }

    public QueueSummaryEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public Integer getLoggedIn() {
        return loggedIn;
    }

    public QueueSummaryEvent setLoggedIn(Integer loggedIn) {
        this.loggedIn = loggedIn;
        return this;
    }

    public Integer getAvailable() {
        return available;
    }

    public QueueSummaryEvent setAvailable(Integer available) {
        this.available = available;
        return this;
    }

    public Integer getCallers() {
        return callers;
    }

    public QueueSummaryEvent setCallers(Integer callers) {
        this.callers = callers;
        return this;
    }

    public Duration getHoldTime() {
        return holdTime;
    }

    public QueueSummaryEvent setHoldTime(Duration holdTime) {
        this.holdTime = holdTime;
        return this;
    }

    public Duration getTalkTime() {
        return talkTime;
    }

    public QueueSummaryEvent setTalkTime(Duration talkTime) {
        this.talkTime = talkTime;
        return this;
    }

    public Duration getLongestHoldTime() {
        return longestHoldTime;
    }

    public QueueSummaryEvent setLongestHoldTime(Duration longestHoldTime) {
        this.longestHoldTime = longestHoldTime;
        return this;
    }
}
