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
 * Sends a text message to channel. A content type can be optionally specified. If not set it is set to an empty string
 * allowing a custom handler to default it as it sees fit.
 * <p>
 * Sends A Text Message to a channel while in a call.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SendText/">SendText</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/SendText/">SendText</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/SendText/">SendText</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/SendText/">SendText</a></li>
 * </ul>
 *
 * @author Laureano
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 1.0.0
 */
public class SendTextAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable String message;
    @AsteriskName("Content-Type")
    private @Nullable String contentType;

    @Override
    public String getAction() {
        return "SendText";
    }

    @Override
    public SendTextAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel to send message to.
     */
    public SendTextAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getMessage() {
        return message;
    }

    /**
     * Message to send.
     */
    public SendTextAction setMessage(@Nullable String message) {
        this.message = message;
        return this;
    }

    public @Nullable String getContentType() {
        return contentType;
    }

    /**
     * The type of content in the message.
     */
    public SendTextAction setContentType(@Nullable String contentType) {
        this.contentType = contentType;
        return this;
    }
}
