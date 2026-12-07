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

import org.asteriskjava.ami.action.api.AgentsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.AbstractChannelEvent;
import org.jspecify.annotations.Nullable;

import java.time.Instant;

/**
 * Event {@code Agents}, sent in response to {@link AgentsAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class AgentsEvent extends AbstractChannelEvent {
    private @Nullable String agent;
    private @Nullable String name;
    private @Nullable AgentStatus status;
    private @Nullable Instant loggedInTime;
    @AsteriskName("TalkingToChan")
    private @Nullable String talkingToChannel;
    private @Nullable Instant callStarted;

    public enum AgentStatus {
        AGENT_LOGGEDOFF,
        AGENT_IDLE,
        AGENT_ONCALL,
        UNKNOWN,
    }

    /**
     * Agent ID of the agent.
     */
    public @Nullable String getAgent() {
        return agent;
    }

    public AgentsEvent setAgent(@Nullable String agent) {
        this.agent = agent;
        return this;
    }

    /**
     * User friendly name of the agent.
     */
    public @Nullable String getName() {
        return name;
    }

    public AgentsEvent setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    /**
     * Current status of the agent.
     */
    public @Nullable AgentStatus getStatus() {
        return status;
    }

    public AgentsEvent setStatus(@Nullable AgentStatus status) {
        this.status = status;
        return this;
    }

    /**
     * Epoch time when the agent logged in.
     */
    public @Nullable Instant getLoggedInTime() {
        return loggedInTime;
    }

    public AgentsEvent setLoggedInTime(@Nullable Instant loggedInTime) {
        this.loggedInTime = loggedInTime;
        return this;
    }

    /**
     * BRIDGEPEER value on agent channel.
     */
    public @Nullable String getTalkingToChannel() {
        return talkingToChannel;
    }

    public AgentsEvent setTalkingToChannel(@Nullable String talkingToChannel) {
        this.talkingToChannel = talkingToChannel;
        return this;
    }

    /**
     * Epoch time when the agent started talking with the caller.
     */
    public @Nullable Instant getCallStarted() {
        return callStarted;
    }

    public AgentsEvent setCallStarted(@Nullable Instant callStarted) {
        this.callStarted = callStarted;
        return this;
    }
}
