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
import org.asteriskjava.ami.action.api.response.SkinnyShowDeviceActionResponse;
import org.asteriskjava.core.annotation.Since;

/**
 * Show SKINNY device (text format).
 * <p>
 * Show one SKINNY device with details on current status.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SKINNYshowdevice/">SKINNYshowdevice</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(SkinnyShowDeviceActionResponse.class)
public class SkinnyShowDeviceAction extends AbstractManagerAction {
    private String device;

    @Override
    public String getAction() {
        return "SKINNYshowdevice";
    }

    @Override
    public SkinnyShowDeviceAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getDevice() {
        return device;
    }

    /**
     * The device name you want to check.
     */
    public SkinnyShowDeviceAction setDevice(String device) {
        this.device = device;
        return this;
    }
}
