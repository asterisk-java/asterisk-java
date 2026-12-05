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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.SkinnyShowDeviceAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

import java.util.List;

/**
 * Corresponds to a {@link SkinnyShowDeviceAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SkinnyShowDeviceActionResponse extends ManagerActionResponse {
    @AsteriskName("Channeltype")
    private String channelType;
    private String objectName;
    private String channelObjectType;
    private String id;
    @AsteriskName("version")
    private String version;
    @AsteriskName("Ipaddress")
    private String ipAddress;
    private Integer port;
    private String deviceType;
    private String codecs;
    private String codecOrder;
    @AsteriskName("Devicestatus")
    private String deviceStatus;
    private Integer numberOfLines;
    @AsteriskName("Line")
    private List<String> lines;
    private Integer numberOfAddons;
    @AsteriskName("Addon")
    private List<String> addons;
    @AsteriskName("NumberOfSpeeddials")
    private Integer numberOfSpeedDials;
    @AsteriskName("Speeddial")
    private List<String> speedDials;
    @AsteriskName("ServiceURLs")
    private List<String> serviceUrls;

    public String getChannelType() {
        return channelType;
    }

    public SkinnyShowDeviceActionResponse setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }

    public String getObjectName() {
        return objectName;
    }

    public SkinnyShowDeviceActionResponse setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    public String getChannelObjectType() {
        return channelObjectType;
    }

    public SkinnyShowDeviceActionResponse setChannelObjectType(String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public String getId() {
        return id;
    }

    public SkinnyShowDeviceActionResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public SkinnyShowDeviceActionResponse setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public SkinnyShowDeviceActionResponse setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public Integer getPort() {
        return port;
    }

    public SkinnyShowDeviceActionResponse setPort(Integer port) {
        this.port = port;
        return this;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public SkinnyShowDeviceActionResponse setDeviceType(String deviceType) {
        this.deviceType = deviceType;
        return this;
    }

    public String getCodecs() {
        return codecs;
    }

    public SkinnyShowDeviceActionResponse setCodecs(String codecs) {
        this.codecs = codecs;
        return this;
    }

    public String getCodecOrder() {
        return codecOrder;
    }

    public SkinnyShowDeviceActionResponse setCodecOrder(String codecOrder) {
        this.codecOrder = codecOrder;
        return this;
    }

    public String getDeviceStatus() {
        return deviceStatus;
    }

    public SkinnyShowDeviceActionResponse setDeviceStatus(String deviceStatus) {
        this.deviceStatus = deviceStatus;
        return this;
    }

    public Integer getNumberOfLines() {
        return numberOfLines;
    }

    public SkinnyShowDeviceActionResponse setNumberOfLines(Integer numberOfLines) {
        this.numberOfLines = numberOfLines;
        return this;
    }

    public List<String> getLines() {
        return lines;
    }

    public SkinnyShowDeviceActionResponse setLines(List<String> lines) {
        this.lines = lines;
        return this;
    }

    public Integer getNumberOfAddons() {
        return numberOfAddons;
    }

    public SkinnyShowDeviceActionResponse setNumberOfAddons(Integer numberOfAddons) {
        this.numberOfAddons = numberOfAddons;
        return this;
    }

    public List<String> getAddons() {
        return addons;
    }

    public SkinnyShowDeviceActionResponse setAddons(List<String> addons) {
        this.addons = addons;
        return this;
    }

    public Integer getNumberOfSpeedDials() {
        return numberOfSpeedDials;
    }

    public SkinnyShowDeviceActionResponse setNumberOfSpeedDials(Integer numberOfSpeedDials) {
        this.numberOfSpeedDials = numberOfSpeedDials;
        return this;
    }

    public List<String> getSpeedDials() {
        return speedDials;
    }

    public SkinnyShowDeviceActionResponse setSpeedDials(List<String> speedDials) {
        this.speedDials = speedDials;
        return this;
    }

    public List<String> getServiceUrls() {
        return serviceUrls;
    }

    public SkinnyShowDeviceActionResponse setServiceUrls(List<String> serviceUrls) {
        this.serviceUrls = serviceUrls;
        return this;
    }
}
