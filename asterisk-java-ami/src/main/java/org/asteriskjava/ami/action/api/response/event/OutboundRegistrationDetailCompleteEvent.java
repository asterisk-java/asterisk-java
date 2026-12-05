/*
 * Copyright 2004-2023 Asterisk Java contributors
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

/**
 * Event {@code OutboundRegistrationDetailComplete}, completes the event list of
 * {@link PjsipShowRegistrationsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class OutboundRegistrationDetailCompleteEvent extends ListCompleteEvent {
    private Integer registered;
    private Integer notRegistered;

    public Integer getRegistered() {
        return registered;
    }

    public OutboundRegistrationDetailCompleteEvent setRegistered(Integer registered) {
        this.registered = registered;
        return this;
    }

    public Integer getNotRegistered() {
        return notRegistered;
    }

    public OutboundRegistrationDetailCompleteEvent setNotRegistered(Integer notRegistered) {
        this.notRegistered = notRegistered;
        return this;
    }
}
