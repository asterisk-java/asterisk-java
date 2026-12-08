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
 * Kick a channel from a bridge.
 * <p>
 * The channel is removed from the bridge.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/BridgeKick/">BridgeKick</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/BridgeKick/">BridgeKick</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/BridgeKick/">BridgeKick</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/BridgeKick/">BridgeKick</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class BridgeKickAction extends AbstractManagerAction<DefaultActionResponse> {
    @AsteriskName("BridgeUniqueid")
    private @Nullable String bridgeUniqueId;
    private @Nullable String channel;

    @Override
    public String getAction() {
        return "BridgeKick";
    }

    @Override
    public BridgeKickAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getBridgeUniqueId() {
        return bridgeUniqueId;
    }

    /**
     * The unique ID of the bridge containing the channel to destroy.
     */
    public BridgeKickAction setBridgeUniqueId(@Nullable String bridgeUniqueId) {
        this.bridgeUniqueId = bridgeUniqueId;
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * The channel to kick out of a bridge.
     */
    public BridgeKickAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }
}
