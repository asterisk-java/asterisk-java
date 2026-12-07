/*
 * Copyright 2004-2026 Asterisk Java contributors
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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskBoolean;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

import static org.asteriskjava.ami.databind.utils.BooleanFormat.ON_OFF;

/**
 * Enable or disable maintenance mode for a PJSIP endpoint.
 * <p>
 * Enables or disables maintenance mode for the specified PJSIP endpoint. While in maintenance mode, new inbound
 * out-of-dialog requests are rejected with 503 Service Unavailable (except SUBSCRIBE/REGISTER with Expires: 0), and
 * outbound originations via Dial() or ARI are refused before any SIP session or channel is created. In-progress dialogs
 * are unaffected.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPSetMaintenance/">PJSIPSetMaintenance</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPSetMaintenance/">PJSIPSetMaintenance</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPSetMaintenance/">PJSIPSetMaintenance</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPSetMaintenance/">PJSIPSetMaintenance</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.20.0", "22.10.0", "23.4.0", "24.0.0"})
public class PjsipSetMaintenanceAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String endpoint;
    @AsteriskBoolean(ON_OFF)
    private @Nullable Boolean state;

    @Override
    public String getAction() {
        return "PJSIPSetMaintenance";
    }

    @Override
    public PjsipSetMaintenanceAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getEndpoint() {
        return endpoint;
    }

    /**
     * The PJSIP endpoint name, or all to toggle maintenance mode for every configured endpoint.
     */
    public PjsipSetMaintenanceAction setEndpoint(@Nullable String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public @Nullable Boolean getState() {
        return state;
    }

    /**
     * Desired maintenance state.
     */
    public PjsipSetMaintenanceAction setState(@Nullable Boolean state) {
        this.state = state;
        return this;
    }
}
