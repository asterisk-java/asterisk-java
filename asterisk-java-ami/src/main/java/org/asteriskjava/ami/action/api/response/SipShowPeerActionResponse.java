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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.SipShowPeerAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDeserialize;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.databind.deserializer.AsteriskMapDeserializer;

import java.util.Map;

/**
 * Corresponds to a {@link SipShowPeerAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SipShowPeerActionResponse extends ManagerActionResponse {
    @AsteriskName("Channeltype")
    private String channelType;
    private String objectName;
    @AsteriskName("ChanObjectType")
    private String channelObjectType;
    private Boolean secretExist;
    private Boolean remoteSecretExist;
    @AsteriskName("MD5SecretExist")
    private Boolean md5SecretExist;
    private String context;
    private String subscribeContext;
    private String language;
    private String toneZone;
    @AsteriskName("Accountcode")
    private String accountCode;
    @AsteriskName("AMAflags")
    private String amaFlags;
    @AsteriskName("CID-CallingPres")
    private String callerIdCallingPresentation;
    @AsteriskName("SIP-FromUser")
    private String sipFromUser;
    @AsteriskName("SIP-FromDomain")
    private String sipFromDomain;
    @AsteriskName("Callgroup")
    private String callGroup;
    @AsteriskName("Pickupgroup")
    private String pickupGroup;
    @AsteriskName("MOHSuggest")
    private String mohSuggest;
    private String voiceMailbox;
    private String transferMode;
    @AsteriskName("LastMsgsSent")
    private Integer lastMessagesSent;
    @AsteriskName("Maxforwards")
    private Integer maxForwards;
    @AsteriskName("Call-limit")
    private Integer callLimit;
    @AsteriskName("Busy-level")
    private Integer busyLevel;
    @AsteriskName("MaxCallBR")
    private String maxCallBitrate;
    private Boolean dynamic;
    @AsteriskName("Callerid")
    private String callerId;
    private String regExpire;
    @AsteriskName("SIP-AuthInsecure")
    private String sipAuthInsecure;
    @AsteriskName("SIP-Forcerport")
    private String sipForcerport;
    @AsteriskName("SIP-Comedia")
    private String sipComedia;
    @AsteriskName("ACL")
    private Boolean acl;
    @AsteriskName("SIP-CanReinvite")
    private Boolean sipCanReinvite;
    @AsteriskName("SIP-DirectMedia")
    private Boolean sipDirectMedia;
    @AsteriskName("SIP-PromiscRedir")
    private Boolean sipPromiscuousRedirect;
    @AsteriskName("SIP-UserPhone")
    private Boolean sipUserPhone;
    @AsteriskName("SIP-VideoSupport")
    private Boolean sipVideoSupport;
    @AsteriskName("SIP-TextSupport")
    private Boolean sipTextSupport;
    @AsteriskName("SIP-Sess-Timers")
    private String sipSessTimers;
    @AsteriskName("SIP-Sess-Refresh")
    private String sipSessRefresh;
    @AsteriskName("SIP-Sess-Expires")
    private Integer sipSessExpires;
    @AsteriskName("SIP-Sess-Min")
    private Integer sipSessMin;
    @AsteriskName("SIP-RTP-Engine")
    private String sipRtpEngine;
    @AsteriskName("SIP-Encryption")
    private Boolean sipEncryption;
    @AsteriskName("SIP-RTCP-Mux")
    private Boolean sipRtcpMux;
    @AsteriskName("SIP-DTMFmode")
    private String sipDtmfMode;
    private String toHost;
    @AsteriskName("Address-IP")
    private String addressIp;
    @AsteriskName("Default-addr-IP")
    private String defaultAddressIp;
    @AsteriskName("Default-Username")
    private String defaultUsername;
    private String regExtension;
    private String codecs;
    private String status;
    @AsteriskName("SIP-Useragent")
    private String sipUseragent;
    @AsteriskName("Reg-Contact")
    private String regContact;
    @AsteriskName("QualifyFreq")
    private String qualifyFrequency;
    @AsteriskName("Parkinglot")
    private String parkingLot;
    @AsteriskName("ChanVariable")
    @AsteriskDeserialize(deserializer = AsteriskMapDeserializer.class)
    private Map<String, String> channelVariables;
    @AsteriskName("SIP-Use-Reason-Header")
    private Boolean sipUseReasonHeader;
    private String description;

    public String getChannelType() {
        return channelType;
    }

    public SipShowPeerActionResponse setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }

    public String getObjectName() {
        return objectName;
    }

    public SipShowPeerActionResponse setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    public String getChannelObjectType() {
        return channelObjectType;
    }

    public SipShowPeerActionResponse setChannelObjectType(String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public Boolean getSecretExist() {
        return secretExist;
    }

    public SipShowPeerActionResponse setSecretExist(Boolean secretExist) {
        this.secretExist = secretExist;
        return this;
    }

    public Boolean getRemoteSecretExist() {
        return remoteSecretExist;
    }

    public SipShowPeerActionResponse setRemoteSecretExist(Boolean remoteSecretExist) {
        this.remoteSecretExist = remoteSecretExist;
        return this;
    }

    public Boolean getMd5SecretExist() {
        return md5SecretExist;
    }

    public SipShowPeerActionResponse setMd5SecretExist(Boolean md5SecretExist) {
        this.md5SecretExist = md5SecretExist;
        return this;
    }

    public String getContext() {
        return context;
    }

    public SipShowPeerActionResponse setContext(String context) {
        this.context = context;
        return this;
    }

    public String getSubscribeContext() {
        return subscribeContext;
    }

    public SipShowPeerActionResponse setSubscribeContext(String subscribeContext) {
        this.subscribeContext = subscribeContext;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public SipShowPeerActionResponse setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getToneZone() {
        return toneZone;
    }

    public SipShowPeerActionResponse setToneZone(String toneZone) {
        this.toneZone = toneZone;
        return this;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public SipShowPeerActionResponse setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public String getAmaFlags() {
        return amaFlags;
    }

    public SipShowPeerActionResponse setAmaFlags(String amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    public String getCallerIdCallingPresentation() {
        return callerIdCallingPresentation;
    }

    public SipShowPeerActionResponse setCallerIdCallingPresentation(String callerIdCallingPresentation) {
        this.callerIdCallingPresentation = callerIdCallingPresentation;
        return this;
    }

    public String getSipFromUser() {
        return sipFromUser;
    }

    public SipShowPeerActionResponse setSipFromUser(String sipFromUser) {
        this.sipFromUser = sipFromUser;
        return this;
    }

    public String getSipFromDomain() {
        return sipFromDomain;
    }

    public SipShowPeerActionResponse setSipFromDomain(String sipFromDomain) {
        this.sipFromDomain = sipFromDomain;
        return this;
    }

    public String getCallGroup() {
        return callGroup;
    }

    public SipShowPeerActionResponse setCallGroup(String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    public String getPickupGroup() {
        return pickupGroup;
    }

    public SipShowPeerActionResponse setPickupGroup(String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    public String getMohSuggest() {
        return mohSuggest;
    }

    public SipShowPeerActionResponse setMohSuggest(String mohSuggest) {
        this.mohSuggest = mohSuggest;
        return this;
    }

    public String getVoiceMailbox() {
        return voiceMailbox;
    }

    public SipShowPeerActionResponse setVoiceMailbox(String voiceMailbox) {
        this.voiceMailbox = voiceMailbox;
        return this;
    }

    public String getTransferMode() {
        return transferMode;
    }

    public SipShowPeerActionResponse setTransferMode(String transferMode) {
        this.transferMode = transferMode;
        return this;
    }

    public Integer getLastMessagesSent() {
        return lastMessagesSent;
    }

    public SipShowPeerActionResponse setLastMessagesSent(Integer lastMessagesSent) {
        this.lastMessagesSent = lastMessagesSent;
        return this;
    }

    public Integer getMaxForwards() {
        return maxForwards;
    }

    public SipShowPeerActionResponse setMaxForwards(Integer maxForwards) {
        this.maxForwards = maxForwards;
        return this;
    }

    public Integer getCallLimit() {
        return callLimit;
    }

    public SipShowPeerActionResponse setCallLimit(Integer callLimit) {
        this.callLimit = callLimit;
        return this;
    }

    public Integer getBusyLevel() {
        return busyLevel;
    }

    public SipShowPeerActionResponse setBusyLevel(Integer busyLevel) {
        this.busyLevel = busyLevel;
        return this;
    }

    public String getMaxCallBitrate() {
        return maxCallBitrate;
    }

    public SipShowPeerActionResponse setMaxCallBitrate(String maxCallBitrate) {
        this.maxCallBitrate = maxCallBitrate;
        return this;
    }

    public Boolean getDynamic() {
        return dynamic;
    }

    public SipShowPeerActionResponse setDynamic(Boolean dynamic) {
        this.dynamic = dynamic;
        return this;
    }

    public String getCallerId() {
        return callerId;
    }

    public SipShowPeerActionResponse setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    public String getRegExpire() {
        return regExpire;
    }

    public SipShowPeerActionResponse setRegExpire(String regExpire) {
        this.regExpire = regExpire;
        return this;
    }

    public String getSipAuthInsecure() {
        return sipAuthInsecure;
    }

    public SipShowPeerActionResponse setSipAuthInsecure(String sipAuthInsecure) {
        this.sipAuthInsecure = sipAuthInsecure;
        return this;
    }

    public String getSipForcerport() {
        return sipForcerport;
    }

    public SipShowPeerActionResponse setSipForcerport(String sipForcerport) {
        this.sipForcerport = sipForcerport;
        return this;
    }

    public String getSipComedia() {
        return sipComedia;
    }

    public SipShowPeerActionResponse setSipComedia(String sipComedia) {
        this.sipComedia = sipComedia;
        return this;
    }

    public Boolean getAcl() {
        return acl;
    }

    public SipShowPeerActionResponse setAcl(Boolean acl) {
        this.acl = acl;
        return this;
    }

    public Boolean getSipCanReinvite() {
        return sipCanReinvite;
    }

    public SipShowPeerActionResponse setSipCanReinvite(Boolean sipCanReinvite) {
        this.sipCanReinvite = sipCanReinvite;
        return this;
    }

    public Boolean getSipDirectMedia() {
        return sipDirectMedia;
    }

    public SipShowPeerActionResponse setSipDirectMedia(Boolean sipDirectMedia) {
        this.sipDirectMedia = sipDirectMedia;
        return this;
    }

    public Boolean getSipPromiscuousRedirect() {
        return sipPromiscuousRedirect;
    }

    public SipShowPeerActionResponse setSipPromiscuousRedirect(Boolean sipPromiscuousRedirect) {
        this.sipPromiscuousRedirect = sipPromiscuousRedirect;
        return this;
    }

    public Boolean getSipUserPhone() {
        return sipUserPhone;
    }

    public SipShowPeerActionResponse setSipUserPhone(Boolean sipUserPhone) {
        this.sipUserPhone = sipUserPhone;
        return this;
    }

    public Boolean getSipVideoSupport() {
        return sipVideoSupport;
    }

    public SipShowPeerActionResponse setSipVideoSupport(Boolean sipVideoSupport) {
        this.sipVideoSupport = sipVideoSupport;
        return this;
    }

    public Boolean getSipTextSupport() {
        return sipTextSupport;
    }

    public SipShowPeerActionResponse setSipTextSupport(Boolean sipTextSupport) {
        this.sipTextSupport = sipTextSupport;
        return this;
    }

    public String getSipSessTimers() {
        return sipSessTimers;
    }

    public SipShowPeerActionResponse setSipSessTimers(String sipSessTimers) {
        this.sipSessTimers = sipSessTimers;
        return this;
    }

    public String getSipSessRefresh() {
        return sipSessRefresh;
    }

    public SipShowPeerActionResponse setSipSessRefresh(String sipSessRefresh) {
        this.sipSessRefresh = sipSessRefresh;
        return this;
    }

    public Integer getSipSessExpires() {
        return sipSessExpires;
    }

    public SipShowPeerActionResponse setSipSessExpires(Integer sipSessExpires) {
        this.sipSessExpires = sipSessExpires;
        return this;
    }

    public Integer getSipSessMin() {
        return sipSessMin;
    }

    public SipShowPeerActionResponse setSipSessMin(Integer sipSessMin) {
        this.sipSessMin = sipSessMin;
        return this;
    }

    public String getSipRtpEngine() {
        return sipRtpEngine;
    }

    public SipShowPeerActionResponse setSipRtpEngine(String sipRtpEngine) {
        this.sipRtpEngine = sipRtpEngine;
        return this;
    }

    public Boolean getSipEncryption() {
        return sipEncryption;
    }

    public SipShowPeerActionResponse setSipEncryption(Boolean sipEncryption) {
        this.sipEncryption = sipEncryption;
        return this;
    }

    public Boolean getSipRtcpMux() {
        return sipRtcpMux;
    }

    public SipShowPeerActionResponse setSipRtcpMux(Boolean sipRtcpMux) {
        this.sipRtcpMux = sipRtcpMux;
        return this;
    }

    public String getSipDtmfMode() {
        return sipDtmfMode;
    }

    public SipShowPeerActionResponse setSipDtmfMode(String sipDtmfMode) {
        this.sipDtmfMode = sipDtmfMode;
        return this;
    }

    public String getToHost() {
        return toHost;
    }

    public SipShowPeerActionResponse setToHost(String toHost) {
        this.toHost = toHost;
        return this;
    }

    public String getAddressIp() {
        return addressIp;
    }

    public SipShowPeerActionResponse setAddressIp(String addressIp) {
        this.addressIp = addressIp;
        return this;
    }

    public String getDefaultAddressIp() {
        return defaultAddressIp;
    }

    public SipShowPeerActionResponse setDefaultAddressIp(String defaultAddressIp) {
        this.defaultAddressIp = defaultAddressIp;
        return this;
    }

    public String getDefaultUsername() {
        return defaultUsername;
    }

    public SipShowPeerActionResponse setDefaultUsername(String defaultUsername) {
        this.defaultUsername = defaultUsername;
        return this;
    }

    public String getRegExtension() {
        return regExtension;
    }

    public SipShowPeerActionResponse setRegExtension(String regExtension) {
        this.regExtension = regExtension;
        return this;
    }

    public String getCodecs() {
        return codecs;
    }

    public SipShowPeerActionResponse setCodecs(String codecs) {
        this.codecs = codecs;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public SipShowPeerActionResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getSipUseragent() {
        return sipUseragent;
    }

    public SipShowPeerActionResponse setSipUseragent(String sipUseragent) {
        this.sipUseragent = sipUseragent;
        return this;
    }

    public String getRegContact() {
        return regContact;
    }

    public SipShowPeerActionResponse setRegContact(String regContact) {
        this.regContact = regContact;
        return this;
    }

    public String getQualifyFrequency() {
        return qualifyFrequency;
    }

    public SipShowPeerActionResponse setQualifyFrequency(String qualifyFrequency) {
        this.qualifyFrequency = qualifyFrequency;
        return this;
    }

    public String getParkingLot() {
        return parkingLot;
    }

    public SipShowPeerActionResponse setParkingLot(String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    public Map<String, String> getChannelVariables() {
        return channelVariables;
    }

    public SipShowPeerActionResponse setChannelVariables(Map<String, String> channelVariables) {
        this.channelVariables = channelVariables;
        return this;
    }

    public Boolean getSipUseReasonHeader() {
        return sipUseReasonHeader;
    }

    public SipShowPeerActionResponse setSipUseReasonHeader(Boolean sipUseReasonHeader) {
        this.sipUseReasonHeader = sipUseReasonHeader;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public SipShowPeerActionResponse setDescription(String description) {
        this.description = description;
        return this;
    }
}
