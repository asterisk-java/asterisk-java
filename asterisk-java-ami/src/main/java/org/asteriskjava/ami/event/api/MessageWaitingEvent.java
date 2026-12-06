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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Raised when the state of messages in a voicemail mailbox has changed or when a channel has finished interacting with
 * a mailbox.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/MessageWaiting/">MessageWaiting</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/MessageWaiting/">MessageWaiting</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/MessageWaiting/">MessageWaiting</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/MessageWaiting/">MessageWaiting</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class MessageWaitingEvent extends AbstractChannelEvent {
    private String mailbox;
    private Boolean waiting;
    @AsteriskName("New")
    private Integer newMessages;
    @AsteriskName("Old")
    private Integer oldMessages;

    /**
     * The mailbox with the new message, specified as mailbox{@literal @}context.
     */
    public String getMailbox() {
        return mailbox;
    }

    public MessageWaitingEvent setMailbox(String mailbox) {
        this.mailbox = mailbox;
        return this;
    }

    /**
     * Whether or not the mailbox has messages waiting for it.
     */
    public Boolean getWaiting() {
        return waiting;
    }

    public MessageWaitingEvent setWaiting(Boolean waiting) {
        this.waiting = waiting;
        return this;
    }

    /**
     * The number of new messages.
     */
    public Integer getNewMessages() {
        return newMessages;
    }

    public MessageWaitingEvent setNewMessages(Integer newMessages) {
        this.newMessages = newMessages;
        return this;
    }

    /**
     * The number of old messages.
     */
    public Integer getOldMessages() {
        return oldMessages;
    }

    public MessageWaitingEvent setOldMessages(Integer oldMessages) {
        this.oldMessages = oldMessages;
        return this;
    }
}
