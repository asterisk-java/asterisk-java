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

import org.asteriskjava.ami.action.api.PresenceStateAction;
import org.asteriskjava.ami.action.api.response.PresenceState;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link PresenceStateAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class PresenceStateActionResponse extends ManagerActionResponse {
    private @Nullable PresenceState state;
    private @Nullable String subtype;
    private @Nullable String presenceMessage;

    /**
     * Presence state.
     */
    public @Nullable PresenceState getState() {
        return state;
    }

    public PresenceStateActionResponse setState(@Nullable PresenceState state) {
        this.state = state;
        return this;
    }

    /**
     * Subtype of the state, present when set.
     */
    public @Nullable String getSubtype() {
        return subtype;
    }

    public PresenceStateActionResponse setSubtype(@Nullable String subtype) {
        this.subtype = subtype;
        return this;
    }

    /**
     * Message of the state, present when set.
     */
    public @Nullable String getPresenceMessage() {
        return presenceMessage;
    }

    public PresenceStateActionResponse setPresenceMessage(@Nullable String presenceMessage) {
        this.presenceMessage = presenceMessage;
        return this;
    }
}
