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
 * Sets a channel variable or function value.
 * <p>
 * This command can be used to set the value of channel variables or dialplan functions.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Setvar/">Setvar</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Setvar/">Setvar</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Setvar/">Setvar</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Setvar/">Setvar</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class SetVarAction extends AbstractManagerAction {
    private String channel;
    private String variable;
    private String value;

    @Override
    public String getAction() {
        return "Setvar";
    }

    @Override
    public SetVarAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel to set variable for.
     */
    public SetVarAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getVariable() {
        return variable;
    }

    /**
     * Variable name, function or expression.
     */
    public SetVarAction setVariable(String variable) {
        this.variable = variable;
        return this;
    }

    public String getValue() {
        return value;
    }

    /**
     * Variable or function value.
     */
    public SetVarAction setValue(String value) {
        this.value = value;
        return this;
    }
}
