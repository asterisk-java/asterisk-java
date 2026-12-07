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
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code EndpointDetail}, sent in response to {@link PjsipShowEndpointAction}.
 *
 * @author Piotr Olaszewski
 * @author Steve Sether
 * @since 4.0.0
 */
public class EndpointDetailEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable Boolean rpidImmediate;
    private @Nullable Boolean webrtc;
    private @Nullable Boolean ignore183WithoutSdp;
    private @Nullable Boolean sendAoc;
    private @Nullable Integer deviceStateBusyAt;
    @AsteriskName("T38UdptlMaxdatagram")
    private @Nullable Integer t38UdptlMaxDatagram;
    private @Nullable String codecPrefsIncomingAnswer;
    private @Nullable String securityNegotiation;
    private @Nullable Integer dtlsRekey;
    private @Nullable Integer rtpPortEnd;
    private @Nullable String namedPickupGroup;
    private @Nullable String directMediaMethod;
    private @Nullable Boolean sendRpid;
    private @Nullable String pickupGroup;
    private @Nullable String sdpSession;
    private @Nullable String dtlsVerify;
    private @Nullable String messageContext;
    @AsteriskName("Tenantid")
    private @Nullable String tenantId;
    private @Nullable String mailboxes;
    private @Nullable String recordOnFeature;
    private @Nullable String dtlsPrivateKey;
    private @Nullable String dtlsFingerprint;
    private @Nullable String overlapContext;
    private @Nullable String outgoingCallOfferPref;
    private @Nullable Integer rtpPortStart;
    private @Nullable String fromDomain;
    @AsteriskDuration
    private @Nullable Duration timersSessExpires;
    private @Nullable String namedCallGroup;
    private @Nullable String dtlsCipher;
    private @Nullable Boolean mediaEncryptionOptimistic;
    private @Nullable Boolean suppressQ850ReasonHeaders;
    private @Nullable String aors;
    private @Nullable String identifyBy;
    @AsteriskName("CalleridPrivacy")
    private @Nullable String callerIdPrivacy;
    private @Nullable Boolean mwiSubscribeReplacesUnsolicited;
    private @Nullable Integer cosAudio;
    private @Nullable Boolean followEarlyMediaFork;
    private @Nullable String context;
    private @Nullable Boolean rtpSymmetric;
    private @Nullable String transport;
    private @Nullable String mohSuggest;
    private @Nullable Boolean t38Udptl;
    private @Nullable Boolean faxDetect;
    private @Nullable Boolean t38BindUdptlToMediaAddress;
    private @Nullable Integer tosVideo;
    private @Nullable Boolean srtpTag32;
    private @Nullable Boolean referBlindProgress;
    private @Nullable Integer maxAudioStreams;
    private @Nullable Boolean bundle;
    private @Nullable Boolean useAvpf;
    private @Nullable String callGroup;
    private @Nullable Boolean sendConnectedLine;
    @AsteriskDuration
    private @Nullable Duration faxDetectTimeout;
    private @Nullable String sdpOwner;
    private @Nullable Boolean forceRport;
    @AsteriskName("CalleridTag")
    private @Nullable String callerIdTag;
    @AsteriskDuration
    private @Nullable Duration rtpTimeoutHold;
    private @Nullable Boolean suppressMohOnSendonly;
    private @Nullable Boolean usePtime;
    private @Nullable String mediaAddress;
    private @Nullable String voicemailExtension;
    @AsteriskDuration
    private @Nullable Duration rtpTimeout;
    private @Nullable String stirShaken;
    private @Nullable String setVar;
    private @Nullable String contactAcl;
    private @Nullable Boolean preferredCodecOnly;
    private @Nullable String geolocOutgoingCallProfile;
    private @Nullable Boolean forceAvp;
    private @Nullable String recordOffFeature;
    private @Nullable String fromUser;
    private @Nullable Boolean sendDiversion;
    private @Nullable Boolean sendHistoryInfo;
    private @Nullable Boolean t38UdptlIpv6;
    private @Nullable String toneZone;
    private @Nullable String language;
    private @Nullable Boolean allowSubscribe;
    private @Nullable Boolean rtpIpv6;
    @AsteriskName("Callerid")
    private @Nullable String callerId;
    private @Nullable Boolean mohPassthrough;
    private @Nullable Integer cosVideo;
    private @Nullable Boolean dtlsAutoGenerateCert;
    private @Nullable Boolean asymmetricRtpCodec;
    private @Nullable String geolocIncomingCallProfile;
    private @Nullable Boolean iceSupport;
    private @Nullable Boolean aggregateMwi;
    private @Nullable Boolean oneTouchRecording;
    private @Nullable String mwiFromUser;
    private @Nullable String redirectMethod;
    @AsteriskName("Accountcode")
    private @Nullable String accountCode;
    private @Nullable String codecPrefsOutgoingAnswer;
    private @Nullable String allow;
    private @Nullable Boolean rewriteContact;
    private @Nullable Boolean userEqPhone;
    private @Nullable String rtpEngine;
    private @Nullable String followRedirectMethods;
    private @Nullable String subscribeContext;
    private @Nullable Boolean notifyEarlyInuseRinging;
    private @Nullable String incomingMwiMailbox;
    private @Nullable String incomingCallOfferPref;
    private @Nullable Boolean allowUnauthenticatedOptions;
    private @Nullable String auth;
    private @Nullable String directMediaGlareMitigation;
    private @Nullable Boolean trustIdInbound;
    private @Nullable String stirShakenProfile;
    private @Nullable Boolean bindRtpToMediaAddress;
    private @Nullable Boolean disableDirectMediaOnNat;
    private @Nullable String mediaEncryption;
    private @Nullable Boolean mediaUseReceivedTransport;
    private @Nullable Boolean allowOverlap;
    private @Nullable String dtmfMode;
    private @Nullable String outboundAuth;
    private @Nullable Integer tosAudio;
    private @Nullable String dtlsCertFile;
    private @Nullable String dtlsCaPath;
    private @Nullable String dtlsSetup;
    private @Nullable String connectedLineMethod;
    private @Nullable Boolean g726NonStandard;
    @AsteriskName("100rel")
    private @Nullable String rel100;
    private @Nullable String timers;
    private @Nullable Boolean directMedia;
    private @Nullable String acl;
    @AsteriskDuration
    private @Nullable Duration timersMinSe;
    private @Nullable Boolean trustIdOutbound;
    private @Nullable Integer subMinExpiry;
    private @Nullable Boolean rtcpMux;
    private @Nullable Integer maxVideoStreams;
    private @Nullable Boolean acceptMultipleSdpAnswers;
    private @Nullable String codecPrefsIncomingOffer;
    private @Nullable String codecPrefsOutgoingOffer;
    private @Nullable Boolean trustConnectedLine;
    private @Nullable Boolean sendPai;
    @AsteriskDuration
    private @Nullable Duration rtpKeepalive;
    private @Nullable String t38UdptlEc;
    private @Nullable Boolean t38UdptlNat;
    private @Nullable Boolean allowTransfer;
    private @Nullable String dtlsCaFile;
    private @Nullable String outboundProxy;
    private @Nullable Boolean inbandProgress;
    private @Nullable DeviceState deviceState;
    private @Nullable Integer activeChannels;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public EndpointDetailEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public EndpointDetailEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Immediately send connected line updates on unanswered incoming calls.
     */
    public @Nullable Boolean getRpidImmediate() {
        return rpidImmediate;
    }

    public EndpointDetailEvent setRpidImmediate(@Nullable Boolean rpidImmediate) {
        this.rpidImmediate = rpidImmediate;
        return this;
    }

    /**
     * Defaults and enables some options that are relevant to WebRTC.
     */
    public @Nullable Boolean getWebrtc() {
        return webrtc;
    }

    public EndpointDetailEvent setWebrtc(@Nullable Boolean webrtc) {
        this.webrtc = webrtc;
        return this;
    }

    /**
     * Do not forward 183 when it doesn't contain SDP.
     */
    public @Nullable Boolean getIgnore183WithoutSdp() {
        return ignore183WithoutSdp;
    }

    public EndpointDetailEvent setIgnore183WithoutSdp(@Nullable Boolean ignore183WithoutSdp) {
        this.ignore183WithoutSdp = ignore183WithoutSdp;
        return this;
    }

    /**
     * Send Advice-of-Charge messages.
     */
    public @Nullable Boolean getSendAoc() {
        return sendAoc;
    }

    public EndpointDetailEvent setSendAoc(@Nullable Boolean sendAoc) {
        this.sendAoc = sendAoc;
        return this;
    }

    /**
     * The number of in-use channels which will cause busy to be returned as device state.
     */
    public @Nullable Integer getDeviceStateBusyAt() {
        return deviceStateBusyAt;
    }

    public EndpointDetailEvent setDeviceStateBusyAt(@Nullable Integer deviceStateBusyAt) {
        this.deviceStateBusyAt = deviceStateBusyAt;
        return this;
    }

    /**
     * T.38 UDPTL maximum datagram size.
     */
    public @Nullable Integer getT38UdptlMaxDatagram() {
        return t38UdptlMaxDatagram;
    }

    public EndpointDetailEvent setT38UdptlMaxDatagram(@Nullable Integer t38UdptlMaxDatagram) {
        this.t38UdptlMaxDatagram = t38UdptlMaxDatagram;
        return this;
    }

    /**
     * Codec negotiation prefs for incoming answers.
     */
    public @Nullable String getCodecPrefsIncomingAnswer() {
        return codecPrefsIncomingAnswer;
    }

    public EndpointDetailEvent setCodecPrefsIncomingAnswer(@Nullable String codecPrefsIncomingAnswer) {
        this.codecPrefsIncomingAnswer = codecPrefsIncomingAnswer;
        return this;
    }

    /**
     * The kind of security agreement negotiation to use.
     */
    public @Nullable String getSecurityNegotiation() {
        return securityNegotiation;
    }

    public EndpointDetailEvent setSecurityNegotiation(@Nullable String securityNegotiation) {
        this.securityNegotiation = securityNegotiation;
        return this;
    }

    /**
     * Interval at which to renegotiate the TLS session and rekey the SRTP session.
     */
    public @Nullable Integer getDtlsRekey() {
        return dtlsRekey;
    }

    public EndpointDetailEvent setDtlsRekey(@Nullable Integer dtlsRekey) {
        this.dtlsRekey = dtlsRekey;
        return this;
    }

    /**
     * Per-endpoint ending RTP port number.
     */
    public @Nullable Integer getRtpPortEnd() {
        return rtpPortEnd;
    }

    public EndpointDetailEvent setRtpPortEnd(@Nullable Integer rtpPortEnd) {
        this.rtpPortEnd = rtpPortEnd;
        return this;
    }

    /**
     * The named pickup groups that a channel can pickup.
     */
    public @Nullable String getNamedPickupGroup() {
        return namedPickupGroup;
    }

    public EndpointDetailEvent setNamedPickupGroup(@Nullable String namedPickupGroup) {
        this.namedPickupGroup = namedPickupGroup;
        return this;
    }

    /**
     * Direct Media method type.
     */
    public @Nullable String getDirectMediaMethod() {
        return directMediaMethod;
    }

    public EndpointDetailEvent setDirectMediaMethod(@Nullable String directMediaMethod) {
        this.directMediaMethod = directMediaMethod;
        return this;
    }

    /**
     * Send the Remote-Party-ID header.
     */
    public @Nullable Boolean getSendRpid() {
        return sendRpid;
    }

    public EndpointDetailEvent setSendRpid(@Nullable Boolean sendRpid) {
        this.sendRpid = sendRpid;
        return this;
    }

    /**
     * The numeric pickup groups that a channel can pickup.
     */
    public @Nullable String getPickupGroup() {
        return pickupGroup;
    }

    public EndpointDetailEvent setPickupGroup(@Nullable String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    /**
     * String used for the SDP session (s=) line.
     */
    public @Nullable String getSdpSession() {
        return sdpSession;
    }

    public EndpointDetailEvent setSdpSession(@Nullable String sdpSession) {
        this.sdpSession = sdpSession;
        return this;
    }

    /**
     * Verify that the provided peer certificate is valid.
     */
    public @Nullable String getDtlsVerify() {
        return dtlsVerify;
    }

    public EndpointDetailEvent setDtlsVerify(@Nullable String dtlsVerify) {
        this.dtlsVerify = dtlsVerify;
        return this;
    }

    /**
     * Context to route incoming MESSAGE requests to.
     */
    public @Nullable String getMessageContext() {
        return messageContext;
    }

    public EndpointDetailEvent setMessageContext(@Nullable String messageContext) {
        this.messageContext = messageContext;
        return this;
    }

    /**
     * The tenant ID for this endpoint.
     */
    public @Nullable String getTenantId() {
        return tenantId;
    }

    public EndpointDetailEvent setTenantId(@Nullable String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    /**
     * NOTIFY the endpoint when state changes for any of the specified mailboxes.
     */
    public @Nullable String getMailboxes() {
        return mailboxes;
    }

    public EndpointDetailEvent setMailboxes(@Nullable String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }

    /**
     * The feature to enact when one-touch recording is turned on.
     */
    public @Nullable String getRecordOnFeature() {
        return recordOnFeature;
    }

    public EndpointDetailEvent setRecordOnFeature(@Nullable String recordOnFeature) {
        this.recordOnFeature = recordOnFeature;
        return this;
    }

    /**
     * Path to private key for certificate file.
     */
    public @Nullable String getDtlsPrivateKey() {
        return dtlsPrivateKey;
    }

    public EndpointDetailEvent setDtlsPrivateKey(@Nullable String dtlsPrivateKey) {
        this.dtlsPrivateKey = dtlsPrivateKey;
        return this;
    }

    /**
     * Type of hash to use for the DTLS fingerprint in the SDP.
     */
    public @Nullable String getDtlsFingerprint() {
        return dtlsFingerprint;
    }

    public EndpointDetailEvent setDtlsFingerprint(@Nullable String dtlsFingerprint) {
        this.dtlsFingerprint = dtlsFingerprint;
        return this;
    }

    /**
     * Dialplan context to use for RFC3578 overlap dialing.
     */
    public @Nullable String getOverlapContext() {
        return overlapContext;
    }

    public EndpointDetailEvent setOverlapContext(@Nullable String overlapContext) {
        this.overlapContext = overlapContext;
        return this;
    }

    /**
     * Preferences for selecting codecs for an outgoing call.
     */
    public @Nullable String getOutgoingCallOfferPref() {
        return outgoingCallOfferPref;
    }

    public EndpointDetailEvent setOutgoingCallOfferPref(@Nullable String outgoingCallOfferPref) {
        this.outgoingCallOfferPref = outgoingCallOfferPref;
        return this;
    }

    /**
     * Per-endpoint starting RTP port number.
     */
    public @Nullable Integer getRtpPortStart() {
        return rtpPortStart;
    }

    public EndpointDetailEvent setRtpPortStart(@Nullable Integer rtpPortStart) {
        this.rtpPortStart = rtpPortStart;
        return this;
    }

    /**
     * Domain to use in From header for requests to this endpoint.
     */
    public @Nullable String getFromDomain() {
        return fromDomain;
    }

    public EndpointDetailEvent setFromDomain(@Nullable String fromDomain) {
        this.fromDomain = fromDomain;
        return this;
    }

    /**
     * Maximum session timer expiration period.
     */
    public @Nullable Duration getTimersSessExpires() {
        return timersSessExpires;
    }

    public EndpointDetailEvent setTimersSessExpires(@Nullable Duration timersSessExpires) {
        this.timersSessExpires = timersSessExpires;
        return this;
    }

    /**
     * The named pickup groups for a channel.
     */
    public @Nullable String getNamedCallGroup() {
        return namedCallGroup;
    }

    public EndpointDetailEvent setNamedCallGroup(@Nullable String namedCallGroup) {
        this.namedCallGroup = namedCallGroup;
        return this;
    }

    /**
     * Cipher to use for DTLS negotiation.
     */
    public @Nullable String getDtlsCipher() {
        return dtlsCipher;
    }

    public EndpointDetailEvent setDtlsCipher(@Nullable String dtlsCipher) {
        this.dtlsCipher = dtlsCipher;
        return this;
    }

    /**
     * Determines whether encryption should be used if possible but does not terminate the session if not achieved.
     */
    public @Nullable Boolean getMediaEncryptionOptimistic() {
        return mediaEncryptionOptimistic;
    }

    public EndpointDetailEvent setMediaEncryptionOptimistic(@Nullable Boolean mediaEncryptionOptimistic) {
        this.mediaEncryptionOptimistic = mediaEncryptionOptimistic;
        return this;
    }

    /**
     * Suppress Q.850 Reason headers for this endpoint.
     */
    public @Nullable Boolean getSuppressQ850ReasonHeaders() {
        return suppressQ850ReasonHeaders;
    }

    public EndpointDetailEvent setSuppressQ850ReasonHeaders(@Nullable Boolean suppressQ850ReasonHeaders) {
        this.suppressQ850ReasonHeaders = suppressQ850ReasonHeaders;
        return this;
    }

    /**
     * AoR(s) to be used with the endpoint.
     */
    public @Nullable String getAors() {
        return aors;
    }

    public EndpointDetailEvent setAors(@Nullable String aors) {
        this.aors = aors;
        return this;
    }

    /**
     * Way(s) for the endpoint to be identified.
     */
    public @Nullable String getIdentifyBy() {
        return identifyBy;
    }

    public EndpointDetailEvent setIdentifyBy(@Nullable String identifyBy) {
        this.identifyBy = identifyBy;
        return this;
    }

    /**
     * Default privacy level.
     */
    public @Nullable String getCallerIdPrivacy() {
        return callerIdPrivacy;
    }

    public EndpointDetailEvent setCallerIdPrivacy(@Nullable String callerIdPrivacy) {
        this.callerIdPrivacy = callerIdPrivacy;
        return this;
    }

    /**
     * An MWI subscribe will replace sending unsolicited NOTIFYs.
     */
    public @Nullable Boolean getMwiSubscribeReplacesUnsolicited() {
        return mwiSubscribeReplacesUnsolicited;
    }

    public EndpointDetailEvent setMwiSubscribeReplacesUnsolicited(@Nullable Boolean mwiSubscribeReplacesUnsolicited) {
        this.mwiSubscribeReplacesUnsolicited = mwiSubscribeReplacesUnsolicited;
        return this;
    }

    /**
     * Priority for audio streams.
     */
    public @Nullable Integer getCosAudio() {
        return cosAudio;
    }

    public EndpointDetailEvent setCosAudio(@Nullable Integer cosAudio) {
        this.cosAudio = cosAudio;
        return this;
    }

    /**
     * Follow SDP forked media when To tag is different.
     */
    public @Nullable Boolean getFollowEarlyMediaFork() {
        return followEarlyMediaFork;
    }

    public EndpointDetailEvent setFollowEarlyMediaFork(@Nullable Boolean followEarlyMediaFork) {
        this.followEarlyMediaFork = followEarlyMediaFork;
        return this;
    }

    /**
     * Dialplan context for inbound sessions.
     */
    public @Nullable String getContext() {
        return context;
    }

    public EndpointDetailEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    /**
     * Enforce that RTP must be symmetric.
     */
    public @Nullable Boolean getRtpSymmetric() {
        return rtpSymmetric;
    }

    public EndpointDetailEvent setRtpSymmetric(@Nullable Boolean rtpSymmetric) {
        this.rtpSymmetric = rtpSymmetric;
        return this;
    }

    /**
     * Explicit transport configuration to use.
     */
    public @Nullable String getTransport() {
        return transport;
    }

    public EndpointDetailEvent setTransport(@Nullable String transport) {
        this.transport = transport;
        return this;
    }

    /**
     * Default Music On Hold class.
     */
    public @Nullable String getMohSuggest() {
        return mohSuggest;
    }

    public EndpointDetailEvent setMohSuggest(@Nullable String mohSuggest) {
        this.mohSuggest = mohSuggest;
        return this;
    }

    /**
     * Whether T.38 UDPTL support is enabled or not.
     */
    public @Nullable Boolean getT38Udptl() {
        return t38Udptl;
    }

    public EndpointDetailEvent setT38Udptl(@Nullable Boolean t38Udptl) {
        this.t38Udptl = t38Udptl;
        return this;
    }

    /**
     * Whether CNG tone detection is enabled.
     */
    public @Nullable Boolean getFaxDetect() {
        return faxDetect;
    }

    public EndpointDetailEvent setFaxDetect(@Nullable Boolean faxDetect) {
        this.faxDetect = faxDetect;
        return this;
    }

    /**
     * Bind the UDPTL instance to the media_adress.
     */
    public @Nullable Boolean getT38BindUdptlToMediaAddress() {
        return t38BindUdptlToMediaAddress;
    }

    public EndpointDetailEvent setT38BindUdptlToMediaAddress(@Nullable Boolean t38BindUdptlToMediaAddress) {
        this.t38BindUdptlToMediaAddress = t38BindUdptlToMediaAddress;
        return this;
    }

    /**
     * DSCP TOS bits for video streams.
     */
    public @Nullable Integer getTosVideo() {
        return tosVideo;
    }

    public EndpointDetailEvent setTosVideo(@Nullable Integer tosVideo) {
        this.tosVideo = tosVideo;
        return this;
    }

    /**
     * Determines whether 32 byte tags should be used instead of 80 byte tags.
     */
    public @Nullable Boolean getSrtpTag32() {
        return srtpTag32;
    }

    public EndpointDetailEvent setSrtpTag32(@Nullable Boolean srtpTag32) {
        this.srtpTag32 = srtpTag32;
        return this;
    }

    /**
     * Whether to notifies all the progress details on blind transfer.
     */
    public @Nullable Boolean getReferBlindProgress() {
        return referBlindProgress;
    }

    public EndpointDetailEvent setReferBlindProgress(@Nullable Boolean referBlindProgress) {
        this.referBlindProgress = referBlindProgress;
        return this;
    }

    /**
     * The maximum number of allowed audio streams for the endpoint.
     */
    public @Nullable Integer getMaxAudioStreams() {
        return maxAudioStreams;
    }

    public EndpointDetailEvent setMaxAudioStreams(@Nullable Integer maxAudioStreams) {
        this.maxAudioStreams = maxAudioStreams;
        return this;
    }

    /**
     * Enable RTP bundling.
     */
    public @Nullable Boolean getBundle() {
        return bundle;
    }

    public EndpointDetailEvent setBundle(@Nullable Boolean bundle) {
        this.bundle = bundle;
        return this;
    }

    /**
     * Determines whether res_pjsip will use and enforce usage of AVPF for this endpoint.
     */
    public @Nullable Boolean getUseAvpf() {
        return useAvpf;
    }

    public EndpointDetailEvent setUseAvpf(@Nullable Boolean useAvpf) {
        this.useAvpf = useAvpf;
        return this;
    }

    /**
     * The numeric pickup groups for a channel.
     */
    public @Nullable String getCallGroup() {
        return callGroup;
    }

    public EndpointDetailEvent setCallGroup(@Nullable String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    /**
     * Send Connected Line updates to this endpoint.
     */
    public @Nullable Boolean getSendConnectedLine() {
        return sendConnectedLine;
    }

    public EndpointDetailEvent setSendConnectedLine(@Nullable Boolean sendConnectedLine) {
        this.sendConnectedLine = sendConnectedLine;
        return this;
    }

    /**
     * How long into a call before fax_detect is disabled for the call.
     */
    public @Nullable Duration getFaxDetectTimeout() {
        return faxDetectTimeout;
    }

    public EndpointDetailEvent setFaxDetectTimeout(@Nullable Duration faxDetectTimeout) {
        this.faxDetectTimeout = faxDetectTimeout;
        return this;
    }

    /**
     * String placed as the username portion of an SDP origin (o=) line.
     */
    public @Nullable String getSdpOwner() {
        return sdpOwner;
    }

    public EndpointDetailEvent setSdpOwner(@Nullable String sdpOwner) {
        this.sdpOwner = sdpOwner;
        return this;
    }

    /**
     * Force use of return port.
     */
    public @Nullable Boolean getForceRport() {
        return forceRport;
    }

    public EndpointDetailEvent setForceRport(@Nullable Boolean forceRport) {
        this.forceRport = forceRport;
        return this;
    }

    /**
     * Internal id_tag for the endpoint.
     */
    public @Nullable String getCallerIdTag() {
        return callerIdTag;
    }

    public EndpointDetailEvent setCallerIdTag(@Nullable String callerIdTag) {
        this.callerIdTag = callerIdTag;
        return this;
    }

    /**
     * Maximum number of seconds without receiving RTP (while on hold) before terminating call.
     */
    public @Nullable Duration getRtpTimeoutHold() {
        return rtpTimeoutHold;
    }

    public EndpointDetailEvent setRtpTimeoutHold(@Nullable Duration rtpTimeoutHold) {
        this.rtpTimeoutHold = rtpTimeoutHold;
        return this;
    }

    /**
     * Suppress playing MOH to party A if party B sends "sendonly" or "inactive" in an SDP.
     */
    public @Nullable Boolean getSuppressMohOnSendonly() {
        return suppressMohOnSendonly;
    }

    public EndpointDetailEvent setSuppressMohOnSendonly(@Nullable Boolean suppressMohOnSendonly) {
        this.suppressMohOnSendonly = suppressMohOnSendonly;
        return this;
    }

    /**
     * Use Endpoint's requested packetization interval.
     */
    public @Nullable Boolean getUsePtime() {
        return usePtime;
    }

    public EndpointDetailEvent setUsePtime(@Nullable Boolean usePtime) {
        this.usePtime = usePtime;
        return this;
    }

    /**
     * IP address used in SDP for media handling.
     */
    public @Nullable String getMediaAddress() {
        return mediaAddress;
    }

    public EndpointDetailEvent setMediaAddress(@Nullable String mediaAddress) {
        this.mediaAddress = mediaAddress;
        return this;
    }

    /**
     * The voicemail extension to send in the NOTIFY Message-Account header.
     */
    public @Nullable String getVoicemailExtension() {
        return voicemailExtension;
    }

    public EndpointDetailEvent setVoicemailExtension(@Nullable String voicemailExtension) {
        this.voicemailExtension = voicemailExtension;
        return this;
    }

    /**
     * Maximum number of seconds without receiving RTP (while off hold) before terminating call.
     */
    public @Nullable Duration getRtpTimeout() {
        return rtpTimeout;
    }

    public EndpointDetailEvent setRtpTimeout(@Nullable Duration rtpTimeout) {
        this.rtpTimeout = rtpTimeout;
        return this;
    }

    /**
     * Enable STIR/SHAKEN support on this endpoint.
     */
    public @Nullable String getStirShaken() {
        return stirShaken;
    }

    public EndpointDetailEvent setStirShaken(@Nullable String stirShaken) {
        this.stirShaken = stirShaken;
        return this;
    }

    /**
     * Variable set on a channel involving the endpoint.
     */
    public @Nullable String getSetVar() {
        return setVar;
    }

    public EndpointDetailEvent setSetVar(@Nullable String setVar) {
        this.setVar = setVar;
        return this;
    }

    /**
     * List of Contact ACL section names in acl.conf.
     */
    public @Nullable String getContactAcl() {
        return contactAcl;
    }

    public EndpointDetailEvent setContactAcl(@Nullable String contactAcl) {
        this.contactAcl = contactAcl;
        return this;
    }

    /**
     * Respond to a SIP invite with the single most preferred codec (DEPRECATED).
     */
    public @Nullable Boolean getPreferredCodecOnly() {
        return preferredCodecOnly;
    }

    public EndpointDetailEvent setPreferredCodecOnly(@Nullable Boolean preferredCodecOnly) {
        this.preferredCodecOnly = preferredCodecOnly;
        return this;
    }

    /**
     * Geolocation profile to apply to outgoing calls.
     */
    public @Nullable String getGeolocOutgoingCallProfile() {
        return geolocOutgoingCallProfile;
    }

    public EndpointDetailEvent setGeolocOutgoingCallProfile(@Nullable String geolocOutgoingCallProfile) {
        this.geolocOutgoingCallProfile = geolocOutgoingCallProfile;
        return this;
    }

    /**
     * Determines whether res_pjsip will use and enforce usage of AVP, regardless of the RTP profile in use for this
     * endpoint.
     */
    public @Nullable Boolean getForceAvp() {
        return forceAvp;
    }

    public EndpointDetailEvent setForceAvp(@Nullable Boolean forceAvp) {
        this.forceAvp = forceAvp;
        return this;
    }

    /**
     * The feature to enact when one-touch recording is turned off.
     */
    public @Nullable String getRecordOffFeature() {
        return recordOffFeature;
    }

    public EndpointDetailEvent setRecordOffFeature(@Nullable String recordOffFeature) {
        this.recordOffFeature = recordOffFeature;
        return this;
    }

    /**
     * Username to use in From header for requests to this endpoint.
     */
    public @Nullable String getFromUser() {
        return fromUser;
    }

    public EndpointDetailEvent setFromUser(@Nullable String fromUser) {
        this.fromUser = fromUser;
        return this;
    }

    /**
     * Send the Diversion header, conveying the diversion information to the called user agent.
     */
    public @Nullable Boolean getSendDiversion() {
        return sendDiversion;
    }

    public EndpointDetailEvent setSendDiversion(@Nullable Boolean sendDiversion) {
        this.sendDiversion = sendDiversion;
        return this;
    }

    /**
     * Send the History-Info header, conveying the diversion information to the called and calling user agents.
     */
    public @Nullable Boolean getSendHistoryInfo() {
        return sendHistoryInfo;
    }

    public EndpointDetailEvent setSendHistoryInfo(@Nullable Boolean sendHistoryInfo) {
        this.sendHistoryInfo = sendHistoryInfo;
        return this;
    }

    /**
     * Whether IPv6 is used for UDPTL Sessions.
     */
    public @Nullable Boolean getT38UdptlIpv6() {
        return t38UdptlIpv6;
    }

    public EndpointDetailEvent setT38UdptlIpv6(@Nullable Boolean t38UdptlIpv6) {
        this.t38UdptlIpv6 = t38UdptlIpv6;
        return this;
    }

    /**
     * Set which country's indications to use for channels created for this endpoint.
     */
    public @Nullable String getToneZone() {
        return toneZone;
    }

    public EndpointDetailEvent setToneZone(@Nullable String toneZone) {
        this.toneZone = toneZone;
        return this;
    }

    /**
     * Set the default language to use for channels created for this endpoint.
     */
    public @Nullable String getLanguage() {
        return language;
    }

    public EndpointDetailEvent setLanguage(@Nullable String language) {
        this.language = language;
        return this;
    }

    /**
     * Determines if endpoint is allowed to initiate subscriptions with Asterisk.
     */
    public @Nullable Boolean getAllowSubscribe() {
        return allowSubscribe;
    }

    public EndpointDetailEvent setAllowSubscribe(@Nullable Boolean allowSubscribe) {
        this.allowSubscribe = allowSubscribe;
        return this;
    }

    /**
     * Allow use of IPv6 for RTP traffic.
     */
    public @Nullable Boolean getRtpIpv6() {
        return rtpIpv6;
    }

    public EndpointDetailEvent setRtpIpv6(@Nullable Boolean rtpIpv6) {
        this.rtpIpv6 = rtpIpv6;
        return this;
    }

    /**
     * CallerID information for the endpoint.
     */
    public @Nullable String getCallerId() {
        return callerId;
    }

    public EndpointDetailEvent setCallerId(@Nullable String callerId) {
        this.callerId = callerId;
        return this;
    }

    /**
     * Determines whether hold and unhold will be passed through using re-INVITEs with recvonly and sendrecv to the
     * remote side.
     */
    public @Nullable Boolean getMohPassthrough() {
        return mohPassthrough;
    }

    public EndpointDetailEvent setMohPassthrough(@Nullable Boolean mohPassthrough) {
        this.mohPassthrough = mohPassthrough;
        return this;
    }

    /**
     * Priority for video streams.
     */
    public @Nullable Integer getCosVideo() {
        return cosVideo;
    }

    public EndpointDetailEvent setCosVideo(@Nullable Integer cosVideo) {
        this.cosVideo = cosVideo;
        return this;
    }

    /**
     * Whether or not to automatically generate an ephemeral X.509 certificate.
     */
    public @Nullable Boolean getDtlsAutoGenerateCert() {
        return dtlsAutoGenerateCert;
    }

    public EndpointDetailEvent setDtlsAutoGenerateCert(@Nullable Boolean dtlsAutoGenerateCert) {
        this.dtlsAutoGenerateCert = dtlsAutoGenerateCert;
        return this;
    }

    /**
     * Allow the sending and receiving RTP codec to differ.
     */
    public @Nullable Boolean getAsymmetricRtpCodec() {
        return asymmetricRtpCodec;
    }

    public EndpointDetailEvent setAsymmetricRtpCodec(@Nullable Boolean asymmetricRtpCodec) {
        this.asymmetricRtpCodec = asymmetricRtpCodec;
        return this;
    }

    /**
     * Geolocation profile to apply to incoming calls.
     */
    public @Nullable String getGeolocIncomingCallProfile() {
        return geolocIncomingCallProfile;
    }

    public EndpointDetailEvent setGeolocIncomingCallProfile(@Nullable String geolocIncomingCallProfile) {
        this.geolocIncomingCallProfile = geolocIncomingCallProfile;
        return this;
    }

    /**
     * Enable the ICE mechanism to help traverse NAT.
     */
    public @Nullable Boolean getIceSupport() {
        return iceSupport;
    }

    public EndpointDetailEvent setIceSupport(@Nullable Boolean iceSupport) {
        this.iceSupport = iceSupport;
        return this;
    }

    /**
     * Condense MWI notifications into a single NOTIFY.
     */
    public @Nullable Boolean getAggregateMwi() {
        return aggregateMwi;
    }

    public EndpointDetailEvent setAggregateMwi(@Nullable Boolean aggregateMwi) {
        this.aggregateMwi = aggregateMwi;
        return this;
    }

    /**
     * Determines whether one-touch recording is allowed for this endpoint.
     */
    public @Nullable Boolean getOneTouchRecording() {
        return oneTouchRecording;
    }

    public EndpointDetailEvent setOneTouchRecording(@Nullable Boolean oneTouchRecording) {
        this.oneTouchRecording = oneTouchRecording;
        return this;
    }

    /**
     * Username to use in From header for unsolicited MWI NOTIFYs to this endpoint.
     */
    public @Nullable String getMwiFromUser() {
        return mwiFromUser;
    }

    public EndpointDetailEvent setMwiFromUser(@Nullable String mwiFromUser) {
        this.mwiFromUser = mwiFromUser;
        return this;
    }

    /**
     * How redirects received from an endpoint are handled.
     */
    public @Nullable String getRedirectMethod() {
        return redirectMethod;
    }

    public EndpointDetailEvent setRedirectMethod(@Nullable String redirectMethod) {
        this.redirectMethod = redirectMethod;
        return this;
    }

    /**
     * An accountcode to set automatically on any channels created for this endpoint.
     */
    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public EndpointDetailEvent setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    /**
     * Codec negotiation prefs for outgoing answers.
     */
    public @Nullable String getCodecPrefsOutgoingAnswer() {
        return codecPrefsOutgoingAnswer;
    }

    public EndpointDetailEvent setCodecPrefsOutgoingAnswer(@Nullable String codecPrefsOutgoingAnswer) {
        this.codecPrefsOutgoingAnswer = codecPrefsOutgoingAnswer;
        return this;
    }

    /**
     * Media Codec(s) to allow.
     */
    public @Nullable String getAllow() {
        return allow;
    }

    public EndpointDetailEvent setAllow(@Nullable String allow) {
        this.allow = allow;
        return this;
    }

    /**
     * Allow Contact header to be rewritten with the source IP address-port.
     */
    public @Nullable Boolean getRewriteContact() {
        return rewriteContact;
    }

    public EndpointDetailEvent setRewriteContact(@Nullable Boolean rewriteContact) {
        this.rewriteContact = rewriteContact;
        return this;
    }

    /**
     * Determines whether a user=phone parameter is placed into the request URI if the user is determined to be a phone
     * number.
     */
    public @Nullable Boolean getUserEqPhone() {
        return userEqPhone;
    }

    public EndpointDetailEvent setUserEqPhone(@Nullable Boolean userEqPhone) {
        this.userEqPhone = userEqPhone;
        return this;
    }

    /**
     * Name of the RTP engine to use for channels created for this endpoint.
     */
    public @Nullable String getRtpEngine() {
        return rtpEngine;
    }

    public EndpointDetailEvent setRtpEngine(@Nullable String rtpEngine) {
        this.rtpEngine = rtpEngine;
        return this;
    }

    public @Nullable String getFollowRedirectMethods() {
        return followRedirectMethods;
    }

    public EndpointDetailEvent setFollowRedirectMethods(@Nullable String followRedirectMethods) {
        this.followRedirectMethods = followRedirectMethods;
        return this;
    }

    /**
     * Context for incoming MESSAGE requests.
     */
    public @Nullable String getSubscribeContext() {
        return subscribeContext;
    }

    public EndpointDetailEvent setSubscribeContext(@Nullable String subscribeContext) {
        this.subscribeContext = subscribeContext;
        return this;
    }

    /**
     * Whether to notifies dialog-info 'early' on InUse&amp;Ringing state.
     */
    public @Nullable Boolean getNotifyEarlyInuseRinging() {
        return notifyEarlyInuseRinging;
    }

    public EndpointDetailEvent setNotifyEarlyInuseRinging(@Nullable Boolean notifyEarlyInuseRinging) {
        this.notifyEarlyInuseRinging = notifyEarlyInuseRinging;
        return this;
    }

    /**
     * Mailbox name to use when incoming MWI NOTIFYs are received.
     */
    public @Nullable String getIncomingMwiMailbox() {
        return incomingMwiMailbox;
    }

    public EndpointDetailEvent setIncomingMwiMailbox(@Nullable String incomingMwiMailbox) {
        this.incomingMwiMailbox = incomingMwiMailbox;
        return this;
    }

    /**
     * Preferences for selecting codecs for an incoming call.
     */
    public @Nullable String getIncomingCallOfferPref() {
        return incomingCallOfferPref;
    }

    public EndpointDetailEvent setIncomingCallOfferPref(@Nullable String incomingCallOfferPref) {
        this.incomingCallOfferPref = incomingCallOfferPref;
        return this;
    }

    /**
     * Skip authentication when receiving OPTIONS requests.
     */
    public @Nullable Boolean getAllowUnauthenticatedOptions() {
        return allowUnauthenticatedOptions;
    }

    public EndpointDetailEvent setAllowUnauthenticatedOptions(@Nullable Boolean allowUnauthenticatedOptions) {
        this.allowUnauthenticatedOptions = allowUnauthenticatedOptions;
        return this;
    }

    /**
     * Authentication Object(s) associated with the endpoint.
     */
    public @Nullable String getAuth() {
        return auth;
    }

    public EndpointDetailEvent setAuth(@Nullable String auth) {
        this.auth = auth;
        return this;
    }

    /**
     * Mitigation of direct media (re)INVITE glare.
     */
    public @Nullable String getDirectMediaGlareMitigation() {
        return directMediaGlareMitigation;
    }

    public EndpointDetailEvent setDirectMediaGlareMitigation(@Nullable String directMediaGlareMitigation) {
        this.directMediaGlareMitigation = directMediaGlareMitigation;
        return this;
    }

    /**
     * Accept identification information received from this endpoint.
     */
    public @Nullable Boolean getTrustIdInbound() {
        return trustIdInbound;
    }

    public EndpointDetailEvent setTrustIdInbound(@Nullable Boolean trustIdInbound) {
        this.trustIdInbound = trustIdInbound;
        return this;
    }

    /**
     * STIR/SHAKEN profile containing additional configuration options.
     */
    public @Nullable String getStirShakenProfile() {
        return stirShakenProfile;
    }

    public EndpointDetailEvent setStirShakenProfile(@Nullable String stirShakenProfile) {
        this.stirShakenProfile = stirShakenProfile;
        return this;
    }

    /**
     * Bind the RTP instance to the media_address.
     */
    public @Nullable Boolean getBindRtpToMediaAddress() {
        return bindRtpToMediaAddress;
    }

    public EndpointDetailEvent setBindRtpToMediaAddress(@Nullable Boolean bindRtpToMediaAddress) {
        this.bindRtpToMediaAddress = bindRtpToMediaAddress;
        return this;
    }

    /**
     * Disable direct media session refreshes when NAT obstructs the media session.
     */
    public @Nullable Boolean getDisableDirectMediaOnNat() {
        return disableDirectMediaOnNat;
    }

    public EndpointDetailEvent setDisableDirectMediaOnNat(@Nullable Boolean disableDirectMediaOnNat) {
        this.disableDirectMediaOnNat = disableDirectMediaOnNat;
        return this;
    }

    /**
     * Determines whether res_pjsip will use and enforce usage of media encryption for this endpoint.
     */
    public @Nullable String getMediaEncryption() {
        return mediaEncryption;
    }

    public EndpointDetailEvent setMediaEncryption(@Nullable String mediaEncryption) {
        this.mediaEncryption = mediaEncryption;
        return this;
    }

    /**
     * Determines whether res_pjsip will use the media transport received in the offer SDP in the corresponding answer
     * SDP.
     */
    public @Nullable Boolean getMediaUseReceivedTransport() {
        return mediaUseReceivedTransport;
    }

    public EndpointDetailEvent setMediaUseReceivedTransport(@Nullable Boolean mediaUseReceivedTransport) {
        this.mediaUseReceivedTransport = mediaUseReceivedTransport;
        return this;
    }

    /**
     * Enable RFC3578 overlap dialing support.
     */
    public @Nullable Boolean getAllowOverlap() {
        return allowOverlap;
    }

    public EndpointDetailEvent setAllowOverlap(@Nullable Boolean allowOverlap) {
        this.allowOverlap = allowOverlap;
        return this;
    }

    /**
     * DTMF mode.
     */
    public @Nullable String getDtmfMode() {
        return dtmfMode;
    }

    public EndpointDetailEvent setDtmfMode(@Nullable String dtmfMode) {
        this.dtmfMode = dtmfMode;
        return this;
    }

    /**
     * Authentication object(s) used for outbound requests.
     */
    public @Nullable String getOutboundAuth() {
        return outboundAuth;
    }

    public EndpointDetailEvent setOutboundAuth(@Nullable String outboundAuth) {
        this.outboundAuth = outboundAuth;
        return this;
    }

    /**
     * DSCP TOS bits for audio streams.
     */
    public @Nullable Integer getTosAudio() {
        return tosAudio;
    }

    public EndpointDetailEvent setTosAudio(@Nullable Integer tosAudio) {
        this.tosAudio = tosAudio;
        return this;
    }

    /**
     * Path to certificate file to present to peer.
     */
    public @Nullable String getDtlsCertFile() {
        return dtlsCertFile;
    }

    public EndpointDetailEvent setDtlsCertFile(@Nullable String dtlsCertFile) {
        this.dtlsCertFile = dtlsCertFile;
        return this;
    }

    /**
     * Path to a directory containing certificate authority certificates.
     */
    public @Nullable String getDtlsCaPath() {
        return dtlsCaPath;
    }

    public EndpointDetailEvent setDtlsCaPath(@Nullable String dtlsCaPath) {
        this.dtlsCaPath = dtlsCaPath;
        return this;
    }

    /**
     * Whether we are willing to accept connections, connect to the other party, or both.
     */
    public @Nullable String getDtlsSetup() {
        return dtlsSetup;
    }

    public EndpointDetailEvent setDtlsSetup(@Nullable String dtlsSetup) {
        this.dtlsSetup = dtlsSetup;
        return this;
    }

    /**
     * Connected line method type.
     */
    public @Nullable String getConnectedLineMethod() {
        return connectedLineMethod;
    }

    public EndpointDetailEvent setConnectedLineMethod(@Nullable String connectedLineMethod) {
        this.connectedLineMethod = connectedLineMethod;
        return this;
    }

    /**
     * Force g.726 to use AAL2 packing order when negotiating g.726 audio.
     */
    public @Nullable Boolean getG726NonStandard() {
        return g726NonStandard;
    }

    public EndpointDetailEvent setG726NonStandard(@Nullable Boolean g726NonStandard) {
        this.g726NonStandard = g726NonStandard;
        return this;
    }

    /**
     * Allow support for RFC3262 provisional ACK tags.
     */
    public @Nullable String getRel100() {
        return rel100;
    }

    public EndpointDetailEvent setRel100(@Nullable String rel100) {
        this.rel100 = rel100;
        return this;
    }

    /**
     * Session timers for SIP packets.
     */
    public @Nullable String getTimers() {
        return timers;
    }

    public EndpointDetailEvent setTimers(@Nullable String timers) {
        this.timers = timers;
        return this;
    }

    /**
     * Determines whether media may flow directly between endpoints.
     */
    public @Nullable Boolean getDirectMedia() {
        return directMedia;
    }

    public EndpointDetailEvent setDirectMedia(@Nullable Boolean directMedia) {
        this.directMedia = directMedia;
        return this;
    }

    /**
     * List of IP ACL section names in acl.conf.
     */
    public @Nullable String getAcl() {
        return acl;
    }

    public EndpointDetailEvent setAcl(@Nullable String acl) {
        this.acl = acl;
        return this;
    }

    /**
     * Minimum session timers expiration period.
     */
    public @Nullable Duration getTimersMinSe() {
        return timersMinSe;
    }

    public EndpointDetailEvent setTimersMinSe(@Nullable Duration timersMinSe) {
        this.timersMinSe = timersMinSe;
        return this;
    }

    /**
     * Send private identification details to the endpoint.
     */
    public @Nullable Boolean getTrustIdOutbound() {
        return trustIdOutbound;
    }

    public EndpointDetailEvent setTrustIdOutbound(@Nullable Boolean trustIdOutbound) {
        this.trustIdOutbound = trustIdOutbound;
        return this;
    }

    /**
     * The minimum allowed expiry time for subscriptions initiated by the endpoint.
     */
    public @Nullable Integer getSubMinExpiry() {
        return subMinExpiry;
    }

    public EndpointDetailEvent setSubMinExpiry(@Nullable Integer subMinExpiry) {
        this.subMinExpiry = subMinExpiry;
        return this;
    }

    /**
     * Enable RFC 5761 RTCP multiplexing on the RTP port.
     */
    public @Nullable Boolean getRtcpMux() {
        return rtcpMux;
    }

    public EndpointDetailEvent setRtcpMux(@Nullable Boolean rtcpMux) {
        this.rtcpMux = rtcpMux;
        return this;
    }

    /**
     * The maximum number of allowed video streams for the endpoint.
     */
    public @Nullable Integer getMaxVideoStreams() {
        return maxVideoStreams;
    }

    public EndpointDetailEvent setMaxVideoStreams(@Nullable Integer maxVideoStreams) {
        this.maxVideoStreams = maxVideoStreams;
        return this;
    }

    /**
     * Accept multiple SDP answers on non-100rel responses.
     */
    public @Nullable Boolean getAcceptMultipleSdpAnswers() {
        return acceptMultipleSdpAnswers;
    }

    public EndpointDetailEvent setAcceptMultipleSdpAnswers(@Nullable Boolean acceptMultipleSdpAnswers) {
        this.acceptMultipleSdpAnswers = acceptMultipleSdpAnswers;
        return this;
    }

    /**
     * Codec negotiation prefs for incoming offers.
     */
    public @Nullable String getCodecPrefsIncomingOffer() {
        return codecPrefsIncomingOffer;
    }

    public EndpointDetailEvent setCodecPrefsIncomingOffer(@Nullable String codecPrefsIncomingOffer) {
        this.codecPrefsIncomingOffer = codecPrefsIncomingOffer;
        return this;
    }

    /**
     * Codec negotiation prefs for outgoing offers.
     */
    public @Nullable String getCodecPrefsOutgoingOffer() {
        return codecPrefsOutgoingOffer;
    }

    public EndpointDetailEvent setCodecPrefsOutgoingOffer(@Nullable String codecPrefsOutgoingOffer) {
        this.codecPrefsOutgoingOffer = codecPrefsOutgoingOffer;
        return this;
    }

    /**
     * Accept Connected Line updates from this endpoint.
     */
    public @Nullable Boolean getTrustConnectedLine() {
        return trustConnectedLine;
    }

    public EndpointDetailEvent setTrustConnectedLine(@Nullable Boolean trustConnectedLine) {
        this.trustConnectedLine = trustConnectedLine;
        return this;
    }

    /**
     * Send the P-Asserted-Identity header.
     */
    public @Nullable Boolean getSendPai() {
        return sendPai;
    }

    public EndpointDetailEvent setSendPai(@Nullable Boolean sendPai) {
        this.sendPai = sendPai;
        return this;
    }

    /**
     * Number of seconds between RTP comfort noise keepalive packets.
     */
    public @Nullable Duration getRtpKeepalive() {
        return rtpKeepalive;
    }

    public EndpointDetailEvent setRtpKeepalive(@Nullable Duration rtpKeepalive) {
        this.rtpKeepalive = rtpKeepalive;
        return this;
    }

    /**
     * T.38 UDPTL error correction method.
     */
    public @Nullable String getT38UdptlEc() {
        return t38UdptlEc;
    }

    public EndpointDetailEvent setT38UdptlEc(@Nullable String t38UdptlEc) {
        this.t38UdptlEc = t38UdptlEc;
        return this;
    }

    /**
     * Whether NAT support is enabled on UDPTL sessions.
     */
    public @Nullable Boolean getT38UdptlNat() {
        return t38UdptlNat;
    }

    public EndpointDetailEvent setT38UdptlNat(@Nullable Boolean t38UdptlNat) {
        this.t38UdptlNat = t38UdptlNat;
        return this;
    }

    /**
     * Determines whether SIP REFER transfers are allowed for this endpoint.
     */
    public @Nullable Boolean getAllowTransfer() {
        return allowTransfer;
    }

    public EndpointDetailEvent setAllowTransfer(@Nullable Boolean allowTransfer) {
        this.allowTransfer = allowTransfer;
        return this;
    }

    /**
     * Path to certificate authority certificate.
     */
    public @Nullable String getDtlsCaFile() {
        return dtlsCaFile;
    }

    public EndpointDetailEvent setDtlsCaFile(@Nullable String dtlsCaFile) {
        this.dtlsCaFile = dtlsCaFile;
        return this;
    }

    /**
     * Full SIP URI of the outbound proxy used to send requests.
     */
    public @Nullable String getOutboundProxy() {
        return outboundProxy;
    }

    public EndpointDetailEvent setOutboundProxy(@Nullable String outboundProxy) {
        this.outboundProxy = outboundProxy;
        return this;
    }

    /**
     * Determines whether chan_pjsip will indicate ringing using inband progress.
     */
    public @Nullable Boolean getInbandProgress() {
        return inbandProgress;
    }

    public EndpointDetailEvent setInbandProgress(@Nullable Boolean inbandProgress) {
        this.inbandProgress = inbandProgress;
        return this;
    }

    /**
     * The aggregate device state for this endpoint.
     */
    public @Nullable DeviceState getDeviceState() {
        return deviceState;
    }

    public EndpointDetailEvent setDeviceState(@Nullable DeviceState deviceState) {
        this.deviceState = deviceState;
        return this;
    }

    /**
     * The number of active channels associated with this endpoint.
     */
    public @Nullable Integer getActiveChannels() {
        return activeChannels;
    }

    public EndpointDetailEvent setActiveChannels(@Nullable Integer activeChannels) {
        this.activeChannels = activeChannels;
        return this;
    }
}
