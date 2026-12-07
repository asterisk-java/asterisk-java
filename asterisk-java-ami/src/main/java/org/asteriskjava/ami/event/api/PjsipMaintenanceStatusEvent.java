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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.action.api.PjsipShowMaintenanceAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Reports the maintenance mode state of a PJSIP endpoint.
 * <p>
 * Emitted when an endpoint enters or leaves maintenance mode, and as a list entry in response to PJSIPShowMaintenance.
 * <p>
 * Asterisk also sends it in the event list of {@link PjsipShowMaintenanceAction}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/PJSIPMaintenanceStatus/">PJSIPMaintenanceStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/PJSIPMaintenanceStatus/">PJSIPMaintenanceStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/PJSIPMaintenanceStatus/">PJSIPMaintenanceStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/PJSIPMaintenanceStatus/">PJSIPMaintenanceStatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.20.0", "22.10.0", "23.4.0", "24.0.0"})
@AsteriskName("PJSIPMaintenanceStatus")
public class PjsipMaintenanceStatusEvent extends ManagerEvent {
    private @Nullable String endpoint;
    private @Nullable MaintenanceStatus status;

    public enum MaintenanceStatus {
        @AsteriskName("enabled")
        ENABLED,
        @AsteriskName("disabled")
        DISABLED,
        UNKNOWN,
    }

    /**
     * The PJSIP endpoint name.
     */
    public @Nullable String getEndpoint() {
        return endpoint;
    }

    public PjsipMaintenanceStatusEvent setEndpoint(@Nullable String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Current maintenance state.
     */
    public @Nullable MaintenanceStatus getStatus() {
        return status;
    }

    public PjsipMaintenanceStatusEvent setStatus(@Nullable MaintenanceStatus status) {
        this.status = status;
        return this;
    }
}
