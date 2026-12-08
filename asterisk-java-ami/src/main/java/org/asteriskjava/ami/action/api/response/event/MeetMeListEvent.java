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

/**
 * Event {@code MeetmeList}, sent in response to {@link MeetMeListAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("MeetmeList")
public class MeetMeListEvent extends ManagerEvent {
    private String conference;
    private Integer userNumber;
    @AsteriskName("CallerIDNum")
    private String callerIdNum;
    @AsteriskName("CallerIDName")
    private String callerIdName;
    private String connectedLineNum;
    private String connectedLineName;
    private String channel;
    private Boolean admin;
    private String role;
    private Boolean markedUser;
    private String muted;
    private String talking;

    /**
     * Conference ID.
     */
    public String getConference() {
        return conference;
    }

    public MeetMeListEvent setConference(String conference) {
        this.conference = conference;
        return this;
    }

    /**
     * User ID.
     */
    public Integer getUserNumber() {
        return userNumber;
    }

    public MeetMeListEvent setUserNumber(Integer userNumber) {
        this.userNumber = userNumber;
        return this;
    }

    /**
     * Caller ID number.
     */
    public String getCallerIdNum() {
        return callerIdNum;
    }

    public MeetMeListEvent setCallerIdNum(String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    /**
     * Caller ID name.
     */
    public String getCallerIdName() {
        return callerIdName;
    }

    public MeetMeListEvent setCallerIdName(String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    /**
     * Connected Line number.
     */
    public String getConnectedLineNum() {
        return connectedLineNum;
    }

    public MeetMeListEvent setConnectedLineNum(String connectedLineNum) {
        this.connectedLineNum = connectedLineNum;
        return this;
    }

    /**
     * Connected Line name.
     */
    public String getConnectedLineName() {
        return connectedLineName;
    }

    public MeetMeListEvent setConnectedLineName(String connectedLineName) {
        this.connectedLineName = connectedLineName;
        return this;
    }

    /**
     * Channel name.
     */
    public String getChannel() {
        return channel;
    }

    public MeetMeListEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * Whether or not the user is an admin.
     */
    public Boolean getAdmin() {
        return admin;
    }

    public MeetMeListEvent setAdmin(Boolean admin) {
        this.admin = admin;
        return this;
    }

    /**
     * User role.
     */
    public String getRole() {
        return role;
    }

    public MeetMeListEvent setRole(String role) {
        this.role = role;
        return this;
    }

    /**
     * Whether or not the user is a marked user.
     */
    public Boolean getMarkedUser() {
        return markedUser;
    }

    public MeetMeListEvent setMarkedUser(Boolean markedUser) {
        this.markedUser = markedUser;
        return this;
    }

    /**
     * Whether or not the user is currently muted.
     */
    public String getMuted() {
        return muted;
    }

    public MeetMeListEvent setMuted(String muted) {
        this.muted = muted;
        return this;
    }

    /**
     * Whether or not the user is currently talking.
     */
    public String getTalking() {
        return talking;
    }

    public MeetMeListEvent setTalking(String talking) {
        this.talking = talking;
        return this;
    }
}
