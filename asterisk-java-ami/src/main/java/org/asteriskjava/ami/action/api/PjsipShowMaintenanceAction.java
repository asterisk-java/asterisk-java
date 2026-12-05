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
import org.asteriskjava.ami.action.api.response.event.PjsipMaintenanceStatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PjsipMaintenanceStatusEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * Show maintenance mode status for PJSIP endpoints.
 * <p>
 * Emits one PJSIPMaintenanceStatus event per result, followed by a PJSIPMaintenanceStatusComplete event.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPShowMaintenance/">PJSIPShowMaintenance</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPShowMaintenance/">PJSIPShowMaintenance</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPShowMaintenance/">PJSIPShowMaintenance</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPShowMaintenance/">PJSIPShowMaintenance</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.20.0", "22.10.0", "23.4.0", "24.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "PJSIPMaintenanceStatus", value = PjsipMaintenanceStatusEvent.class),
        @GeneratedEvents.Event(name = "PJSIPMaintenanceStatusComplete", value = PjsipMaintenanceStatusCompleteEvent.class, complete = true)
})
public class PjsipShowMaintenanceAction extends AbstractManagerAction {
    private String endpoint;

    @Override
    public String getAction() {
        return "PJSIPShowMaintenance";
    }

    @Override
    public PjsipShowMaintenanceAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    /**
     * If specified, show the status for this endpoint only.
     */
    public PjsipShowMaintenanceAction setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
}
