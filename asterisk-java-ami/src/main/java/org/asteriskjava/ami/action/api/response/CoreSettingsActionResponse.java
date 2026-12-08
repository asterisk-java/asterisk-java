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

import org.asteriskjava.ami.action.api.CoreSettingsAction;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link CoreSettingsAction} and contains the current settings summary of the Asterisk server.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class CoreSettingsActionResponse extends ManagerActionResponse {
    private @Nullable String amiVersion;
    private @Nullable String asteriskVersion;
    private @Nullable String systemName;
    private @Nullable Integer coreMaxCalls;
    private @Nullable Double coreMaxLoadAvg;
    private @Nullable String coreRunUser;
    private @Nullable String coreRunGroup;
    private @Nullable Integer coreMaxFilehandles;
    private @Nullable Boolean coreRealtimeEnabled;
    private @Nullable Boolean coreCdrEnabled;
    private @Nullable Boolean coreHttpEnabled;

    public @Nullable String getAmiVersion() {
        return amiVersion;
    }

    public CoreSettingsActionResponse setAmiVersion(@Nullable String amiVersion) {
        this.amiVersion = amiVersion;
        return this;
    }

    public @Nullable String getAsteriskVersion() {
        return asteriskVersion;
    }

    public CoreSettingsActionResponse setAsteriskVersion(@Nullable String asteriskVersion) {
        this.asteriskVersion = asteriskVersion;
        return this;
    }

    public @Nullable String getSystemName() {
        return systemName;
    }

    public CoreSettingsActionResponse setSystemName(@Nullable String systemName) {
        this.systemName = systemName;
        return this;
    }

    public @Nullable Integer getCoreMaxCalls() {
        return coreMaxCalls;
    }

    public CoreSettingsActionResponse setCoreMaxCalls(@Nullable Integer coreMaxCalls) {
        this.coreMaxCalls = coreMaxCalls;
        return this;
    }

    public @Nullable Double getCoreMaxLoadAvg() {
        return coreMaxLoadAvg;
    }

    public CoreSettingsActionResponse setCoreMaxLoadAvg(@Nullable Double coreMaxLoadAvg) {
        this.coreMaxLoadAvg = coreMaxLoadAvg;
        return this;
    }

    public @Nullable String getCoreRunUser() {
        return coreRunUser;
    }

    public CoreSettingsActionResponse setCoreRunUser(@Nullable String coreRunUser) {
        this.coreRunUser = coreRunUser;
        return this;
    }

    public @Nullable String getCoreRunGroup() {
        return coreRunGroup;
    }

    public CoreSettingsActionResponse setCoreRunGroup(@Nullable String coreRunGroup) {
        this.coreRunGroup = coreRunGroup;
        return this;
    }

    public @Nullable Integer getCoreMaxFilehandles() {
        return coreMaxFilehandles;
    }

    public CoreSettingsActionResponse setCoreMaxFilehandles(@Nullable Integer coreMaxFilehandles) {
        this.coreMaxFilehandles = coreMaxFilehandles;
        return this;
    }

    public @Nullable Boolean isCoreRealtimeEnabled() {
        return coreRealtimeEnabled;
    }

    public CoreSettingsActionResponse setCoreRealtimeEnabled(@Nullable Boolean coreRealtimeEnabled) {
        this.coreRealtimeEnabled = coreRealtimeEnabled;
        return this;
    }

    public @Nullable Boolean isCoreCdrEnabled() {
        return coreCdrEnabled;
    }

    public CoreSettingsActionResponse setCoreCdrEnabled(@Nullable Boolean coreCdrEnabled) {
        this.coreCdrEnabled = coreCdrEnabled;
        return this;
    }

    public @Nullable Boolean isCoreHttpEnabled() {
        return coreHttpEnabled;
    }

    public CoreSettingsActionResponse setCoreHttpEnabled(@Nullable Boolean coreHttpEnabled) {
        this.coreHttpEnabled = coreHttpEnabled;
        return this;
    }
}
