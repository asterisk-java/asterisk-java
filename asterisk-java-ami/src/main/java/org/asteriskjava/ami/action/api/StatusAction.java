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
import org.asteriskjava.ami.action.api.response.event.StatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.StatusEvent;
import org.asteriskjava.ami.databind.annotation.AsteriskConverter;
import org.asteriskjava.ami.databind.converter.CommaConverter;

import java.util.List;

/**
 * List channel status.
 * <p>
 * Will return the status information of each channel along with the value for the specified channel variables.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Status/">Status</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Status/">Status</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Status/">Status</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Status/">Status</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "Status", value = StatusEvent.class),
        @GeneratedEvents.Event(name = "StatusComplete", value = StatusCompleteEvent.class, complete = true)
})
public class StatusAction extends AbstractManagerAction {
    private String channel;
    @AsteriskConverter(CommaConverter.class)
    private List<String> variables;
    private Boolean allVariables;

    @Override
    public String getAction() {
        return "Status";
    }

    @Override
    public StatusAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * The name of the channel to query for status.
     */
    public StatusAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public List<String> getVariables() {
        return variables;
    }

    /**
     * Comma , separated list of variable to include.
     */
    public StatusAction setVariables(List<String> variables) {
        this.variables = variables;
        return this;
    }

    public Boolean getAllVariables() {
        return allVariables;
    }

    /**
     * If set to "true", the Status event will include all channel variables for the requested channel(s).
     */
    public StatusAction setAllVariables(Boolean allVariables) {
        this.allVariables = allVariables;
        return this;
    }
}
