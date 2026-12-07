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

import org.asteriskjava.core.HangupCause;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a soft hangup is requested with a specific cause code.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/SoftHangupRequest/">SoftHangupRequest</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/SoftHangupRequest/">SoftHangupRequest</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/SoftHangupRequest/">SoftHangupRequest</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/SoftHangupRequest/">SoftHangupRequest</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Michael Legart
 * @author Stefan Reuter
 * @since 1.0.0
 */
public class SoftHangupRequestEvent extends AbstractChannelEvent {
    private @Nullable HangupCause cause;

    /**
     * A numeric cause code for why the channel was hung up.
     */
    public @Nullable HangupCause getCause() {
        return cause;
    }

    public SoftHangupRequestEvent setCause(@Nullable HangupCause cause) {
        this.cause = cause;
        return this;
    }
}
