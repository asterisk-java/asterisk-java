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
import org.asteriskjava.ami.action.api.response.event.AorDetailEvent;
import org.asteriskjava.ami.action.api.response.event.AuthDetailEvent;
import org.asteriskjava.ami.action.api.response.event.ContactStatusDetailEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointDetailEvent;
import org.asteriskjava.ami.action.api.response.event.IdentifyDetailEvent;
import org.asteriskjava.ami.action.api.response.event.TransportDetailEvent;

/**
 * Detail listing of an endpoint and its objects.
 * <p>
 * Provides a detailed listing of options for a given endpoint. Events are issued showing the configuration and status
 * of the endpoint and associated objects. These events include EndpointDetail, AorDetail, AuthDetail, TransportDetail,
 * and IdentifyDetail. Some events may be listed multiple times if multiple objects are associated (for instance AoRs).
 * Once all detail events have been raised a final EndpointDetailComplete event is issued.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPShowEndpoint/">PJSIPShowEndpoint</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPShowEndpoint/">PJSIPShowEndpoint</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPShowEndpoint/">PJSIPShowEndpoint</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPShowEndpoint/">PJSIPShowEndpoint</a></li>
 * </ul>
 *
 * @author Steve Sether
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "EndpointDetail", value = EndpointDetailEvent.class),
        @GeneratedEvents.Event(name = "AorDetail", value = AorDetailEvent.class),
        @GeneratedEvents.Event(name = "AuthDetail", value = AuthDetailEvent.class),
        @GeneratedEvents.Event(name = "TransportDetail", value = TransportDetailEvent.class),
        @GeneratedEvents.Event(name = "IdentifyDetail", value = IdentifyDetailEvent.class),
        @GeneratedEvents.Event(name = "ContactStatusDetail", value = ContactStatusDetailEvent.class),
        @GeneratedEvents.Event(name = "EndpointDetailComplete", value = EndpointDetailCompleteEvent.class, complete = true)
})
public class PjsipShowEndpointAction extends AbstractManagerAction {
    private String endpoint;

    @Override
    public String getAction() {
        return "PJSIPShowEndpoint";
    }

    @Override
    public PjsipShowEndpointAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    /**
     * The endpoint to list.
     */
    public PjsipShowEndpointAction setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
}
