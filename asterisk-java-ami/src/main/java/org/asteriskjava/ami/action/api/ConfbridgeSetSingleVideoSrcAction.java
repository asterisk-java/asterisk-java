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
import org.jspecify.annotations.Nullable;

/**
 * Set a conference user as the single video source distributed to all other participants.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/ConfbridgeSetSingleVideoSrc/">ConfbridgeSetSingleVideoSrc</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/ConfbridgeSetSingleVideoSrc/">ConfbridgeSetSingleVideoSrc</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/ConfbridgeSetSingleVideoSrc/">ConfbridgeSetSingleVideoSrc</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/ConfbridgeSetSingleVideoSrc/">ConfbridgeSetSingleVideoSrc</a></li>
 * </ul>
 *
 * @author Jan Boon
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ConfbridgeSetSingleVideoSrcAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String conference;
    private @Nullable String channel;

    @Override
    public String getAction() {
        return "ConfbridgeSetSingleVideoSrc";
    }

    @Override
    public ConfbridgeSetSingleVideoSrcAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getConference() {
        return conference;
    }

    public ConfbridgeSetSingleVideoSrcAction setConference(@Nullable String conference) {
        this.conference = conference;
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * If this parameter is not a complete channel name, the first channel with this prefix will be used.
     */
    public ConfbridgeSetSingleVideoSrcAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }
}
