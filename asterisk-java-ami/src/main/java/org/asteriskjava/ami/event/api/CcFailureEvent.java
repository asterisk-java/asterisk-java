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
 * Event {{@literal @}code CCFailure}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - undocumented</li>
 *     <li>22 - undocumented</li>
 *     <li>23 - undocumented</li>
 *     <li>24 - undocumented</li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("CCFailure")
public class CcFailureEvent extends ManagerEvent {
    @AsteriskName("CoreID")
    private @Nullable Integer coreId;
    private @Nullable String caller;
    private @Nullable String reason;

    public @Nullable Integer getCoreId() {
        return coreId;
    }

    public CcFailureEvent setCoreId(@Nullable Integer coreId) {
        this.coreId = coreId;
        return this;
    }

    public @Nullable String getCaller() {
        return caller;
    }

    public CcFailureEvent setCaller(@Nullable String caller) {
        this.caller = caller;
        return this;
    }

    public @Nullable String getReason() {
        return reason;
    }

    public CcFailureEvent setReason(@Nullable String reason) {
        this.reason = reason;
        return this;
    }
}
