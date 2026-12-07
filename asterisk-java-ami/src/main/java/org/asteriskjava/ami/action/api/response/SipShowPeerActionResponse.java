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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.SipShowPeerAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

import java.util.Map;

/**
 * Corresponds to a {@link SipShowPeerAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Adrian Videanu
 * @since 4.0.0
 */
public class SipShowPeerActionResponse extends ManagerActionResponse {
    @AsteriskName("Channeltype")
    private @Nullable String channelType;
    private @Nullable String objectName;
    @AsteriskName("ChanObjectType")
    private @Nullable String channelObjectType;
    private @Nullable Boolean secretExist;
    private @Nullable Boolean remoteSecretExist;
    @AsteriskName("MD5SecretExist")
    private @Nullable Boolean md5SecretExist;
    private @Nullable String context;
    private @Nullable String subscribeContext;
    private @Nullable String language;
    private @Nullable String toneZone;
    @AsteriskName("Accountcode")
    private @Nullable String accountCode;
    @AsteriskName("AMAflags")
    private @Nullable String amaFlags;
    @AsteriskName("CID-CallingPres")
    private @Nullable String callerIdCallingPresentation;
    @AsteriskName("SIP-FromUser")
    private @Nullable String sipFromUser;
    @AsteriskName("SIP-FromDomain")
    private @Nullable String sipFromDomain;
    @AsteriskName("Callgroup")
    private @Nullable String callGroup;
    @AsteriskName("Pickupgroup")
    private @Nullable String pickupGroup;
    @AsteriskName("MOHSuggest")
    private @Nullable String mohSuggest;
    private @Nullable String voiceMailbox;
    private @Nullable String transferMode;
    @AsteriskName("LastMsgsSent")
    private @Nullable Integer lastMessagesSent;
    @AsteriskName("Maxforwards")
    private @Nullable Integer maxForwards;
    @AsteriskName("Call-limit")
    private @Nullable Integer callLimit;
    @AsteriskName("Busy-level")
    private @Nullable Integer busyLevel;
    @AsteriskName("MaxCallBR")
    private @Nullable String maxCallBitrate;
    private @Nullable Boolean dynamic;
    @AsteriskName("Callerid")
    private @Nullable String callerId;
    private @Nullable String regExpire;
    @AsteriskName("SIP-AuthInsecure")
    private @Nullable String sipAuthInsecure;
    @AsteriskName("SIP-Forcerport")
    private @Nullable String sipForcerport;
    @AsteriskName("SIP-Comedia")
    private @Nullable String sipComedia;
    @AsteriskName("ACL")
    private @Nullable Boolean acl;
    @AsteriskName("SIP-CanReinvite")
    private @Nullable Boolean sipCanReinvite;
    @AsteriskName("SIP-DirectMedia")
    private @Nullable Boolean sipDirectMedia;
    @AsteriskName("SIP-PromiscRedir")
    private @Nullable Boolean sipPromiscuousRedirect;
    @AsteriskName("SIP-UserPhone")
    private @Nullable Boolean sipUserPhone;
    @AsteriskName("SIP-VideoSupport")
    private @Nullable Boolean sipVideoSupport;
    @AsteriskName("SIP-TextSupport")
    private @Nullable Boolean sipTextSupport;
    @AsteriskName("SIP-Sess-Timers")
    private @Nullable String sipSessTimers;
    @AsteriskName("SIP-Sess-Refresh")
    private @Nullable String sipSessRefresh;
    @AsteriskName("SIP-Sess-Expires")
    private @Nullable Integer sipSessExpires;
    @AsteriskName("SIP-Sess-Min")
    private @Nullable Integer sipSessMin;
    @AsteriskName("SIP-RTP-Engine")
    private @Nullable String sipRtpEngine;
    @AsteriskName("SIP-Encryption")
    private @Nullable Boolean sipEncryption;
    @AsteriskName("SIP-RTCP-Mux")
    private @Nullable Boolean sipRtcpMux;
    @AsteriskName("SIP-DTMFmode")
    private @Nullable String sipDtmfMode;
    private @Nullable String toHost;
    @AsteriskName("Address-IP")
    private @Nullable String addressIp;
    @AsteriskName("Default-addr-IP")
    private @Nullable String defaultAddressIp;
    @AsteriskName("Default-Username")
    private @Nullable String defaultUsername;
    private @Nullable String regExtension;
    private @Nullable String codecs;
    private @Nullable String status;
    @AsteriskName("SIP-Useragent")
    private @Nullable String sipUseragent;
    @AsteriskName("Reg-Contact")
    private @Nullable String regContact;
    @AsteriskName("QualifyFreq")
    private @Nullable String qualifyFrequency;
    @AsteriskName("Parkinglot")
    private @Nullable String parkingLot;
    @AsteriskName("ChanVariable")
    private @Nullable Map<String, String> channelVariables;
    @AsteriskName("SIP-Use-Reason-Header")
    private @Nullable Boolean sipUseReasonHeader;
    private @Nullable String description;

