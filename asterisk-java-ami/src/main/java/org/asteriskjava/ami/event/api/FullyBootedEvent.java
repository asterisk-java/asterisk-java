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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Raised when all Asterisk initialization procedures have finished.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/FullyBooted/">FullyBooted</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/FullyBooted/">FullyBooted</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/FullyBooted/">FullyBooted</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/FullyBooted/">FullyBooted</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Sebastian Gutierrez
 * @since 1.0.0
 */
public class FullyBootedEvent extends ManagerEvent {
    private @Nullable String status;
    @AsteriskDuration
    private @Nullable Duration uptime;
    @AsteriskDuration
    private @Nullable Duration lastReload;

    /**
     * Informational message.
     */
    public @Nullable String getStatus() {
        return status;
    }

    public FullyBootedEvent setStatus(@Nullable String status) {
        this.status = status;
        return this;
    }

    /**
     * Seconds since start.
     */
    public @Nullable Duration getUptime() {
        return uptime;
    }

    public FullyBootedEvent setUptime(@Nullable Duration uptime) {
        this.uptime = uptime;
        return this;
    }

    /**
     * Seconds since last reload.
     */
    public @Nullable Duration getLastReload() {
        return lastReload;
    }

    public FullyBootedEvent setLastReload(@Nullable Duration lastReload) {
        this.lastReload = lastReload;
        return this;
    }
}
