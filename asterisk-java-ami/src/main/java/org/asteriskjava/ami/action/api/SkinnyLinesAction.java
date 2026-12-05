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
import org.asteriskjava.ami.action.api.response.event.LineEntryEvent;
import org.asteriskjava.ami.action.api.response.event.LineListCompleteEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * List SKINNY lines (text format).
 * <p>
 * Lists Skinny lines in text format with details on current status. Linelist will follow as separate events, followed
 * by a final event called LinelistComplete.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SKINNYlines/">SKINNYlines</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "LineEntry", value = LineEntryEvent.class),
        @GeneratedEvents.Event(name = "LinelistComplete", value = LineListCompleteEvent.class, complete = true)
})
public class SkinnyLinesAction extends AbstractManagerAction {
    @Override
    public String getAction() {
        return "SKINNYlines";
    }

    @Override
    public SkinnyLinesAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }
}
