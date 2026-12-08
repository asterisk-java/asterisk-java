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
 * Raised when an Agent has logged off.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AgentLogoff/">AgentLogoff</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AgentLogoff/">AgentLogoff</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AgentLogoff/">AgentLogoff</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AgentLogoff/">AgentLogoff</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class AgentLogoffEvent extends AbstractChannelEvent {
    private @Nullable String agent;
    @AsteriskName("Logintime")
    @AsteriskDuration
    private @Nullable Duration loginTime;

    /**
     * Agent ID of the agent.
     */
    public @Nullable String getAgent() {
        return agent;
    }

    public AgentLogoffEvent setAgent(@Nullable String agent) {
        this.agent = agent;
        return this;
    }

    /**
     * The number of seconds the agent was logged in.
     */
    public @Nullable Duration getLoginTime() {
        return loginTime;
    }

    public AgentLogoffEvent setLoginTime(@Nullable Duration loginTime) {
        this.loginTime = loginTime;
        return this;
    }
}
