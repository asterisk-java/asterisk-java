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
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.FaxSessionEvent;

import static org.asteriskjava.ami.action.annotation.GeneratedEvents.Trigger.SUCCESS;

/**
 * Responds with a detailed description of a single FAX session.
 * <p>
 * Provides details about a specific FAX session. The response will include a common subset of the output from the CLI
 * command 'fax show session &lt;session_number&gt;' for each technology. If the FAX technolgy used by this session does
 * not include a handler for FAXSession, then this action will fail.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/FAXSession/">FAXSession</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/FAXSession/">FAXSession</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/FAXSession/">FAXSession</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/FAXSession/">FAXSession</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
@GeneratedEvents(value = {
        @GeneratedEvents.Event(name = "FAXSession", value = FaxSessionEvent.class, complete = true)
}, trigger = SUCCESS)
public class FaxSessionAction extends AbstractManagerAction {
    private Integer sessionNumber;

    @Override
    public String getAction() {
        return "FAXSession";
    }

    @Override
    public FaxSessionAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public Integer getSessionNumber() {
        return sessionNumber;
    }

    /**
     * The session ID of the fax the user is interested in.
     */
    public FaxSessionAction setSessionNumber(Integer sessionNumber) {
        this.sessionNumber = sessionNumber;
        return this;
    }
}
