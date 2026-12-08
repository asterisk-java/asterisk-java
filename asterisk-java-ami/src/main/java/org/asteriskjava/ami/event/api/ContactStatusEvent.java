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

import org.asteriskjava.ami.action.api.response.ContactStatus;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

import static java.time.temporal.ChronoUnit.MICROS;

/**
 * Raised when the state of a contact changes.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ContactStatus/">ContactStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ContactStatus/">ContactStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ContactStatus/">ContactStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ContactStatus/">ContactStatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @since 1.0.0
 */
public class ContactStatusEvent extends ManagerEvent {
    @AsteriskName("URI")
    private @Nullable String uri;
    private @Nullable ContactStatus contactStatus;
    @AsteriskName("AOR")
    private @Nullable String aor;
    private @Nullable String endpointName;
    @AsteriskDuration(MICROS)
    private @Nullable Duration roundtripUsec;

    /**
     * This contact's URI.
     */
    public @Nullable String getUri() {
        return uri;
    }

    public ContactStatusEvent setUri(@Nullable String uri) {
        this.uri = uri;
        return this;
    }

    /**
     * New status of the contact.
     */
    public @Nullable ContactStatus getContactStatus() {
        return contactStatus;
    }

    public ContactStatusEvent setContactStatus(@Nullable ContactStatus contactStatus) {
        this.contactStatus = contactStatus;
        return this;
    }

    /**
     * The name of the associated aor.
     */
    public @Nullable String getAor() {
        return aor;
    }

    public ContactStatusEvent setAor(@Nullable String aor) {
        this.aor = aor;
        return this;
    }

    /**
     * The name of the associated endpoint.
     */
    public @Nullable String getEndpointName() {
        return endpointName;
    }

    public ContactStatusEvent setEndpointName(@Nullable String endpointName) {
        this.endpointName = endpointName;
        return this;
    }

    /**
     * The RTT measured during the last qualify.
     */
    public @Nullable Duration getRoundtripUsec() {
        return roundtripUsec;
    }

    public ContactStatusEvent setRoundtripUsec(@Nullable Duration roundtripUsec) {
        this.roundtripUsec = roundtripUsec;
        return this;
    }
}
