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
 * Raised when a module has been unloaded in Asterisk.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Unload/">Unload</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Unload/">Unload</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Unload/">Unload</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Unload/">Unload</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class UnloadEvent extends ManagerEvent {
    private @Nullable String module;
    private @Nullable Status status;

    public enum Status {
        @AsteriskName("Success")
        SUCCESS,
        UNKNOWN,
    }

    /**
     * The name of the module that was unloaded.
     */
    public @Nullable String getModule() {
        return module;
    }

    public UnloadEvent setModule(@Nullable String module) {
        this.module = module;
        return this;
    }

    /**
     * The result of the unload request.
     */
    public @Nullable Status getStatus() {
        return status;
    }

    public UnloadEvent setStatus(@Nullable Status status) {
        this.status = status;
        return this;
    }
}
