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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Unmute a Meetme user.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/MeetmeUnmute/">MeetmeUnmute</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/MeetmeUnmute/">MeetmeUnmute</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/MeetmeUnmute/">MeetmeUnmute</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/MeetmeUnmute/">MeetmeUnmute</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class MeetMeUnmuteAction extends AbstractManagerAction<DefaultActionResponse> {
    @AsteriskName("Meetme")
    private @Nullable String meetMe;
    @AsteriskName("Usernum")
    private @Nullable Integer userNumber;

    @Override
    public String getAction() {
        return "MeetmeUnmute";
    }

    @Override
    public MeetMeUnmuteAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getMeetMe() {
        return meetMe;
    }

    public MeetMeUnmuteAction setMeetMe(@Nullable String meetMe) {
        this.meetMe = meetMe;
        return this;
    }

    public @Nullable Integer getUserNumber() {
        return userNumber;
    }

    public MeetMeUnmuteAction setUserNumber(@Nullable Integer userNumber) {
        this.userNumber = userNumber;
        return this;
    }
}
