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
 * Raised when a module has been loaded in Asterisk.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Load/">Load</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Load/">Load</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Load/">Load</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Load/">Load</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class LoadEvent extends ManagerEvent {
    private @Nullable String module;
    private @Nullable Status status;

    public enum Status {
        @AsteriskName("Success")
        SUCCESS,
        @AsteriskName("Decline")
        DECLINE,
        @AsteriskName("Failure")
        FAILURE,
        UNKNOWN,
    }

    /**
     * The name of the module that was loaded.
     */
    public @Nullable String getModule() {
        return module;
    }

    public LoadEvent setModule(@Nullable String module) {
        this.module = module;
        return this;
    }

    /**
     * The result of the load request.
     */
    public @Nullable Status getStatus() {
        return status;
    }

    public LoadEvent setStatus(@Nullable Status status) {
        this.status = status;
        return this;
    }
}
