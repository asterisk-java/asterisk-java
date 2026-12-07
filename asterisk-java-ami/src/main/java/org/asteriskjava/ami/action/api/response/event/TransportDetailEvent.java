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
import org.jspecify.annotations.Nullable;

import java.time.Duration;

import static java.time.temporal.ChronoUnit.MILLIS;

/**
 * Event {@code TransportDetail}, sent in response to {@link PjsipShowEndpointAction}.
 *
 * @author Piotr Olaszewski
 * @author Steve Sether
 * @since 4.0.0
 */
public class TransportDetailEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable String externalSignalingHostname;
    @AsteriskDuration(MILLIS)
    private @Nullable Duration websocketWriteTimeout;
    private @Nullable Integer cos;
    private @Nullable Boolean tcpKeepaliveEnable;
    private @Nullable String protocol;
    private @Nullable Boolean symmetricTransport;
    private @Nullable String domain;
    private @Nullable Boolean verifyServer;
    private @Nullable String localNet;
    private @Nullable String bind;
    private @Nullable Boolean allowWildcardCerts;
    @AsteriskDuration
    private @Nullable Duration tcpKeepaliveIntervalTime;
    private @Nullable Integer asyncOperations;
    private @Nullable String externalMediaAddress;
    private @Nullable String method;
    private @Nullable String externalSignalingAddress;
    private @Nullable Boolean requireClientCert;
    @AsteriskDuration
    private @Nullable Duration tcpKeepaliveIdleTime;
    private @Nullable Integer tos;
    private @Nullable String caListPath;
    private @Nullable String cipher;
    private @Nullable String certFile;
    private @Nullable Integer externalSignalingPort;
    private @Nullable String password;
    private @Nullable Boolean allowReload;
    private @Nullable Boolean verifyClient;
    private @Nullable Integer tcpKeepaliveProbeCount;
    @AsteriskName("PrivKeyFile")
    private @Nullable String privateKeyFile;
    private @Nullable String caListFile;
    private @Nullable String endpointName;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public TransportDetailEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public TransportDetailEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Value to use in SIP Contact and Via headers as hostname.
     */
    public @Nullable String getExternalSignalingHostname() {
        return externalSignalingHostname;
    }

    public TransportDetailEvent setExternalSignalingHostname(@Nullable String externalSignalingHostname) {
        this.externalSignalingHostname = externalSignalingHostname;
        return this;
    }

    /**
     * The timeout (in milliseconds) to set on WebSocket connections.
     */
    public @Nullable Duration getWebsocketWriteTimeout() {
        return websocketWriteTimeout;
    }

    public TransportDetailEvent setWebsocketWriteTimeout(@Nullable Duration websocketWriteTimeout) {
        this.websocketWriteTimeout = websocketWriteTimeout;
        return this;
    }

    /**
     * Enable COS for the signalling sent over this transport.
     */
    public @Nullable Integer getCos() {
        return cos;
    }

    public TransportDetailEvent setCos(@Nullable Integer cos) {
        this.cos = cos;
        return this;
    }

    /**
     * Enable TCP keepalive.
     */
    public @Nullable Boolean getTcpKeepaliveEnable() {
        return tcpKeepaliveEnable;
    }

    public TransportDetailEvent setTcpKeepaliveEnable(@Nullable Boolean tcpKeepaliveEnable) {
        this.tcpKeepaliveEnable = tcpKeepaliveEnable;
        return this;
    }

    /**
     * Protocol to use for SIP traffic.
     */
    public @Nullable String getProtocol() {
        return protocol;
    }

    public TransportDetailEvent setProtocol(@Nullable String protocol) {
        this.protocol = protocol;
        return this;
    }

    /**
     * Use the same transport for outgoing requests as incoming ones.
     */
    public @Nullable Boolean getSymmetricTransport() {
        return symmetricTransport;
    }

    public TransportDetailEvent setSymmetricTransport(@Nullable Boolean symmetricTransport) {
        this.symmetricTransport = symmetricTransport;
        return this;
    }

    /**
     * Domain the transport comes from.
     */
    public @Nullable String getDomain() {
        return domain;
    }

    public TransportDetailEvent setDomain(@Nullable String domain) {
        this.domain = domain;
        return this;
    }

    /**
     * Require verification of server certificate (TLS ONLY, not WSS).
     */
    public @Nullable Boolean getVerifyServer() {
        return verifyServer;
    }

    public TransportDetailEvent setVerifyServer(@Nullable Boolean verifyServer) {
        this.verifyServer = verifyServer;
        return this;
    }

    /**
     * Network to consider local (used for NAT purposes).
     */
    public @Nullable String getLocalNet() {
        return localNet;
    }

    public TransportDetailEvent setLocalNet(@Nullable String localNet) {
        this.localNet = localNet;
        return this;
    }

    /**
     * IP Address and optional port to bind to for this transport.
     */
    public @Nullable String getBind() {
        return bind;
    }

    public TransportDetailEvent setBind(@Nullable String bind) {
        this.bind = bind;
        return this;
    }

    /**
     * Allow use of wildcards in certificates (TLS ONLY).
     */
    public @Nullable Boolean getAllowWildcardCerts() {
        return allowWildcardCerts;
    }

    public TransportDetailEvent setAllowWildcardCerts(@Nullable Boolean allowWildcardCerts) {
        this.allowWildcardCerts = allowWildcardCerts;
        return this;
    }

    /**
     * Interval between TCP keepalive probes.
     */
    public @Nullable Duration getTcpKeepaliveIntervalTime() {
        return tcpKeepaliveIntervalTime;
    }

    public TransportDetailEvent setTcpKeepaliveIntervalTime(@Nullable Duration tcpKeepaliveIntervalTime) {
        this.tcpKeepaliveIntervalTime = tcpKeepaliveIntervalTime;
        return this;
    }

    public @Nullable Integer getAsyncOperations() {
        return asyncOperations;
    }

    public TransportDetailEvent setAsyncOperations(@Nullable Integer asyncOperations) {
        this.asyncOperations = asyncOperations;
        return this;
    }

    /**
     * External IP address to use in RTP handling.
     */
    public @Nullable String getExternalMediaAddress() {
        return externalMediaAddress;
    }

    public TransportDetailEvent setExternalMediaAddress(@Nullable String externalMediaAddress) {
        this.externalMediaAddress = externalMediaAddress;
        return this;
    }

    /**
     * Method of SSL transport (TLS ONLY, not WSS).
     */
    public @Nullable String getMethod() {
        return method;
    }

    public TransportDetailEvent setMethod(@Nullable String method) {
        this.method = method;
        return this;
    }

    /**
     * External address for SIP signalling.
     */
    public @Nullable String getExternalSignalingAddress() {
        return externalSignalingAddress;
    }

    public TransportDetailEvent setExternalSignalingAddress(@Nullable String externalSignalingAddress) {
        this.externalSignalingAddress = externalSignalingAddress;
        return this;
    }

    /**
     * Require client certificate (TLS ONLY, not WSS).
     */
    public @Nullable Boolean getRequireClientCert() {
        return requireClientCert;
    }

    public TransportDetailEvent setRequireClientCert(@Nullable Boolean requireClientCert) {
        this.requireClientCert = requireClientCert;
        return this;
    }

    /**
     * Idle time before the first TCP keepalive probe is sent.
     */
    public @Nullable Duration getTcpKeepaliveIdleTime() {
        return tcpKeepaliveIdleTime;
    }

    public TransportDetailEvent setTcpKeepaliveIdleTime(@Nullable Duration tcpKeepaliveIdleTime) {
        this.tcpKeepaliveIdleTime = tcpKeepaliveIdleTime;
        return this;
    }

    /**
     * Enable TOS for the signalling sent over this transport.
     */
    public @Nullable Integer getTos() {
        return tos;
    }

    public TransportDetailEvent setTos(@Nullable Integer tos) {
        this.tos = tos;
        return this;
    }

    /**
     * Path to directory containing a list of certificates to read (TLS ONLY, not WSS).
     */
    public @Nullable String getCaListPath() {
        return caListPath;
    }

    public TransportDetailEvent setCaListPath(@Nullable String caListPath) {
        this.caListPath = caListPath;
        return this;
    }

    /**
     * Preferred cryptography cipher names (TLS ONLY, not WSS).
     */
    public @Nullable String getCipher() {
        return cipher;
    }

    public TransportDetailEvent setCipher(@Nullable String cipher) {
        this.cipher = cipher;
        return this;
    }

    /**
     * Certificate file for endpoint (TLS ONLY, not WSS).
     */
    public @Nullable String getCertFile() {
        return certFile;
    }

    public TransportDetailEvent setCertFile(@Nullable String certFile) {
        this.certFile = certFile;
        return this;
    }

    /**
     * External port for SIP signalling.
     */
    public @Nullable Integer getExternalSignalingPort() {
        return externalSignalingPort;
    }

    public TransportDetailEvent setExternalSignalingPort(@Nullable Integer externalSignalingPort) {
        this.externalSignalingPort = externalSignalingPort;
        return this;
    }

    /**
     * Password required for transport.
     */
    public @Nullable String getPassword() {
        return password;
    }

    public TransportDetailEvent setPassword(@Nullable String password) {
        this.password = password;
        return this;
    }

    /**
     * Allow this transport to be reloaded.
     */
    public @Nullable Boolean getAllowReload() {
        return allowReload;
    }

    public TransportDetailEvent setAllowReload(@Nullable Boolean allowReload) {
        this.allowReload = allowReload;
        return this;
    }

    /**
     * Require verification of client certificate (TLS ONLY, not WSS).
     */
    public @Nullable Boolean getVerifyClient() {
        return verifyClient;
    }

    public TransportDetailEvent setVerifyClient(@Nullable Boolean verifyClient) {
        this.verifyClient = verifyClient;
        return this;
    }

    /**
     * Maximum number of TCP keepalive probes.
     */
    public @Nullable Integer getTcpKeepaliveProbeCount() {
        return tcpKeepaliveProbeCount;
    }

    public TransportDetailEvent setTcpKeepaliveProbeCount(@Nullable Integer tcpKeepaliveProbeCount) {
        this.tcpKeepaliveProbeCount = tcpKeepaliveProbeCount;
        return this;
    }

    /**
     * Private key file (TLS ONLY, not WSS).
     */
    public @Nullable String getPrivateKeyFile() {
        return privateKeyFile;
    }

    public TransportDetailEvent setPrivateKeyFile(@Nullable String privateKeyFile) {
        this.privateKeyFile = privateKeyFile;
        return this;
    }

    /**
     * File containing a list of certificates to read (TLS ONLY, not WSS).
     */
    public @Nullable String getCaListFile() {
        return caListFile;
    }

    public TransportDetailEvent setCaListFile(@Nullable String caListFile) {
        this.caListFile = caListFile;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public @Nullable String getEndpointName() {
        return endpointName;
    }

    public TransportDetailEvent setEndpointName(@Nullable String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
}
