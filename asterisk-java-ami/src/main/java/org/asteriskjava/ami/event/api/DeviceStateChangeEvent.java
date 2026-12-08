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

import org.asteriskjava.ami.action.api.DeviceStateListAction;
import org.asteriskjava.core.DeviceState;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a device state changes.
 * <p>
 * This differs from the ExtensionStatus event because this event is raised for all device state changes, not only for
 * changes that affect dialplan hints.
 * <p>
 * Asterisk also sends it in the event list of {@link DeviceStateListAction}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/DeviceStateChange/">DeviceStateChange</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/DeviceStateChange/">DeviceStateChange</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/DeviceStateChange/">DeviceStateChange</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/DeviceStateChange/">DeviceStateChange</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author kantv
 * @since 1.0.0
 */
public class DeviceStateChangeEvent extends ManagerEvent {
    private @Nullable String device;
    private @Nullable DeviceState state;

    /**
     * The device whose state has changed.
     */
    public @Nullable String getDevice() {
        return device;
    }

    public DeviceStateChangeEvent setDevice(@Nullable String device) {
        this.device = device;
        return this;
    }

    /**
     * The new state of the device.
     */
    public @Nullable DeviceState getState() {
        return state;
    }

    public DeviceStateChangeEvent setState(@Nullable DeviceState state) {
        this.state = state;
        return this;
    }
}
