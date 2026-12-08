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

import org.asteriskjava.ami.action.api.QueueStatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code QueueEntry}, sent in response to {@link QueueStatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class QueueEntryEvent extends ManagerEvent {
    private @Nullable String queue;
    private @Nullable Integer position;
    private @Nullable String channel;
    @AsteriskName("Uniqueid")
    private @Nullable String uniqueId;
    @AsteriskName("CallerIDNum")
    private @Nullable String callerIdNum;
    @AsteriskName("CallerIDName")
    private @Nullable String callerIdName;
    private @Nullable String connectedLineNum;
    private @Nullable String connectedLineName;
    @AsteriskDuration
    private @Nullable Duration wait;
    private @Nullable Integer priority;

    /**
     * The name of the queue.
     */
    public @Nullable String getQueue() {
        return queue;
    }

    public QueueEntryEvent setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The caller's position within the queue.
     */
    public @Nullable Integer getPosition() {
        return position;
    }

    public QueueEntryEvent setPosition(@Nullable Integer position) {
        this.position = position;
        return this;
    }

    /**
     * The name of the caller's channel.
     */
    public @Nullable String getChannel() {
        return channel;
    }

    public QueueEntryEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * The unique ID of the channel.
     */
    public @Nullable String getUniqueId() {
        return uniqueId;
    }

    public QueueEntryEvent setUniqueId(@Nullable String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    /**
     * The Caller ID number.
     */
    public @Nullable String getCallerIdNum() {
        return callerIdNum;
    }

    public QueueEntryEvent setCallerIdNum(@Nullable String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    /**
     * The Caller ID name.
     */
    public @Nullable String getCallerIdName() {
        return callerIdName;
    }

    public QueueEntryEvent setCallerIdName(@Nullable String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    /**
     * The bridged party's number.
     */
    public @Nullable String getConnectedLineNum() {
        return connectedLineNum;
    }

    public QueueEntryEvent setConnectedLineNum(@Nullable String connectedLineNum) {
        this.connectedLineNum = connectedLineNum;
        return this;
    }

    /**
     * The bridged party's name.
     */
    public @Nullable String getConnectedLineName() {
        return connectedLineName;
    }

    public QueueEntryEvent setConnectedLineName(@Nullable String connectedLineName) {
        this.connectedLineName = connectedLineName;
        return this;
    }

    /**
     * The caller's wait time.
     */
    public @Nullable Duration getWait() {
        return wait;
    }

    public QueueEntryEvent setWait(@Nullable Duration wait) {
        this.wait = wait;
        return this;
    }

    /**
     * The caller's priority within the queue.
     */
    public @Nullable Integer getPriority() {
        return priority;
    }

    public QueueEntryEvent setPriority(@Nullable Integer priority) {
        this.priority = priority;
        return this;
    }
}
