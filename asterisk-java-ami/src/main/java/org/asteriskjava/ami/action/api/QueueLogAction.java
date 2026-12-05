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
 * Adds custom entry in queue_log.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueLog/">QueueLog</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueLog/">QueueLog</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueLog/">QueueLog</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueLog/">QueueLog</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class QueueLogAction extends AbstractManagerAction {
    private String queue;
    private String event;
    @AsteriskName("Uniqueid")
    private String uniqueId;
    @AsteriskName("Interface")
    private String iface;
    private String message;

    @Override
    public String getAction() {
        return "QueueLog";
    }

    @Override
    public QueueLogAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getQueue() {
        return queue;
    }

    public QueueLogAction setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getEvent() {
        return event;
    }

    public QueueLogAction setEvent(String event) {
        this.event = event;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public QueueLogAction setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public String getInterface() {
        return iface;
    }

    public QueueLogAction setInterface(String iface) {
        this.iface = iface;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public QueueLogAction setMessage(String message) {
        this.message = message;
        return this;
    }
}
