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
import org.asteriskjava.core.annotation.Since;

/**
 * Change priority of a caller on queue.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueChangePriorityCaller/">QueueChangePriorityCaller</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueChangePriorityCaller/">QueueChangePriorityCaller</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueChangePriorityCaller/">QueueChangePriorityCaller</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueChangePriorityCaller/">QueueChangePriorityCaller</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class QueueChangePriorityCallerAction extends AbstractManagerAction {
    private String queue;
    private String caller;
    private Integer priority;
    @Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
    private Boolean immediate;

    @Override
    public String getAction() {
        return "QueueChangePriorityCaller";
    }

    @Override
    public QueueChangePriorityCallerAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getQueue() {
        return queue;
    }

    /**
     * The name of the queue to take action on.
     */
    public QueueChangePriorityCallerAction setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getCaller() {
        return caller;
    }

    /**
     * The caller (channel) to change priority on queue.
     */
    public QueueChangePriorityCallerAction setCaller(String caller) {
        this.caller = caller;
        return this;
    }

    public Integer getPriority() {
        return priority;
    }

    /**
     * Priority value for change for caller on queue.
     */
    public QueueChangePriorityCallerAction setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public Boolean getImmediate() {
        return immediate;
    }

    /**
     * When set to yes will cause the priority change to be reflected immediately, causing the channel to change
     * position within the queue.
     */
    public QueueChangePriorityCallerAction setImmediate(Boolean immediate) {
        this.immediate = immediate;
        return this;
    }
}
