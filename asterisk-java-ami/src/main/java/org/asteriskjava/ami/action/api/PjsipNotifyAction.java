/*
 * Copyright 2004-2023 Asterisk Java contributors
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

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

import java.util.Map;

/**
 * Send a NOTIFY to either an endpoint, an arbitrary URI, or inside a SIP dialog.
 * <p>
 * All parameters for this event must be specified in the body of this request via multiple Variable: name=value
 * sequences.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPNotify/">PJSIPNotify</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPNotify/">PJSIPNotify</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPNotify/">PJSIPNotify</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPNotify/">PJSIPNotify</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class PjsipNotifyAction extends AbstractManagerAction {
    private String endpoint;
    @AsteriskName("URI")
    private String uri;
    @AsteriskName("channel")
    private String channel;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private String option;
    @AsteriskName("Variable")
    private Map<String, String> variables;

    @Override
    public String getAction() {
        return "PJSIPNotify";
    }

    @Override
    public PjsipNotifyAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    /**
     * The endpoint to which to send the NOTIFY.
     */
    public PjsipNotifyAction setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getUri() {
        return uri;
    }

    /**
     * Abritrary URI to which to send the NOTIFY.
     */
    public PjsipNotifyAction setUri(String uri) {
        this.uri = uri;
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel name to send the NOTIFY.
     */
    public PjsipNotifyAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getOption() {
        return option;
    }

    /**
     * The config section name from pjsip_notify.conf to use.
     */
    public PjsipNotifyAction setOption(String option) {
        this.option = option;
        return this;
    }

    public Map<String, String> getVariables() {
        return variables;
    }

    /**
     * Appends variables as headers/content to the NOTIFY.
     */
    public PjsipNotifyAction setVariables(Map<String, String> variables) {
        this.variables = variables;
        return this;
    }
}
