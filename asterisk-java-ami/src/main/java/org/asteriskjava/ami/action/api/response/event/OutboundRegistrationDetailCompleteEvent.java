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

import org.asteriskjava.ami.action.api.PjsipShowRegistrationsOutboundAction;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code OutboundRegistrationDetailComplete}, completes the event list of
 * {@link PjsipShowRegistrationsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class OutboundRegistrationDetailCompleteEvent extends ListCompleteEvent {
    private @Nullable Integer registered;
    private @Nullable Integer notRegistered;

    public @Nullable Integer getRegistered() {
        return registered;
    }

    public OutboundRegistrationDetailCompleteEvent setRegistered(@Nullable Integer registered) {
        this.registered = registered;
        return this;
    }

    public @Nullable Integer getNotRegistered() {
        return notRegistered;
    }

    public OutboundRegistrationDetailCompleteEvent setNotRegistered(@Nullable Integer notRegistered) {
        this.notRegistered = notRegistered;
        return this;
    }
}
