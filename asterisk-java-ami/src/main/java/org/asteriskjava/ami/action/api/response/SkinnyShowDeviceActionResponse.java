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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.SkinnyShowDeviceAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Corresponds to a {@link SkinnyShowDeviceAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SkinnyShowDeviceActionResponse extends ManagerActionResponse {
    @AsteriskName("Channeltype")
    private @Nullable String channelType;
    private @Nullable String objectName;
    private @Nullable String channelObjectType;
    private @Nullable String id;
    @AsteriskName("version")
    private @Nullable String version;
    @AsteriskName("Ipaddress")
    private @Nullable String ipAddress;
    private @Nullable Integer port;
    private @Nullable String deviceType;
    private @Nullable String codecs;
    private @Nullable String codecOrder;
    @AsteriskName("Devicestatus")
    private @Nullable String deviceStatus;
    private @Nullable Integer numberOfLines;
    @AsteriskName("Line")
    private @Nullable List<String> lines;
    private @Nullable Integer numberOfAddons;
    @AsteriskName("Addon")
    private @Nullable List<String> addons;
    @AsteriskName("NumberOfSpeeddials")
    private @Nullable Integer numberOfSpeedDials;
    @AsteriskName("Speeddial")
    private @Nullable List<String> speedDials;
    @AsteriskName("ServiceURLs")
    private @Nullable List<String> serviceUrls;

    public @Nullable String getChannelType() {
        return channelType;
    }

    public SkinnyShowDeviceActionResponse setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    public @Nullable String getObjectName() {
        return objectName;
    }

    public SkinnyShowDeviceActionResponse setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    public @Nullable String getChannelObjectType() {
        return channelObjectType;
    }

    public SkinnyShowDeviceActionResponse setChannelObjectType(@Nullable String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public @Nullable String getId() {
        return id;
    }

    public SkinnyShowDeviceActionResponse setId(@Nullable String id) {
        this.id = id;
        return this;
    }

    public @Nullable String getVersion() {
        return version;
    }

    public SkinnyShowDeviceActionResponse setVersion(@Nullable String version) {
        this.version = version;
        return this;
    }

    public @Nullable String getIpAddress() {
        return ipAddress;
    }

    public SkinnyShowDeviceActionResponse setIpAddress(@Nullable String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public @Nullable Integer getPort() {
        return port;
    }

    public SkinnyShowDeviceActionResponse setPort(@Nullable Integer port) {
        this.port = port;
        return this;
    }

    public @Nullable String getDeviceType() {
        return deviceType;
    }

    public SkinnyShowDeviceActionResponse setDeviceType(@Nullable String deviceType) {
        this.deviceType = deviceType;
        return this;
    }

    public @Nullable String getCodecs() {
        return codecs;
    }

    public SkinnyShowDeviceActionResponse setCodecs(@Nullable String codecs) {
        this.codecs = codecs;
        return this;
    }

    public @Nullable String getCodecOrder() {
        return codecOrder;
    }

    public SkinnyShowDeviceActionResponse setCodecOrder(@Nullable String codecOrder) {
        this.codecOrder = codecOrder;
        return this;
    }

    public @Nullable String getDeviceStatus() {
        return deviceStatus;
    }

    public SkinnyShowDeviceActionResponse setDeviceStatus(@Nullable String deviceStatus) {
        this.deviceStatus = deviceStatus;
        return this;
    }

    public @Nullable Integer getNumberOfLines() {
        return numberOfLines;
    }

    public SkinnyShowDeviceActionResponse setNumberOfLines(@Nullable Integer numberOfLines) {
        this.numberOfLines = numberOfLines;
        return this;
    }

    public @Nullable List<String> getLines() {
        return lines;
    }

    public SkinnyShowDeviceActionResponse setLines(@Nullable List<String> lines) {
        this.lines = lines;
        return this;
    }

    public @Nullable Integer getNumberOfAddons() {
        return numberOfAddons;
    }

    public SkinnyShowDeviceActionResponse setNumberOfAddons(@Nullable Integer numberOfAddons) {
        this.numberOfAddons = numberOfAddons;
        return this;
    }

    public @Nullable List<String> getAddons() {
        return addons;
    }

    public SkinnyShowDeviceActionResponse setAddons(@Nullable List<String> addons) {
        this.addons = addons;
        return this;
    }

    public @Nullable Integer getNumberOfSpeedDials() {
        return numberOfSpeedDials;
    }

    public SkinnyShowDeviceActionResponse setNumberOfSpeedDials(@Nullable Integer numberOfSpeedDials) {
        this.numberOfSpeedDials = numberOfSpeedDials;
        return this;
    }

    public @Nullable List<String> getSpeedDials() {
        return speedDials;
    }

    public SkinnyShowDeviceActionResponse setSpeedDials(@Nullable List<String> speedDials) {
        this.speedDials = speedDials;
        return this;
    }

    public @Nullable List<String> getServiceUrls() {
        return serviceUrls;
    }

    public SkinnyShowDeviceActionResponse setServiceUrls(@Nullable List<String> serviceUrls) {
        this.serviceUrls = serviceUrls;
        return this;
    }
}
