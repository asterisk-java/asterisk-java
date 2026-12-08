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

import org.asteriskjava.ami.action.api.PingAction;
import org.jspecify.annotations.Nullable;

import java.time.Instant;

/**
 * Corresponds to a {@link PingAction} and contains an additional (yet useless) ping property.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Michael Legart
 * @since 1.0.0
 */
public class PingActionResponse extends ManagerActionResponse {
    private @Nullable String ping;
    private @Nullable Instant timestamp;

    public @Nullable String getPing() {
        return ping;
    }

    public PingActionResponse setPing(@Nullable String ping) {
        this.ping = ping;
        return this;
    }

    public @Nullable Instant getTimestamp() {
        return timestamp;
    }

    public PingActionResponse setTimestamp(@Nullable Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }
}
