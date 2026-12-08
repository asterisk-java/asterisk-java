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

import org.jspecify.annotations.Nullable;

/**
 * Raised when a request fails due to some aspect of the requested item not being supported by the service.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/RequestNotSupported/">RequestNotSupported</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/RequestNotSupported/">RequestNotSupported</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/RequestNotSupported/">RequestNotSupported</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/RequestNotSupported/">RequestNotSupported</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @since 1.0.0
 */
public class RequestNotSupportedEvent extends AbstractSecurityEvent {
    private @Nullable String requestType;

    /**
     * The type of request attempted.
     */
    public @Nullable String getRequestType() {
        return requestType;
    }

    public RequestNotSupportedEvent setRequestType(@Nullable String requestType) {
        this.requestType = requestType;
        return this;
    }
}
