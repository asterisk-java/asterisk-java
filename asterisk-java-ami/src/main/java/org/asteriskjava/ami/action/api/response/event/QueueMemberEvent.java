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
    private String queue;
    private String name;
    private String location;
    private String stateInterface;
    private String membership;
    private Integer penalty;
    private Integer callsTaken;
    private Instant lastCall;
    private Instant lastPause;
    private Instant loginTime;
    private Boolean inCall;
    private DeviceState status;
    private Boolean paused;
    private String pausedReason;
    @AsteriskName("Wrapuptime")
    @AsteriskDuration
    private Duration wrapupTime;

    public String getQueue() {
        return queue;
    }

    public QueueMemberEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getName() {
        return name;
    }

    public QueueMemberEvent setName(String name) {
        this.name = name;
        return this;
    }

    public String getLocation() {
        return location;
    }

    public QueueMemberEvent setLocation(String location) {
        this.location = location;
        return this;
    }

    public String getStateInterface() {
        return stateInterface;
    }

    public QueueMemberEvent setStateInterface(String stateInterface) {
        this.stateInterface = stateInterface;
        return this;
    }

    public String getMembership() {
        return membership;
    }

    public QueueMemberEvent setMembership(String membership) {
        this.membership = membership;
        return this;
    }

    public Integer getPenalty() {
        return penalty;
    }

    public QueueMemberEvent setPenalty(Integer penalty) {
        this.penalty = penalty;
        return this;
    }

    public Integer getCallsTaken() {
        return callsTaken;
    }

    public QueueMemberEvent setCallsTaken(Integer callsTaken) {
        this.callsTaken = callsTaken;
        return this;
    }

    public Instant getLastCall() {
        return lastCall;
    }

    public QueueMemberEvent setLastCall(Instant lastCall) {
        this.lastCall = lastCall;
        return this;
    }

    public Instant getLastPause() {
        return lastPause;
    }

    public QueueMemberEvent setLastPause(Instant lastPause) {
        this.lastPause = lastPause;
        return this;
    }

    public Instant getLoginTime() {
        return loginTime;
    }

    public QueueMemberEvent setLoginTime(Instant loginTime) {
        this.loginTime = loginTime;
        return this;
    }

    public Boolean getInCall() {
        return inCall;
    }

    public QueueMemberEvent setInCall(Boolean inCall) {
        this.inCall = inCall;
        return this;
    }

    public DeviceState getStatus() {
        return status;
    }

    public QueueMemberEvent setStatus(DeviceState status) {
        this.status = status;
        return this;
    }

    public Boolean getPaused() {
        return paused;
    }

    public QueueMemberEvent setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }

    public String getPausedReason() {
        return pausedReason;
    }

    public QueueMemberEvent setPausedReason(String pausedReason) {
        this.pausedReason = pausedReason;
        return this;
    }

    public Duration getWrapupTime() {
        return wrapupTime;
    }

    public QueueMemberEvent setWrapupTime(Duration wrapupTime) {
        this.wrapupTime = wrapupTime;
        return this;
    }
}
