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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.MailboxCountAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link MailboxCountAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class MailboxCountActionResponse extends ManagerActionResponse {
    private @Nullable String mailbox;
    @AsteriskName("UrgMessages")
    private @Nullable Integer urgentMessages;
    private @Nullable Integer newMessages;
    private @Nullable Integer oldMessages;

    public @Nullable String getMailbox() {
        return mailbox;
    }

    public MailboxCountActionResponse setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    /**
     * Number of urgent messages.
     */
    public @Nullable Integer getUrgentMessages() {
        return urgentMessages;
    }

    public MailboxCountActionResponse setUrgentMessages(@Nullable Integer urgentMessages) {
        this.urgentMessages = urgentMessages;
        return this;
    }

    /**
     * Number of new messages.
     */
    public @Nullable Integer getNewMessages() {
        return newMessages;
    }

    public MailboxCountActionResponse setNewMessages(@Nullable Integer newMessages) {
        this.newMessages = newMessages;
        return this;
    }

    /**
     * Number of old messages.
     */
    public @Nullable Integer getOldMessages() {
        return oldMessages;
    }

    public MailboxCountActionResponse setOldMessages(@Nullable Integer oldMessages) {
        this.oldMessages = oldMessages;
        return this;
    }
}
