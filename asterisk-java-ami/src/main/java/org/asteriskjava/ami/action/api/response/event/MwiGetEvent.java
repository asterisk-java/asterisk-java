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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.MwiGetAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code MWIGet}, sent in response to {@link MwiGetAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("MWIGet")
public class MwiGetEvent extends ManagerEvent {
    private @Nullable String mailbox;
    private @Nullable Integer oldMessages;
    private @Nullable Integer newMessages;

    /**
     * Specific mailbox ID.
     */
    public @Nullable String getMailbox() {
        return mailbox;
    }

    public MwiGetEvent setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    /**
     * The number of old messages in the mailbox.
     */
    public @Nullable Integer getOldMessages() {
        return oldMessages;
    }

    public MwiGetEvent setOldMessages(@Nullable Integer oldMessages) {
        this.oldMessages = oldMessages;
        return this;
    }

    /**
     * The number of new messages in the mailbox.
     */
    public @Nullable Integer getNewMessages() {
        return newMessages;
    }

    public MwiGetEvent setNewMessages(@Nullable Integer newMessages) {
        this.newMessages = newMessages;
        return this;
    }
}
