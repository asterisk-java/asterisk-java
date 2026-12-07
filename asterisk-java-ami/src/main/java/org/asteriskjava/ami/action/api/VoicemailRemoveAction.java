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

/**
 * Remove Voicemail from mailbox folder.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/VoicemailRemove/">VoicemailRemove</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/VoicemailRemove/">VoicemailRemove</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/VoicemailRemove/">VoicemailRemove</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/VoicemailRemove/">VoicemailRemove</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
public class VoicemailRemoveAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String context;
    private @Nullable String mailbox;
    private @Nullable String folder;
    @AsteriskName("ID")
    private @Nullable String id;

    @Override
    public String getAction() {
        return "VoicemailRemove";
    }

    @Override
    public VoicemailRemoveAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * The context of the Voicemail you want to remove.
     */
    public VoicemailRemoveAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getMailbox() {
        return mailbox;
    }

    /**
     * The mailbox of the Voicemail you want to remove.
     */
    public VoicemailRemoveAction setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    public @Nullable String getFolder() {
        return folder;
    }

    /**
     * The Folder containing the Voicemail you want to remove.
     */
    public VoicemailRemoveAction setFolder(@Nullable String folder) {
        this.folder = folder;
        return this;
    }

    public @Nullable String getId() {
        return id;
    }

    /**
     * The ID of the Voicemail you want to remove.
     */
    public VoicemailRemoveAction setId(@Nullable String id) {
        this.id = id;
        return this;
    }
}
