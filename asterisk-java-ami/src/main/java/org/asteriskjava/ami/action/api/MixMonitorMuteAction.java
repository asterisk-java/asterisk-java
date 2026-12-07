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
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Mute / unMute a Mixmonitor recording.
 * <p>
 * This action may be used to mute a MixMonitor recording.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/MixMonitorMute/">MixMonitorMute</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/MixMonitorMute/">MixMonitorMute</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/MixMonitorMute/">MixMonitorMute</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/MixMonitorMute/">MixMonitorMute</a></li>
 * </ul>
 *
 * @author Adrian Videanu
 * @author Piotr Olaszewski
 * @author Bob Wienholt
 * @since 1.0.0
 */
public class MixMonitorMuteAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable Direction direction;
    private @Nullable Boolean state;
    @Since({"20.3.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("MixMonitorID")
    private @Nullable String mixMonitorId;

    public enum Direction {
        @AsteriskName("read")
        READ,
        @AsteriskName("write")
        WRITE,
        @AsteriskName("both")
        BOTH,
    }

    @Override
    public String getAction() {
        return "MixMonitorMute";
    }

    @Override
    public MixMonitorMuteAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Used to specify the channel to mute.
     */
    public MixMonitorMuteAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable Direction getDirection() {
        return direction;
    }

    /**
     * Which part of the recording to mute: read, write or both (from channel, to channel or both channels).
     */
    public MixMonitorMuteAction setDirection(@Nullable Direction direction) {
        this.direction = direction;
        return this;
    }

    public @Nullable Boolean getState() {
        return state;
    }

    /**
     * Turn mute on or off : 1 to turn on, 0 to turn off.
     */
    public MixMonitorMuteAction setState(@Nullable Boolean state) {
        this.state = state;
        return this;
    }

    public @Nullable String getMixMonitorId() {
        return mixMonitorId;
    }

    /**
     * If a valid ID is provided, then only that MixMonitor is muted.
     */
    public MixMonitorMuteAction setMixMonitorId(@Nullable String mixMonitorId) {
        this.mixMonitorId = mixMonitorId;
        return this;
    }
}
