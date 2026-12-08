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

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Raised when the Do Not Disturb state is changed on a DAHDI channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/DNDState/">DNDState</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/DNDState/">DNDState</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/DNDState/">DNDState</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/DNDState/">DNDState</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("DNDState")
public class DndStateEvent extends ManagerEvent {
    @AsteriskName("DAHDIChannel")
    private @Nullable String dahdiChannel;
    private @Nullable Status status;

    public enum Status {
        @AsteriskName("enabled")
        ENABLED,
        @AsteriskName("disabled")
        DISABLED,
        UNKNOWN,
    }

    /**
     * The DAHDI channel on which DND status changed.
     */
    public @Nullable String getDahdiChannel() {
        return dahdiChannel;
    }

    public DndStateEvent setDahdiChannel(@Nullable String dahdiChannel) {
        this.dahdiChannel = dahdiChannel;
        return this;
    }

    public @Nullable Status getStatus() {
        return status;
    }

    public DndStateEvent setStatus(@Nullable Status status) {
        this.status = status;
        return this;
    }
}
