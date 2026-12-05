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
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelMapCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelMapEvent;
import org.asteriskjava.core.annotation.Since;

/**
 * List all channels connected to the specified channel.
 * <p>
 * List all channels currently connected to the specified channel. This can be any channel, including Local channels,
 * and Local channels will be followed through to their other half.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/CoreShowChannelMap/">CoreShowChannelMap</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/CoreShowChannelMap/">CoreShowChannelMap</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/CoreShowChannelMap/">CoreShowChannelMap</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/CoreShowChannelMap/">CoreShowChannelMap</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.4.0", "22.0.0", "23.0.0", "24.0.0"})
@ExpectedResponse(EventListActionResponse.class)
@GeneratedEvents({
        @GeneratedEvents.Event(name = "CoreShowChannelMap", value = CoreShowChannelMapEvent.class),
        @GeneratedEvents.Event(name = "CoreShowChannelMapComplete", value = CoreShowChannelMapCompleteEvent.class, complete = true)
})
public class CoreShowChannelMapAction extends AbstractManagerAction {
    private String channel;

    @Override
    public String getAction() {
        return "CoreShowChannelMap";
    }

    @Override
    public CoreShowChannelMapAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * The channel to get the mapping for.
     */
    public CoreShowChannelMapAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }
}
