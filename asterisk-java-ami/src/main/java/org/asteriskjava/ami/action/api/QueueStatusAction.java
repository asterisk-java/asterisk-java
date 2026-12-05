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
import org.asteriskjava.ami.action.api.response.event.QueueEntryEvent;
import org.asteriskjava.ami.action.api.response.event.QueueMemberEvent;
import org.asteriskjava.ami.action.api.response.event.QueueParamsEvent;
import org.asteriskjava.ami.action.api.response.event.QueueStatusCompleteEvent;

/**
 * Show queue status.
 * <p>
 * Check the status of one or more queues.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueStatus/">QueueStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueStatus/">QueueStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueStatus/">QueueStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueStatus/">QueueStatus</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "QueueParams", value = QueueParamsEvent.class),
        @GeneratedEvents.Event(name = "QueueMember", value = QueueMemberEvent.class),
        @GeneratedEvents.Event(name = "QueueEntry", value = QueueEntryEvent.class),
        @GeneratedEvents.Event(name = "QueueStatusComplete", value = QueueStatusCompleteEvent.class, complete = true)
})
public class QueueStatusAction extends AbstractManagerAction {
    private String queue;
    private String member;

    @Override
    public String getAction() {
        return "QueueStatus";
    }

    @Override
    public QueueStatusAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getQueue() {
        return queue;
    }

    /**
     * Limit the response to the status of the specified queue.
     */
    public QueueStatusAction setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getMember() {
        return member;
    }

    /**
     * Limit the response to the status of the specified member.
     */
    public QueueStatusAction setMember(String member) {
        this.member = member;
        return this;
    }
}
