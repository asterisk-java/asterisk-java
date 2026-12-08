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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

import static java.time.temporal.ChronoUnit.MILLIS;

/**
 * Play DTMF signal on a specific channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PlayDTMF/">PlayDTMF</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PlayDTMF/">PlayDTMF</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PlayDTMF/">PlayDTMF</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PlayDTMF/">PlayDTMF</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Nathan Bruning
 * @author Robert Sutton
 * @since 1.0.0
 */
public class PlayDtmfAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable String digit;
    @AsteriskDuration(MILLIS)
    private @Nullable Duration duration;
    private @Nullable Boolean receive;

    @Override
    public String getAction() {
        return "PlayDTMF";
    }

    @Override
    public PlayDtmfAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel name to send digit to.
     */
    public PlayDtmfAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getDigit() {
        return digit;
    }

    /**
     * The DTMF digit to play.
     */
    public PlayDtmfAction setDigit(@Nullable String digit) {
        this.digit = digit;
        return this;
    }

    public @Nullable Duration getDuration() {
        return duration;
    }

    /**
     * The duration, in milliseconds, of the digit to be played.
     */
    public PlayDtmfAction setDuration(@Nullable Duration duration) {
        this.duration = duration;
        return this;
    }

    public @Nullable Boolean getReceive() {
        return receive;
    }

    /**
     * Emulate receiving DTMF on this channel instead of sending it out.
     */
    public PlayDtmfAction setReceive(@Nullable Boolean receive) {
        this.receive = receive;
        return this;
    }
}
