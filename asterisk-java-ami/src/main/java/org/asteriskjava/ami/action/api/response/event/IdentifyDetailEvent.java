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

/**
 * Event {@code IdentifyDetail}, sent in response to {@link PjsipShowEndpointAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class IdentifyDetailEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    private String match;
    private String matchRequestUri;
    private Boolean srvLookups;
    private String endpoint;
    private String matchHeader;
    private String endpointName;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public IdentifyDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public IdentifyDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * IP addresses or networks to match against.
     */
    public String getMatch() {
        return match;
    }

    public IdentifyDetailEvent setMatch(String match) {
        this.match = match;
        return this;
    }

    /**
     * Request URI to match against.
     */
    public String getMatchRequestUri() {
        return matchRequestUri;
    }

    public IdentifyDetailEvent setMatchRequestUri(String matchRequestUri) {
        this.matchRequestUri = matchRequestUri;
        return this;
    }

    /**
     * Perform SRV lookups for provided hostnames.
     */
    public Boolean getSrvLookups() {
        return srvLookups;
    }

    public IdentifyDetailEvent setSrvLookups(Boolean srvLookups) {
        this.srvLookups = srvLookups;
        return this;
    }

    /**
     * Name of endpoint identified.
     */
    public String getEndpoint() {
        return endpoint;
    }

    public IdentifyDetailEvent setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Header/value pair to match against.
     */
    public String getMatchHeader() {
        return matchHeader;
    }

    public IdentifyDetailEvent setMatchHeader(String matchHeader) {
        this.matchHeader = matchHeader;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public String getEndpointName() {
        return endpointName;
    }

    public IdentifyDetailEvent setEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
}
