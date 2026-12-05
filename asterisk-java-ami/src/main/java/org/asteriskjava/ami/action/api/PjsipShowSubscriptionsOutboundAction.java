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
import org.asteriskjava.ami.action.api.response.event.OutboundSubscriptionDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundSubscriptionDetailEvent;

/**
 * Lists outbound subscriptions.
 * <p>
 * Provides a listing of all outbound subscriptions. An event OutboundSubscriptionDetail is issued for each subscription
 * object. Once all detail events are completed an OutboundSubscriptionDetailComplete event is issued.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPShowSubscriptionsOutbound/">PJSIPShowSubscriptionsOutbound</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPShowSubscriptionsOutbound/">PJSIPShowSubscriptionsOutbound</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPShowSubscriptionsOutbound/">PJSIPShowSubscriptionsOutbound</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPShowSubscriptionsOutbound/">PJSIPShowSubscriptionsOutbound</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "OutboundSubscriptionDetail", value = OutboundSubscriptionDetailEvent.class),
        @GeneratedEvents.Event(name = "OutboundSubscriptionDetailComplete", value = OutboundSubscriptionDetailCompleteEvent.class, complete = true)
})
public class PjsipShowSubscriptionsOutboundAction extends AbstractManagerAction {
    @Override
    public String getAction() {
        return "PJSIPShowSubscriptionsOutbound";
    }

    @Override
    public PjsipShowSubscriptionsOutboundAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }
}
