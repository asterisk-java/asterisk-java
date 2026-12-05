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
import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.event.ChannelHungupEvent;
import org.asteriskjava.ami.action.api.response.event.ChannelsHungupListCompleteEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * Hangup an incoming PJSIP channel with a SIP response code.
 * <p>
 * Hangs up an incoming PJSIP channel and returns the specified SIP response code in the final response to the caller.
 * <p>
 * With the channel given as {@code /regex/} Asterisk hangs up every matching channel and lists them as
 * {@link ChannelHungupEvent}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PJSIPHangup/">PJSIPHangup</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PJSIPHangup/">PJSIPHangup</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PJSIPHangup/">PJSIPHangup</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PJSIPHangup/">PJSIPHangup</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.6.0", "22.0.0", "23.0.0", "24.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "ChannelHungup", value = ChannelHungupEvent.class),
        @GeneratedEvents.Event(name = "ChannelsHungupListComplete", value = ChannelsHungupListCompleteEvent.class, complete = true)
})
public class PjsipHangupAction extends AbstractManagerAction {
    private String channel;
    private Integer cause;

    @Override
    public String getAction() {
        return "PJSIPHangup";
    }

    @Override
    public PjsipHangupAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * The exact channel name to be hungup, or to use a regular expression, set this parameter to: /regex/.
     */
    public PjsipHangupAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public Integer getCause() {
        return cause;
    }

    /**
     * May be one of...
     */
    public PjsipHangupAction setCause(Integer cause) {
        this.cause = cause;
        return this;
    }
}
