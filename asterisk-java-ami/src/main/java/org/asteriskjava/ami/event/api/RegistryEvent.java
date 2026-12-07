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
 * Raised when an outbound registration completes.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Registry/">Registry</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Registry/">Registry</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Registry/">Registry</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Registry/">Registry</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class RegistryEvent extends ManagerEvent {
    private @Nullable String channelType;
    private @Nullable String username;
    private @Nullable String domain;
    private @Nullable Status status;
    private @Nullable String cause;

    public enum Status {
        @AsteriskName("Registered")
        REGISTERED,
        @AsteriskName("Unregistered")
        UNREGISTERED,
        @AsteriskName("Rejected")
        REJECTED,
        @AsteriskName("Failed")
        FAILED,
        UNKNOWN,
    }

    /**
     * The type of channel that was registered (or not).
     */
    public @Nullable String getChannelType() {
        return channelType;
    }

    public RegistryEvent setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    /**
     * The username portion of the registration.
     */
    public @Nullable String getUsername() {
        return username;
    }

    public RegistryEvent setUsername(@Nullable String username) {
        this.username = username;
        return this;
    }

    /**
     * The address portion of the registration.
     */
    public @Nullable String getDomain() {
        return domain;
    }

    public RegistryEvent setDomain(@Nullable String domain) {
        this.domain = domain;
        return this;
    }

    /**
     * The status of the registration request.
     */
    public @Nullable Status getStatus() {
        return status;
    }

    public RegistryEvent setStatus(@Nullable Status status) {
        this.status = status;
        return this;
    }

    /**
     * What caused the rejection of the request, if available.
     */
    public @Nullable String getCause() {
        return cause;
    }

    public RegistryEvent setCause(@Nullable String cause) {
        this.cause = cause;
        return this;
    }
}
