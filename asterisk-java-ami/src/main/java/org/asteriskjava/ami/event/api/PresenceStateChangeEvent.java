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

import org.asteriskjava.ami.action.api.PresenceStateListAction;
import org.asteriskjava.ami.action.api.response.PresenceState;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a presence state changes.
 * <p>
 * This differs from the PresenceStatus event because this event is raised for all presence state changes, not only for
 * changes that affect dialplan hints.
 * <p>
 * Asterisk also sends it in the event list of {@link PresenceStateListAction}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/PresenceStateChange/">PresenceStateChange</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/PresenceStateChange/">PresenceStateChange</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/PresenceStateChange/">PresenceStateChange</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/PresenceStateChange/">PresenceStateChange</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class PresenceStateChangeEvent extends ManagerEvent {
    private @Nullable String presentity;
    private @Nullable PresenceState status;
    private @Nullable String subtype;
    private @Nullable String message;

    /**
     * The entity whose presence state has changed.
     */
    public @Nullable String getPresentity() {
        return presentity;
    }

    public PresenceStateChangeEvent setPresentity(@Nullable String presentity) {
        this.presentity = presentity;
        return this;
    }

    /**
     * The new status of the presentity.
     */
    public @Nullable PresenceState getStatus() {
        return status;
    }

    public PresenceStateChangeEvent setStatus(@Nullable PresenceState status) {
        this.status = status;
        return this;
    }

    /**
     * The new subtype of the presentity.
     */
    public @Nullable String getSubtype() {
        return subtype;
    }

    public PresenceStateChangeEvent setSubtype(@Nullable String subtype) {
        this.subtype = subtype;
        return this;
    }

    /**
     * The new message of the presentity.
     */
    public @Nullable String getMessage() {
        return message;
    }

    public PresenceStateChangeEvent setMessage(@Nullable String message) {
        this.message = message;
        return this;
    }
}
