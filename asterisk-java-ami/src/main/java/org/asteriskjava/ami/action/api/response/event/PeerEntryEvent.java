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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String channelType;
    private @Nullable String objectName;
    @AsteriskName("ChanObjectType")
    private @Nullable String channelObjectType;
    @AsteriskName("IPaddress")
    private @Nullable String ipAddress;
    private @Nullable String mask;
    private @Nullable Integer port;
    private @Nullable Boolean dynamic;
    private @Nullable Boolean trunk;
    private @Nullable String encryption;
    private @Nullable String status;
    private @Nullable String objectUsername;
    @AsteriskName("IPport")
    private @Nullable Integer ipPort;
    private @Nullable Boolean autoForcerport;
    private @Nullable Boolean forcerport;
    private @Nullable Boolean autoComedia;
    private @Nullable Boolean comedia;
    private @Nullable Boolean videoSupport;
    private @Nullable Boolean textSupport;
    @AsteriskName("ACL")
    private @Nullable Boolean acl;
    private @Nullable Boolean realtimeDevice;
    private @Nullable String description;
    @AsteriskName("Accountcode")
    private @Nullable String accountCode;

    public @Nullable String getChannelType() {
        return channelType;
    }

    public PeerEntryEvent setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    public @Nullable String getObjectName() {
        return objectName;
    }

    public PeerEntryEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    public @Nullable String getChannelObjectType() {
        return channelObjectType;
    }

    public PeerEntryEvent setChannelObjectType(@Nullable String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public @Nullable String getIpAddress() {
        return ipAddress;
    }

    public PeerEntryEvent setIpAddress(@Nullable String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public @Nullable String getMask() {
        return mask;
    }

    public PeerEntryEvent setMask(@Nullable String mask) {
        this.mask = mask;
        return this;
    }

    public @Nullable Integer getPort() {
        return port;
    }

    public PeerEntryEvent setPort(@Nullable Integer port) {
        this.port = port;
        return this;
    }

    public @Nullable Boolean getDynamic() {
        return dynamic;
    }

    public PeerEntryEvent setDynamic(@Nullable Boolean dynamic) {
        this.dynamic = dynamic;
        return this;
    }

    public @Nullable Boolean getTrunk() {
        return trunk;
    }

    public PeerEntryEvent setTrunk(@Nullable Boolean trunk) {
        this.trunk = trunk;
        return this;
    }

    public @Nullable String getEncryption() {
        return encryption;
    }

    public PeerEntryEvent setEncryption(@Nullable String encryption) {
        this.encryption = encryption;
        return this;
    }

    public @Nullable String getStatus() {
        return status;
    }

    public PeerEntryEvent setStatus(@Nullable String status) {
        this.status = status;
        return this;
    }

    public @Nullable String getObjectUsername() {
        return objectUsername;
    }

    public PeerEntryEvent setObjectUsername(@Nullable String objectUsername) {
        this.objectUsername = objectUsername;
        return this;
    }

    public @Nullable Integer getIpPort() {
        return ipPort;
    }

    public PeerEntryEvent setIpPort(@Nullable Integer ipPort) {
        this.ipPort = ipPort;
        return this;
    }

    public @Nullable Boolean getAutoForcerport() {
        return autoForcerport;
    }

    public PeerEntryEvent setAutoForcerport(@Nullable Boolean autoForcerport) {
        this.autoForcerport = autoForcerport;
        return this;
    }

    public @Nullable Boolean getForcerport() {
        return forcerport;
    }

    public PeerEntryEvent setForcerport(@Nullable Boolean forcerport) {
        this.forcerport = forcerport;
        return this;
    }

    public @Nullable Boolean getAutoComedia() {
        return autoComedia;
    }

    public PeerEntryEvent setAutoComedia(@Nullable Boolean autoComedia) {
        this.autoComedia = autoComedia;
        return this;
    }

    public @Nullable Boolean getComedia() {
        return comedia;
    }

    public PeerEntryEvent setComedia(@Nullable Boolean comedia) {
        this.comedia = comedia;
        return this;
    }

    public @Nullable Boolean getVideoSupport() {
        return videoSupport;
    }

    public PeerEntryEvent setVideoSupport(@Nullable Boolean videoSupport) {
        this.videoSupport = videoSupport;
        return this;
    }

    public @Nullable Boolean getTextSupport() {
        return textSupport;
    }

    public PeerEntryEvent setTextSupport(@Nullable Boolean textSupport) {
        this.textSupport = textSupport;
        return this;
    }

    public @Nullable Boolean getAcl() {
        return acl;
    }

    public PeerEntryEvent setAcl(@Nullable Boolean acl) {
        this.acl = acl;
        return this;
    }

    public @Nullable Boolean getRealtimeDevice() {
        return realtimeDevice;
    }

    public PeerEntryEvent setRealtimeDevice(@Nullable Boolean realtimeDevice) {
        this.realtimeDevice = realtimeDevice;
        return this;
    }

    public @Nullable String getDescription() {
        return description;
    }

    public PeerEntryEvent setDescription(@Nullable String description) {
        this.description = description;
        return this;
    }

    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public PeerEntryEvent setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }
}
