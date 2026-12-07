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

import org.asteriskjava.ami.action.api.MeetMeListRoomsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code MeetmeListRooms}, sent in response to {@link MeetMeListRoomsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("MeetmeListRooms")
public class MeetMeListRoomsEvent extends ManagerEvent {
    private @Nullable String conference;
    private @Nullable Integer parties;
    private @Nullable String marked;
    @AsteriskDuration
    private @Nullable Duration activity;
    private @Nullable String creation;
    private @Nullable Boolean locked;

    /**
     * Conference ID.
     */
    public @Nullable String getConference() {
        return conference;
    }

    public MeetMeListRoomsEvent setConference(@Nullable String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * Number of parties in the conference.
     */
    public @Nullable Integer getParties() {
        return parties;
    }

    public MeetMeListRoomsEvent setParties(@Nullable Integer parties) {
        this.parties = parties;
        return this;
    }

    /**
     * Number of marked users in the conference.
     */
    public @Nullable String getMarked() {
        return marked;
    }

    public MeetMeListRoomsEvent setMarked(@Nullable String marked) {
        this.marked = marked;
        return this;
    }

    /**
     * Total duration of conference in HH:MM:SS format.
     */
    public @Nullable Duration getActivity() {
        return activity;
    }

    public MeetMeListRoomsEvent setActivity(@Nullable Duration activity) {
        this.activity = activity;
        return this;
    }

    /**
     * How the conference was created: "Dynamic" or "Static".
     */
    public @Nullable String getCreation() {
        return creation;
    }

    public MeetMeListRoomsEvent setCreation(@Nullable String creation) {
        this.creation = creation;
        return this;
    }

    /**
     * Whether or not the conference is locked.
     */
    public @Nullable Boolean getLocked() {
        return locked;
    }

    public MeetMeListRoomsEvent setLocked(@Nullable Boolean locked) {
        this.locked = locked;
        return this;
    }
}
