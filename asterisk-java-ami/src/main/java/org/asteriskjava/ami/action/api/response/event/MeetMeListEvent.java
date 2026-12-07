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

import org.asteriskjava.ami.action.api.MeetMeListAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code MeetmeList}, sent in response to {@link MeetMeListAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("MeetmeList")
public class MeetMeListEvent extends ManagerEvent {
    private @Nullable String conference;
    private @Nullable Integer userNumber;
    @AsteriskName("CallerIDNum")
    private @Nullable String callerIdNum;
    @AsteriskName("CallerIDName")
    private @Nullable String callerIdName;
    private @Nullable String connectedLineNum;
    private @Nullable String connectedLineName;
    private @Nullable String channel;
    private @Nullable Boolean admin;
    private @Nullable String role;
    private @Nullable Boolean markedUser;
    private @Nullable String muted;
    private @Nullable String talking;

    /**
     * Conference ID.
     */
    public @Nullable String getConference() {
        return conference;
    }

    public MeetMeListEvent setConference(@Nullable String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * User ID.
     */
    public @Nullable Integer getUserNumber() {
        return userNumber;
    }

    public MeetMeListEvent setUserNumber(@Nullable Integer userNumber) {
        this.userNumber = userNumber;
        return this;
    }

    /**
     * Caller ID number.
     */
    public @Nullable String getCallerIdNum() {
        return callerIdNum;
    }

    public MeetMeListEvent setCallerIdNum(@Nullable String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    /**
     * Caller ID name.
     */
    public @Nullable String getCallerIdName() {
        return callerIdName;
    }

    public MeetMeListEvent setCallerIdName(@Nullable String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    /**
     * Connected Line number.
     */
    public @Nullable String getConnectedLineNum() {
        return connectedLineNum;
    }

    public MeetMeListEvent setConnectedLineNum(@Nullable String connectedLineNum) {
        this.connectedLineNum = connectedLineNum;
        return this;
    }

    /**
     * Connected Line name.
     */
    public @Nullable String getConnectedLineName() {
        return connectedLineName;
    }

    public MeetMeListEvent setConnectedLineName(@Nullable String connectedLineName) {
        this.connectedLineName = connectedLineName;
        return this;
    }

    /**
     * Channel name.
     */
    public @Nullable String getChannel() {
        return channel;
    }

    public MeetMeListEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * Whether or not the user is an admin.
     */
    public @Nullable Boolean getAdmin() {
        return admin;
    }

    public MeetMeListEvent setAdmin(@Nullable Boolean admin) {
        this.admin = admin;
        return this;
    }

    /**
     * User role.
     */
    public @Nullable String getRole() {
        return role;
    }

    public MeetMeListEvent setRole(@Nullable String role) {
        this.role = role;
        return this;
    }

    /**
     * Whether or not the user is a marked user.
     */
    public @Nullable Boolean getMarkedUser() {
        return markedUser;
    }

    public MeetMeListEvent setMarkedUser(@Nullable Boolean markedUser) {
        this.markedUser = markedUser;
        return this;
    }

    /**
     * Whether or not the user is currently muted.
     */
    public @Nullable String getMuted() {
        return muted;
    }

    public MeetMeListEvent setMuted(@Nullable String muted) {
        this.muted = muted;
        return this;
    }

    /**
     * Whether or not the user is currently talking.
     */
    public @Nullable String getTalking() {
        return talking;
    }

    public MeetMeListEvent setTalking(@Nullable String talking) {
        this.talking = talking;
        return this;
    }
}
