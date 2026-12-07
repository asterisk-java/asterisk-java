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

import org.asteriskjava.ami.action.api.MailboxStatusAction;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link MailboxStatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class MailboxStatusActionResponse extends ManagerActionResponse {
    private @Nullable String mailbox;
    private @Nullable Boolean waiting;

    public @Nullable String getMailbox() {
        return mailbox;
    }

    public MailboxStatusActionResponse setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    /**
     * Whether the mailbox has new messages.
     */
    public @Nullable Boolean getWaiting() {
        return waiting;
    }

    public MailboxStatusActionResponse setWaiting(@Nullable Boolean waiting) {
        this.waiting = waiting;
        return this;
    }
}
