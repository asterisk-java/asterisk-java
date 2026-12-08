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

import org.asteriskjava.ami.action.api.HangupAction;
import org.asteriskjava.ami.action.api.PjsipHangupAction;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code ChannelHungup}, sent in response to {@link HangupAction}, {@link PjsipHangupAction}.
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class ChannelHungupEvent extends ManagerEvent {
    private @Nullable String channel;

    public @Nullable String getChannel() {
        return channel;
    }

    public ChannelHungupEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }
}
