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
 * Set the penalty for a queue member.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueuePenalty/">QueuePenalty</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueuePenalty/">QueuePenalty</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueuePenalty/">QueuePenalty</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueuePenalty/">QueuePenalty</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class QueuePenaltyAction extends AbstractManagerAction<DefaultActionResponse> {
    @AsteriskName("Interface")
    private @Nullable String iface;
    private @Nullable Integer penalty;
    private @Nullable String queue;

    @Override
    public String getAction() {
        return "QueuePenalty";
    }

    @Override
    public QueuePenaltyAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getInterface() {
        return iface;
    }

    /**
     * The interface (tech/name) of the member whose penalty to change.
     */
    public QueuePenaltyAction setInterface(@Nullable String iface) {
        this.iface = iface;
        return this;
    }

    public @Nullable Integer getPenalty() {
        return penalty;
    }

    /**
     * The new penalty (number) for the member.
     */
    public QueuePenaltyAction setPenalty(@Nullable Integer penalty) {
        this.penalty = penalty;
        return this;
    }

    public @Nullable String getQueue() {
        return queue;
    }

    /**
     * If specified, only set the penalty for the member of this queue.
     */
    public QueuePenaltyAction setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }
}
