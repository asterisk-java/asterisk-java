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
 * Makes a queue member temporarily unavailable.
 * <p>
 * Pause or unpause a member in a queue.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueuePause/">QueuePause</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueuePause/">QueuePause</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueuePause/">QueuePause</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueuePause/">QueuePause</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Jun Yamashiro
 * @since 1.0.0
 */
public class QueuePauseAction extends AbstractManagerAction<DefaultActionResponse> {
    @AsteriskName("Interface")
    private @Nullable String iface;
    private @Nullable Boolean paused;
    private @Nullable String queue;
    private @Nullable String reason;

    @Override
    public String getAction() {
        return "QueuePause";
    }

    @Override
    public QueuePauseAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getInterface() {
        return iface;
    }

    /**
     * The name of the interface (tech/name) to pause or unpause.
     */
    public QueuePauseAction setInterface(@Nullable String iface) {
        this.iface = iface;
        return this;
    }

    public @Nullable Boolean getPaused() {
        return paused;
    }

    /**
     * Pause or unpause the interface.
     */
    public QueuePauseAction setPaused(@Nullable Boolean paused) {
        this.paused = paused;
        return this;
    }

    public @Nullable String getQueue() {
        return queue;
    }

    /**
     * The name of the queue in which to pause or unpause this member.
     */
    public QueuePauseAction setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    public @Nullable String getReason() {
        return reason;
    }

    /**
     * Text description, returned in the event QueueMemberPause.
     */
    public QueuePauseAction setReason(@Nullable String reason) {
        this.reason = reason;
        return this;
    }
}
