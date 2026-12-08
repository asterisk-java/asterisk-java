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

import org.asteriskjava.ami.action.api.PjsipShowEndpointAction;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code IdentifyDetail}, sent in response to {@link PjsipShowEndpointAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class IdentifyDetailEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable String match;
    private @Nullable String matchRequestUri;
    private @Nullable Boolean srvLookups;
    private @Nullable String endpoint;
    private @Nullable String matchHeader;
    private @Nullable String endpointName;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public IdentifyDetailEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public IdentifyDetailEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * IP addresses or networks to match against.
     */
    public @Nullable String getMatch() {
        return match;
    }

    public IdentifyDetailEvent setMatch(@Nullable String match) {
        this.match = match;
        return this;
    }

    /**
     * Request URI to match against.
     */
    public @Nullable String getMatchRequestUri() {
        return matchRequestUri;
    }

    public IdentifyDetailEvent setMatchRequestUri(@Nullable String matchRequestUri) {
        this.matchRequestUri = matchRequestUri;
        return this;
    }

    /**
     * Perform SRV lookups for provided hostnames.
     */
    public @Nullable Boolean getSrvLookups() {
        return srvLookups;
    }

    public IdentifyDetailEvent setSrvLookups(@Nullable Boolean srvLookups) {
        this.srvLookups = srvLookups;
        return this;
    }

    /**
     * Name of endpoint identified.
     */
    public @Nullable String getEndpoint() {
        return endpoint;
    }

    public IdentifyDetailEvent setEndpoint(@Nullable String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Header/value pair to match against.
     */
    public @Nullable String getMatchHeader() {
        return matchHeader;
    }

    public IdentifyDetailEvent setMatchHeader(@Nullable String matchHeader) {
        this.matchHeader = matchHeader;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public @Nullable String getEndpointName() {
        return endpointName;
    }

    public IdentifyDetailEvent setEndpointName(@Nullable String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
}
