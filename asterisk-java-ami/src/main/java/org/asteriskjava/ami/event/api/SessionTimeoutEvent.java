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
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a SIP session times out.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/SessionTimeout/">SessionTimeout</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class SessionTimeoutEvent extends AbstractChannelEvent {
    private @Nullable Source source;

    public enum Source {
        @AsteriskName("RTPTimeout")
        RTP_TIMEOUT,
        @AsteriskName("SIPSessionTimer")
        SIP_SESSION_TIMER,
        UNKNOWN,
    }

    /**
     * The source of the session timeout.
     */
    public @Nullable Source getSource() {
        return source;
    }

    public SessionTimeoutEvent setSource(@Nullable Source source) {
        this.source = source;
        return this;
    }
}
