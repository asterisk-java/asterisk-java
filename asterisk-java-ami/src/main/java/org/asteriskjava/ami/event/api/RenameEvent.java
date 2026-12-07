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
 * Raised when the name of a channel is changed.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Rename/">Rename</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Rename/">Rename</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Rename/">Rename</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Rename/">Rename</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @since 1.0.0
 */
public class RenameEvent extends ManagerEvent {
    private String channel;
    @AsteriskName("Newname")
    private String newName;
    @AsteriskName("Uniqueid")
    private String uniqueId;

    public String getChannel() {
        return channel;
    }

    public RenameEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getNewName() {
        return newName;
    }

    public RenameEvent setNewName(String newName) {
        this.newName = newName;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public RenameEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }
}
