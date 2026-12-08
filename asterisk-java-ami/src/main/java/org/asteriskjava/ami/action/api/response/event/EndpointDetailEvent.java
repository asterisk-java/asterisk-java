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
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.DeviceState;

import java.time.Duration;

/**
 * Event {@code EndpointDetail}, sent in response to {@link PjsipShowEndpointAction}.
 *
 * @author Piotr Olaszewski
 * @author Steve Sether
 * @since 4.0.0
 */
public class EndpointDetailEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    private Boolean rpidImmediate;
    private Boolean webrtc;
    private Boolean ignore183WithoutSdp;
    private Boolean sendAoc;
    private Integer deviceStateBusyAt;
    @AsteriskName("T38UdptlMaxdatagram")
    private Integer t38UdptlMaxDatagram;
    private String codecPrefsIncomingAnswer;
    private String securityNegotiation;
    private Integer dtlsRekey;
    private Integer rtpPortEnd;
    private String namedPickupGroup;
    private String directMediaMethod;
    private Boolean sendRpid;
    private String pickupGroup;
    private String sdpSession;
    private String dtlsVerify;
    private String messageContext;
    @AsteriskName("Tenantid")
    private String tenantId;
    private String mailboxes;
    private String recordOnFeature;
    private String dtlsPrivateKey;
    private String dtlsFingerprint;
    private String overlapContext;
    private String outgoingCallOfferPref;
    private Integer rtpPortStart;
    private String fromDomain;
    @AsteriskDuration
    private Duration timersSessExpires;
    private String namedCallGroup;
    private String dtlsCipher;
    private Boolean mediaEncryptionOptimistic;
    private Boolean suppressQ850ReasonHeaders;
    private String aors;
    private String identifyBy;
    @AsteriskName("CalleridPrivacy")
    private String callerIdPrivacy;
    private Boolean mwiSubscribeReplacesUnsolicited;
    private Integer cosAudio;
    private Boolean followEarlyMediaFork;
    private String context;
    private Boolean rtpSymmetric;
    private String transport;
    private String mohSuggest;
    private Boolean t38Udptl;
    private Boolean faxDetect;
    private Boolean t38BindUdptlToMediaAddress;
    private Integer tosVideo;
    private Boolean srtpTag32;
    private Boolean referBlindProgress;
    private Integer maxAudioStreams;
    private Boolean bundle;
    private Boolean useAvpf;
    private String callGroup;
    private Boolean sendConnectedLine;
    @AsteriskDuration
    private Duration faxDetectTimeout;
    private String sdpOwner;
    private Boolean forceRport;
    @AsteriskName("CalleridTag")
    private String callerIdTag;
    @AsteriskDuration
    private Duration rtpTimeoutHold;
    private Boolean suppressMohOnSendonly;
    private Boolean usePtime;
    private String mediaAddress;
    private String voicemailExtension;
    @AsteriskDuration
    private Duration rtpTimeout;
    private String stirShaken;
    private String setVar;
    private String contactAcl;
    private Boolean preferredCodecOnly;
    private String geolocOutgoingCallProfile;
    private Boolean forceAvp;
    private String recordOffFeature;
    private String fromUser;
    private Boolean sendDiversion;
    private Boolean sendHistoryInfo;
    private Boolean t38UdptlIpv6;
    private String toneZone;
    private String language;
    private Boolean allowSubscribe;
    private Boolean rtpIpv6;
    @AsteriskName("Callerid")
    private String callerId;
    private Boolean mohPassthrough;
    private Integer cosVideo;
    private Boolean dtlsAutoGenerateCert;
    private Boolean asymmetricRtpCodec;
    private String geolocIncomingCallProfile;
    private Boolean iceSupport;
    private Boolean aggregateMwi;
    private Boolean oneTouchRecording;
    private String mwiFromUser;
    private String redirectMethod;
    @AsteriskName("Accountcode")
    private String accountCode;
    private String codecPrefsOutgoingAnswer;
    private String allow;
    private Boolean rewriteContact;
    private Boolean userEqPhone;
    private String rtpEngine;
    private String followRedirectMethods;
    private String subscribeContext;
    private Boolean notifyEarlyInuseRinging;
    private String incomingMwiMailbox;
    private String incomingCallOfferPref;
    private Boolean allowUnauthenticatedOptions;
    private String auth;
    private String directMediaGlareMitigation;
    private Boolean trustIdInbound;
    private String stirShakenProfile;
    private Boolean bindRtpToMediaAddress;
    private Boolean disableDirectMediaOnNat;
    private String mediaEncryption;
    private Boolean mediaUseReceivedTransport;
    private Boolean allowOverlap;
    private String dtmfMode;
    private String outboundAuth;
    private Integer tosAudio;
    private String dtlsCertFile;
    private String dtlsCaPath;
    private String dtlsSetup;
    private String connectedLineMethod;
    private Boolean g726NonStandard;
    @AsteriskName("100rel")
    private String rel100;
    private String timers;
    private Boolean directMedia;
    private String acl;
    @AsteriskDuration
    private Duration timersMinSe;
    private Boolean trustIdOutbound;
    private Integer subMinExpiry;
    private Boolean rtcpMux;
    private Integer maxVideoStreams;
    private Boolean acceptMultipleSdpAnswers;
    private String codecPrefsIncomingOffer;
    private String codecPrefsOutgoingOffer;
    private Boolean trustConnectedLine;
    private Boolean sendPai;
    @AsteriskDuration
    private Duration rtpKeepalive;
    private String t38UdptlEc;
    private Boolean t38UdptlNat;
    private Boolean allowTransfer;
    private String dtlsCaFile;
    private String outboundProxy;
    private Boolean inbandProgress;
    private DeviceState deviceState;
    private Integer activeChannels;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public EndpointDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public EndpointDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Immediately send connected line updates on unanswered incoming calls.
     */
    public Boolean getRpidImmediate() {
        return rpidImmediate;
    }

    public EndpointDetailEvent setRpidImmediate(Boolean rpidImmediate) {
        this.rpidImmediate = rpidImmediate;
        return this;
    }

    /**
     * Defaults and enables some options that are relevant to WebRTC.
     */
    public Boolean getWebrtc() {
        return webrtc;
    }

    public EndpointDetailEvent setWebrtc(Boolean webrtc) {
        this.webrtc = webrtc;
        return this;
    }

    /**
     * Do not forward 183 when it doesn't contain SDP.
     */
    public Boolean getIgnore183WithoutSdp() {
        return ignore183WithoutSdp;
    }

    public EndpointDetailEvent setIgnore183WithoutSdp(Boolean ignore183WithoutSdp) {
        this.ignore183WithoutSdp = ignore183WithoutSdp;
        return this;
    }

    /**
     * Send Advice-of-Charge messages.
     */
    public Boolean getSendAoc() {
        return sendAoc;
    }

    public EndpointDetailEvent setSendAoc(Boolean sendAoc) {
        this.sendAoc = sendAoc;
        return this;
    }

    /**
     * The number of in-use channels which will cause busy to be returned as device state.
     */
    public Integer getDeviceStateBusyAt() {
        return deviceStateBusyAt;
    }

    public EndpointDetailEvent setDeviceStateBusyAt(Integer deviceStateBusyAt) {
        this.deviceStateBusyAt = deviceStateBusyAt;
        return this;
    }

    /**
     * T.38 UDPTL maximum datagram size.
     */
    public Integer getT38UdptlMaxDatagram() {
        return t38UdptlMaxDatagram;
    }

    public EndpointDetailEvent setT38UdptlMaxDatagram(Integer t38UdptlMaxDatagram) {
        this.t38UdptlMaxDatagram = t38UdptlMaxDatagram;
        return this;
    }

    /**
     * Codec negotiation prefs for incoming answers.
     */
    public String getCodecPrefsIncomingAnswer() {
        return codecPrefsIncomingAnswer;
    }

    public EndpointDetailEvent setCodecPrefsIncomingAnswer(String codecPrefsIncomingAnswer) {
        this.codecPrefsIncomingAnswer = codecPrefsIncomingAnswer;
        return this;
    }

    /**
     * The kind of security agreement negotiation to use.
     */
    public String getSecurityNegotiation() {
        return securityNegotiation;
    }

    public EndpointDetailEvent setSecurityNegotiation(String securityNegotiation) {
        this.securityNegotiation = securityNegotiation;
        return this;
    }

    /**
     * Interval at which to renegotiate the TLS session and rekey the SRTP session.
     */
    public Integer getDtlsRekey() {
        return dtlsRekey;
    }

    public EndpointDetailEvent setDtlsRekey(Integer dtlsRekey) {
        this.dtlsRekey = dtlsRekey;
        return this;
    }

    /**
     * Per-endpoint ending RTP port number.
     */
    public Integer getRtpPortEnd() {
        return rtpPortEnd;
    }

    public EndpointDetailEvent setRtpPortEnd(Integer rtpPortEnd) {
        this.rtpPortEnd = rtpPortEnd;
        return this;
    }

    /**
     * The named pickup groups that a channel can pickup.
     */
    public String getNamedPickupGroup() {
        return namedPickupGroup;
    }

    public EndpointDetailEvent setNamedPickupGroup(String namedPickupGroup) {
        this.namedPickupGroup = namedPickupGroup;
        return this;
    }

    /**
     * Direct Media method type.
     */
    public String getDirectMediaMethod() {
        return directMediaMethod;
    }

    public EndpointDetailEvent setDirectMediaMethod(String directMediaMethod) {
        this.directMediaMethod = directMediaMethod;
        return this;
    }

    /**
     * Send the Remote-Party-ID header.
     */
    public Boolean getSendRpid() {
        return sendRpid;
    }

    public EndpointDetailEvent setSendRpid(Boolean sendRpid) {
        this.sendRpid = sendRpid;
        return this;
    }

    /**
     * The numeric pickup groups that a channel can pickup.
     */
    public String getPickupGroup() {
        return pickupGroup;
    }

    public EndpointDetailEvent setPickupGroup(String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    /**
     * String used for the SDP session (s=) line.
     */
    public String getSdpSession() {
        return sdpSession;
    }

    public EndpointDetailEvent setSdpSession(String sdpSession) {
        this.sdpSession = sdpSession;
        return this;
    }

    /**
     * Verify that the provided peer certificate is valid.
     */
    public String getDtlsVerify() {
        return dtlsVerify;
    }

    public EndpointDetailEvent setDtlsVerify(String dtlsVerify) {
        this.dtlsVerify = dtlsVerify;
        return this;
    }

    /**
     * Context to route incoming MESSAGE requests to.
     */
    public String getMessageContext() {
        return messageContext;
    }

    public EndpointDetailEvent setMessageContext(String messageContext) {
        this.messageContext = messageContext;
        return this;
    }

    /**
     * The tenant ID for this endpoint.
     */
    public String getTenantId() {
        return tenantId;
    }

    public EndpointDetailEvent setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    /**
     * NOTIFY the endpoint when state changes for any of the specified mailboxes.
     */
    public String getMailboxes() {
        return mailboxes;
    }

    public EndpointDetailEvent setMailboxes(String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }

    /**
     * The feature to enact when one-touch recording is turned on.
     */
    public String getRecordOnFeature() {
        return recordOnFeature;
    }

    public EndpointDetailEvent setRecordOnFeature(String recordOnFeature) {
        this.recordOnFeature = recordOnFeature;
        return this;
    }

    /**
     * Path to private key for certificate file.
     */
    public String getDtlsPrivateKey() {
        return dtlsPrivateKey;
    }

    public EndpointDetailEvent setDtlsPrivateKey(String dtlsPrivateKey) {
        this.dtlsPrivateKey = dtlsPrivateKey;
        return this;
    }

    /**
     * Type of hash to use for the DTLS fingerprint in the SDP.
     */
    public String getDtlsFingerprint() {
        return dtlsFingerprint;
    }

    public EndpointDetailEvent setDtlsFingerprint(String dtlsFingerprint) {
        this.dtlsFingerprint = dtlsFingerprint;
        return this;
    }

    /**
     * Dialplan context to use for RFC3578 overlap dialing.
     */
    public String getOverlapContext() {
        return overlapContext;
    }

    public EndpointDetailEvent setOverlapContext(String overlapContext) {
        this.overlapContext = overlapContext;
        return this;
    }

    /**
     * Preferences for selecting codecs for an outgoing call.
     */
    public String getOutgoingCallOfferPref() {
        return outgoingCallOfferPref;
    }

    public EndpointDetailEvent setOutgoingCallOfferPref(String outgoingCallOfferPref) {
        this.outgoingCallOfferPref = outgoingCallOfferPref;
        return this;
    }

    /**
     * Per-endpoint starting RTP port number.
     */
    public Integer getRtpPortStart() {
        return rtpPortStart;
    }

    public EndpointDetailEvent setRtpPortStart(Integer rtpPortStart) {
        this.rtpPortStart = rtpPortStart;
        return this;
    }

    /**
     * Domain to use in From header for requests to this endpoint.
     */
    public String getFromDomain() {
        return fromDomain;
    }

    public EndpointDetailEvent setFromDomain(String fromDomain) {
        this.fromDomain = fromDomain;
        return this;
    }

    /**
     * Maximum session timer expiration period.
     */
    public Duration getTimersSessExpires() {
        return timersSessExpires;
    }

    public EndpointDetailEvent setTimersSessExpires(Duration timersSessExpires) {
        this.timersSessExpires = timersSessExpires;
        return this;
    }

    /**
     * The named pickup groups for a channel.
     */
    public String getNamedCallGroup() {
        return namedCallGroup;
    }

    public EndpointDetailEvent setNamedCallGroup(String namedCallGroup) {
        this.namedCallGroup = namedCallGroup;
        return this;
    }

    /**
     * Cipher to use for DTLS negotiation.
     */
    public String getDtlsCipher() {
        return dtlsCipher;
    }

    public EndpointDetailEvent setDtlsCipher(String dtlsCipher) {
        this.dtlsCipher = dtlsCipher;
        return this;
    }

    /**
     * Determines whether encryption should be used if possible but does not terminate the session if not achieved.
     */
    public Boolean getMediaEncryptionOptimistic() {
        return mediaEncryptionOptimistic;
    }

    public EndpointDetailEvent setMediaEncryptionOptimistic(Boolean mediaEncryptionOptimistic) {
        this.mediaEncryptionOptimistic = mediaEncryptionOptimistic;
        return this;
    }

    /**
     * Suppress Q.850 Reason headers for this endpoint.
     */
    public Boolean getSuppressQ850ReasonHeaders() {
        return suppressQ850ReasonHeaders;
    }

    public EndpointDetailEvent setSuppressQ850ReasonHeaders(Boolean suppressQ850ReasonHeaders) {
        this.suppressQ850ReasonHeaders = suppressQ850ReasonHeaders;
        return this;
    }

    /**
     * AoR(s) to be used with the endpoint.
     */
    public String getAors() {
        return aors;
    }

    public EndpointDetailEvent setAors(String aors) {
        this.aors = aors;
        return this;
    }

    /**
     * Way(s) for the endpoint to be identified.
     */
    public String getIdentifyBy() {
        return identifyBy;
    }

    public EndpointDetailEvent setIdentifyBy(String identifyBy) {
        this.identifyBy = identifyBy;
        return this;
    }

    /**
     * Default privacy level.
     */
    public String getCallerIdPrivacy() {
        return callerIdPrivacy;
    }

    public EndpointDetailEvent setCallerIdPrivacy(String callerIdPrivacy) {
        this.callerIdPrivacy = callerIdPrivacy;
        return this;
    }

    /**
     * An MWI subscribe will replace sending unsolicited NOTIFYs.
     */
    public Boolean getMwiSubscribeReplacesUnsolicited() {
        return mwiSubscribeReplacesUnsolicited;
    }

    public EndpointDetailEvent setMwiSubscribeReplacesUnsolicited(Boolean mwiSubscribeReplacesUnsolicited) {
        this.mwiSubscribeReplacesUnsolicited = mwiSubscribeReplacesUnsolicited;
        return this;
    }

    /**
     * Priority for audio streams.
     */
    public Integer getCosAudio() {
        return cosAudio;
    }

    public EndpointDetailEvent setCosAudio(Integer cosAudio) {
        this.cosAudio = cosAudio;
        return this;
    }

    /**
     * Follow SDP forked media when To tag is different.
     */
    public Boolean getFollowEarlyMediaFork() {
        return followEarlyMediaFork;
    }

    public EndpointDetailEvent setFollowEarlyMediaFork(Boolean followEarlyMediaFork) {
        this.followEarlyMediaFork = followEarlyMediaFork;
        return this;
    }

    /**
     * Dialplan context for inbound sessions.
     */
    public String getContext() {
        return context;
    }

    public EndpointDetailEvent setContext(String context) {
        this.context = context;
        return this;
    }

    /**
     * Enforce that RTP must be symmetric.
     */
    public Boolean getRtpSymmetric() {
        return rtpSymmetric;
    }

    public EndpointDetailEvent setRtpSymmetric(Boolean rtpSymmetric) {
        this.rtpSymmetric = rtpSymmetric;
        return this;
    }

    /**
     * Explicit transport configuration to use.
     */
    public String getTransport() {
        return transport;
    }

    public EndpointDetailEvent setTransport(String transport) {
        this.transport = transport;
        return this;
    }

    /**
     * Default Music On Hold class.
     */
    public String getMohSuggest() {
        return mohSuggest;
    }

    public EndpointDetailEvent setMohSuggest(String mohSuggest) {
        this.mohSuggest = mohSuggest;
        return this;
    }

    /**
     * Whether T.38 UDPTL support is enabled or not.
     */
    public Boolean getT38Udptl() {
        return t38Udptl;
    }

    public EndpointDetailEvent setT38Udptl(Boolean t38Udptl) {
        this.t38Udptl = t38Udptl;
        return this;
    }

    /**
     * Whether CNG tone detection is enabled.
     */
    public Boolean getFaxDetect() {
        return faxDetect;
    }

    public EndpointDetailEvent setFaxDetect(Boolean faxDetect) {
        this.faxDetect = faxDetect;
        return this;
    }

    /**
     * Bind the UDPTL instance to the media_adress.
     */
    public Boolean getT38BindUdptlToMediaAddress() {
        return t38BindUdptlToMediaAddress;
    }

    public EndpointDetailEvent setT38BindUdptlToMediaAddress(Boolean t38BindUdptlToMediaAddress) {
        this.t38BindUdptlToMediaAddress = t38BindUdptlToMediaAddress;
        return this;
    }

    /**
     * DSCP TOS bits for video streams.
     */
    public Integer getTosVideo() {
        return tosVideo;
    }

    public EndpointDetailEvent setTosVideo(Integer tosVideo) {
        this.tosVideo = tosVideo;
        return this;
    }

    /**
     * Determines whether 32 byte tags should be used instead of 80 byte tags.
     */
    public Boolean getSrtpTag32() {
        return srtpTag32;
    }

    public EndpointDetailEvent setSrtpTag32(Boolean srtpTag32) {
        this.srtpTag32 = srtpTag32;
        return this;
    }

    /**
     * Whether to notifies all the progress details on blind transfer.
     */
    public Boolean getReferBlindProgress() {
        return referBlindProgress;
    }

    public EndpointDetailEvent setReferBlindProgress(Boolean referBlindProgress) {
        this.referBlindProgress = referBlindProgress;
        return this;
    }

    /**
     * The maximum number of allowed audio streams for the endpoint.
     */
    public Integer getMaxAudioStreams() {
        return maxAudioStreams;
    }

    public EndpointDetailEvent setMaxAudioStreams(Integer maxAudioStreams) {
        this.maxAudioStreams = maxAudioStreams;
        return this;
    }

    /**
     * Enable RTP bundling.
     */
    public Boolean getBundle() {
        return bundle;
    }

    public EndpointDetailEvent setBundle(Boolean bundle) {
        this.bundle = bundle;
        return this;
    }

    /**
     * Determines whether res_pjsip will use and enforce usage of AVPF for this endpoint.
     */
    public Boolean getUseAvpf() {
        return useAvpf;
    }

    public EndpointDetailEvent setUseAvpf(Boolean useAvpf) {
        this.useAvpf = useAvpf;
        return this;
    }

    /**
     * The numeric pickup groups for a channel.
     */
    public String getCallGroup() {
        return callGroup;
    }

    public EndpointDetailEvent setCallGroup(String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    /**
     * Send Connected Line updates to this endpoint.
     */
    public Boolean getSendConnectedLine() {
        return sendConnectedLine;
    }

    public EndpointDetailEvent setSendConnectedLine(Boolean sendConnectedLine) {
        this.sendConnectedLine = sendConnectedLine;
        return this;
    }

    /**
     * How long into a call before fax_detect is disabled for the call.
     */
    public Duration getFaxDetectTimeout() {
        return faxDetectTimeout;
    }

    public EndpointDetailEvent setFaxDetectTimeout(Duration faxDetectTimeout) {
        this.faxDetectTimeout = faxDetectTimeout;
        return this;
    }

    /**
     * String placed as the username portion of an SDP origin (o=) line.
     */
    public String getSdpOwner() {
        return sdpOwner;
    }

    public EndpointDetailEvent setSdpOwner(String sdpOwner) {
        this.sdpOwner = sdpOwner;
        return this;
    }

    /**
     * Force use of return port.
     */
    public Boolean getForceRport() {
        return forceRport;
    }

    public EndpointDetailEvent setForceRport(Boolean forceRport) {
        this.forceRport = forceRport;
        return this;
    }

    /**
     * Internal id_tag for the endpoint.
     */
    public String getCallerIdTag() {
        return callerIdTag;
    }

    public EndpointDetailEvent setCallerIdTag(String callerIdTag) {
        this.callerIdTag = callerIdTag;
        return this;
    }

    /**
     * Maximum number of seconds without receiving RTP (while on hold) before terminating call.
     */
    public Duration getRtpTimeoutHold() {
        return rtpTimeoutHold;
    }

    public EndpointDetailEvent setRtpTimeoutHold(Duration rtpTimeoutHold) {
        this.rtpTimeoutHold = rtpTimeoutHold;
        return this;
    }

    /**
     * Suppress playing MOH to party A if party B sends "sendonly" or "inactive" in an SDP.
     */
    public Boolean getSuppressMohOnSendonly() {
        return suppressMohOnSendonly;
    }

    public EndpointDetailEvent setSuppressMohOnSendonly(Boolean suppressMohOnSendonly) {
        this.suppressMohOnSendonly = suppressMohOnSendonly;
        return this;
    }

    /**
     * Use Endpoint's requested packetization interval.
     */
    public Boolean getUsePtime() {
        return usePtime;
    }

    public EndpointDetailEvent setUsePtime(Boolean usePtime) {
        this.usePtime = usePtime;
        return this;
    }

    /**
     * IP address used in SDP for media handling.
     */
    public String getMediaAddress() {
        return mediaAddress;
    }

    public EndpointDetailEvent setMediaAddress(String mediaAddress) {
        this.mediaAddress = mediaAddress;
        return this;
    }

    /**
     * The voicemail extension to send in the NOTIFY Message-Account header.
     */
    public String getVoicemailExtension() {
        return voicemailExtension;
    }

    public EndpointDetailEvent setVoicemailExtension(String voicemailExtension) {
        this.voicemailExtension = voicemailExtension;
        return this;
    }

    /**
     * Maximum number of seconds without receiving RTP (while off hold) before terminating call.
     */
    public Duration getRtpTimeout() {
        return rtpTimeout;
    }

    public EndpointDetailEvent setRtpTimeout(Duration rtpTimeout) {
        this.rtpTimeout = rtpTimeout;
        return this;
    }

    /**
     * Enable STIR/SHAKEN support on this endpoint.
     */
    public String getStirShaken() {
        return stirShaken;
    }

    public EndpointDetailEvent setStirShaken(String stirShaken) {
        this.stirShaken = stirShaken;
        return this;
    }

    /**
     * Variable set on a channel involving the endpoint.
     */
    public String getSetVar() {
        return setVar;
    }

    public EndpointDetailEvent setSetVar(String setVar) {
        this.setVar = setVar;
        return this;
    }

    /**
     * List of Contact ACL section names in acl.conf.
     */
    public String getContactAcl() {
        return contactAcl;
    }

    public EndpointDetailEvent setContactAcl(String contactAcl) {
        this.contactAcl = contactAcl;
        return this;
    }

    /**
     * Respond to a SIP invite with the single most preferred codec (DEPRECATED).
     */
    public Boolean getPreferredCodecOnly() {
        return preferredCodecOnly;
    }

    public EndpointDetailEvent setPreferredCodecOnly(Boolean preferredCodecOnly) {
        this.preferredCodecOnly = preferredCodecOnly;
        return this;
    }

    /**
     * Geolocation profile to apply to outgoing calls.
     */
    public String getGeolocOutgoingCallProfile() {
        return geolocOutgoingCallProfile;
    }

    public EndpointDetailEvent setGeolocOutgoingCallProfile(String geolocOutgoingCallProfile) {
        this.geolocOutgoingCallProfile = geolocOutgoingCallProfile;
        return this;
    }

    /**
     * Determines whether res_pjsip will use and enforce usage of AVP, regardless of the RTP profile in use for this
     * endpoint.
     */
    public Boolean getForceAvp() {
        return forceAvp;
    }

    public EndpointDetailEvent setForceAvp(Boolean forceAvp) {
        this.forceAvp = forceAvp;
        return this;
    }

    /**
     * The feature to enact when one-touch recording is turned off.
     */
    public String getRecordOffFeature() {
        return recordOffFeature;
    }

    public EndpointDetailEvent setRecordOffFeature(String recordOffFeature) {
        this.recordOffFeature = recordOffFeature;
        return this;
    }

    /**
     * Username to use in From header for requests to this endpoint.
     */
    public String getFromUser() {
        return fromUser;
    }

    public EndpointDetailEvent setFromUser(String fromUser) {
        this.fromUser = fromUser;
        return this;
    }

    /**
     * Send the Diversion header, conveying the diversion information to the called user agent.
     */
    public Boolean getSendDiversion() {
        return sendDiversion;
    }

    public EndpointDetailEvent setSendDiversion(Boolean sendDiversion) {
        this.sendDiversion = sendDiversion;
        return this;
    }

    /**
     * Send the History-Info header, conveying the diversion information to the called and calling user agents.
     */
    public Boolean getSendHistoryInfo() {
        return sendHistoryInfo;
    }

    public EndpointDetailEvent setSendHistoryInfo(Boolean sendHistoryInfo) {
        this.sendHistoryInfo = sendHistoryInfo;
        return this;
    }

    /**
     * Whether IPv6 is used for UDPTL Sessions.
     */
    public Boolean getT38UdptlIpv6() {
        return t38UdptlIpv6;
    }

    public EndpointDetailEvent setT38UdptlIpv6(Boolean t38UdptlIpv6) {
        this.t38UdptlIpv6 = t38UdptlIpv6;
        return this;
    }

    /**
     * Set which country's indications to use for channels created for this endpoint.
     */
    public String getToneZone() {
        return toneZone;
    }

    public EndpointDetailEvent setToneZone(String toneZone) {
        this.toneZone = toneZone;
        return this;
    }

    /**
     * Set the default language to use for channels created for this endpoint.
     */
    public String getLanguage() {
        return language;
    }

    public EndpointDetailEvent setLanguage(String language) {
        this.language = language;
        return this;
    }

    /**
     * Determines if endpoint is allowed to initiate subscriptions with Asterisk.
     */
    public Boolean getAllowSubscribe() {
        return allowSubscribe;
    }

    public EndpointDetailEvent setAllowSubscribe(Boolean allowSubscribe) {
        this.allowSubscribe = allowSubscribe;
        return this;
    }

    /**
     * Allow use of IPv6 for RTP traffic.
     */
    public Boolean getRtpIpv6() {
        return rtpIpv6;
    }

    public EndpointDetailEvent setRtpIpv6(Boolean rtpIpv6) {
        this.rtpIpv6 = rtpIpv6;
        return this;
    }

    /**
     * CallerID information for the endpoint.
     */
    public String getCallerId() {
        return callerId;
    }

    public EndpointDetailEvent setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    /**
     * Determines whether hold and unhold will be passed through using re-INVITEs with recvonly and sendrecv to the
     * remote side.
     */
    public Boolean getMohPassthrough() {
        return mohPassthrough;
    }

    public EndpointDetailEvent setMohPassthrough(Boolean mohPassthrough) {
        this.mohPassthrough = mohPassthrough;
        return this;
    }

    /**
     * Priority for video streams.
     */
    public Integer getCosVideo() {
        return cosVideo;
    }

    public EndpointDetailEvent setCosVideo(Integer cosVideo) {
        this.cosVideo = cosVideo;
        return this;
    }

    /**
     * Whether or not to automatically generate an ephemeral X.509 certificate.
     */
    public Boolean getDtlsAutoGenerateCert() {
        return dtlsAutoGenerateCert;
    }

    public EndpointDetailEvent setDtlsAutoGenerateCert(Boolean dtlsAutoGenerateCert) {
        this.dtlsAutoGenerateCert = dtlsAutoGenerateCert;
        return this;
    }

    /**
     * Allow the sending and receiving RTP codec to differ.
     */
    public Boolean getAsymmetricRtpCodec() {
        return asymmetricRtpCodec;
    }

    public EndpointDetailEvent setAsymmetricRtpCodec(Boolean asymmetricRtpCodec) {
        this.asymmetricRtpCodec = asymmetricRtpCodec;
        return this;
    }

    /**
     * Geolocation profile to apply to incoming calls.
     */
    public String getGeolocIncomingCallProfile() {
        return geolocIncomingCallProfile;
    }

    public EndpointDetailEvent setGeolocIncomingCallProfile(String geolocIncomingCallProfile) {
        this.geolocIncomingCallProfile = geolocIncomingCallProfile;
        return this;
    }

    /**
     * Enable the ICE mechanism to help traverse NAT.
     */
    public Boolean getIceSupport() {
        return iceSupport;
    }

    public EndpointDetailEvent setIceSupport(Boolean iceSupport) {
        this.iceSupport = iceSupport;
        return this;
    }

    /**
     * Condense MWI notifications into a single NOTIFY.
     */
    public Boolean getAggregateMwi() {
        return aggregateMwi;
    }

    public EndpointDetailEvent setAggregateMwi(Boolean aggregateMwi) {
        this.aggregateMwi = aggregateMwi;
        return this;
    }

    /**
     * Determines whether one-touch recording is allowed for this endpoint.
     */
    public Boolean getOneTouchRecording() {
        return oneTouchRecording;
    }

    public EndpointDetailEvent setOneTouchRecording(Boolean oneTouchRecording) {
        this.oneTouchRecording = oneTouchRecording;
        return this;
    }

    /**
     * Username to use in From header for unsolicited MWI NOTIFYs to this endpoint.
     */
    public String getMwiFromUser() {
        return mwiFromUser;
    }

    public EndpointDetailEvent setMwiFromUser(String mwiFromUser) {
        this.mwiFromUser = mwiFromUser;
        return this;
    }

    /**
     * How redirects received from an endpoint are handled.
     */
    public String getRedirectMethod() {
        return redirectMethod;
    }

    public EndpointDetailEvent setRedirectMethod(String redirectMethod) {
        this.redirectMethod = redirectMethod;
        return this;
    }

    /**
     * An accountcode to set automatically on any channels created for this endpoint.
     */
    public String getAccountCode() {
        return accountCode;
    }

    public EndpointDetailEvent setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    /**
     * Codec negotiation prefs for outgoing answers.
     */
    public String getCodecPrefsOutgoingAnswer() {
        return codecPrefsOutgoingAnswer;
    }

    public EndpointDetailEvent setCodecPrefsOutgoingAnswer(String codecPrefsOutgoingAnswer) {
        this.codecPrefsOutgoingAnswer = codecPrefsOutgoingAnswer;
        return this;
    }

    /**
     * Media Codec(s) to allow.
     */
    public String getAllow() {
        return allow;
    }

    public EndpointDetailEvent setAllow(String allow) {
        this.allow = allow;
        return this;
    }

    /**
     * Allow Contact header to be rewritten with the source IP address-port.
     */
    public Boolean getRewriteContact() {
        return rewriteContact;
    }

    public EndpointDetailEvent setRewriteContact(Boolean rewriteContact) {
        this.rewriteContact = rewriteContact;
        return this;
    }

    /**
     * Determines whether a user=phone parameter is placed into the request URI if the user is determined to be a phone
     * number.
     */
    public Boolean getUserEqPhone() {
        return userEqPhone;
    }

    public EndpointDetailEvent setUserEqPhone(Boolean userEqPhone) {
        this.userEqPhone = userEqPhone;
        return this;
    }

    /**
     * Name of the RTP engine to use for channels created for this endpoint.
     */
    public String getRtpEngine() {
        return rtpEngine;
    }

    public EndpointDetailEvent setRtpEngine(String rtpEngine) {
        this.rtpEngine = rtpEngine;
        return this;
    }

    public String getFollowRedirectMethods() {
        return followRedirectMethods;
    }

    public EndpointDetailEvent setFollowRedirectMethods(String followRedirectMethods) {
        this.followRedirectMethods = followRedirectMethods;
        return this;
    }

    /**
     * Context for incoming MESSAGE requests.
     */
    public String getSubscribeContext() {
        return subscribeContext;
    }

    public EndpointDetailEvent setSubscribeContext(String subscribeContext) {
        this.subscribeContext = subscribeContext;
        return this;
    }

    /**
     * Whether to notifies dialog-info 'early' on InUse&amp;Ringing state.
     */
    public Boolean getNotifyEarlyInuseRinging() {
        return notifyEarlyInuseRinging;
    }

    public EndpointDetailEvent setNotifyEarlyInuseRinging(Boolean notifyEarlyInuseRinging) {
        this.notifyEarlyInuseRinging = notifyEarlyInuseRinging;
        return this;
    }

    /**
     * Mailbox name to use when incoming MWI NOTIFYs are received.
     */
    public String getIncomingMwiMailbox() {
        return incomingMwiMailbox;
    }

    public EndpointDetailEvent setIncomingMwiMailbox(String incomingMwiMailbox) {
        this.incomingMwiMailbox = incomingMwiMailbox;
        return this;
    }

    /**
     * Preferences for selecting codecs for an incoming call.
     */
    public String getIncomingCallOfferPref() {
        return incomingCallOfferPref;
    }

    public EndpointDetailEvent setIncomingCallOfferPref(String incomingCallOfferPref) {
        this.incomingCallOfferPref = incomingCallOfferPref;
        return this;
    }

    /**
     * Skip authentication when receiving OPTIONS requests.
     */
    public Boolean getAllowUnauthenticatedOptions() {
        return allowUnauthenticatedOptions;
    }

    public EndpointDetailEvent setAllowUnauthenticatedOptions(Boolean allowUnauthenticatedOptions) {
        this.allowUnauthenticatedOptions = allowUnauthenticatedOptions;
        return this;
    }

    /**
     * Authentication Object(s) associated with the endpoint.
     */
    public String getAuth() {
        return auth;
    }

    public EndpointDetailEvent setAuth(String auth) {
        this.auth = auth;
        return this;
    }

    /**
     * Mitigation of direct media (re)INVITE glare.
     */
    public String getDirectMediaGlareMitigation() {
        return directMediaGlareMitigation;
    }

    public EndpointDetailEvent setDirectMediaGlareMitigation(String directMediaGlareMitigation) {
        this.directMediaGlareMitigation = directMediaGlareMitigation;
        return this;
    }

    /**
     * Accept identification information received from this endpoint.
     */
    public Boolean getTrustIdInbound() {
        return trustIdInbound;
    }

    public EndpointDetailEvent setTrustIdInbound(Boolean trustIdInbound) {
        this.trustIdInbound = trustIdInbound;
        return this;
    }

    /**
     * STIR/SHAKEN profile containing additional configuration options.
     */
    public String getStirShakenProfile() {
        return stirShakenProfile;
    }

    public EndpointDetailEvent setStirShakenProfile(String stirShakenProfile) {
        this.stirShakenProfile = stirShakenProfile;
        return this;
    }

    /**
     * Bind the RTP instance to the media_address.
     */
    public Boolean getBindRtpToMediaAddress() {
        return bindRtpToMediaAddress;
    }

    public EndpointDetailEvent setBindRtpToMediaAddress(Boolean bindRtpToMediaAddress) {
        this.bindRtpToMediaAddress = bindRtpToMediaAddress;
        return this;
    }

    /**
     * Disable direct media session refreshes when NAT obstructs the media session.
     */
    public Boolean getDisableDirectMediaOnNat() {
        return disableDirectMediaOnNat;
    }

    public EndpointDetailEvent setDisableDirectMediaOnNat(Boolean disableDirectMediaOnNat) {
        this.disableDirectMediaOnNat = disableDirectMediaOnNat;
        return this;
    }

    /**
     * Determines whether res_pjsip will use and enforce usage of media encryption for this endpoint.
     */
    public String getMediaEncryption() {
        return mediaEncryption;
    }

    public EndpointDetailEvent setMediaEncryption(String mediaEncryption) {
        this.mediaEncryption = mediaEncryption;
        return this;
    }

    /**
     * Determines whether res_pjsip will use the media transport received in the offer SDP in the corresponding answer
     * SDP.
     */
    public Boolean getMediaUseReceivedTransport() {
        return mediaUseReceivedTransport;
    }

    public EndpointDetailEvent setMediaUseReceivedTransport(Boolean mediaUseReceivedTransport) {
        this.mediaUseReceivedTransport = mediaUseReceivedTransport;
        return this;
    }

    /**
     * Enable RFC3578 overlap dialing support.
     */
    public Boolean getAllowOverlap() {
        return allowOverlap;
    }

    public EndpointDetailEvent setAllowOverlap(Boolean allowOverlap) {
        this.allowOverlap = allowOverlap;
        return this;
    }

    /**
     * DTMF mode.
     */
    public String getDtmfMode() {
        return dtmfMode;
    }

    public EndpointDetailEvent setDtmfMode(String dtmfMode) {
        this.dtmfMode = dtmfMode;
        return this;
    }

    /**
     * Authentication object(s) used for outbound requests.
     */
    public String getOutboundAuth() {
        return outboundAuth;
    }

    public EndpointDetailEvent setOutboundAuth(String outboundAuth) {
        this.outboundAuth = outboundAuth;
        return this;
    }

    /**
     * DSCP TOS bits for audio streams.
     */
    public Integer getTosAudio() {
        return tosAudio;
    }

    public EndpointDetailEvent setTosAudio(Integer tosAudio) {
        this.tosAudio = tosAudio;
        return this;
    }

    /**
     * Path to certificate file to present to peer.
     */
    public String getDtlsCertFile() {
        return dtlsCertFile;
    }

    public EndpointDetailEvent setDtlsCertFile(String dtlsCertFile) {
        this.dtlsCertFile = dtlsCertFile;
        return this;
    }

    /**
     * Path to a directory containing certificate authority certificates.
     */
    public String getDtlsCaPath() {
        return dtlsCaPath;
    }

    public EndpointDetailEvent setDtlsCaPath(String dtlsCaPath) {
        this.dtlsCaPath = dtlsCaPath;
        return this;
    }

    /**
     * Whether we are willing to accept connections, connect to the other party, or both.
     */
    public String getDtlsSetup() {
        return dtlsSetup;
    }

    public EndpointDetailEvent setDtlsSetup(String dtlsSetup) {
        this.dtlsSetup = dtlsSetup;
        return this;
    }

    /**
     * Connected line method type.
     */
    public String getConnectedLineMethod() {
        return connectedLineMethod;
    }

    public EndpointDetailEvent setConnectedLineMethod(String connectedLineMethod) {
        this.connectedLineMethod = connectedLineMethod;
        return this;
    }

    /**
     * Force g.726 to use AAL2 packing order when negotiating g.726 audio.
     */
    public Boolean getG726NonStandard() {
        return g726NonStandard;
    }

    public EndpointDetailEvent setG726NonStandard(Boolean g726NonStandard) {
        this.g726NonStandard = g726NonStandard;
        return this;
    }

    /**
     * Allow support for RFC3262 provisional ACK tags.
     */
    public String getRel100() {
        return rel100;
    }

    public EndpointDetailEvent setRel100(String rel100) {
        this.rel100 = rel100;
        return this;
    }

    /**
     * Session timers for SIP packets.
     */
    public String getTimers() {
        return timers;
    }

    public EndpointDetailEvent setTimers(String timers) {
        this.timers = timers;
        return this;
    }

    /**
     * Determines whether media may flow directly between endpoints.
     */
    public Boolean getDirectMedia() {
        return directMedia;
    }

    public EndpointDetailEvent setDirectMedia(Boolean directMedia) {
        this.directMedia = directMedia;
        return this;
    }

    /**
     * List of IP ACL section names in acl.conf.
     */
    public String getAcl() {
        return acl;
    }

    public EndpointDetailEvent setAcl(String acl) {
        this.acl = acl;
        return this;
    }

    /**
     * Minimum session timers expiration period.
     */
    public Duration getTimersMinSe() {
        return timersMinSe;
    }

    public EndpointDetailEvent setTimersMinSe(Duration timersMinSe) {
        this.timersMinSe = timersMinSe;
        return this;
    }

    /**
     * Send private identification details to the endpoint.
     */
    public Boolean getTrustIdOutbound() {
        return trustIdOutbound;
    }

    public EndpointDetailEvent setTrustIdOutbound(Boolean trustIdOutbound) {
        this.trustIdOutbound = trustIdOutbound;
        return this;
    }

    /**
     * The minimum allowed expiry time for subscriptions initiated by the endpoint.
     */
    public Integer getSubMinExpiry() {
        return subMinExpiry;
    }

    public EndpointDetailEvent setSubMinExpiry(Integer subMinExpiry) {
        this.subMinExpiry = subMinExpiry;
        return this;
    }

    /**
     * Enable RFC 5761 RTCP multiplexing on the RTP port.
     */
    public Boolean getRtcpMux() {
        return rtcpMux;
    }

    public EndpointDetailEvent setRtcpMux(Boolean rtcpMux) {
        this.rtcpMux = rtcpMux;
        return this;
    }

    /**
     * The maximum number of allowed video streams for the endpoint.
     */
    public Integer getMaxVideoStreams() {
        return maxVideoStreams;
    }

    public EndpointDetailEvent setMaxVideoStreams(Integer maxVideoStreams) {
        this.maxVideoStreams = maxVideoStreams;
        return this;
    }

    /**
     * Accept multiple SDP answers on non-100rel responses.
     */
    public Boolean getAcceptMultipleSdpAnswers() {
        return acceptMultipleSdpAnswers;
    }

    public EndpointDetailEvent setAcceptMultipleSdpAnswers(Boolean acceptMultipleSdpAnswers) {
        this.acceptMultipleSdpAnswers = acceptMultipleSdpAnswers;
        return this;
    }

    /**
     * Codec negotiation prefs for incoming offers.
     */
    public String getCodecPrefsIncomingOffer() {
        return codecPrefsIncomingOffer;
    }

    public EndpointDetailEvent setCodecPrefsIncomingOffer(String codecPrefsIncomingOffer) {
        this.codecPrefsIncomingOffer = codecPrefsIncomingOffer;
        return this;
    }

    /**
     * Codec negotiation prefs for outgoing offers.
     */
    public String getCodecPrefsOutgoingOffer() {
        return codecPrefsOutgoingOffer;
    }

    public EndpointDetailEvent setCodecPrefsOutgoingOffer(String codecPrefsOutgoingOffer) {
        this.codecPrefsOutgoingOffer = codecPrefsOutgoingOffer;
        return this;
    }

    /**
     * Accept Connected Line updates from this endpoint.
     */
    public Boolean getTrustConnectedLine() {
        return trustConnectedLine;
    }

    public EndpointDetailEvent setTrustConnectedLine(Boolean trustConnectedLine) {
        this.trustConnectedLine = trustConnectedLine;
        return this;
    }

    /**
     * Send the P-Asserted-Identity header.
     */
    public Boolean getSendPai() {
        return sendPai;
    }

    public EndpointDetailEvent setSendPai(Boolean sendPai) {
        this.sendPai = sendPai;
        return this;
    }

    /**
     * Number of seconds between RTP comfort noise keepalive packets.
     */
    public Duration getRtpKeepalive() {
        return rtpKeepalive;
    }

    public EndpointDetailEvent setRtpKeepalive(Duration rtpKeepalive) {
        this.rtpKeepalive = rtpKeepalive;
        return this;
    }

    /**
     * T.38 UDPTL error correction method.
     */
    public String getT38UdptlEc() {
        return t38UdptlEc;
    }

    public EndpointDetailEvent setT38UdptlEc(String t38UdptlEc) {
        this.t38UdptlEc = t38UdptlEc;
        return this;
    }

    /**
     * Whether NAT support is enabled on UDPTL sessions.
     */
    public Boolean getT38UdptlNat() {
        return t38UdptlNat;
    }

    public EndpointDetailEvent setT38UdptlNat(Boolean t38UdptlNat) {
        this.t38UdptlNat = t38UdptlNat;
        return this;
    }

    /**
     * Determines whether SIP REFER transfers are allowed for this endpoint.
     */
    public Boolean getAllowTransfer() {
        return allowTransfer;
    }

    public EndpointDetailEvent setAllowTransfer(Boolean allowTransfer) {
        this.allowTransfer = allowTransfer;
        return this;
    }

    /**
     * Path to certificate authority certificate.
     */
    public String getDtlsCaFile() {
        return dtlsCaFile;
    }

    public EndpointDetailEvent setDtlsCaFile(String dtlsCaFile) {
        this.dtlsCaFile = dtlsCaFile;
        return this;
    }

    /**
     * Full SIP URI of the outbound proxy used to send requests.
     */
    public String getOutboundProxy() {
        return outboundProxy;
    }

    public EndpointDetailEvent setOutboundProxy(String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * Determines whether chan_pjsip will indicate ringing using inband progress.
     */
    public Boolean getInbandProgress() {
        return inbandProgress;
    }

    public EndpointDetailEvent setInbandProgress(Boolean inbandProgress) {
        this.inbandProgress = inbandProgress;
        return this;
    }

    /**
     * The aggregate device state for this endpoint.
     */
    public DeviceState getDeviceState() {
        return deviceState;
    }

    public EndpointDetailEvent setDeviceState(DeviceState deviceState) {
        this.deviceState = deviceState;
        return this;
    }

    /**
     * The number of active channels associated with this endpoint.
     */
    public Integer getActiveChannels() {
        return activeChannels;
    }

    public EndpointDetailEvent setActiveChannels(Integer activeChannels) {
        this.activeChannels = activeChannels;
        return this;
    }
}
