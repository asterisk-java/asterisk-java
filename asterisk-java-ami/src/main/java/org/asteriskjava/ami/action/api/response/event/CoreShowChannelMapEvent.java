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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.CoreShowChannelMapAction;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code CoreShowChannelMap}, sent in response to {@link CoreShowChannelMapAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.4.0", "22.0.0", "23.0.0", "24.0.0"})
public class CoreShowChannelMapEvent extends ManagerEvent {
    private @Nullable String channel;
    private @Nullable String connectedChannel;

    public @Nullable String getChannel() {
        return channel;
    }

    public CoreShowChannelMapEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getConnectedChannel() {
        return connectedChannel;
    }

    public CoreShowChannelMapEvent setConnectedChannel(@Nullable String connectedChannel) {
        this.connectedChannel = connectedChannel;
        return this;
    }
}
