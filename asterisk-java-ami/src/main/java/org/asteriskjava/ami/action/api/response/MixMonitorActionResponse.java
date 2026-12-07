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

import org.asteriskjava.ami.action.api.MixMonitorAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link MixMonitorAction}.
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @since 4.0.0
 */
public class MixMonitorActionResponse extends ManagerActionResponse {
    @AsteriskName("MixMonitorID")
    private @Nullable String mixMonitorId;

    /**
     * ID of the MixMonitor, present when the {@code i} option sets one.
     */
    public @Nullable String getMixMonitorId() {
        return mixMonitorId;
    }

    public MixMonitorActionResponse setMixMonitorId(@Nullable String mixMonitorId) {
        this.mixMonitorId = mixMonitorId;
        return this;
    }
}
