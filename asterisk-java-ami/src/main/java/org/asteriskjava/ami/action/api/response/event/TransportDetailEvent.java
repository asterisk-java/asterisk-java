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
    private String objectType;
    private String objectName;
    private String externalSignalingHostname;
    @AsteriskDuration(MILLIS)
    private Duration websocketWriteTimeout;
    private Integer cos;
    private Boolean tcpKeepaliveEnable;
    private String protocol;
    private Boolean symmetricTransport;
    private String domain;
    private Boolean verifyServer;
    private String localNet;
    private String bind;
    private Boolean allowWildcardCerts;
    @AsteriskDuration
    private Duration tcpKeepaliveIntervalTime;
    private Integer asyncOperations;
    private String externalMediaAddress;
    private String method;
    private String externalSignalingAddress;
    private Boolean requireClientCert;
    @AsteriskDuration
    private Duration tcpKeepaliveIdleTime;
    private Integer tos;
    private String caListPath;
    private String cipher;
    private String certFile;
    private Integer externalSignalingPort;
    private String password;
    private Boolean allowReload;
    private Boolean verifyClient;
    private Integer tcpKeepaliveProbeCount;
    @AsteriskName("PrivKeyFile")
    private String privateKeyFile;
    private String caListFile;
    private String endpointName;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public TransportDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public TransportDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Value to use in SIP Contact and Via headers as hostname.
     */
    public String getExternalSignalingHostname() {
        return externalSignalingHostname;
    }

    public TransportDetailEvent setExternalSignalingHostname(String externalSignalingHostname) {
        this.externalSignalingHostname = externalSignalingHostname;
        return this;
    }

    /**
     * The timeout (in milliseconds) to set on WebSocket connections.
     */
    public Duration getWebsocketWriteTimeout() {
        return websocketWriteTimeout;
    }

    public TransportDetailEvent setWebsocketWriteTimeout(Duration websocketWriteTimeout) {
        this.websocketWriteTimeout = websocketWriteTimeout;
        return this;
    }

    /**
     * Enable COS for the signalling sent over this transport.
     */
    public Integer getCos() {
        return cos;
    }

    public TransportDetailEvent setCos(Integer cos) {
        this.cos = cos;
        return this;
    }

    /**
     * Enable TCP keepalive.
     */
    public Boolean getTcpKeepaliveEnable() {
        return tcpKeepaliveEnable;
    }

    public TransportDetailEvent setTcpKeepaliveEnable(Boolean tcpKeepaliveEnable) {
        this.tcpKeepaliveEnable = tcpKeepaliveEnable;
        return this;
    }

    /**
     * Protocol to use for SIP traffic.
     */
    public String getProtocol() {
        return protocol;
    }

    public TransportDetailEvent setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    /**
     * Use the same transport for outgoing requests as incoming ones.
     */
    public Boolean getSymmetricTransport() {
        return symmetricTransport;
    }

    public TransportDetailEvent setSymmetricTransport(Boolean symmetricTransport) {
        this.symmetricTransport = symmetricTransport;
        return this;
    }

    /**
     * Domain the transport comes from.
     */
    public String getDomain() {
        return domain;
    }

    public TransportDetailEvent setDomain(String domain) {
        this.domain = domain;
        return this;
    }

    /**
     * Require verification of server certificate (TLS ONLY, not WSS).
     */
    public Boolean getVerifyServer() {
        return verifyServer;
    }

    public TransportDetailEvent setVerifyServer(Boolean verifyServer) {
        this.verifyServer = verifyServer;
        return this;
    }

    /**
     * Network to consider local (used for NAT purposes).
     */
    public String getLocalNet() {
        return localNet;
    }

    public TransportDetailEvent setLocalNet(String localNet) {
        this.localNet = localNet;
        return this;
    }

    /**
     * IP Address and optional port to bind to for this transport.
     */
    public String getBind() {
        return bind;
    }

    public TransportDetailEvent setBind(String bind) {
        this.bind = bind;
        return this;
    }

    /**
     * Allow use of wildcards in certificates (TLS ONLY).
     */
    public Boolean getAllowWildcardCerts() {
        return allowWildcardCerts;
    }

    public TransportDetailEvent setAllowWildcardCerts(Boolean allowWildcardCerts) {
        this.allowWildcardCerts = allowWildcardCerts;
        return this;
    }

    /**
     * Interval between TCP keepalive probes.
     */
    public Duration getTcpKeepaliveIntervalTime() {
        return tcpKeepaliveIntervalTime;
    }

    public TransportDetailEvent setTcpKeepaliveIntervalTime(Duration tcpKeepaliveIntervalTime) {
        this.tcpKeepaliveIntervalTime = tcpKeepaliveIntervalTime;
        return this;
    }

    public Integer getAsyncOperations() {
        return asyncOperations;
    }

    public TransportDetailEvent setAsyncOperations(Integer asyncOperations) {
        this.asyncOperations = asyncOperations;
        return this;
    }

    /**
     * External IP address to use in RTP handling.
     */
    public String getExternalMediaAddress() {
        return externalMediaAddress;
    }

    public TransportDetailEvent setExternalMediaAddress(String externalMediaAddress) {
        this.externalMediaAddress = externalMediaAddress;
        return this;
    }

    /**
     * Method of SSL transport (TLS ONLY, not WSS).
     */
    public String getMethod() {
        return method;
    }

    public TransportDetailEvent setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * External address for SIP signalling.
     */
    public String getExternalSignalingAddress() {
        return externalSignalingAddress;
    }

    public TransportDetailEvent setExternalSignalingAddress(String externalSignalingAddress) {
        this.externalSignalingAddress = externalSignalingAddress;
        return this;
    }

    /**
     * Require client certificate (TLS ONLY, not WSS).
     */
    public Boolean getRequireClientCert() {
        return requireClientCert;
    }

    public TransportDetailEvent setRequireClientCert(Boolean requireClientCert) {
        this.requireClientCert = requireClientCert;
        return this;
    }

    /**
     * Idle time before the first TCP keepalive probe is sent.
     */
    public Duration getTcpKeepaliveIdleTime() {
        return tcpKeepaliveIdleTime;
    }

    public TransportDetailEvent setTcpKeepaliveIdleTime(Duration tcpKeepaliveIdleTime) {
        this.tcpKeepaliveIdleTime = tcpKeepaliveIdleTime;
        return this;
    }

    /**
     * Enable TOS for the signalling sent over this transport.
     */
    public Integer getTos() {
        return tos;
    }

    public TransportDetailEvent setTos(Integer tos) {
        this.tos = tos;
        return this;
    }

    /**
     * Path to directory containing a list of certificates to read (TLS ONLY, not WSS).
     */
    public String getCaListPath() {
        return caListPath;
    }

    public TransportDetailEvent setCaListPath(String caListPath) {
        this.caListPath = caListPath;
        return this;
    }

    /**
     * Preferred cryptography cipher names (TLS ONLY, not WSS).
     */
    public String getCipher() {
        return cipher;
    }

    public TransportDetailEvent setCipher(String cipher) {
        this.cipher = cipher;
        return this;
    }

    /**
     * Certificate file for endpoint (TLS ONLY, not WSS).
     */
    public String getCertFile() {
        return certFile;
    }

    public TransportDetailEvent setCertFile(String certFile) {
        this.certFile = certFile;
        return this;
    }

    /**
     * External port for SIP signalling.
     */
    public Integer getExternalSignalingPort() {
        return externalSignalingPort;
    }

    public TransportDetailEvent setExternalSignalingPort(Integer externalSignalingPort) {
        this.externalSignalingPort = externalSignalingPort;
        return this;
    }

    /**
     * Password required for transport.
     */
    public String getPassword() {
        return password;
    }

    public TransportDetailEvent setPassword(String password) {
        this.password = password;
        return this;
    }

    /**
     * Allow this transport to be reloaded.
     */
    public Boolean getAllowReload() {
        return allowReload;
    }

    public TransportDetailEvent setAllowReload(Boolean allowReload) {
        this.allowReload = allowReload;
        return this;
    }

    /**
     * Require verification of client certificate (TLS ONLY, not WSS).
     */
    public Boolean getVerifyClient() {
        return verifyClient;
    }

    public TransportDetailEvent setVerifyClient(Boolean verifyClient) {
        this.verifyClient = verifyClient;
        return this;
    }

    /**
     * Maximum number of TCP keepalive probes.
     */
    public Integer getTcpKeepaliveProbeCount() {
        return tcpKeepaliveProbeCount;
    }

    public TransportDetailEvent setTcpKeepaliveProbeCount(Integer tcpKeepaliveProbeCount) {
        this.tcpKeepaliveProbeCount = tcpKeepaliveProbeCount;
        return this;
    }

    /**
     * Private key file (TLS ONLY, not WSS).
     */
    public String getPrivateKeyFile() {
        return privateKeyFile;
    }

    public TransportDetailEvent setPrivateKeyFile(String privateKeyFile) {
        this.privateKeyFile = privateKeyFile;
        return this;
    }

    /**
     * File containing a list of certificates to read (TLS ONLY, not WSS).
     */
    public String getCaListFile() {
        return caListFile;
    }

    public TransportDetailEvent setCaListFile(String caListFile) {
        this.caListFile = caListFile;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public String getEndpointName() {
        return endpointName;
    }

    public TransportDetailEvent setEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
}