    public @Nullable String getChannelType() {
        return channelType;
    }

    public SipShowPeerActionResponse setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    public @Nullable String getObjectName() {
        return objectName;
    }

    public SipShowPeerActionResponse setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    public @Nullable String getChannelObjectType() {
        return channelObjectType;
    }

    public SipShowPeerActionResponse setChannelObjectType(@Nullable String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public @Nullable Boolean getSecretExist() {
        return secretExist;
    }

    public SipShowPeerActionResponse setSecretExist(@Nullable Boolean secretExist) {
        this.secretExist = secretExist;
        return this;
    }

    public @Nullable Boolean getRemoteSecretExist() {
        return remoteSecretExist;
    }

    public SipShowPeerActionResponse setRemoteSecretExist(@Nullable Boolean remoteSecretExist) {
        this.remoteSecretExist = remoteSecretExist;
        return this;
    }

    public @Nullable Boolean getMd5SecretExist() {
        return md5SecretExist;
    }

    public SipShowPeerActionResponse setMd5SecretExist(@Nullable Boolean md5SecretExist) {
        this.md5SecretExist = md5SecretExist;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public SipShowPeerActionResponse setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getSubscribeContext() {
        return subscribeContext;
    }

    public SipShowPeerActionResponse setSubscribeContext(@Nullable String subscribeContext) {
        this.subscribeContext = subscribeContext;
        return this;
    }

    public @Nullable String getLanguage() {
        return language;
    }

    public SipShowPeerActionResponse setLanguage(@Nullable String language) {
        this.language = language;
        return this;
    }

    public @Nullable String getToneZone() {
        return toneZone;
    }

    public SipShowPeerActionResponse setToneZone(@Nullable String toneZone) {
        this.toneZone = toneZone;
        return this;
    }

    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public SipShowPeerActionResponse setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public @Nullable String getAmaFlags() {
        return amaFlags;
    }

    public SipShowPeerActionResponse setAmaFlags(@Nullable String amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    public @Nullable String getCallerIdCallingPresentation() {
        return callerIdCallingPresentation;
    }

    public SipShowPeerActionResponse setCallerIdCallingPresentation(@Nullable String callerIdCallingPresentation) {
        this.callerIdCallingPresentation = callerIdCallingPresentation;
        return this;
    }

    public @Nullable String getSipFromUser() {
        return sipFromUser;
    }

    public SipShowPeerActionResponse setSipFromUser(@Nullable String sipFromUser) {
        this.sipFromUser = sipFromUser;
        return this;
    }

    public @Nullable String getSipFromDomain() {
        return sipFromDomain;
    }

    public SipShowPeerActionResponse setSipFromDomain(@Nullable String sipFromDomain) {
        this.sipFromDomain = sipFromDomain;
        return this;
    }

    public @Nullable String getCallGroup() {
        return callGroup;
    }

    public SipShowPeerActionResponse setCallGroup(@Nullable String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    public @Nullable String getPickupGroup() {
        return pickupGroup;
    }

    public SipShowPeerActionResponse setPickupGroup(@Nullable String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    public @Nullable String getMohSuggest() {
        return mohSuggest;
    }

    public SipShowPeerActionResponse setMohSuggest(@Nullable String mohSuggest) {
        this.mohSuggest = mohSuggest;
        return this;
    }

    public @Nullable String getVoiceMailbox() {
        return voiceMailbox;
    }

    public SipShowPeerActionResponse setVoiceMailbox(@Nullable String voiceMailbox) {
        this.voiceMailbox = voiceMailbox;
        return this;
    }

    public @Nullable String getTransferMode() {
        return transferMode;
    }

    public SipShowPeerActionResponse setTransferMode(@Nullable String transferMode) {
        this.transferMode = transferMode;
        return this;
    }

    public @Nullable Integer getLastMessagesSent() {
        return lastMessagesSent;
    }

    public SipShowPeerActionResponse setLastMessagesSent(@Nullable Integer lastMessagesSent) {
        this.lastMessagesSent = lastMessagesSent;
        return this;
    }

    public @Nullable Integer getMaxForwards() {
        return maxForwards;
    }

    public SipShowPeerActionResponse setMaxForwards(@Nullable Integer maxForwards) {
        this.maxForwards = maxForwards;
        return this;
    }

    public @Nullable Integer getCallLimit() {
        return callLimit;
    }

    public SipShowPeerActionResponse setCallLimit(@Nullable Integer callLimit) {
        this.callLimit = callLimit;
        return this;
    }

    public @Nullable Integer getBusyLevel() {
        return busyLevel;
    }

    public SipShowPeerActionResponse setBusyLevel(@Nullable Integer busyLevel) {
        this.busyLevel = busyLevel;
        return this;
    }

    public @Nullable String getMaxCallBitrate() {
        return maxCallBitrate;
    }

    public SipShowPeerActionResponse setMaxCallBitrate(@Nullable String maxCallBitrate) {
        this.maxCallBitrate = maxCallBitrate;
        return this;
    }

    public @Nullable Boolean getDynamic() {
        return dynamic;
    }

    public SipShowPeerActionResponse setDynamic(@Nullable Boolean dynamic) {
        this.dynamic = dynamic;
        return this;
    }

    public @Nullable String getCallerId() {
        return callerId;
    }

    public SipShowPeerActionResponse setCallerId(@Nullable String callerId) {
        this.callerId = callerId;
        return this;
    }

    public @Nullable String getRegExpire() {
        return regExpire;
    }

    public SipShowPeerActionResponse setRegExpire(@Nullable String regExpire) {
        this.regExpire = regExpire;
        return this;
    }

    public @Nullable String getSipAuthInsecure() {
        return sipAuthInsecure;
    }

    public SipShowPeerActionResponse setSipAuthInsecure(@Nullable String sipAuthInsecure) {
        this.sipAuthInsecure = sipAuthInsecure;
        return this;
    }

    public @Nullable String getSipForcerport() {
        return sipForcerport;
    }

    public SipShowPeerActionResponse setSipForcerport(@Nullable String sipForcerport) {
        this.sipForcerport = sipForcerport;
        return this;
    }

    public @Nullable String getSipComedia() {
        return sipComedia;
    }

    public SipShowPeerActionResponse setSipComedia(@Nullable String sipComedia) {
        this.sipComedia = sipComedia;
        return this;
    }

    public @Nullable Boolean getAcl() {
        return acl;
    }

    public SipShowPeerActionResponse setAcl(@Nullable Boolean acl) {
        this.acl = acl;
        return this;
    }

    public @Nullable Boolean getSipCanReinvite() {
        return sipCanReinvite;
    }

    public SipShowPeerActionResponse setSipCanReinvite(@Nullable Boolean sipCanReinvite) {
        this.sipCanReinvite = sipCanReinvite;
        return this;
    }

    public @Nullable Boolean getSipDirectMedia() {
        return sipDirectMedia;
    }

    public SipShowPeerActionResponse setSipDirectMedia(@Nullable Boolean sipDirectMedia) {
        this.sipDirectMedia = sipDirectMedia;
        return this;
    }

    public @Nullable Boolean getSipPromiscuousRedirect() {
        return sipPromiscuousRedirect;
    }

    public SipShowPeerActionResponse setSipPromiscuousRedirect(@Nullable Boolean sipPromiscuousRedirect) {
        this.sipPromiscuousRedirect = sipPromiscuousRedirect;
        return this;
    }

    public @Nullable Boolean getSipUserPhone() {
        return sipUserPhone;
    }

    public SipShowPeerActionResponse setSipUserPhone(@Nullable Boolean sipUserPhone) {
        this.sipUserPhone = sipUserPhone;
        return this;
    }

    public @Nullable Boolean getSipVideoSupport() {
        return sipVideoSupport;
    }

    public SipShowPeerActionResponse setSipVideoSupport(@Nullable Boolean sipVideoSupport) {
        this.sipVideoSupport = sipVideoSupport;
        return this;
    }

    public @Nullable Boolean getSipTextSupport() {
        return sipTextSupport;
    }

    public SipShowPeerActionResponse setSipTextSupport(@Nullable Boolean sipTextSupport) {
        this.sipTextSupport = sipTextSupport;
        return this;
    }

    public @Nullable String getSipSessTimers() {
        return sipSessTimers;
    }

    public SipShowPeerActionResponse setSipSessTimers(@Nullable String sipSessTimers) {
        this.sipSessTimers = sipSessTimers;
        return this;
    }

    public @Nullable String getSipSessRefresh() {
        return sipSessRefresh;
    }

    public SipShowPeerActionResponse setSipSessRefresh(@Nullable String sipSessRefresh) {
        this.sipSessRefresh = sipSessRefresh;
        return this;
    }

    public @Nullable Integer getSipSessExpires() {
        return sipSessExpires;
    }

    public SipShowPeerActionResponse setSipSessExpires(@Nullable Integer sipSessExpires) {
        this.sipSessExpires = sipSessExpires;
        return this;
    }

    public @Nullable Integer getSipSessMin() {
        return sipSessMin;
    }

    public SipShowPeerActionResponse setSipSessMin(@Nullable Integer sipSessMin) {
        this.sipSessMin = sipSessMin;
        return this;
    }

    public @Nullable String getSipRtpEngine() {
        return sipRtpEngine;
    }

    public SipShowPeerActionResponse setSipRtpEngine(@Nullable String sipRtpEngine) {
        this.sipRtpEngine = sipRtpEngine;
        return this;
    }

    public @Nullable Boolean getSipEncryption() {
        return sipEncryption;
    }

    public SipShowPeerActionResponse setSipEncryption(@Nullable Boolean sipEncryption) {
        this.sipEncryption = sipEncryption;
        return this;
    }

    public @Nullable Boolean getSipRtcpMux() {
        return sipRtcpMux;
    }

    public SipShowPeerActionResponse setSipRtcpMux(@Nullable Boolean sipRtcpMux) {
        this.sipRtcpMux = sipRtcpMux;
        return this;
    }

    public @Nullable String getSipDtmfMode() {
        return sipDtmfMode;
    }

    public SipShowPeerActionResponse setSipDtmfMode(@Nullable String sipDtmfMode) {
        this.sipDtmfMode = sipDtmfMode;
        return this;
    }

    public @Nullable String getToHost() {
        return toHost;
    }

    public SipShowPeerActionResponse setToHost(@Nullable String toHost) {
        this.toHost = toHost;
        return this;
    }

    public @Nullable String getAddressIp() {
        return addressIp;
    }

    public SipShowPeerActionResponse setAddressIp(@Nullable String addressIp) {
        this.addressIp = addressIp;
        return this;
    }

    public @Nullable String getDefaultAddressIp() {
        return defaultAddressIp;
    }

    public SipShowPeerActionResponse setDefaultAddressIp(@Nullable String defaultAddressIp) {
        this.defaultAddressIp = defaultAddressIp;
        return this;
    }

    public @Nullable String getDefaultUsername() {
        return defaultUsername;
    }

    public SipShowPeerActionResponse setDefaultUsername(@Nullable String defaultUsername) {
        this.defaultUsername = defaultUsername;
        return this;
    }

    public @Nullable String getRegExtension() {
        return regExtension;
    }

    public SipShowPeerActionResponse setRegExtension(@Nullable String regExtension) {
        this.regExtension = regExtension;
        return this;
    }

    public @Nullable String getCodecs() {
        return codecs;
    }

    public SipShowPeerActionResponse setCodecs(@Nullable String codecs) {
        this.codecs = codecs;
        return this;
    }

    public @Nullable String getStatus() {
        return status;
    }

    public SipShowPeerActionResponse setStatus(@Nullable String status) {
        this.status = status;
        return this;
    }

    public @Nullable String getSipUseragent() {
        return sipUseragent;
    }

    public SipShowPeerActionResponse setSipUseragent(@Nullable String sipUseragent) {
        this.sipUseragent = sipUseragent;
        return this;
    }

    public @Nullable String getRegContact() {
        return regContact;
    }

    public SipShowPeerActionResponse setRegContact(@Nullable String regContact) {
        this.regContact = regContact;
        return this;
    }

    public @Nullable String getQualifyFrequency() {
        return qualifyFrequency;
    }

    public SipShowPeerActionResponse setQualifyFrequency(@Nullable String qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    public @Nullable String getParkingLot() {
        return parkingLot;
    }

    public SipShowPeerActionResponse setParkingLot(@Nullable String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    public @Nullable Map<String, String> getChannelVariables() {
        return channelVariables;
    }

    public SipShowPeerActionResponse setChannelVariables(@Nullable Map<String, String> channelVariables) {
        this.channelVariables = channelVariables;
        return this;
    }

    public @Nullable Boolean getSipUseReasonHeader() {
        return sipUseReasonHeader;
    }

    public SipShowPeerActionResponse setSipUseReasonHeader(@Nullable Boolean sipUseReasonHeader) {
        this.sipUseReasonHeader = sipUseReasonHeader;
        return this;
    }

    public @Nullable String getDescription() {
        return description;
    }

    public SipShowPeerActionResponse setDescription(@Nullable String description) {
        this.description = description;
        return this;
    }
}
