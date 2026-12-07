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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String conference;
    private @Nullable Boolean admin;
    private @Nullable Boolean markedUser;
    private @Nullable Boolean waitMarked;
    private @Nullable Boolean endMarked;
    private @Nullable Boolean endMarkedAny;
    private @Nullable Boolean waiting;
    private @Nullable Boolean muted;
    private @Nullable Boolean talking;
    @AsteriskDuration
    private @Nullable Duration answeredTime;

    /**
     * The name of the Confbridge conference.
     */
    public @Nullable String getConference() {
        return conference;
    }

    public ConfbridgeListEvent setConference(@Nullable String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * Identifies this user as an admin user.
     */
    public @Nullable Boolean getAdmin() {
        return admin;
    }

    public ConfbridgeListEvent setAdmin(@Nullable Boolean admin) {
        this.admin = admin;
        return this;
    }

    /**
     * Identifies this user as a marked user.
     */
    public @Nullable Boolean getMarkedUser() {
        return markedUser;
    }

    public ConfbridgeListEvent setMarkedUser(@Nullable Boolean markedUser) {
        this.markedUser = markedUser;
        return this;
    }

    /**
     * Must this user wait for a marked user to join?
     */
    public @Nullable Boolean getWaitMarked() {
        return waitMarked;
    }

    public ConfbridgeListEvent setWaitMarked(@Nullable Boolean waitMarked) {
        this.waitMarked = waitMarked;
        return this;
    }

    /**
     * Does this user get kicked after the last marked user leaves?
     */
    public @Nullable Boolean getEndMarked() {
        return endMarked;
    }

    public ConfbridgeListEvent setEndMarked(@Nullable Boolean endMarked) {
        this.endMarked = endMarked;
        return this;
    }

    public @Nullable Boolean getEndMarkedAny() {
        return endMarkedAny;
    }

    public ConfbridgeListEvent setEndMarkedAny(@Nullable Boolean endMarkedAny) {
        this.endMarkedAny = endMarkedAny;
        return this;
    }

    /**
     * Is this user waiting for a marked user to join?
     */
    public @Nullable Boolean getWaiting() {
        return waiting;
    }

    public ConfbridgeListEvent setWaiting(@Nullable Boolean waiting) {
        this.waiting = waiting;
        return this;
    }

    /**
     * The current mute status.
     */
    public @Nullable Boolean getMuted() {
        return muted;
    }

    public ConfbridgeListEvent setMuted(@Nullable Boolean muted) {
        this.muted = muted;
        return this;
    }

    /**
     * Is this user talking?
     */
    public @Nullable Boolean getTalking() {
        return talking;
    }

    public ConfbridgeListEvent setTalking(@Nullable Boolean talking) {
        this.talking = talking;
        return this;
    }

    /**
     * The number of seconds the channel has been up.
     */
    public @Nullable Duration getAnsweredTime() {
        return answeredTime;
    }

    public ConfbridgeListEvent setAnsweredTime(@Nullable Duration answeredTime) {
        this.answeredTime = answeredTime;
        return this;
    }
}
