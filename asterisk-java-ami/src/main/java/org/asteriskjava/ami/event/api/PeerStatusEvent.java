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

import org.asteriskjava.ami.action.api.SipPeerStatusAction;

/**
 * Raised when the state of a peer changes.
 * <p>
 * Asterisk also sends it in the event list of {@link SipPeerStatusAction}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/PeerStatus/">PeerStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/PeerStatus/">PeerStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/PeerStatus/">PeerStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/PeerStatus/">PeerStatus</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class PeerStatusEvent extends ManagerEvent {
    private String channelType;
    private String peer;
    private String peerStatus;
    private String cause;
    private String address;
    private Integer port;
    private Integer time;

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
    public Integer getPort() {
        return port;
    }

    public PeerStatusEvent setPort(Integer port) {
        this.port = port;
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
}
