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
import org.asteriskjava.ami.action.api.response.MixMonitorActionResponse;

/**
 * Record a call and mix the audio during the recording. Use of StopMixMonitor is required to guarantee the audio file
 * is available for processing during dialplan execution.
 * <p>
 * This action records the audio on the current channel to the specified file.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/MixMonitor/">MixMonitor</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/MixMonitor/">MixMonitor</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/MixMonitor/">MixMonitor</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/MixMonitor/">MixMonitor</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(MixMonitorActionResponse.class)
public class MixMonitorAction extends AbstractManagerAction {
    private String channel;
    private String file;
    private String options;
    private String command;

    @Override
    public String getAction() {
        return "MixMonitor";
    }

    @Override
    public MixMonitorAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Used to specify the channel to record.
     */
    public MixMonitorAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getFile() {
        return file;
    }

    /**
     * Is the name of the file created in the monitor spool directory.
     */
    public MixMonitorAction setFile(String file) {
        this.file = file;
        return this;
    }

    public String getOptions() {
        return options;
    }

    /**
     * Options that apply to the MixMonitor in the same way as they would apply if invoked from the MixMonitor
     * application.
     */
    public MixMonitorAction setOptions(String options) {
        this.options = options;
        return this;
    }

    public String getCommand() {
        return command;
    }

    /**
     * Will be executed when the recording is over.
     */
    public MixMonitorAction setCommand(String command) {
        this.command = command;
        return this;
    }
}
