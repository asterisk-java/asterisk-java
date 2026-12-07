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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String queue;
    private @Nullable String memberName;
    @AsteriskName("Interface")
    private @Nullable String iface;
    private @Nullable String stateInterface;
    private @Nullable QueueMembership membership;
    private @Nullable Integer penalty;
    private @Nullable Integer callsTaken;
    private @Nullable Instant lastCall;
    private @Nullable Instant lastPause;
    private @Nullable Instant loginTime;
    private @Nullable Boolean inCall;
    private @Nullable DeviceState status;
    private @Nullable Boolean paused;
    private @Nullable String pausedReason;
    @AsteriskName("Ringinuse")
    private @Nullable Boolean ringInUse;
    @AsteriskName("Wrapuptime")
    @AsteriskDuration
    private @Nullable Duration wrapupTime;

    /**
     * The name of the queue.
     */
    public @Nullable String getQueue() {
        return queue;
    }

    public AbstractQueueMemberEvent setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The name of the queue member.
     */
    public @Nullable String getMemberName() {
        return memberName;
    }

    public AbstractQueueMemberEvent setMemberName(@Nullable String memberName) {
        this.memberName = memberName;
        return this;
    }

    /**
     * The queue member's channel technology or location.
     */
    public @Nullable String getInterface() {
        return iface;
    }

    public AbstractQueueMemberEvent setInterface(@Nullable String iface) {
        this.iface = iface;
        return this;
    }

    /**
     * Channel technology or location from which to read device state changes.
     */
    public @Nullable String getStateInterface() {
        return stateInterface;
    }

    public AbstractQueueMemberEvent setStateInterface(@Nullable String stateInterface) {
        this.stateInterface = stateInterface;
        return this;
    }

    public @Nullable QueueMembership getMembership() {
        return membership;
    }

    public AbstractQueueMemberEvent setMembership(@Nullable QueueMembership membership) {
        this.membership = membership;
        return this;
    }

    /**
     * The penalty associated with the queue member.
     */
    public @Nullable Integer getPenalty() {
        return penalty;
    }

    public AbstractQueueMemberEvent setPenalty(@Nullable Integer penalty) {
        this.penalty = penalty;
        return this;
    }

    /**
     * The number of calls this queue member has serviced.
     */
    public @Nullable Integer getCallsTaken() {
        return callsTaken;
    }

    public AbstractQueueMemberEvent setCallsTaken(@Nullable Integer callsTaken) {
        this.callsTaken = callsTaken;
        return this;
    }

    /**
     * The time this member last took a call, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public @Nullable Instant getLastCall() {
        return lastCall;
    }

    public AbstractQueueMemberEvent setLastCall(@Nullable Instant lastCall) {
        this.lastCall = lastCall;
        return this;
    }

    /**
     * The time when started last paused the queue member.
     */
    public @Nullable Instant getLastPause() {
        return lastPause;
    }

    public AbstractQueueMemberEvent setLastPause(@Nullable Instant lastPause) {
        this.lastPause = lastPause;
        return this;
    }

    /**
     * The time this member logged in to the queue, expressed in seconds since 00:00, Jan 1, 1970 UTC.
     */
    public @Nullable Instant getLoginTime() {
        return loginTime;
    }

    public AbstractQueueMemberEvent setLoginTime(@Nullable Instant loginTime) {
        this.loginTime = loginTime;
        return this;
    }

    /**
     * Set to 1 if member is in call.
     */
    public @Nullable Boolean getInCall() {
        return inCall;
    }

    public AbstractQueueMemberEvent setInCall(@Nullable Boolean inCall) {
        this.inCall = inCall;
        return this;
    }

    /**
     * The numeric device state status of the queue member.
     */
    public @Nullable DeviceState getStatus() {
        return status;
    }

    public AbstractQueueMemberEvent setStatus(@Nullable DeviceState status) {
        this.status = status;
        return this;
    }

    public @Nullable Boolean getPaused() {
        return paused;
    }

    public AbstractQueueMemberEvent setPaused(@Nullable Boolean paused) {
        this.paused = paused;
        return this;
    }

    /**
     * If set when paused, the reason the queue member was paused.
     */
    public @Nullable String getPausedReason() {
        return pausedReason;
    }

    public AbstractQueueMemberEvent setPausedReason(@Nullable String pausedReason) {
        this.pausedReason = pausedReason;
        return this;
    }

    public @Nullable Boolean getRingInUse() {
        return ringInUse;
    }

    public AbstractQueueMemberEvent setRingInUse(@Nullable Boolean ringInUse) {
        this.ringInUse = ringInUse;
        return this;
    }

    /**
     * The Wrapup Time of the queue member.
     */
    public @Nullable Duration getWrapupTime() {
        return wrapupTime;
    }

    public AbstractQueueMemberEvent setWrapupTime(@Nullable Duration wrapupTime) {
        this.wrapupTime = wrapupTime;
        return this;
    }
}
