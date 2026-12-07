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
 * Sends a message to a Jabber Client.
 * <p>
 * Asterisk sends a second response, with the same {@code ActionID}, once it tried to send the message.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/JabberSend/">JabberSend</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/JabberSend/">JabberSend</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/JabberSend/">JabberSend</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/JabberSend/">JabberSend</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class JabberSendAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String jabber;
    @AsteriskName("JID")
    private @Nullable String jid;
    private @Nullable String message;

    @Override
    public String getAction() {
        return "JabberSend";
    }

    @Override
    public JabberSendAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getJabber() {
        return jabber;
    }

    /**
     * Client or transport Asterisk uses to connect to JABBER.
     */
    public JabberSendAction setJabber(@Nullable String jabber) {
        this.jabber = jabber;
        return this;
    }

    public @Nullable String getJid() {
        return jid;
    }

    /**
     * XMPP/Jabber JID (Name) of recipient.
     */
    public JabberSendAction setJid(@Nullable String jid) {
        this.jid = jid;
        return this;
    }

    public @Nullable String getMessage() {
        return message;
    }

    /**
     * Message to be sent to the buddy.
     */
    public JabberSendAction setMessage(@Nullable String message) {
        this.message = message;
        return this;
    }
}
