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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Raised when Asterisk is shutdown or restarted.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Shutdown/">Shutdown</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Shutdown/">Shutdown</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Shutdown/">Shutdown</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Shutdown/">Shutdown</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ShutdownEvent extends ManagerEvent {
    @AsteriskName("Shutdown")
    private ShutdownType shutdownType;
    private Boolean restart;

    public enum ShutdownType {
        @AsteriskName("Uncleanly")
        UNCLEANLY,
        @AsteriskName("Cleanly")
        CLEANLY,
        UNKNOWN,
    }

    /**
     * Whether the shutdown is proceeding cleanly (all channels were hungup successfully) or uncleanly (channels will be
     * terminated).
     */
    public ShutdownType getShutdownType() {
        return shutdownType;
    }

    public ShutdownEvent setShutdownType(ShutdownType shutdownType) {
        this.shutdownType = shutdownType;
        return this;
    }

    /**
     * Whether or not a restart will occur.
     */
    public Boolean getRestart() {
        return restart;
    }

    public ShutdownEvent setRestart(Boolean restart) {
        this.restart = restart;
        return this;
    }
}
