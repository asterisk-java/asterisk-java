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
 * Send a hook flash on a specific channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SendFlash/">SendFlash</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/SendFlash/">SendFlash</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/SendFlash/">SendFlash</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/SendFlash/">SendFlash</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.3.0", "22.0.0", "23.0.0", "24.0.0"})
public class SendFlashAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable Boolean receive;

    @Override
    public String getAction() {
        return "SendFlash";
    }

    @Override
    public SendFlashAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel name to send hook flash to.
     */
    public SendFlashAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable Boolean getReceive() {
        return receive;
    }

    /**
     * Emulate receiving a hook flash on this channel instead of sending it out.
     */
    public SendFlashAction setReceive(@Nullable Boolean receive) {
        this.receive = receive;
        return this;
    }
}
