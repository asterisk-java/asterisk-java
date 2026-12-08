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
 * Attended transfer.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Atxfer/">Atxfer</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Atxfer/">Atxfer</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Atxfer/">Atxfer</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Atxfer/">Atxfer</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class AtxferAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    @AsteriskName("Exten")
    private @Nullable String extension;
    private @Nullable String context;

    @Override
    public String getAction() {
        return "Atxfer";
    }

    @Override
    public AtxferAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Transferer's channel.
     */
    public AtxferAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    /**
     * Extension to transfer to.
     */
    public AtxferAction setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * Context to transfer to.
     */
    public AtxferAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }
}
