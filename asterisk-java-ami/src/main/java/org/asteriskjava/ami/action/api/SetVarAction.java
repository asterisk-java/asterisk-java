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
import org.jspecify.annotations.Nullable;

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
 * @author Stefan Reuter
 * @author Faisal Hameed
 * @since 4.0.0
 */
public class SetVarAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable String variable;
    private @Nullable String value;

    @Override
    public String getAction() {
        return "Setvar";
    }

    @Override
    public SetVarAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel to set variable for.
     */
    public SetVarAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getVariable() {
        return variable;
    }

    /**
     * Variable name, function or expression.
     */
    public SetVarAction setVariable(@Nullable String variable) {
        this.variable = variable;
        return this;
    }

    public @Nullable String getValue() {
        return value;
    }

    /**
     * Variable or function value.
     */
    public SetVarAction setValue(@Nullable String value) {
        this.value = value;
        return this;
    }
}
