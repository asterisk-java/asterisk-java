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
 * Forward Voicemail from one mailbox folder to another between given users.
 * <p>
 * Forward a given Voicemail from a user's Mailbox Folder to another user's Mailbox Folder. Can be used to copy between
 * Folders within a mailbox by specifying the to context and user as the same as the from.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/VoicemailForward/">VoicemailForward</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/VoicemailForward/">VoicemailForward</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/VoicemailForward/">VoicemailForward</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/VoicemailForward/">VoicemailForward</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
public class VoicemailForwardAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String context;
    private @Nullable String mailbox;
    private @Nullable String folder;
    @AsteriskName("ID")
    private @Nullable String id;
    private @Nullable String toContext;
    private @Nullable String toMailbox;
    private @Nullable String toFolder;

    @Override
    public String getAction() {
        return "VoicemailForward";
    }

    @Override
    public VoicemailForwardAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * The context of the Voicemail you want to move.
     */
    public VoicemailForwardAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getMailbox() {
        return mailbox;
    }

    /**
     * The mailbox of the Voicemail you want to move.
     */
    public VoicemailForwardAction setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    public @Nullable String getFolder() {
        return folder;
    }

    /**
     * The Folder containing the Voicemail you want to move.
     */
    public VoicemailForwardAction setFolder(@Nullable String folder) {
        this.folder = folder;
        return this;
    }

    public @Nullable String getId() {
        return id;
    }

    /**
     * The ID of the Voicemail you want to move.
     */
    public VoicemailForwardAction setId(@Nullable String id) {
        this.id = id;
        return this;
    }

    public @Nullable String getToContext() {
        return toContext;
    }

    /**
     * The context you want to move the Voicemail to.
     */
    public VoicemailForwardAction setToContext(@Nullable String toContext) {
        this.toContext = toContext;
        return this;
    }

    public @Nullable String getToMailbox() {
        return toMailbox;
    }

    /**
     * The mailbox you want to move the Voicemail to.
     */
    public VoicemailForwardAction setToMailbox(@Nullable String toMailbox) {
        this.toMailbox = toMailbox;
        return this;
    }

    public @Nullable String getToFolder() {
        return toFolder;
    }

    /**
     * The Folder you want to move the Voicemail to.
     */
    public VoicemailForwardAction setToFolder(@Nullable String toFolder) {
        this.toFolder = toFolder;
        return this;
    }
}
