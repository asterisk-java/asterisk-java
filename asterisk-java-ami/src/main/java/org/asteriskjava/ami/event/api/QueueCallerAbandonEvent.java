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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskDuration;

import java.time.Duration;

/**
 * Raised when a caller abandons the queue.
 * <p>
 * The documentation of Asterisk describes {@code HoldTime} as Unix time; Asterisk sends the number of seconds.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/QueueCallerAbandon/">QueueCallerAbandon</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/QueueCallerAbandon/">QueueCallerAbandon</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/QueueCallerAbandon/">QueueCallerAbandon</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/QueueCallerAbandon/">QueueCallerAbandon</a></li>
 * </ul>
 *
 * @author Martin Smith
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class QueueCallerAbandonEvent extends AbstractChannelEvent {
    private String queue;
    private Integer position;
    private Integer originalPosition;
    @AsteriskDuration
    private Duration holdTime;

    /**
     * The name of the queue.
     */
    public String getQueue() {
        return queue;
    }

    public QueueCallerAbandonEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * This channel's current position in the queue.
     */
    public Integer getPosition() {
        return position;
    }

    public QueueCallerAbandonEvent setPosition(Integer position) {
        this.position = position;
        return this;
    }

    /**
     * The channel's original position in the queue.
     */
    public Integer getOriginalPosition() {
        return originalPosition;
    }

    public QueueCallerAbandonEvent setOriginalPosition(Integer originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    /**
     * The time the channel was in the queue, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public Duration getHoldTime() {
        return holdTime;
    }

    public QueueCallerAbandonEvent setHoldTime(Duration holdTime) {
        this.holdTime = holdTime;
        return this;
    }
}
