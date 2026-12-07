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

import org.asteriskjava.ami.action.api.response.PresenceState;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Raised when a hint changes due to a presence state change.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/PresenceStatus/">PresenceStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/PresenceStatus/">PresenceStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/PresenceStatus/">PresenceStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/PresenceStatus/">PresenceStatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class PresenceStatusEvent extends ManagerEvent {
    @AsteriskName("Exten")
    private String extension;
    private String context;
    private String hint;
    private PresenceState status;
    private String subtype;
    private String message;

    public String getExtension() {
        return extension;
    }

    public PresenceStatusEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getContext() {
        return context;
    }

    public PresenceStatusEvent setContext(String context) {
        this.context = context;
        return this;
    }

    public String getHint() {
        return hint;
    }

    public PresenceStatusEvent setHint(String hint) {
        this.hint = hint;
        return this;
    }

    public PresenceState getStatus() {
        return status;
    }

    public PresenceStatusEvent setStatus(PresenceState status) {
        this.status = status;
        return this;
    }

    public String getSubtype() {
        return subtype;
    }

    public PresenceStatusEvent setSubtype(String subtype) {
        this.subtype = subtype;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public PresenceStatusEvent setMessage(String message) {
        this.message = message;
        return this;
    }
}
