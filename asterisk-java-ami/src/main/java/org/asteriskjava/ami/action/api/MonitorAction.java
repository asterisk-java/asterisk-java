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
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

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
public class MonitorAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable String file;
    private @Nullable String format;
    private @Nullable Boolean mix;

    @Override
    public String getAction() {
        return "Monitor";
    }

    @Override
    public MonitorAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Used to specify the channel to record.
     */
    public MonitorAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getFile() {
        return file;
    }

    /**
     * Is the name of the file created in the monitor spool directory.
     */
    public MonitorAction setFile(@Nullable String file) {
        this.file = file;
        return this;
    }

    public @Nullable String getFormat() {
        return format;
    }

    /**
     * Is the audio recording format.
     */
    public MonitorAction setFormat(@Nullable String format) {
        this.format = format;
        return this;
    }

    public @Nullable Boolean getMix() {
        return mix;
    }

    /**
     * Boolean parameter as to whether to mix the input and output channels together after the recording is finished.
     */
    public MonitorAction setMix(@Nullable Boolean mix) {
        this.mix = mix;
        return this;
    }
}
