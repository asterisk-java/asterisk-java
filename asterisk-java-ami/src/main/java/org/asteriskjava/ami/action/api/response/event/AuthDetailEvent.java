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
import org.jspecify.annotations.Nullable;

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
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable String oauthSecret;
    private @Nullable String passwordDigest;
    private @Nullable String supportedAlgorithmsUas;
    private @Nullable String refreshToken;
    private @Nullable String username;
    private @Nullable String md5Cred;
    private @Nullable String realm;
    private @Nullable String authType;
    private @Nullable String password;
    private @Nullable String supportedAlgorithmsUac;
    @AsteriskDuration
    private @Nullable Duration nonceLifetime;
    @AsteriskName("OauthClientid")
    private @Nullable String oauthClientId;
    private @Nullable String endpointName;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public AuthDetailEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public AuthDetailEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * OAuth 2.0 application's secret.
     */
    public @Nullable String getOauthSecret() {
        return oauthSecret;
    }

    public AuthDetailEvent setOauthSecret(@Nullable String oauthSecret) {
        this.oauthSecret = oauthSecret;
        return this;
    }

    /**
     * One or more pre-computed hashes used for authentication.
     */
    public @Nullable String getPasswordDigest() {
        return passwordDigest;
    }

    public AuthDetailEvent setPasswordDigest(@Nullable String passwordDigest) {
        this.passwordDigest = passwordDigest;
        return this;
    }

    /**
     * Comma separated list of algorithms to support when this auth is used as a UAS.
     */
    public @Nullable String getSupportedAlgorithmsUas() {
        return supportedAlgorithmsUas;
    }

    public AuthDetailEvent setSupportedAlgorithmsUas(@Nullable String supportedAlgorithmsUas) {
        this.supportedAlgorithmsUas = supportedAlgorithmsUas;
        return this;
    }

    /**
     * OAuth 2.0 refresh token.
     */
    public @Nullable String getRefreshToken() {
        return refreshToken;
    }

    public AuthDetailEvent setRefreshToken(@Nullable String refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }

    /**
     * Username to use for account.
     */
    public @Nullable String getUsername() {
        return username;
    }

    public AuthDetailEvent setUsername(@Nullable String username) {
        this.username = username;
        return this;
    }

    /**
     * MD5 Hash used for authentication.
     */
    public @Nullable String getMd5Cred() {
        return md5Cred;
    }

    public AuthDetailEvent setMd5Cred(@Nullable String md5Cred) {
        this.md5Cred = md5Cred;
        return this;
    }

    /**
     * SIP realm for endpoint.
     */
    public @Nullable String getRealm() {
        return realm;
    }

    public AuthDetailEvent setRealm(@Nullable String realm) {
        this.realm = realm;
        return this;
    }

    /**
     * Authentication type.
     */
    public @Nullable String getAuthType() {
        return authType;
    }

    public AuthDetailEvent setAuthType(@Nullable String authType) {
        this.authType = authType;
        return this;
    }

    /**
     * Username to use for account.
     */
    public @Nullable String getPassword() {
        return password;
    }

    public AuthDetailEvent setPassword(@Nullable String password) {
        this.password = password;
        return this;
    }

    /**
     * Comma separated list of algorithms to support when this auth is used as a UAC.
     */
    public @Nullable String getSupportedAlgorithmsUac() {
        return supportedAlgorithmsUac;
    }

    public AuthDetailEvent setSupportedAlgorithmsUac(@Nullable String supportedAlgorithmsUac) {
        this.supportedAlgorithmsUac = supportedAlgorithmsUac;
        return this;
    }

    /**
     * Lifetime of a nonce associated with this authentication config.
     */
    public @Nullable Duration getNonceLifetime() {
        return nonceLifetime;
    }

    public AuthDetailEvent setNonceLifetime(@Nullable Duration nonceLifetime) {
        this.nonceLifetime = nonceLifetime;
        return this;
    }

    /**
     * OAuth 2.0 application's client id.
     */
    public @Nullable String getOauthClientId() {
        return oauthClientId;
    }

    public AuthDetailEvent setOauthClientId(@Nullable String oauthClientId) {
        this.oauthClientId = oauthClientId;
        return this;
    }

    /**
     * The name of the endpoint associated with this information.
     */
    public @Nullable String getEndpointName() {
        return endpointName;
    }

    public AuthDetailEvent setEndpointName(@Nullable String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
}
