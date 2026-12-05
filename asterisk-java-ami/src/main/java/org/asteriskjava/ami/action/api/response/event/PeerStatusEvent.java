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

import org.asteriskjava.ami.action.api.SipPeerStatusAction;
import org.asteriskjava.core.annotation.Since;

/**
 * Event {@code PeerStatus}, sent in response to {@link SipPeerStatusAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class PeerStatusEvent extends ResponseEvent {
    private String privilege;
    private String channelType;
    private String peer;
    private String peerStatus;
    private Integer time;
    private String cause;
    private String address;
    private String port;

    public String getPrivilege() {
        return privilege;
    }

    public PeerStatusEvent setPrivilege(String privilege) {
        this.privilege = privilege;
        return this;
    }

    /**
     * The channel technology of the peer.
     */
    public String getChannelType() {
        return channelType;
    }

    public PeerStatusEvent setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }

    /**
     * The name of the peer (including channel technology).
     */
    public String getPeer() {
        return peer;
    }

    public PeerStatusEvent setPeer(String peer) {
        this.peer = peer;
        return this;
    }

    /**
     * New status of the peer.
     */
    public String getPeerStatus() {
        return peerStatus;
    }

    public PeerStatusEvent setPeerStatus(String peerStatus) {
        this.peerStatus = peerStatus;
        return this;
    }

    /**
     * Time it takes to reach the peer and receive a response.
     */
    public Integer getTime() {
        return time;
    }

    public PeerStatusEvent setTime(Integer time) {
        this.time = time;
        return this;
    }

    /**
     * The reason the status has changed.
     */
    public String getCause() {
        return cause;
    }

    public PeerStatusEvent setCause(String cause) {
        this.cause = cause;
        return this;
    }

    /**
     * New address of the peer.
     */
    public String getAddress() {
        return address;
    }

    public PeerStatusEvent setAddress(String address) {
        this.address = address;
        return this;
    }

    /**
     * New port for the peer.
     */
    public String getPort() {
        return port;
    }

    public PeerStatusEvent setPort(String port) {
        this.port = port;
        return this;
    }
}
