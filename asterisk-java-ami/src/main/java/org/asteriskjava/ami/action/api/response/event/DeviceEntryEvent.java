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

/**
 * Event {@code DeviceEntry}, sent in response to {@link SkinnyDevicesAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class DeviceEntryEvent extends ManagerEvent {
    @AsteriskName("Channeltype")
    private String channelType;
    private String objectName;
    private String channelObjectType;
    private String deviceId;
    @AsteriskName("IPaddress")
    private String ipAddress;
    private String type;
    @AsteriskName("Devicestatus")
    private String deviceStatus;
    private Integer numberOfLines;

    public String getChannelType() {
        return channelType;
    }

    public DeviceEntryEvent setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }

    public String getObjectName() {
        return objectName;
    }

    public DeviceEntryEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    public String getChannelObjectType() {
        return channelObjectType;
    }

    public DeviceEntryEvent setChannelObjectType(String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public DeviceEntryEvent setDeviceId(String deviceId) {
        this.deviceId = deviceId;
        return this;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public DeviceEntryEvent setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public String getType() {
        return type;
    }

    public DeviceEntryEvent setType(String type) {
        this.type = type;
        return this;
    }

    public String getDeviceStatus() {
        return deviceStatus;
    }

    public DeviceEntryEvent setDeviceStatus(String deviceStatus) {
        this.deviceStatus = deviceStatus;
        return this;
    }

    public Integer getNumberOfLines() {
        return numberOfLines;
    }

    public DeviceEntryEvent setNumberOfLines(Integer numberOfLines) {
        this.numberOfLines = numberOfLines;
        return this;
    }
}
