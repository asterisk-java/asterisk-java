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

import org.asteriskjava.ami.action.api.PresenceStateListAction;
import org.asteriskjava.ami.action.api.response.PresenceState;

/**
 * Event {@code PresenceStateChange}, sent in response to {@link PresenceStateListAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class PresenceStateChangeEvent extends ResponseEvent {
    private String presentity;
    private PresenceState status;
    private String subtype;
    private String message;

    /**
     * The entity whose presence state has changed.
     */
    public String getPresentity() {
        return presentity;
    }

    public PresenceStateChangeEvent setPresentity(String presentity) {
        this.presentity = presentity;
        return this;
    }

    /**
     * The new status of the presentity.
     */
    public PresenceState getStatus() {
        return status;
    }

    public PresenceStateChangeEvent setStatus(PresenceState status) {
        this.status = status;
        return this;
    }

    /**
     * The new subtype of the presentity.
     */
    public String getSubtype() {
        return subtype;
    }

    public PresenceStateChangeEvent setSubtype(String subtype) {
        this.subtype = subtype;
        return this;
    }

    /**
     * The new message of the presentity.
     */
    public String getMessage() {
        return message;
    }

    public PresenceStateChangeEvent setMessage(String message) {
        this.message = message;
        return this;
    }
}
