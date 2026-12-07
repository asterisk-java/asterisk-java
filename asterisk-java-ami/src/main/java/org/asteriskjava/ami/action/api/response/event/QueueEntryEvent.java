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

import java.time.Duration;

/**
 * Event {@code QueueEntry}, sent in response to {@link QueueStatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class QueueEntryEvent extends ManagerEvent {
    private String queue;
    private Integer position;
    private String channel;
    @AsteriskName("Uniqueid")
    private String uniqueId;
    @AsteriskName("CallerIDNum")
    private String callerIdNum;
    @AsteriskName("CallerIDName")
    private String callerIdName;
    private String connectedLineNum;
    private String connectedLineName;
    @AsteriskDuration
    private Duration wait;
    private Integer priority;

    /**
     * The name of the queue.
     */
    public String getQueue() {
        return queue;
    }

    public QueueEntryEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The caller's position within the queue.
     */
    public Integer getPosition() {
        return position;
    }

    public QueueEntryEvent setPosition(Integer position) {
        this.position = position;
        return this;
    }

    /**
     * The name of the caller's channel.
     */
    public String getChannel() {
        return channel;
    }

    public QueueEntryEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * The unique ID of the channel.
     */
    public String getUniqueId() {
        return uniqueId;
    }

    public QueueEntryEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    /**
     * The Caller ID number.
     */
    public String getCallerIdNum() {
        return callerIdNum;
    }

    public QueueEntryEvent setCallerIdNum(String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    /**
     * The Caller ID name.
     */
    public String getCallerIdName() {
        return callerIdName;
    }

    public QueueEntryEvent setCallerIdName(String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    /**
     * The bridged party's number.
     */
    public String getConnectedLineNum() {
        return connectedLineNum;
    }

    public QueueEntryEvent setConnectedLineNum(String connectedLineNum) {
        this.connectedLineNum = connectedLineNum;
        return this;
    }

    /**
     * The bridged party's name.
     */
    public String getConnectedLineName() {
        return connectedLineName;
    }

    public QueueEntryEvent setConnectedLineName(String connectedLineName) {
        this.connectedLineName = connectedLineName;
        return this;
    }

    /**
     * The caller's wait time.
     */
    public Duration getWait() {
        return wait;
    }

    public QueueEntryEvent setWait(Duration wait) {
        this.wait = wait;
        return this;
    }

    /**
     * The caller's priority within the queue.
     */
    public Integer getPriority() {
        return priority;
    }

    public QueueEntryEvent setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
}
