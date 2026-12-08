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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.SkinnyDevicesAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code DeviceEntry}, sent in response to {@link SkinnyDevicesAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class DeviceEntryEvent extends ManagerEvent {
    @AsteriskName("Channeltype")
    private @Nullable String channelType;
    private @Nullable String objectName;
    private @Nullable String channelObjectType;
    private @Nullable String deviceId;
    @AsteriskName("IPaddress")
    private @Nullable String ipAddress;
    private @Nullable String type;
    @AsteriskName("Devicestatus")
    private @Nullable String deviceStatus;
    private @Nullable Integer numberOfLines;

    public @Nullable String getChannelType() {
        return channelType;
    }

    public DeviceEntryEvent setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    public @Nullable String getObjectName() {
        return objectName;
    }

    public DeviceEntryEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    public @Nullable String getChannelObjectType() {
        return channelObjectType;
    }

    public DeviceEntryEvent setChannelObjectType(@Nullable String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public @Nullable String getDeviceId() {
        return deviceId;
    }

    public DeviceEntryEvent setDeviceId(@Nullable String deviceId) {
        this.deviceId = deviceId;
        return this;
    }

    public @Nullable String getIpAddress() {
        return ipAddress;
    }

    public DeviceEntryEvent setIpAddress(@Nullable String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public @Nullable String getType() {
        return type;
    }

    public DeviceEntryEvent setType(@Nullable String type) {
        this.type = type;
        return this;
    }

    public @Nullable String getDeviceStatus() {
        return deviceStatus;
    }

    public DeviceEntryEvent setDeviceStatus(@Nullable String deviceStatus) {
        this.deviceStatus = deviceStatus;
        return this;
    }

    public @Nullable Integer getNumberOfLines() {
        return numberOfLines;
    }

    public DeviceEntryEvent setNumberOfLines(@Nullable Integer numberOfLines) {
        this.numberOfLines = numberOfLines;
        return this;
    }
}
