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

/**
 * Unregister an outbound registration.
 * <p>
 * Unregisters the specified (or all) outbound registration(s) and stops future registration attempts. Call
 * PJSIPRegister to start registration and schedule re-registrations according to configuration.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPUnregister/">PJSIPUnregister</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPUnregister/">PJSIPUnregister</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPUnregister/">PJSIPUnregister</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPUnregister/">PJSIPUnregister</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class PjsipUnregisterAction extends AbstractManagerAction {
    private String registration;

    @Override
    public String getAction() {
        return "PJSIPUnregister";
    }

    @Override
    public PjsipUnregisterAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getRegistration() {
        return registration;
    }

    /**
     * The outbound registration to unregister or '*all' to unregister them all.
     */
    public PjsipUnregisterAction setRegistration(String registration) {
        this.registration = registration;
        return this;
    }
}
