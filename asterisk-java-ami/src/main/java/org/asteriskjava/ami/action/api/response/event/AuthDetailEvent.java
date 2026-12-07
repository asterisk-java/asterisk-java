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
import org.asteriskjava.ami.action.api.PjsipShowRegistrationsOutboundAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;

/**
 * Event {@code AuthDetail}, sent in response to {@link PjsipShowEndpointAction},
 * {@link PjsipShowRegistrationsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @author Steve Sether
 * @since 4.0.0
 */
public class AuthDetailEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    private String oauthSecret;
    private String passwordDigest;
    private String supportedAlgorithmsUas;
    private String refreshToken;
    private String username;
    private String md5Cred;
    private String realm;
    private String authType;
    private String password;
    private String supportedAlgorithmsUac;
    @AsteriskDuration
    private Duration nonceLifetime;
    @AsteriskName("OauthClientid")
    private String oauthClientId;
    private String endpointName;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public AuthDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public AuthDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * OAuth 2.0 application's secret.
     */
    public String getOauthSecret() {
        return oauthSecret;
    }

    public AuthDetailEvent setOauthSecret(String oauthSecret) {
        this.oauthSecret = oauthSecret;
        return this;
    }

    /**
     * One or more pre-computed hashes used for authentication.
     */
    public String getPasswordDigest() {
        return passwordDigest;
    }

    public AuthDetailEvent setPasswordDigest(String passwordDigest) {
        this.passwordDigest = passwordDigest;
        return this;
    }

    /**
     * Comma separated list of algorithms to support when this auth is used as a UAS.
     */
    public String getSupportedAlgorithmsUas() {
        return supportedAlgorithmsUas;
    }

    public AuthDetailEvent setSupportedAlgorithmsUas(String supportedAlgorithmsUas) {
        this.supportedAlgorithmsUas = supportedAlgorithmsUas;
        return this;
    }

    /**
     * OAuth 2.0 refresh token.
     */
    public String getRefreshToken() {
        return refreshToken;
    }

    public AuthDetailEvent setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }

    /**
     * Username to use for account.
     */
    public String getUsername() {
        return username;
    }

    public AuthDetailEvent setUsername(String username) {
        this.username = username;
        return this;
    }

    /**
     * MD5 Hash used for authentication.
     */
    public String getMd5Cred() {
        return md5Cred;
    }

    public AuthDetailEvent setMd5Cred(String md5Cred) {
        this.md5Cred = md5Cred;
        return this;
    }

    /**
     * SIP realm for endpoint.
     */
    public String getRealm() {
        return realm;
    }

    public AuthDetailEvent setRealm(String realm) {
        this.realm = realm;
        return this;
    }

    /**
     * Authentication type.
     */
    public String getAuthType() {
        return authType;
    }

    public AuthDetailEvent setAuthType(String authType) {
        this.authType = authType;
        return this;
    }

    /**
     * Username to use for account.
     */
    public String getPassword() {
        return password;
    }

    public AuthDetailEvent setPassword(String password) {
        this.password = password;
        return this;
    }

    /**
     * Comma separated list of algorithms to support when this auth is used as a UAC.
     */
    public String getSupportedAlgorithmsUac() {
        return supportedAlgorithmsUac;
    }

    public AuthDetailEvent setSupportedAlgorithmsUac(String supportedAlgorithmsUac) {
        this.supportedAlgorithmsUac = supportedAlgorithmsUac;
        return this;
    }

    /**
     * Lifetime of a nonce associated with this authentication config.
     */
    public Duration getNonceLifetime() {
        return nonceLifetime;
    }

    public AuthDetailEvent setNonceLifetime(Duration nonceLifetime) {
        this.nonceLifetime = nonceLifetime;
        return this;
    }

    /**
     * OAuth 2.0 application's client id.
     */
    public String getOauthClientId() {
        return oauthClientId;
    }

    public AuthDetailEvent setOauthClientId(String oauthClientId) {
        this.oauthClientId = oauthClientId;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public String getEndpointName() {
        return endpointName;
    }

    public AuthDetailEvent setEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
}
