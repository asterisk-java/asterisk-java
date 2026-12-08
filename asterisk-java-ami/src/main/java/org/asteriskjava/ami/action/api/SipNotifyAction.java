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

import java.util.Map;

/**
 * Send a SIP notify.
 * <p>
 * All parameters for this event must be specified in the body of this request via multiple Variable: name=value
 * sequences.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SIPnotify/">SIPnotify</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class SipNotifyAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    @AsteriskName("Variable")
    private @Nullable Map<String, String> variables;
    @AsteriskName("Call-ID")
    private @Nullable String callId;

    @Override
    public String getAction() {
        return "SIPnotify";
    }

    @Override
    public SipNotifyAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Peer to receive the notify.
     */
    public SipNotifyAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable Map<String, String> getVariables() {
        return variables;
    }

    /**
     * At least one variable pair must be specified.
     */
    public SipNotifyAction setVariables(@Nullable Map<String, String> variables) {
        this.variables = variables;
        return this;
    }

    public @Nullable String getCallId() {
        return callId;
    }

    /**
     * When specified, SIP notity will be sent as a part of an existing dialog.
     */
    public SipNotifyAction setCallId(@Nullable String callId) {
        this.callId = callId;
        return this;
    }
}
