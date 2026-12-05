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
import org.asteriskjava.ami.databind.annotation.AsteriskName;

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
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class QueuePauseAction extends AbstractManagerAction {
    @AsteriskName("Interface")
    private String iface;
    private Boolean paused;
    private String queue;
    private String reason;

    @Override
    public String getAction() {
        return "QueuePause";
    }

    @Override
    public QueuePauseAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getInterface() {
        return iface;
    }

    /**
     * The name of the interface (tech/name) to pause or unpause.
     */
    public QueuePauseAction setInterface(String iface) {
        this.iface = iface;
        return this;
    }

    public Boolean getPaused() {
        return paused;
    }

    /**
     * Pause or unpause the interface.
     */
    public QueuePauseAction setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }

    public String getQueue() {
        return queue;
    }

    /**
     * The name of the queue in which to pause or unpause this member.
     */
    public QueuePauseAction setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getReason() {
        return reason;
    }

    /**
     * Text description, returned in the event QueueMemberPause.
     */
    public QueuePauseAction setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
