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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String extension;
    private @Nullable String context;
    private @Nullable String hint;
    private @Nullable PresenceState status;
    private @Nullable String subtype;
    private @Nullable String message;

    public @Nullable String getExtension() {
        return extension;
    }

    public PresenceStatusEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public PresenceStatusEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getHint() {
        return hint;
    }

    public PresenceStatusEvent setHint(@Nullable String hint) {
        this.hint = hint;
        return this;
    }

    public @Nullable PresenceState getStatus() {
        return status;
    }

    public PresenceStatusEvent setStatus(@Nullable PresenceState status) {
        this.status = status;
        return this;
    }

    public @Nullable String getSubtype() {
        return subtype;
    }

    public PresenceStatusEvent setSubtype(@Nullable String subtype) {
        this.subtype = subtype;
        return this;
    }

    public @Nullable String getMessage() {
        return message;
    }

    public PresenceStatusEvent setMessage(@Nullable String message) {
        this.message = message;
        return this;
    }
}
