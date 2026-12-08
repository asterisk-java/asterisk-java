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

/**
 * Raised when a DAHDI channel is created or an underlying technology is associated with a DAHDI channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/DAHDIChannel/">DAHDIChannel</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/DAHDIChannel/">DAHDIChannel</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/DAHDIChannel/">DAHDIChannel</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/DAHDIChannel/">DAHDIChannel</a></li>
 * </ul>
 *
 * @author Sebastian
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("DAHDIChannel")
public class DahdiChannelEvent extends AbstractChannelEvent {
    @AsteriskName("DAHDIGroup")
    private String dahdiGroup;
    @AsteriskName("DAHDISpan")
    private Integer dahdiSpan;
    @AsteriskName("DAHDIChannel")
    private String dahdiChannel;

    /**
     * The DAHDI logical group associated with this channel.
     */
    public String getDahdiGroup() {
        return dahdiGroup;
    }

    public DahdiChannelEvent setDahdiGroup(String dahdiGroup) {
        this.dahdiGroup = dahdiGroup;
        return this;
    }

    /**
     * The DAHDI span associated with this channel.
     */
    public Integer getDahdiSpan() {
        return dahdiSpan;
    }

    public DahdiChannelEvent setDahdiSpan(Integer dahdiSpan) {
        this.dahdiSpan = dahdiSpan;
        return this;
    }

    /**
     * The DAHDI channel associated with this channel.
     */
    public String getDahdiChannel() {
        return dahdiChannel;
    }

    public DahdiChannelEvent setDahdiChannel(String dahdiChannel) {
        this.dahdiChannel = dahdiChannel;
        return this;
    }
}
