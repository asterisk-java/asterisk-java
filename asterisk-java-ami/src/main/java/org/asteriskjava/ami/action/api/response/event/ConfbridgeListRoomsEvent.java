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

import org.asteriskjava.ami.action.api.ConfbridgeListRoomsAction;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * Event {@code ConfbridgeListRooms}, sent in response to {@link ConfbridgeListRoomsAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Robert Sutton
 * @since 4.0.0
 */
public class ConfbridgeListRoomsEvent extends ManagerEvent {
    private String conference;
    private Integer parties;
    private Integer marked;
    private Boolean locked;
    private Boolean muted;

    /**
     * The name of the Confbridge conference.
     */
    public String getConference() {
        return conference;
    }

    public ConfbridgeListRoomsEvent setConference(String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * Number of users in the conference.
     */
    public Integer getParties() {
        return parties;
    }

    public ConfbridgeListRoomsEvent setParties(Integer parties) {
        this.parties = parties;
        return this;
    }

    /**
     * Number of marked users in the conference.
     */
    public Integer getMarked() {
        return marked;
    }

    public ConfbridgeListRoomsEvent setMarked(Integer marked) {
        this.marked = marked;
        return this;
    }

    /**
     * Is the conference locked?
     */
    public Boolean getLocked() {
        return locked;
    }

    public ConfbridgeListRoomsEvent setLocked(Boolean locked) {
        this.locked = locked;
        return this;
    }

    /**
     * Is the conference muted?
     */
    public Boolean getMuted() {
        return muted;
    }

    public ConfbridgeListRoomsEvent setMuted(Boolean muted) {
        this.muted = muted;
        return this;
    }
}
