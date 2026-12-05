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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.PjsipShowMaintenanceAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

/**
 * Event {@code PJSIPMaintenanceStatus}, sent in response to {@link PjsipShowMaintenanceAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.20.0", "22.10.0", "23.4.0", "24.0.0"})
public class PjsipMaintenanceStatusEvent extends ResponseEvent {
    private String endpoint;
    private MaintenanceStatus status;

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
    public String getEndpoint() {
        return endpoint;
    }

    public PjsipMaintenanceStatusEvent setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Current maintenance state.
     */
    public MaintenanceStatus getStatus() {
        return status;
    }

    public PjsipMaintenanceStatusEvent setStatus(MaintenanceStatus status) {
        this.status = status;
        return this;
    }
}
