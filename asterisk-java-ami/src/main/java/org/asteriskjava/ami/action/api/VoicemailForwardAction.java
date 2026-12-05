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
@ExpectedResponse(DefaultActionResponse.class)
public class VoicemailForwardAction extends AbstractManagerAction {
    private String context;
    private String mailbox;
    private String folder;
    @AsteriskName("ID")
    private String id;
    private String toContext;
    private String toMailbox;
    private String toFolder;

    @Override
    public String getAction() {
        return "VoicemailForward";
    }

    @Override
    public VoicemailForwardAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getContext() {
        return context;
    }

    /**
     * The context of the Voicemail you want to move.
     */
    public VoicemailForwardAction setContext(String context) {
        this.context = context;
        return this;
    }

    public String getMailbox() {
        return mailbox;
    }

    /**
     * The mailbox of the Voicemail you want to move.
     */
    public VoicemailForwardAction setMailbox(String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    public String getFolder() {
        return folder;
    }

    /**
     * The Folder containing the Voicemail you want to move.
     */
    public VoicemailForwardAction setFolder(String folder) {
        this.folder = folder;
        return this;
    }

    public String getId() {
        return id;
    }

    /**
     * The ID of the Voicemail you want to move.
     */
    public VoicemailForwardAction setId(String id) {
        this.id = id;
        return this;
    }

    public String getToContext() {
        return toContext;
    }

    /**
     * The context you want to move the Voicemail to.
     */
    public VoicemailForwardAction setToContext(String toContext) {
        this.toContext = toContext;
        return this;
    }

    public String getToMailbox() {
        return toMailbox;
    }

    /**
     * The mailbox you want to move the Voicemail to.
     */
    public VoicemailForwardAction setToMailbox(String toMailbox) {
        this.toMailbox = toMailbox;
        return this;
    }

    public String getToFolder() {
        return toFolder;
    }

    /**
     * The Folder you want to move the Voicemail to.
     */
    public VoicemailForwardAction setToFolder(String toFolder) {
        this.toFolder = toFolder;
        return this;
    }
}
