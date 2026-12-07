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
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Stop recording a call through MixMonitor, and free the recording's file handle.
 * <p>
 * This action stops the audio recording that was started with the MixMonitor action on the current channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/StopMixMonitor/">StopMixMonitor</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/StopMixMonitor/">StopMixMonitor</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/StopMixMonitor/">StopMixMonitor</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/StopMixMonitor/">StopMixMonitor</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @since 1.0.0
 */
public class StopMixMonitorAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    @AsteriskName("MixMonitorID")
    private @Nullable String mixMonitorId;

    @Override
    public String getAction() {
        return "StopMixMonitor";
    }

    @Override
    public StopMixMonitorAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * The name of the channel monitored.
     */
    public StopMixMonitorAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getMixMonitorId() {
        return mixMonitorId;
    }

    /**
     * If a valid ID is provided, then this command will stop only that specific MixMonitor.
     */
    public StopMixMonitorAction setMixMonitorId(@Nullable String mixMonitorId) {
        this.mixMonitorId = mixMonitorId;
        return this;
    }
}
