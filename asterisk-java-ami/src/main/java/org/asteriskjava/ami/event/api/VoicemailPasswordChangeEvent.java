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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Raised in response to a mailbox password change.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/VoicemailPasswordChange/">VoicemailPasswordChange</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/VoicemailPasswordChange/">VoicemailPasswordChange</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/VoicemailPasswordChange/">VoicemailPasswordChange</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/VoicemailPasswordChange/">VoicemailPasswordChange</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.6.0", "22.0.0", "23.0.0", "24.0.0"})
public class VoicemailPasswordChangeEvent extends ManagerEvent {
    private @Nullable String context;
    private @Nullable String mailbox;
    private @Nullable String newPassword;

    /**
     * Mailbox context.
     */
    public @Nullable String getContext() {
        return context;
    }

    public VoicemailPasswordChangeEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    /**
     * Mailbox name.
     */
    public @Nullable String getMailbox() {
        return mailbox;
    }

    public VoicemailPasswordChangeEvent setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    /**
     * New password for mailbox.
     */
    public @Nullable String getNewPassword() {
        return newPassword;
    }

    public VoicemailPasswordChangeEvent setNewPassword(@Nullable String newPassword) {
        this.newPassword = newPassword;
        return this;
    }
}
