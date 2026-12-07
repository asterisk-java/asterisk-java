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

import org.jspecify.annotations.Nullable;

/**
 * Raised when a notification is sent out by a MiniVoiceMail application.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/MiniVoiceMail/">MiniVoiceMail</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/MiniVoiceMail/">MiniVoiceMail</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/MiniVoiceMail/">MiniVoiceMail</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/MiniVoiceMail/">MiniVoiceMail</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class MiniVoiceMailEvent extends AbstractChannelEvent {
    private @Nullable String action;
    private @Nullable String mailbox;
    private @Nullable Integer counter;

    /**
     * What action was taken.
     */
    public @Nullable String getAction() {
        return action;
    }

    public MiniVoiceMailEvent setAction(@Nullable String action) {
        this.action = action;
        return this;
    }

    /**
     * The mailbox that the notification was about, specified as mailbox{@literal @}context.
     */
    public @Nullable String getMailbox() {
        return mailbox;
    }

    public MiniVoiceMailEvent setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    /**
     * A message counter derived from the MVM_COUNTER channel variable.
     */
    public @Nullable Integer getCounter() {
        return counter;
    }

    public MiniVoiceMailEvent setCounter(@Nullable Integer counter) {
        this.counter = counter;
        return this;
    }
}
