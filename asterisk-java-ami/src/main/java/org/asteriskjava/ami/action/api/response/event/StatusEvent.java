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

import org.asteriskjava.ami.action.api.StatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDeserialize;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.databind.deserializer.AsteriskMapDeserializer;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

/**
 * Event {@code Status}, sent in response to {@link StatusAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class StatusEvent extends AbstractChannelResponseEvent {
    private String type;
    @AsteriskName("DNID")
    private String dnid;
    private String effectiveConnectedLineNum;
    private String effectiveConnectedLineName;
    private Instant timeToHangup;
    @AsteriskName("BridgeID")
    private String bridgeId;
    private String application;
    private String data;
    @AsteriskName("Nativeformats")
    private String nativeFormats;
    @AsteriskName("Readformat")
    private String readFormat;
    @AsteriskName("Readtrans")
    private String readTranslation;
    @AsteriskName("Writeformat")
    private String writeFormat;
    @AsteriskName("Writetrans")
    private String writeTranslation;
    @AsteriskName("Callgroup")
    private String callGroup;
    @AsteriskName("Pickupgroup")
    private String pickupGroup;
    @AsteriskDuration
    private Duration seconds;
    @AsteriskName("Variable")
    @AsteriskDeserialize(deserializer = AsteriskMapDeserializer.class)
    private Map<String, String> variables;

    /**
     * Type of channel.
     */
    public String getType() {
        return type;
    }

    public StatusEvent setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Dialed number identifier.
     */
    public String getDnid() {
        return dnid;
    }

    public StatusEvent setDnid(String dnid) {
        this.dnid = dnid;
        return this;
    }

    public String getEffectiveConnectedLineNum() {
        return effectiveConnectedLineNum;
    }

    public StatusEvent setEffectiveConnectedLineNum(String effectiveConnectedLineNum) {
        this.effectiveConnectedLineNum = effectiveConnectedLineNum;
        return this;
    }

    public String getEffectiveConnectedLineName() {
        return effectiveConnectedLineName;
    }

    public StatusEvent setEffectiveConnectedLineName(String effectiveConnectedLineName) {
        this.effectiveConnectedLineName = effectiveConnectedLineName;
        return this;
    }

    /**
     * Absolute lifetime of the channel.
     */
    public Instant getTimeToHangup() {
        return timeToHangup;
    }

    public StatusEvent setTimeToHangup(Instant timeToHangup) {
        this.timeToHangup = timeToHangup;
        return this;
    }

    /**
     * Identifier of the bridge the channel is in, may be empty if not in one.
     */
    public String getBridgeId() {
        return bridgeId;
    }

    public StatusEvent setBridgeId(String bridgeId) {
        this.bridgeId = bridgeId;
        return this;
    }

    /**
     * Application currently executing on the channel.
     */
    public String getApplication() {
        return application;
    }

    public StatusEvent setApplication(String application) {
        this.application = application;
        return this;
    }

    /**
     * Data given to the currently executing channel.
     */
    public String getData() {
        return data;
    }

    public StatusEvent setData(String data) {
        this.data = data;
        return this;
    }

    /**
     * Media formats the connected party is willing to send or receive.
     */
    public String getNativeFormats() {
        return nativeFormats;
    }

    public StatusEvent setNativeFormats(String nativeFormats) {
        this.nativeFormats = nativeFormats;
        return this;
    }

    /**
     * Media formats that frames from the channel are received in.
     */
    public String getReadFormat() {
        return readFormat;
    }

    public StatusEvent setReadFormat(String readFormat) {
        this.readFormat = readFormat;
        return this;
    }

    /**
     * Translation path for media received in native formats.
     */
    public String getReadTranslation() {
        return readTranslation;
    }

    public StatusEvent setReadTranslation(String readTranslation) {
        this.readTranslation = readTranslation;
        return this;
    }

    /**
     * Media formats that frames to the channel are accepted in.
     */
    public String getWriteFormat() {
        return writeFormat;
    }

    public StatusEvent setWriteFormat(String writeFormat) {
        this.writeFormat = writeFormat;
        return this;
    }

    /**
     * Translation path for media sent to the connected party.
     */
    public String getWriteTranslation() {
        return writeTranslation;
    }

    public StatusEvent setWriteTranslation(String writeTranslation) {
        this.writeTranslation = writeTranslation;
        return this;
    }

    /**
     * Configured call group on the channel.
     */
    public String getCallGroup() {
        return callGroup;
    }

    public StatusEvent setCallGroup(String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    /**
     * Configured pickup group on the channel.
     */
    public String getPickupGroup() {
        return pickupGroup;
    }

    public StatusEvent setPickupGroup(String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    /**
     * Number of seconds the channel has been active.
     */
    public Duration getSeconds() {
        return seconds;
    }

    public StatusEvent setSeconds(Duration seconds) {
        this.seconds = seconds;
        return this;
    }

    public Map<String, String> getVariables() {
        return variables;
    }

    public StatusEvent setVariables(Map<String, String> variables) {
        this.variables = variables;
        return this;
    }
}
