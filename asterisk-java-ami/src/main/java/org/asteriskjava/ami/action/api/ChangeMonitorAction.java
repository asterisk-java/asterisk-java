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
import org.asteriskjava.core.annotation.Since;

/**
 * Change monitoring filename of a channel.
 * <p>
 * This action may be used to change the file started by a previous 'Monitor' action.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/ChangeMonitor/">ChangeMonitor</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(DefaultActionResponse.class)
public class ChangeMonitorAction extends AbstractManagerAction {
    private String channel;
    private String file;

    @Override
    public String getAction() {
        return "ChangeMonitor";
    }

    @Override
    public ChangeMonitorAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Used to specify the channel to record.
     */
    public ChangeMonitorAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getFile() {
        return file;
    }

    /**
     * Is the new name of the file created in the monitor spool directory.
     */
    public ChangeMonitorAction setFile(String file) {
        this.file = file;
        return this;
    }
}
