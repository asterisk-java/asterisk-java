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

/**
 * Redirect (transfer) a call.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Redirect/">Redirect</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Redirect/">Redirect</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Redirect/">Redirect</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Redirect/">Redirect</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class RedirectAction extends AbstractManagerAction {
    private String channel;
    private String extraChannel;
    @AsteriskName("Exten")
    private String extension;
    @AsteriskName("ExtraExten")
    private String extraExtension;
    private String context;
    private String extraContext;
    private String priority;
    private String extraPriority;

    @Override
    public String getAction() {
        return "Redirect";
    }

    @Override
    public RedirectAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel to redirect.
     */
    public RedirectAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getExtraChannel() {
        return extraChannel;
    }

    /**
     * Second call leg to transfer (optional).
     */
    public RedirectAction setExtraChannel(String extraChannel) {
        this.extraChannel = extraChannel;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    /**
     * Extension to transfer to.
     */
    public RedirectAction setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getExtraExtension() {
        return extraExtension;
    }

    /**
     * Extension to transfer extrachannel to (optional).
     */
    public RedirectAction setExtraExtension(String extraExtension) {
        this.extraExtension = extraExtension;
        return this;
    }

    public String getContext() {
        return context;
    }

    /**
     * Context to transfer to.
     */
    public RedirectAction setContext(String context) {
        this.context = context;
        return this;
    }

    public String getExtraContext() {
        return extraContext;
    }

    /**
     * Context to transfer extrachannel to (optional).
     */
    public RedirectAction setExtraContext(String extraContext) {
        this.extraContext = extraContext;
        return this;
    }

    public String getPriority() {
        return priority;
    }

    /**
     * Priority to transfer to. A number or a label of the priority.
     */
    public RedirectAction setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Priority to transfer to. As a number.
     */
    public RedirectAction setPriority(Integer priority) {
        this.priority = priority == null ? null : priority.toString();
        return this;
    }

    public String getExtraPriority() {
        return extraPriority;
    }

    /**
     * Priority to transfer extrachannel to (optional). A number or a label of the priority.
     */
    public RedirectAction setExtraPriority(String extraPriority) {
        this.extraPriority = extraPriority;
        return this;
    }

    /**
     * Priority to transfer extrachannel to (optional). As a number.
     */
    public RedirectAction setExtraPriority(Integer extraPriority) {
        this.extraPriority = extraPriority == null ? null : extraPriority.toString();
        return this;
    }
}
