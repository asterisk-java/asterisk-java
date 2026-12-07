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
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Raised when a MeetMe user has started talking.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/MeetmeTalkRequest/">MeetmeTalkRequest</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/MeetmeTalkRequest/">MeetmeTalkRequest</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/MeetmeTalkRequest/">MeetmeTalkRequest</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/MeetmeTalkRequest/">MeetmeTalkRequest</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("MeetmeTalkRequest")
public class MeetMeTalkRequestEvent extends AbstractChannelEvent {
    @AsteriskName("Meetme")
    private @Nullable String meetMe;
    private @Nullable Integer user;
    @AsteriskDuration
    private @Nullable Duration duration;
    private @Nullable Boolean status;

    /**
     * The identifier for the MeetMe conference.
     */
    public @Nullable String getMeetMe() {
        return meetMe;
    }

    public MeetMeTalkRequestEvent setMeetMe(@Nullable String meetMe) {
        this.meetMe = meetMe;
        return this;
    }

    /**
     * The identifier of the MeetMe user who joined.
     */
    public @Nullable Integer getUser() {
        return user;
    }

    public MeetMeTalkRequestEvent setUser(@Nullable Integer user) {
        this.user = user;
        return this;
    }

    /**
     * The length of time in seconds that the Meetme user has been in the conference at the time of this event.
     */
    public @Nullable Duration getDuration() {
        return duration;
    }

    public MeetMeTalkRequestEvent setDuration(@Nullable Duration duration) {
        this.duration = duration;
        return this;
    }

    public @Nullable Boolean getStatus() {
        return status;
    }

    public MeetMeTalkRequestEvent setStatus(@Nullable Boolean status) {
        this.status = status;
        return this;
    }
}
