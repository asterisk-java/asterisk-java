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
 * Control the playback of a file being played to a channel.
 * <p>
 * Control the operation of a media file being played back to a channel. Note that this AMI action does not initiate
 * playback of media to channel, but rather controls the operation of a media operation that was already initiated on
 * the channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/ControlPlayback/">ControlPlayback</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/ControlPlayback/">ControlPlayback</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/ControlPlayback/">ControlPlayback</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/ControlPlayback/">ControlPlayback</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class ControlPlaybackAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable Control control;

    public enum Control {
        @AsteriskName("stop")
        STOP,
        @AsteriskName("forward")
        FORWARD,
        @AsteriskName("reverse")
        REVERSE,
        @AsteriskName("pause")
        PAUSE,
        @AsteriskName("restart")
        RESTART,
    }

    @Override
    public String getAction() {
        return "ControlPlayback";
    }

    @Override
    public ControlPlaybackAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * The name of the channel that currently has a file being played back to it.
     */
    public ControlPlaybackAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable Control getControl() {
        return control;
    }

    public ControlPlaybackAction setControl(@Nullable Control control) {
        this.control = control;
        return this;
    }
}
