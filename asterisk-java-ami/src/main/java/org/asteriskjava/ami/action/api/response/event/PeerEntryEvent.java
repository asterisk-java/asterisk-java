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

import org.asteriskjava.ami.action.api.IaxPeerListAction;
import org.asteriskjava.ami.action.api.IaxPeersAction;
import org.asteriskjava.ami.action.api.SipPeersAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * Event {@code PeerEntry}, sent in response to {@link IaxPeerListAction}, {@link IaxPeersAction},
 * {@link SipPeersAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Robert Sutton
 * @author Sebastian Gutierrez
 * @since 4.0.0
 */
public class PeerEntryEvent extends ManagerEvent {
    @AsteriskName("Channeltype")
    private String channelType;
    private String objectName;
    @AsteriskName("ChanObjectType")
    private String channelObjectType;
    @AsteriskName("IPaddress")
    private String ipAddress;
    private String mask;
    private Integer port;
    private Boolean dynamic;
    private Boolean trunk;
    private String encryption;
    private String status;
    private String objectUsername;
    @AsteriskName("IPport")
    private Integer ipPort;
    private Boolean autoForcerport;
    private Boolean forcerport;
    private Boolean autoComedia;
    private Boolean comedia;
    private Boolean videoSupport;
    private Boolean textSupport;
    @AsteriskName("ACL")
    private Boolean acl;
    private Boolean realtimeDevice;
    private String description;
    @AsteriskName("Accountcode")
    private String accountCode;

    public String getChannelType() {
        return channelType;
    }

    public PeerEntryEvent setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }

    public String getObjectName() {
        return objectName;
    }

    public PeerEntryEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    public String getChannelObjectType() {
        return channelObjectType;
    }

    public PeerEntryEvent setChannelObjectType(String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public PeerEntryEvent setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public String getMask() {
        return mask;
    }

    public PeerEntryEvent setMask(String mask) {
        this.mask = mask;
        return this;
    }

    public Integer getPort() {
        return port;
    }

    public PeerEntryEvent setPort(Integer port) {
        this.port = port;
        return this;
    }

    public Boolean getDynamic() {
        return dynamic;
    }

    public PeerEntryEvent setDynamic(Boolean dynamic) {
        this.dynamic = dynamic;
        return this;
    }

    public Boolean getTrunk() {
        return trunk;
    }

    public PeerEntryEvent setTrunk(Boolean trunk) {
        this.trunk = trunk;
        return this;
    }

    public String getEncryption() {
        return encryption;
    }

    public PeerEntryEvent setEncryption(String encryption) {
        this.encryption = encryption;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public PeerEntryEvent setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getObjectUsername() {
        return objectUsername;
    }

    public PeerEntryEvent setObjectUsername(String objectUsername) {
        this.objectUsername = objectUsername;
        return this;
    }

    public Integer getIpPort() {
        return ipPort;
    }

    public PeerEntryEvent setIpPort(Integer ipPort) {
        this.ipPort = ipPort;
        return this;
    }

    public Boolean getAutoForcerport() {
        return autoForcerport;
    }

    public PeerEntryEvent setAutoForcerport(Boolean autoForcerport) {
        this.autoForcerport = autoForcerport;
        return this;
    }

    public Boolean getForcerport() {
        return forcerport;
    }

    public PeerEntryEvent setForcerport(Boolean forcerport) {
        this.forcerport = forcerport;
        return this;
    }

    public Boolean getAutoComedia() {
        return autoComedia;
    }

    public PeerEntryEvent setAutoComedia(Boolean autoComedia) {
        this.autoComedia = autoComedia;
        return this;
    }

    public Boolean getComedia() {
        return comedia;
    }

    public PeerEntryEvent setComedia(Boolean comedia) {
        this.comedia = comedia;
        return this;
    }

    public Boolean getVideoSupport() {
        return videoSupport;
    }

    public PeerEntryEvent setVideoSupport(Boolean videoSupport) {
        this.videoSupport = videoSupport;
        return this;
    }

    public Boolean getTextSupport() {
        return textSupport;
    }

    public PeerEntryEvent setTextSupport(Boolean textSupport) {
        this.textSupport = textSupport;
        return this;
    }

    public Boolean getAcl() {
        return acl;
    }

    public PeerEntryEvent setAcl(Boolean acl) {
        this.acl = acl;
        return this;
    }

    public Boolean getRealtimeDevice() {
        return realtimeDevice;
    }

    public PeerEntryEvent setRealtimeDevice(Boolean realtimeDevice) {
        this.realtimeDevice = realtimeDevice;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public PeerEntryEvent setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public PeerEntryEvent setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }
}
