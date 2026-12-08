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

/**
 * Raised when a request provides an invalid password during an authentication attempt.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/InvalidPassword/">InvalidPassword</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/InvalidPassword/">InvalidPassword</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/InvalidPassword/">InvalidPassword</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/InvalidPassword/">InvalidPassword</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author kantv
 * @since 1.0.0
 */
public class InvalidPasswordEvent extends AbstractSecurityEvent {
    private String challenge;
    private String receivedChallenge;
    private String receivedHash;

    /**
     * The challenge that was sent.
     */
    public String getChallenge() {
        return challenge;
    }

    public InvalidPasswordEvent setChallenge(String challenge) {
        this.challenge = challenge;
        return this;
    }

    /**
     * The challenge that was received.
     */
    public String getReceivedChallenge() {
        return receivedChallenge;
    }

    public InvalidPasswordEvent setReceivedChallenge(String receivedChallenge) {
        this.receivedChallenge = receivedChallenge;
        return this;
    }

    /**
     * The hash that was received.
     */
    public String getReceivedHash() {
        return receivedHash;
    }

    public InvalidPasswordEvent setReceivedHash(String receivedHash) {
        this.receivedHash = receivedHash;
        return this;
    }
}
