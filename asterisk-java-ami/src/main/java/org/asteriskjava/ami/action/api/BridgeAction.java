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
 * Bridge two channels already in the PBX.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Bridge/">Bridge</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Bridge/">Bridge</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Bridge/">Bridge</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Bridge/">Bridge</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class BridgeAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel1;
    private @Nullable String channel2;
    private @Nullable Tone tone;

    public enum Tone {
        @AsteriskName("no")
        NO,
        @AsteriskName("Channel1")
        CHANNEL1,
        @AsteriskName("Channel2")
        CHANNEL2,
        @AsteriskName("Both")
        BOTH,
    }

    @Override
    public String getAction() {
        return "Bridge";
    }

    @Override
    public BridgeAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel1() {
        return channel1;
    }

    /**
     * Channel to Bridge to Channel2.
     */
    public BridgeAction setChannel1(@Nullable String channel1) {
        this.channel1 = channel1;
        return this;
    }

    public @Nullable String getChannel2() {
        return channel2;
    }

    /**
     * Channel to Bridge to Channel1.
     */
    public BridgeAction setChannel2(@Nullable String channel2) {
        this.channel2 = channel2;
        return this;
    }

    public @Nullable Tone getTone() {
        return tone;
    }

    /**
     * Play courtesy tone to Channel 2.
     */
    public BridgeAction setTone(@Nullable Tone tone) {
        this.tone = tone;
        return this;
    }
}
