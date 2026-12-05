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
 * Monitor a channel.
 * <p>
 * This action may be used to record the audio on a specified channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Monitor/">Monitor</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@Since({"20.0.0"})
@ExpectedResponse(DefaultActionResponse.class)
public class MonitorAction extends AbstractManagerAction {
    private String channel;
    private String file;
    private String format;
    private Boolean mix;

    @Override
    public String getAction() {
        return "Monitor";
    }

    @Override
    public MonitorAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Used to specify the channel to record.
     */
    public MonitorAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getFile() {
        return file;
    }

    /**
     * Is the name of the file created in the monitor spool directory.
     */
    public MonitorAction setFile(String file) {
        this.file = file;
        return this;
    }

    public String getFormat() {
        return format;
    }

    /**
     * Is the audio recording format.
     */
    public MonitorAction setFormat(String format) {
        this.format = format;
        return this;
    }

    public Boolean getMix() {
        return mix;
    }

    /**
     * Boolean parameter as to whether to mix the input and output channels together after the recording is finished.
     */
    public MonitorAction setMix(Boolean mix) {
        this.mix = mix;
        return this;
    }
}
