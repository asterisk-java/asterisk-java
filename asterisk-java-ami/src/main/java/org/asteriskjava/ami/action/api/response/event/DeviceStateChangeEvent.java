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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.DeviceStateListAction;
import org.asteriskjava.core.DeviceState;

/**
 * Event {@code DeviceStateChange}, sent in response to {@link DeviceStateListAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class DeviceStateChangeEvent extends ResponseEvent {
    private String device;
    private DeviceState state;

    /**
     * The device whose state has changed.
     */
    public String getDevice() {
        return device;
    }

    public DeviceStateChangeEvent setDevice(String device) {
        this.device = device;
        return this;
    }

    /**
     * The new state of the device.
     */
    public DeviceState getState() {
        return state;
    }

    public DeviceStateChangeEvent setState(DeviceState state) {
        this.state = state;
        return this;
    }
}
