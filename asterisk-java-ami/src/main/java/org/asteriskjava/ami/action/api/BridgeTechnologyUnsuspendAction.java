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
 * Unsuspend a bridging technology.
 * <p>
 * Clears a previously suspended bridging technology, which allows subsequently created bridges to use it.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/BridgeTechnologyUnsuspend/">BridgeTechnologyUnsuspend</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/BridgeTechnologyUnsuspend/">BridgeTechnologyUnsuspend</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/BridgeTechnologyUnsuspend/">BridgeTechnologyUnsuspend</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/BridgeTechnologyUnsuspend/">BridgeTechnologyUnsuspend</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class BridgeTechnologyUnsuspendAction extends AbstractManagerAction {
    private String bridgeTechnology;

    @Override
    public String getAction() {
        return "BridgeTechnologyUnsuspend";
    }

    @Override
    public BridgeTechnologyUnsuspendAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getBridgeTechnology() {
        return bridgeTechnology;
    }

    /**
     * The name of the bridging technology to unsuspend.
     */
    public BridgeTechnologyUnsuspendAction setBridgeTechnology(String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }
}
