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

import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.VoicemailUserDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailUserDetailEvent;
import org.jspecify.annotations.Nullable;

/**
 * Show the status of given voicemail user's info.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/VoicemailUserStatus/">VoicemailUserStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/VoicemailUserStatus/">VoicemailUserStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/VoicemailUserStatus/">VoicemailUserStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/VoicemailUserStatus/">VoicemailUserStatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@GeneratedEvents({
        @GeneratedEvents.Event(VoicemailUserDetailEvent.class),
        @GeneratedEvents.Event(value = VoicemailUserDetailCompleteEvent.class, complete = true)
})
public class VoicemailUserStatusAction extends AbstractManagerAction<EventListActionResponse> {
    private @Nullable String context;
    private @Nullable String mailbox;

    @Override
    public String getAction() {
        return "VoicemailUserStatus";
    }

    @Override
    public VoicemailUserStatusAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * The context you want to check.
     */
    public VoicemailUserStatusAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getMailbox() {
        return mailbox;
    }

    /**
     * The mailbox you want to check.
     */
    public VoicemailUserStatusAction setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }
}
