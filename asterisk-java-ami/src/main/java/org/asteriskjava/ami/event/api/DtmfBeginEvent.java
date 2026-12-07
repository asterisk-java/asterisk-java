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
 * Raised when a DTMF digit has started on a channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/DTMFBegin/">DTMFBegin</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/DTMFBegin/">DTMFBegin</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/DTMFBegin/">DTMFBegin</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/DTMFBegin/">DTMFBegin</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("DTMFBegin")
public class DtmfBeginEvent extends AbstractChannelEvent {
    private @Nullable String digit;
    private @Nullable DtmfDirection direction;

    /**
     * DTMF digit received or transmitted (0-9, A-E, # or *.
     */
    public @Nullable String getDigit() {
        return digit;
    }

    public DtmfBeginEvent setDigit(@Nullable String digit) {
        this.digit = digit;
        return this;
    }

    public @Nullable DtmfDirection getDirection() {
        return direction;
    }

    public DtmfBeginEvent setDirection(@Nullable DtmfDirection direction) {
        this.direction = direction;
        return this;
    }
}
