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

import org.asteriskjava.ami.action.api.CoreStatusAction;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Corresponds to a {@link CoreStatusAction} and contains the current status summary of the Asterisk server.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class CoreStatusActionResponse extends ManagerActionResponse {
    private LocalDate coreStartupDate;
    private LocalTime coreStartupTime;
    private LocalDate coreReloadDate;
    private LocalTime coreReloadTime;
    private Integer coreCurrentCalls;

    public LocalDate getCoreStartupDate() {
        return coreStartupDate;
    }

    public CoreStatusActionResponse setCoreStartupDate(LocalDate coreStartupDate) {
        this.coreStartupDate = coreStartupDate;
        return this;
    }

    public LocalTime getCoreStartupTime() {
        return coreStartupTime;
    }

    public CoreStatusActionResponse setCoreStartupTime(LocalTime coreStartupTime) {
        this.coreStartupTime = coreStartupTime;
        return this;
    }

    public LocalDate getCoreReloadDate() {
        return coreReloadDate;
    }

    public CoreStatusActionResponse setCoreReloadDate(LocalDate coreReloadDate) {
        this.coreReloadDate = coreReloadDate;
        return this;
    }

    public LocalTime getCoreReloadTime() {
        return coreReloadTime;
    }

    public CoreStatusActionResponse setCoreReloadTime(LocalTime coreReloadTime) {
        this.coreReloadTime = coreReloadTime;
        return this;
    }

    public Integer getCoreCurrentCalls() {
        return coreCurrentCalls;
    }

    public CoreStatusActionResponse setCoreCurrentCalls(Integer coreCurrentCalls) {
        this.coreCurrentCalls = coreCurrentCalls;
        return this;
    }
}
