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
import org.asteriskjava.core.DeviceState;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.time.Instant;

/**
 * Event {@code QueueMember}, sent in response to {@link QueueStatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class QueueMemberEvent extends ManagerEvent {
    private @Nullable String queue;
    private @Nullable String name;
    private @Nullable String location;
    private @Nullable String stateInterface;
    private @Nullable String membership;
    private @Nullable Integer penalty;
    private @Nullable Integer callsTaken;
    private @Nullable Instant lastCall;
    private @Nullable Instant lastPause;
    private @Nullable Instant loginTime;
    private @Nullable Boolean inCall;
    private @Nullable DeviceState status;
    private @Nullable Boolean paused;
    private @Nullable String pausedReason;
    @AsteriskName("Wrapuptime")
    @AsteriskDuration
    private @Nullable Duration wrapupTime;

    public @Nullable String getQueue() {
        return queue;
    }

    public QueueMemberEvent setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    public @Nullable String getName() {
        return name;
    }

    public QueueMemberEvent setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    public @Nullable String getLocation() {
        return location;
    }

    public QueueMemberEvent setLocation(@Nullable String location) {
        this.location = location;
        return this;
    }

    public @Nullable String getStateInterface() {
        return stateInterface;
    }

    public QueueMemberEvent setStateInterface(@Nullable String stateInterface) {
        this.stateInterface = stateInterface;
        return this;
    }

    public @Nullable String getMembership() {
        return membership;
    }

    public QueueMemberEvent setMembership(@Nullable String membership) {
        this.membership = membership;
        return this;
    }

    public @Nullable Integer getPenalty() {
        return penalty;
    }

    public QueueMemberEvent setPenalty(@Nullable Integer penalty) {
        this.penalty = penalty;
        return this;
    }

    public @Nullable Integer getCallsTaken() {
        return callsTaken;
    }

    public QueueMemberEvent setCallsTaken(@Nullable Integer callsTaken) {
        this.callsTaken = callsTaken;
        return this;
    }

    public @Nullable Instant getLastCall() {
        return lastCall;
    }

    public QueueMemberEvent setLastCall(@Nullable Instant lastCall) {
        this.lastCall = lastCall;
        return this;
    }

    public @Nullable Instant getLastPause() {
        return lastPause;
    }

    public QueueMemberEvent setLastPause(@Nullable Instant lastPause) {
        this.lastPause = lastPause;
        return this;
    }

    public @Nullable Instant getLoginTime() {
        return loginTime;
    }

    public QueueMemberEvent setLoginTime(@Nullable Instant loginTime) {
        this.loginTime = loginTime;
        return this;
    }

    public @Nullable Boolean getInCall() {
        return inCall;
    }

    public QueueMemberEvent setInCall(@Nullable Boolean inCall) {
        this.inCall = inCall;
        return this;
    }

    public @Nullable DeviceState getStatus() {
        return status;
    }

    public QueueMemberEvent setStatus(@Nullable DeviceState status) {
        this.status = status;
        return this;
    }

    public @Nullable Boolean getPaused() {
        return paused;
    }

    public QueueMemberEvent setPaused(@Nullable Boolean paused) {
        this.paused = paused;
        return this;
    }

    public @Nullable String getPausedReason() {
        return pausedReason;
    }

    public QueueMemberEvent setPausedReason(@Nullable String pausedReason) {
        this.pausedReason = pausedReason;
        return this;
    }

    public @Nullable Duration getWrapupTime() {
        return wrapupTime;
    }

    public QueueMemberEvent setWrapupTime(@Nullable Duration wrapupTime) {
        this.wrapupTime = wrapupTime;
        return this;
    }
}
