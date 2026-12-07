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

/**
 * Corresponds to a {@link CoreSettingsAction} and contains the current settings summary of the Asterisk server.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class CoreSettingsActionResponse extends ManagerActionResponse {
    private String amiVersion;
    private String asteriskVersion;
    private String systemName;
    private Integer coreMaxCalls;
    private Double coreMaxLoadAvg;
    private String coreRunUser;
    private String coreRunGroup;
    private Integer coreMaxFilehandles;
    private Boolean coreRealtimeEnabled;
    private Boolean coreCdrEnabled;
    private Boolean coreHttpEnabled;

    public String getAmiVersion() {
        return amiVersion;
    }

    public CoreSettingsActionResponse setAmiVersion(String amiVersion) {
        this.amiVersion = amiVersion;
        return this;
    }

    public String getAsteriskVersion() {
        return asteriskVersion;
    }

    public CoreSettingsActionResponse setAsteriskVersion(String asteriskVersion) {
        this.asteriskVersion = asteriskVersion;
        return this;
    }

    public String getSystemName() {
        return systemName;
    }

    public CoreSettingsActionResponse setSystemName(String systemName) {
        this.systemName = systemName;
        return this;
    }

    public Integer getCoreMaxCalls() {
        return coreMaxCalls;
    }

    public CoreSettingsActionResponse setCoreMaxCalls(Integer coreMaxCalls) {
        this.coreMaxCalls = coreMaxCalls;
        return this;
    }

    public Double getCoreMaxLoadAvg() {
        return coreMaxLoadAvg;
    }

    public CoreSettingsActionResponse setCoreMaxLoadAvg(Double coreMaxLoadAvg) {
        this.coreMaxLoadAvg = coreMaxLoadAvg;
        return this;
    }

    public String getCoreRunUser() {
        return coreRunUser;
    }

    public CoreSettingsActionResponse setCoreRunUser(String coreRunUser) {
        this.coreRunUser = coreRunUser;
        return this;
    }

    public String getCoreRunGroup() {
        return coreRunGroup;
    }

    public CoreSettingsActionResponse setCoreRunGroup(String coreRunGroup) {
        this.coreRunGroup = coreRunGroup;
        return this;
    }

    public Integer getCoreMaxFilehandles() {
        return coreMaxFilehandles;
    }

    public CoreSettingsActionResponse setCoreMaxFilehandles(Integer coreMaxFilehandles) {
        this.coreMaxFilehandles = coreMaxFilehandles;
        return this;
    }

    public Boolean isCoreRealtimeEnabled() {
        return coreRealtimeEnabled;
    }

    public CoreSettingsActionResponse setCoreRealtimeEnabled(Boolean coreRealtimeEnabled) {
        this.coreRealtimeEnabled = coreRealtimeEnabled;
        return this;
    }

    public Boolean isCoreCdrEnabled() {
        return coreCdrEnabled;
    }

    public CoreSettingsActionResponse setCoreCdrEnabled(Boolean coreCdrEnabled) {
        this.coreCdrEnabled = coreCdrEnabled;
        return this;
    }

    public Boolean isCoreHttpEnabled() {
        return coreHttpEnabled;
    }

    public CoreSettingsActionResponse setCoreHttpEnabled(Boolean coreHttpEnabled) {
        this.coreHttpEnabled = coreHttpEnabled;
        return this;
    }
}
