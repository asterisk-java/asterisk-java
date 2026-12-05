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
package org.asteriskjava.ami.event.api;


import java.io.Serializable;

/**
 * Abstract base class for all Events that can be received from the Asterisk
 * server. <br>
 * Events contain data pertaining to an event generated from within the Asterisk
 * core or an extension module. <br>
 * There is one concrete subclass of ManagerEvent per each supported Asterisk
 * Event.
 *
 * @author Stefan Reuter
 * @since 1.0.0
 */
public abstract class ManagerEvent implements Serializable {
    private String event;

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }
}
