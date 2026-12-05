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
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

import java.time.Duration;

/**
 * Add interface to queue.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueAdd/">QueueAdd</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueAdd/">QueueAdd</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueAdd/">QueueAdd</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueAdd/">QueueAdd</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class QueueAddAction extends AbstractManagerAction {
    private String queue;
    @AsteriskName("Interface")
    private String iface;
    private Integer penalty;
    private Boolean paused;
    @Since({"20.12.0", "22.2.0", "23.0.0", "24.0.0"})
    private String reason;
    private String memberName;
    private String stateInterface;
    @AsteriskName("Wrapuptime")
    @AsteriskDuration
    private Duration wrapupTime;

    @Override
    public String getAction() {
        return "QueueAdd";
    }

    @Override
    public QueueAddAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getQueue() {
        return queue;
    }

    /**
     * Queue's name.
     */
    public QueueAddAction setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getInterface() {
        return iface;
    }

    /**
     * The name of the interface (tech/name) to add to the queue.
     */
    public QueueAddAction setInterface(String iface) {
        this.iface = iface;
        return this;
    }

    public Integer getPenalty() {
        return penalty;
    }

    /**
     * A penalty (number) to apply to this member.
     */
    public QueueAddAction setPenalty(Integer penalty) {
        this.penalty = penalty;
        return this;
    }

    public Boolean getPaused() {
        return paused;
    }

    /**
     * To pause or not the member initially (true/false or 1/0).
     */
    public QueueAddAction setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }

    public String getReason() {
        return reason;
    }

    /**
     * Text description why the member is paused.
     */
    public QueueAddAction setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getMemberName() {
        return memberName;
    }

    /**
     * Text alias for the interface.
     */
    public QueueAddAction setMemberName(String memberName) {
        this.memberName = memberName;
        return this;
    }

    public String getStateInterface() {
        return stateInterface;
    }

    public QueueAddAction setStateInterface(String stateInterface) {
        this.stateInterface = stateInterface;
        return this;
    }

    public Duration getWrapupTime() {
        return wrapupTime;
    }

    /**
     * Time a member waits after a call before it gets another one.
     */
    public QueueAddAction setWrapupTime(Duration wrapupTime) {
        this.wrapupTime = wrapupTime;
        return this;
    }
}
