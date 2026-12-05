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
import org.asteriskjava.ami.action.api.response.event.PriShowSpansCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PriShowSpansEvent;

/**
 * Show status of PRI spans.
 * <p>
 * Similar to the CLI command "pri show spans".
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PRIShowSpans/">PRIShowSpans</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PRIShowSpans/">PRIShowSpans</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PRIShowSpans/">PRIShowSpans</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PRIShowSpans/">PRIShowSpans</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "PRIShowSpans", value = PriShowSpansEvent.class),
        @GeneratedEvents.Event(name = "PRIShowSpansComplete", value = PriShowSpansCompleteEvent.class, complete = true)
})
public class PriShowSpansAction extends AbstractManagerAction {
    private Integer span;

    @Override
    public String getAction() {
        return "PRIShowSpans";
    }

    @Override
    public PriShowSpansAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public Integer getSpan() {
        return span;
    }

    /**
     * Specify the specific span to show.
     */
    public PriShowSpansAction setSpan(Integer span) {
        this.span = span;
        return this;
    }
}
