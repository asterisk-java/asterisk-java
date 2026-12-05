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
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;

/**
 * Sets an agent as no longer logged in.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/AgentLogoff/">AgentLogoff</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/AgentLogoff/">AgentLogoff</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/AgentLogoff/">AgentLogoff</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/AgentLogoff/">AgentLogoff</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class AgentLogoffAction extends AbstractManagerAction {
    private String agent;
    private Boolean soft;

    @Override
    public String getAction() {
        return "AgentLogoff";
    }

    @Override
    public AgentLogoffAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getAgent() {
        return agent;
    }

    /**
     * Agent ID of the agent to log off.
     */
    public AgentLogoffAction setAgent(String agent) {
        this.agent = agent;
        return this;
    }

    public Boolean getSoft() {
        return soft;
    }

    /**
     * Set to true to not hangup existing calls.
     */
    public AgentLogoffAction setSoft(Boolean soft) {
        this.soft = soft;
        return this;
    }
}
