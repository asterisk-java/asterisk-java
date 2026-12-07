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

import org.asteriskjava.ami.action.api.PjsipShowEndpointsAction;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.DeviceState;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code EndpointList}, sent in response to {@link PjsipShowEndpointsAction}.
 *
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 4.0.0
 */
public class EndpointListEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable String transport;
    private @Nullable String aor;
    private @Nullable String auths;
    private @Nullable String outboundAuths;
    private @Nullable String contacts;
    private @Nullable DeviceState deviceState;
    private @Nullable Integer activeChannels;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public EndpointListEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public EndpointListEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * The transport configurations associated with this endpoint.
     */
    public @Nullable String getTransport() {
        return transport;
    }

    public EndpointListEvent setTransport(@Nullable String transport) {
        this.transport = transport;
        return this;
    }

    /**
     * The aor configurations associated with this endpoint.
     */
    public @Nullable String getAor() {
        return aor;
    }

    public EndpointListEvent setAor(@Nullable String aor) {
        this.aor = aor;
        return this;
    }

    /**
     * The inbound authentication configurations associated with this endpoint.
     */
    public @Nullable String getAuths() {
        return auths;
    }

    public EndpointListEvent setAuths(@Nullable String auths) {
        this.auths = auths;
        return this;
    }

    /**
     * The outbound authentication configurations associated with this endpoint.
     */
    public @Nullable String getOutboundAuths() {
        return outboundAuths;
    }

    public EndpointListEvent setOutboundAuths(@Nullable String outboundAuths) {
        this.outboundAuths = outboundAuths;
        return this;
    }

    /**
     * A comma-separated list of contacts associated with this AoR.
     */
    public @Nullable String getContacts() {
        return contacts;
    }

    public EndpointListEvent setContacts(@Nullable String contacts) {
        this.contacts = contacts;
        return this;
    }

    /**
     * The aggregate device state for this endpoint.
     */
    public @Nullable DeviceState getDeviceState() {
        return deviceState;
    }

    public EndpointListEvent setDeviceState(@Nullable DeviceState deviceState) {
        this.deviceState = deviceState;
        return this;
    }

    /**
     * The number of active channels associated with this endpoint.
     */
    public @Nullable Integer getActiveChannels() {
        return activeChannels;
    }

    public EndpointListEvent setActiveChannels(@Nullable Integer activeChannels) {
        this.activeChannels = activeChannels;
        return this;
    }
}
