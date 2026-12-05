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
import org.asteriskjava.ami.action.api.response.ChallengeActionResponse;

/**
 * The {@link ChallengeAction} requests a challenge from the server to use when logging in using challenge/response.
 * Sending this action to the Asterisk server results in a {@link ChallengeActionResponse} being received from the server.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Challenge/">Challenge</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Challenge/">Challenge</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Challenge/">Challenge</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Challenge/">Challenge</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(ChallengeActionResponse.class)
public class ChallengeAction extends AbstractManagerAction {
    private AuthType authType;

    @Override
    public String getAction() {
        return "Challenge";
    }

    @Override
    public ChallengeAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public AuthType getAuthType() {
        return authType;
    }

    public ChallengeAction setAuthType(AuthType authType) {
        this.authType = authType;
        return this;
    }
}
