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

import org.jspecify.annotations.Nullable;

/**
 * Raised when a caller leaves a Queue.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/QueueCallerLeave/">QueueCallerLeave</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/QueueCallerLeave/">QueueCallerLeave</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/QueueCallerLeave/">QueueCallerLeave</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/QueueCallerLeave/">QueueCallerLeave</a></li>
 * </ul>
 *
 * @author Leonardo de Souza
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 1.0.0
 */
public class QueueCallerLeaveEvent extends AbstractChannelEvent {
    private @Nullable String queue;
    private @Nullable Integer count;
    private @Nullable Integer position;

    /**
     * The name of the queue.
     */
    public @Nullable String getQueue() {
        return queue;
    }

    public QueueCallerLeaveEvent setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The total number of channels in the queue.
     */
    public @Nullable Integer getCount() {
        return count;
    }

    public QueueCallerLeaveEvent setCount(@Nullable Integer count) {
        this.count = count;
        return this;
    }

    /**
     * This channel's current position in the queue.
     */
    public @Nullable Integer getPosition() {
        return position;
    }

    public QueueCallerLeaveEvent setPosition(@Nullable Integer position) {
        this.position = position;
        return this;
    }
}
