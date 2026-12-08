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
import org.asteriskjava.core.HangupCause;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a channel is hung up.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Hangup/">Hangup</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Hangup/">Hangup</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Hangup/">Hangup</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Hangup/">Hangup</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class HangupEvent extends AbstractChannelEvent {
    private @Nullable HangupCause cause;
    @AsteriskName("Cause-txt")
    private @Nullable String causeText;
    @Since({"20.17.0", "22.7.0", "23.1.0", "24.0.0"})
    private @Nullable Integer techCause;

    /**
     * A numeric cause code for why the channel was hung up.
     */
    public @Nullable HangupCause getCause() {
        return cause;
    }

    public HangupEvent setCause(@Nullable HangupCause cause) {
        this.cause = cause;
        return this;
    }

    /**
     * A description of why the channel was hung up.
     */
    public @Nullable String getCauseText() {
        return causeText;
    }

    public HangupEvent setCauseText(@Nullable String causeText) {
        this.causeText = causeText;
        return this;
    }

    /**
     * A technology-specific off-nominal numeric cause code for why the channel was hung up.
     */
    public @Nullable Integer getTechCause() {
        return techCause;
    }

    public HangupEvent setTechCause(@Nullable Integer techCause) {
        this.techCause = techCause;
        return this;
    }
}
