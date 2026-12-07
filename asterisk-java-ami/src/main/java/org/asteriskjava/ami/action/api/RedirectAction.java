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
public class RedirectAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable String extraChannel;
    @AsteriskName("Exten")
    private @Nullable String extension;
    @AsteriskName("ExtraExten")
    private @Nullable String extraExtension;
    private @Nullable String context;
    private @Nullable String extraContext;
    private @Nullable String priority;
    private @Nullable String extraPriority;

    @Override
    public String getAction() {
        return "Redirect";
    }

    @Override
    public RedirectAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel to redirect.
     */
    public RedirectAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getExtraChannel() {
        return extraChannel;
    }

    /**
     * Second call leg to transfer (optional).
     */
    public RedirectAction setExtraChannel(@Nullable String extraChannel) {
        this.extraChannel = extraChannel;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    /**
     * Extension to transfer to.
     */
    public RedirectAction setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getExtraExtension() {
        return extraExtension;
    }

    /**
     * Extension to transfer extrachannel to (optional).
     */
    public RedirectAction setExtraExtension(@Nullable String extraExtension) {
        this.extraExtension = extraExtension;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * Context to transfer to.
     */
    public RedirectAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getExtraContext() {
        return extraContext;
    }

    /**
     * Context to transfer extrachannel to (optional).
     */
    public RedirectAction setExtraContext(@Nullable String extraContext) {
        this.extraContext = extraContext;
        return this;
    }

    public @Nullable String getPriority() {
        return priority;
    }

    /**
     * Priority to transfer to. A number or a label of the priority.
     */
    public RedirectAction setPriority(@Nullable String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Priority to transfer to. As a number.
     */
    public RedirectAction setPriority(@Nullable Integer priority) {
        this.priority = priority == null ? null : priority.toString();
        return this;
    }

    public @Nullable String getExtraPriority() {
        return extraPriority;
    }

    /**
     * Priority to transfer extrachannel to (optional). A number or a label of the priority.
     */
    public RedirectAction setExtraPriority(@Nullable String extraPriority) {
        this.extraPriority = extraPriority;
        return this;
    }

    /**
     * Priority to transfer extrachannel to (optional). As a number.
     */
    public RedirectAction setExtraPriority(@Nullable Integer extraPriority) {
        this.extraPriority = extraPriority == null ? null : extraPriority.toString();
        return this;
    }
}
