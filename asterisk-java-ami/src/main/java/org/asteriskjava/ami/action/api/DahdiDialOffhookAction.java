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
import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Dial over DAHDI channel while offhook.
 * <p>
 * Generate DTMF control frames to the bridged peer.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/DAHDIDialOffhook/">DAHDIDialOffhook</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/DAHDIDialOffhook/">DAHDIDialOffhook</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/DAHDIDialOffhook/">DAHDIDialOffhook</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/DAHDIDialOffhook/">DAHDIDialOffhook</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class DahdiDialOffhookAction extends AbstractManagerAction {
    @AsteriskName("DAHDIChannel")
    private Integer dahdiChannel;
    private String number;

    @Override
    public String getAction() {
        return "DAHDIDialOffhook";
    }

    @Override
    public DahdiDialOffhookAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public Integer getDahdiChannel() {
        return dahdiChannel;
    }

    /**
     * DAHDI channel number to dial digits.
     */
    public DahdiDialOffhookAction setDahdiChannel(Integer dahdiChannel) {
        this.dahdiChannel = dahdiChannel;
        return this;
    }

    public String getNumber() {
        return number;
    }

    /**
     * Digits to dial.
     */
    public DahdiDialOffhookAction setNumber(String number) {
        this.number = number;
        return this;
    }
}
