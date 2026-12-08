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

import org.jspecify.annotations.Nullable;

/**
 * Raised when an Asterisk service sends an authentication challenge to a request.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ChallengeSent/">ChallengeSent</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ChallengeSent/">ChallengeSent</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ChallengeSent/">ChallengeSent</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ChallengeSent/">ChallengeSent</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author kantv
 * @since 1.0.0
 */
public class ChallengeSentEvent extends AbstractSecurityEvent {
    private @Nullable String challenge;

    /**
     * The challenge that was sent.
     */
    public @Nullable String getChallenge() {
        return challenge;
    }

    public ChallengeSentEvent setChallenge(@Nullable String challenge) {
        this.challenge = challenge;
        return this;
    }
}
