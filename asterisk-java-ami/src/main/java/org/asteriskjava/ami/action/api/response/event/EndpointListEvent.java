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

/**
 * Event {@code EndpointList}, sent in response to {@link PjsipShowEndpointsAction}.
 *
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 4.0.0
 */
public class EndpointListEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    private String transport;
    private String aor;
    private String auths;
    private String outboundAuths;
    private String contacts;
    private DeviceState deviceState;
    private Integer activeChannels;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public EndpointListEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public EndpointListEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * The transport configurations associated with this endpoint.
     */
    public String getTransport() {
        return transport;
    }

    public EndpointListEvent setTransport(String transport) {
        this.transport = transport;
        return this;
    }

    /**
     * The aor configurations associated with this endpoint.
     */
    public String getAor() {
        return aor;
    }

    public EndpointListEvent setAor(String aor) {
        this.aor = aor;
        return this;
    }

    /**
     * The inbound authentication configurations associated with this endpoint.
     */
    public String getAuths() {
        return auths;
    }

    public EndpointListEvent setAuths(String auths) {
        this.auths = auths;
        return this;
    }

    /**
     * The outbound authentication configurations associated with this endpoint.
     */
    public String getOutboundAuths() {
        return outboundAuths;
    }

    public EndpointListEvent setOutboundAuths(String outboundAuths) {
        this.outboundAuths = outboundAuths;
        return this;
    }

    /**
     * A comma-separated list of contacts associated with this AoR.
     */
    public String getContacts() {
        return contacts;
    }

    public EndpointListEvent setContacts(String contacts) {
        this.contacts = contacts;
        return this;
    }

    /**
     * The aggregate device state for this endpoint.
     */
    public DeviceState getDeviceState() {
        return deviceState;
    }

    public EndpointListEvent setDeviceState(DeviceState deviceState) {
        this.deviceState = deviceState;
        return this;
    }

    /**
     * The number of active channels associated with this endpoint.
     */
    public Integer getActiveChannels() {
        return activeChannels;
    }

    public EndpointListEvent setActiveChannels(Integer activeChannels) {
        this.activeChannels = activeChannels;
        return this;
    }
}
