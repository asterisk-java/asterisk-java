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
 * Add an AGI command to execute by Async AGI.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/AGI/">AGI</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/AGI/">AGI</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/AGI/">AGI</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/AGI/">AGI</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class AgiAction extends AbstractManagerAction {
    private String channel;
    private String command;
    @AsteriskName("CommandID")
    private String commandId;

    @Override
    public String getAction() {
        return "AGI";
    }

    @Override
    public AgiAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel that is currently in Async AGI.
     */
    public AgiAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getCommand() {
        return command;
    }

    /**
     * Application to execute.
     */
    public AgiAction setCommand(String command) {
        this.command = command;
        return this;
    }

    public String getCommandId() {
        return commandId;
    }

    /**
     * This will be sent back in CommandID header of AsyncAGI exec event notification.
     */
    public AgiAction setCommandId(String commandId) {
        this.commandId = commandId;
        return this;
    }
}
