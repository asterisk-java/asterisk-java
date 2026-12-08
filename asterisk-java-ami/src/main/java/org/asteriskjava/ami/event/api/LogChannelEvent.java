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
 * Raised when a logging channel is re-enabled after a reload operation.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/LogChannel/">LogChannel</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/LogChannel/">LogChannel</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/LogChannel/">LogChannel</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/LogChannel/">LogChannel</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class LogChannelEvent extends ManagerEvent {
    private String channel;
    private Boolean enabled;
    private String reason;

    /**
     * The name of the logging channel.
     */
    public String getChannel() {
        return channel;
    }

    public LogChannelEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public LogChannelEvent setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getReason() {
        return reason;
    }

    public LogChannelEvent setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
