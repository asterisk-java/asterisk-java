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
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.DeviceState;

import java.time.Duration;
import java.time.Instant;

/**
 * Base class for events that describe a queue member (the fields Asterisk writes for every queue member event).
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Peter Katzmann
 * @since 4.0.0
 */
public abstract class AbstractQueueMemberEvent extends ManagerEvent {
    private String queue;
    private String memberName;
    @AsteriskName("Interface")
    private String iface;
    private String stateInterface;
    private QueueMembership membership;
    private Integer penalty;
    private Integer callsTaken;
    private Instant lastCall;
    private Instant lastPause;
    private Instant loginTime;
    private Boolean inCall;
    private DeviceState status;
    private Boolean paused;
    private String pausedReason;
    @AsteriskName("Ringinuse")
    private Boolean ringInUse;
    @AsteriskName("Wrapuptime")
    @AsteriskDuration
    private Duration wrapupTime;

    /**
     * The name of the queue.
     */
    public String getQueue() {
        return queue;
    }

    public AbstractQueueMemberEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The name of the queue member.
     */
    public String getMemberName() {
        return memberName;
    }

    public AbstractQueueMemberEvent setMemberName(String memberName) {
        this.memberName = memberName;
        return this;
    }

    /**
     * The queue member's channel technology or location.
     */
    public String getInterface() {
        return iface;
    }

    public AbstractQueueMemberEvent setInterface(String iface) {
        this.iface = iface;
        return this;
    }

    /**
     * Channel technology or location from which to read device state changes.
     */
    public String getStateInterface() {
        return stateInterface;
    }

    public AbstractQueueMemberEvent setStateInterface(String stateInterface) {
        this.stateInterface = stateInterface;
        return this;
    }

    public QueueMembership getMembership() {
        return membership;
    }

    public AbstractQueueMemberEvent setMembership(QueueMembership membership) {
        this.membership = membership;
        return this;
    }

    /**
     * The penalty associated with the queue member.
     */
    public Integer getPenalty() {
        return penalty;
    }

    public AbstractQueueMemberEvent setPenalty(Integer penalty) {
        this.penalty = penalty;
        return this;
    }

    /**
     * The number of calls this queue member has serviced.
     */
    public Integer getCallsTaken() {
        return callsTaken;
    }

    public AbstractQueueMemberEvent setCallsTaken(Integer callsTaken) {
        this.callsTaken = callsTaken;
        return this;
    }

    /**
     * The time this member last took a call, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public Instant getLastCall() {
        return lastCall;
    }

    public AbstractQueueMemberEvent setLastCall(Instant lastCall) {
        this.lastCall = lastCall;
        return this;
    }

    /**
     * The time when started last paused the queue member.
     */
    public Instant getLastPause() {
        return lastPause;
    }

    public AbstractQueueMemberEvent setLastPause(Instant lastPause) {
        this.lastPause = lastPause;
        return this;
    }

    /**
     * The time this member logged in to the queue, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public Instant getLoginTime() {
        return loginTime;
    }

    public AbstractQueueMemberEvent setLoginTime(Instant loginTime) {
        this.loginTime = loginTime;
        return this;
    }

    /**
     * Set to 1 if member is in call.
     */
    public Boolean getInCall() {
        return inCall;
    }

    public AbstractQueueMemberEvent setInCall(Boolean inCall) {
        this.inCall = inCall;
        return this;
    }

    /**
     * The numeric device state status of the queue member.
     */
    public DeviceState getStatus() {
        return status;
    }

    public AbstractQueueMemberEvent setStatus(DeviceState status) {
        this.status = status;
        return this;
    }

    public Boolean getPaused() {
        return paused;
    }

    public AbstractQueueMemberEvent setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }

    /**
     * If set when paused, the reason the queue member was paused.
     */
    public String getPausedReason() {
        return pausedReason;
    }

    public AbstractQueueMemberEvent setPausedReason(String pausedReason) {
        this.pausedReason = pausedReason;
        return this;
    }

    public Boolean getRingInUse() {
        return ringInUse;
    }

    public AbstractQueueMemberEvent setRingInUse(Boolean ringInUse) {
        this.ringInUse = ringInUse;
        return this;
    }

    /**
     * The Wrapup Time of the queue member.
     */
    public Duration getWrapupTime() {
        return wrapupTime;
    }

    public AbstractQueueMemberEvent setWrapupTime(Duration wrapupTime) {
        this.wrapupTime = wrapupTime;
        return this;
    }
}
