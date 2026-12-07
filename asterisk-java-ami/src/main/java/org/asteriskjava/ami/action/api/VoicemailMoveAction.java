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
 * Move Voicemail between mailbox folders of given user.
 * <p>
 * Move a given Voicemail between Folders within a user's Mailbox.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/VoicemailMove/">VoicemailMove</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/VoicemailMove/">VoicemailMove</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/VoicemailMove/">VoicemailMove</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/VoicemailMove/">VoicemailMove</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
public class VoicemailMoveAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String context;
    private @Nullable String mailbox;
    private @Nullable String folder;
    @AsteriskName("ID")
    private @Nullable String id;
    private @Nullable String toFolder;

    @Override
    public String getAction() {
        return "VoicemailMove";
    }

    @Override
    public VoicemailMoveAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * The context of the Voicemail you want to move.
     */
    public VoicemailMoveAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getMailbox() {
        return mailbox;
    }

    /**
     * The mailbox of the Voicemail you want to move.
     */
    public VoicemailMoveAction setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    public @Nullable String getFolder() {
        return folder;
    }

    /**
     * The Folder containing the Voicemail you want to move.
     */
    public VoicemailMoveAction setFolder(@Nullable String folder) {
        this.folder = folder;
        return this;
    }

    public @Nullable String getId() {
        return id;
    }

    /**
     * The ID of the Voicemail you want to move.
     */
    public VoicemailMoveAction setId(@Nullable String id) {
        this.id = id;
        return this;
    }

    public @Nullable String getToFolder() {
        return toFolder;
    }

    /**
     * The Folder you want to move the Voicemail to.
     */
    public VoicemailMoveAction setToFolder(@Nullable String toFolder) {
        this.toFolder = toFolder;
        return this;
    }
}
