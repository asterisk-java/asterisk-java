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

import org.asteriskjava.ami.action.api.ConfbridgeListAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.AbstractChannelEvent;

import java.time.Duration;

/**
 * Event {@code ConfbridgeList}, sent in response to {@link ConfbridgeListAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Robert Sutton
 * @since 4.0.0
 */
public class ConfbridgeListEvent extends AbstractChannelEvent {
    private String conference;
    private Boolean admin;
    private Boolean markedUser;
    private Boolean waitMarked;
    private Boolean endMarked;
    private Boolean endMarkedAny;
    private Boolean waiting;
    private Boolean muted;
    private Boolean talking;
    @AsteriskDuration
    private Duration answeredTime;

    /**
     * The name of the Confbridge conference.
     */
    public String getConference() {
        return conference;
    }

    public ConfbridgeListEvent setConference(String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * Identifies this user as an admin user.
     */
    public Boolean getAdmin() {
        return admin;
    }

    public ConfbridgeListEvent setAdmin(Boolean admin) {
        this.admin = admin;
        return this;
    }

    /**
     * Identifies this user as a marked user.
     */
    public Boolean getMarkedUser() {
        return markedUser;
    }

    public ConfbridgeListEvent setMarkedUser(Boolean markedUser) {
        this.markedUser = markedUser;
        return this;
    }

    /**
     * Must this user wait for a marked user to join?
     */
    public Boolean getWaitMarked() {
        return waitMarked;
    }

    public ConfbridgeListEvent setWaitMarked(Boolean waitMarked) {
        this.waitMarked = waitMarked;
        return this;
    }

    /**
     * Does this user get kicked after the last marked user leaves?
     */
    public Boolean getEndMarked() {
        return endMarked;
    }

    public ConfbridgeListEvent setEndMarked(Boolean endMarked) {
        this.endMarked = endMarked;
        return this;
    }

    public Boolean getEndMarkedAny() {
        return endMarkedAny;
    }

    public ConfbridgeListEvent setEndMarkedAny(Boolean endMarkedAny) {
        this.endMarkedAny = endMarkedAny;
        return this;
    }

    /**
     * Is this user waiting for a marked user to join?
     */
    public Boolean getWaiting() {
        return waiting;
    }

    public ConfbridgeListEvent setWaiting(Boolean waiting) {
        this.waiting = waiting;
        return this;
    }

    /**
     * The current mute status.
     */
    public Boolean getMuted() {
        return muted;
    }

    public ConfbridgeListEvent setMuted(Boolean muted) {
        this.muted = muted;
        return this;
    }

    /**
     * Is this user talking?
     */
    public Boolean getTalking() {
        return talking;
    }

    public ConfbridgeListEvent setTalking(Boolean talking) {
        this.talking = talking;
        return this;
    }

    /**
     * The number of seconds the channel has been up.
     */
    public Duration getAnsweredTime() {
        return answeredTime;
    }

    public ConfbridgeListEvent setAnsweredTime(Duration answeredTime) {
        this.answeredTime = answeredTime;
        return this;
    }
}
