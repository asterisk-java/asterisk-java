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
 * A user defined event raised from the dialplan.
 * <p>
 * Event may contain additional arbitrary parameters in addition to optional bridge and endpoint snapshots. Multiple
 * snapshots of the same type are prefixed with a numeric value.
 * <p>
 * The headers given to the {@code UserEvent} action or application are in {@link #getAttributes()}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/UserEvent/">UserEvent</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/UserEvent/">UserEvent</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/UserEvent/">UserEvent</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/UserEvent/">UserEvent</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("UserEvent")
public class UserEvent extends AbstractChannelEvent {
    private @Nullable String userEvent;

    /**
     * The event name, as specified in the dialplan.
     */
    public @Nullable String getUserEvent() {
        return userEvent;
    }

    public UserEvent setUserEvent(@Nullable String userEvent) {
        this.userEvent = userEvent;
        return this;
    }
}
