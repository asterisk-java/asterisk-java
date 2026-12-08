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

import java.util.Map;

/**
 * Send an out of call message to an endpoint.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/MessageSend/">MessageSend</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/MessageSend/">MessageSend</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/MessageSend/">MessageSend</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/MessageSend/">MessageSend</a></li>
 * </ul>
 *
 * @author Michael Will
 * @author Piotr Olaszewski
 * @author Peter Katzmann
 * @since 1.0.0
 */
public class MessageSendAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String destination;
    private @Nullable String to;
    private @Nullable String from;
    private @Nullable String body;
    private @Nullable String base64Body;
    @AsteriskName("Variable")
    private @Nullable Map<String, String> variables;

    @Override
    public String getAction() {
        return "MessageSend";
    }

    @Override
    public MessageSendAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getDestination() {
        return destination;
    }

    /**
     * A To URI for the message.
     */
    public MessageSendAction setDestination(@Nullable String destination) {
        this.destination = destination;
        return this;
    }

    public @Nullable String getTo() {
        return to;
    }

    /**
     * A To URI for the message if needed for the message technology being used to send this message.
     */
    public MessageSendAction setTo(@Nullable String to) {
        this.to = to;
        return this;
    }

    public @Nullable String getFrom() {
        return from;
    }

    /**
     * A From URI for the message if needed for the message technology being used to send this message.
     */
    public MessageSendAction setFrom(@Nullable String from) {
        this.from = from;
        return this;
    }

    public @Nullable String getBody() {
        return body;
    }

    /**
     * The message body text.
     */
    public MessageSendAction setBody(@Nullable String body) {
        this.body = body;
        return this;
    }

    public @Nullable String getBase64Body() {
        return base64Body;
    }

    /**
     * Text bodies requiring the use of newlines have to be base64 encoded in this field.
     */
    public MessageSendAction setBase64Body(@Nullable String base64Body) {
        this.base64Body = base64Body;
        return this;
    }

    public @Nullable Map<String, String> getVariables() {
        return variables;
    }

    /**
     * Message variable to set, multiple Variable: headers are allowed.
     */
    public MessageSendAction setVariables(@Nullable Map<String, String> variables) {
        this.variables = variables;
        return this;
    }
}
