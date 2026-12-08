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

import org.asteriskjava.ami.action.api.StatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.AbstractChannelEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

/**
 * Event {@code Status}, sent in response to {@link StatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @author Alexander Polakov
 * @since 4.0.0
 */
public class StatusEvent extends AbstractChannelEvent {
    private @Nullable String type;
    @AsteriskName("DNID")
    private @Nullable String dnid;
    private @Nullable String effectiveConnectedLineNum;
    private @Nullable String effectiveConnectedLineName;
    private @Nullable Instant timeToHangup;
    @AsteriskName("BridgeID")
    private @Nullable String bridgeId;
    private @Nullable String application;
    private @Nullable String data;
    @AsteriskName("Nativeformats")
    private @Nullable String nativeFormats;
    @AsteriskName("Readformat")
    private @Nullable String readFormat;
    @AsteriskName("Readtrans")
    private @Nullable String readTranslation;
    @AsteriskName("Writeformat")
    private @Nullable String writeFormat;
    @AsteriskName("Writetrans")
    private @Nullable String writeTranslation;
    @AsteriskName("Callgroup")
    private @Nullable String callGroup;
    @AsteriskName("Pickupgroup")
    private @Nullable String pickupGroup;
    @AsteriskDuration
    private @Nullable Duration seconds;
    @AsteriskName("Variable")
    private @Nullable Map<String, String> variables;

    /**
     * Type of channel.
     */
    public @Nullable String getType() {
        return type;
    }

    public StatusEvent setType(@Nullable String type) {
        this.type = type;
        return this;
    }

    /**
     * Dialed number identifier.
     */
    public @Nullable String getDnid() {
        return dnid;
    }

    public StatusEvent setDnid(@Nullable String dnid) {
        this.dnid = dnid;
        return this;
    }

    public @Nullable String getEffectiveConnectedLineNum() {
        return effectiveConnectedLineNum;
    }

    public StatusEvent setEffectiveConnectedLineNum(@Nullable String effectiveConnectedLineNum) {
        this.effectiveConnectedLineNum = effectiveConnectedLineNum;
        return this;
    }

    public @Nullable String getEffectiveConnectedLineName() {
        return effectiveConnectedLineName;
    }

    public StatusEvent setEffectiveConnectedLineName(@Nullable String effectiveConnectedLineName) {
        this.effectiveConnectedLineName = effectiveConnectedLineName;
        return this;
    }

    /**
     * Absolute lifetime of the channel.
     */
    public @Nullable Instant getTimeToHangup() {
        return timeToHangup;
    }

    public StatusEvent setTimeToHangup(@Nullable Instant timeToHangup) {
        this.timeToHangup = timeToHangup;
        return this;
    }

    /**
     * Identifier of the bridge the channel is in, may be empty if not in one.
     */
    public @Nullable String getBridgeId() {
        return bridgeId;
    }

    public StatusEvent setBridgeId(@Nullable String bridgeId) {
        this.bridgeId = bridgeId;
        return this;
    }

    /**
     * Application currently executing on the channel.
     */
    public @Nullable String getApplication() {
        return application;
    }

    public StatusEvent setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    /**
     * Data given to the currently executing channel.
     */
    public @Nullable String getData() {
        return data;
    }

    public StatusEvent setData(@Nullable String data) {
        this.data = data;
        return this;
    }

    /**
     * Media formats the connected party is willing to send or receive.
     */
    public @Nullable String getNativeFormats() {
        return nativeFormats;
    }

    public StatusEvent setNativeFormats(@Nullable String nativeFormats) {
        this.nativeFormats = nativeFormats;
        return this;
    }

    /**
     * Media formats that frames from the channel are received in.
     */
    public @Nullable String getReadFormat() {
        return readFormat;
    }

    public StatusEvent setReadFormat(@Nullable String readFormat) {
        this.readFormat = readFormat;
        return this;
    }

    /**
     * Translation path for media received in native formats.
     */
    public @Nullable String getReadTranslation() {
        return readTranslation;
    }

    public StatusEvent setReadTranslation(@Nullable String readTranslation) {
        this.readTranslation = readTranslation;
        return this;
    }

    /**
     * Media formats that frames to the channel are accepted in.
     */
    public @Nullable String getWriteFormat() {
        return writeFormat;
    }

    public StatusEvent setWriteFormat(@Nullable String writeFormat) {
        this.writeFormat = writeFormat;
        return this;
    }

    /**
     * Translation path for media sent to the connected party.
     */
    public @Nullable String getWriteTranslation() {
        return writeTranslation;
    }

    public StatusEvent setWriteTranslation(@Nullable String writeTranslation) {
        this.writeTranslation = writeTranslation;
        return this;
    }

    /**
     * Configured call group on the channel.
     */
    public @Nullable String getCallGroup() {
        return callGroup;
    }

    public StatusEvent setCallGroup(@Nullable String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    /**
     * Configured pickup group on the channel.
     */
    public @Nullable String getPickupGroup() {
        return pickupGroup;
    }

    public StatusEvent setPickupGroup(@Nullable String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    /**
     * Number of seconds the channel has been active.
     */
    public @Nullable Duration getSeconds() {
        return seconds;
    }

    public StatusEvent setSeconds(@Nullable Duration seconds) {
        this.seconds = seconds;
        return this;
    }

    public @Nullable Map<String, String> getVariables() {
        return variables;
    }

    public StatusEvent setVariables(@Nullable Map<String, String> variables) {
        this.variables = variables;
        return this;
    }
}
