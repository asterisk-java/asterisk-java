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
 * Mute an audio stream.
 * <p>
 * Mute an incoming or outgoing audio stream on a channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/MuteAudio/">MuteAudio</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/MuteAudio/">MuteAudio</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/MuteAudio/">MuteAudio</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/MuteAudio/">MuteAudio</a></li>
 * </ul>
 *
 * @author Brett Sutton
 * @author Piotr Olaszewski
 * @author Cyril Godi
 * @since 1.0.0
 */
public class MuteAudioAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable Direction direction;
    private @Nullable Boolean state;

    public enum Direction {
        @AsteriskName("in")
        IN,
        @AsteriskName("out")
        OUT,
        @AsteriskName("all")
        ALL,
    }

    @Override
    public String getAction() {
        return "MuteAudio";
    }

    @Override
    public MuteAudioAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * The channel you want to mute.
     */
    public MuteAudioAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable Direction getDirection() {
        return direction;
    }

    public MuteAudioAction setDirection(@Nullable Direction direction) {
        this.direction = direction;
        return this;
    }

    public @Nullable Boolean getState() {
        return state;
    }

    public MuteAudioAction setState(@Nullable Boolean state) {
        this.state = state;
        return this;
    }
}
