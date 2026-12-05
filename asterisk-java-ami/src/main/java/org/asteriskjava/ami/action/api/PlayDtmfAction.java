/*
 * Copyright 2004-2023 Asterisk Java contributors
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

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;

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
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class PlayDtmfAction extends AbstractManagerAction {
    private String channel;
    private String digit;
    @AsteriskDuration(MILLIS)
    private Duration duration;
    private Boolean receive;

    @Override
    public String getAction() {
        return "PlayDTMF";
    }

    @Override
    public PlayDtmfAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel name to send digit to.
     */
    public PlayDtmfAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getDigit() {
        return digit;
    }

    /**
     * The DTMF digit to play.
     */
    public PlayDtmfAction setDigit(String digit) {
        this.digit = digit;
        return this;
    }

    public Duration getDuration() {
        return duration;
    }

    /**
     * The duration, in milliseconds, of the digit to be played.
     */
    public PlayDtmfAction setDuration(Duration duration) {
        this.duration = duration;
        return this;
    }

    public Boolean getReceive() {
        return receive;
    }

    /**
     * Emulate receiving DTMF on this channel instead of sending it out.
     */
    public PlayDtmfAction setReceive(Boolean receive) {
        this.receive = receive;
        return this;
    }
}
