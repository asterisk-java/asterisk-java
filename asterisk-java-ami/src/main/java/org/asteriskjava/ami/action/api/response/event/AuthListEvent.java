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

import org.asteriskjava.ami.action.api.PjsipShowAuthsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code AuthList}, sent in response to {@link PjsipShowAuthsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AuthListEvent extends ManagerEvent {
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

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public AuthListEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public AuthListEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * OAuth 2.0 application's secret.
     */
    public @Nullable String getOauthSecret() {
        return oauthSecret;
    }

    public AuthListEvent setOauthSecret(@Nullable String oauthSecret) {
        this.oauthSecret = oauthSecret;
        return this;
    }

    /**
     * One or more pre-computed hashes used for authentication.
     */
    public @Nullable String getPasswordDigest() {
        return passwordDigest;
    }

    public AuthListEvent setPasswordDigest(@Nullable String passwordDigest) {
        this.passwordDigest = passwordDigest;
        return this;
    }

    /**
     * Comma separated list of algorithms to support when this auth is used as a UAS.
     */
    public @Nullable String getSupportedAlgorithmsUas() {
        return supportedAlgorithmsUas;
    }

    public AuthListEvent setSupportedAlgorithmsUas(@Nullable String supportedAlgorithmsUas) {
        this.supportedAlgorithmsUas = supportedAlgorithmsUas;
        return this;
    }

    /**
     * OAuth 2.0 refresh token.
     */
    public @Nullable String getRefreshToken() {
        return refreshToken;
    }

    public AuthListEvent setRefreshToken(@Nullable String refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }

    /**
     * Username to use for account.
     */
    public @Nullable String getUsername() {
        return username;
    }

    public AuthListEvent setUsername(@Nullable String username) {
        this.username = username;
        return this;
    }

    /**
     * MD5 Hash used for authentication.
     */
    public @Nullable String getMd5Cred() {
        return md5Cred;
    }

    public AuthListEvent setMd5Cred(@Nullable String md5Cred) {
        this.md5Cred = md5Cred;
        return this;
    }

    /**
     * SIP realm for endpoint.
     */
    public @Nullable String getRealm() {
        return realm;
    }

    public AuthListEvent setRealm(@Nullable String realm) {
        this.realm = realm;
        return this;
    }

    /**
     * Authentication type.
     */
    public @Nullable String getAuthType() {
        return authType;
    }

    public AuthListEvent setAuthType(@Nullable String authType) {
        this.authType = authType;
        return this;
    }

    /**
     * Plain text password used for authentication.
     */
    public @Nullable String getPassword() {
        return password;
    }

    public AuthListEvent setPassword(@Nullable String password) {
        this.password = password;
        return this;
    }

    /**
     * Comma separated list of algorithms to support when this auth is used as a UAC.
     */
    public @Nullable String getSupportedAlgorithmsUac() {
        return supportedAlgorithmsUac;
    }

    public AuthListEvent setSupportedAlgorithmsUac(@Nullable String supportedAlgorithmsUac) {
        this.supportedAlgorithmsUac = supportedAlgorithmsUac;
        return this;
    }

    /**
     * Lifetime of a nonce associated with this authentication config.
     */
    public @Nullable Duration getNonceLifetime() {
        return nonceLifetime;
    }

    public AuthListEvent setNonceLifetime(@Nullable Duration nonceLifetime) {
        this.nonceLifetime = nonceLifetime;
        return this;
    }

    /**
     * OAuth 2.0 application's client id.
     */
    public @Nullable String getOauthClientId() {
        return oauthClientId;
    }

    public AuthListEvent setOauthClientId(@Nullable String oauthClientId) {
        this.oauthClientId = oauthClientId;
        return this;
    }
}
