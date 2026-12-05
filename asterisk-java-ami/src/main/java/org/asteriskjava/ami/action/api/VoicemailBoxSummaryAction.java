/*
 * Copyright 2004-2023 Asterisk Java contributors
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

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.VoicemailBoxDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailBoxDetailEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * Show the mailbox contents of given voicemail user.
 * <p>
 * Retrieves the contents of the given voicemail user's mailbox.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/VoicemailBoxSummary/">VoicemailBoxSummary</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/VoicemailBoxSummary/">VoicemailBoxSummary</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/VoicemailBoxSummary/">VoicemailBoxSummary</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/VoicemailBoxSummary/">VoicemailBoxSummary</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "VoicemailBoxDetail", value = VoicemailBoxDetailEvent.class),
        @GeneratedEvents.Event(name = "VoicemailBoxDetailComplete", value = VoicemailBoxDetailCompleteEvent.class, complete = true)
})
public class VoicemailBoxSummaryAction extends AbstractManagerAction {
    private String context;
    private String mailbox;

    @Override
    public String getAction() {
        return "VoicemailBoxSummary";
    }

    @Override
    public VoicemailBoxSummaryAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getContext() {
        return context;
    }

    /**
     * The context you want to check.
     */
    public VoicemailBoxSummaryAction setContext(String context) {
        this.context = context;
        return this;
    }

    public String getMailbox() {
        return mailbox;
    }

    /**
     * The mailbox you want to check.
     */
    public VoicemailBoxSummaryAction setMailbox(String mailbox) {
        this.mailbox = mailbox;
        return this;
    }
}
