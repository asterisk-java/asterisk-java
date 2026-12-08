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

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a module has been reloaded in Asterisk.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Reload/">Reload</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Reload/">Reload</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Reload/">Reload</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Reload/">Reload</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ReloadEvent extends ManagerEvent {
    private @Nullable String module;
    private @Nullable Status status;

    public enum Status {
        @AsteriskName("0")
        SUCCESS,
        @AsteriskName("1")
        QUEUED,
        @AsteriskName("2")
        NOT_FOUND,
        @AsteriskName("3")
        ERROR,
        @AsteriskName("4")
        IN_PROGRESS,
        @AsteriskName("5")
        UNINITIALIZED,
        @AsteriskName("6")
        NOT_IMPLEMENTED,
        UNKNOWN,
    }

    /**
     * The name of the module that was reloaded, or All if all modules were reloaded.
     */
    public @Nullable String getModule() {
        return module;
    }

    public ReloadEvent setModule(@Nullable String module) {
        this.module = module;
        return this;
    }

    /**
     * The numeric status code denoting the success or failure of the reload request.
     */
    public @Nullable Status getStatus() {
        return status;
    }

    public ReloadEvent setStatus(@Nullable Status status) {
        this.status = status;
        return this;
    }
}
