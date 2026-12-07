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
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

import java.util.Map;

/**
 * Raised when two halves of a Local Channel form a bridge.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/LocalBridge/">LocalBridge</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/LocalBridge/">LocalBridge</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/LocalBridge/">LocalBridge</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/LocalBridge/">LocalBridge</a></li>
 * </ul>
 *
 * @author Jean-Yves Lebleu
 * @author Piotr Olaszewski
 * @author Alexander Polakov
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class LocalBridgeEvent extends ManagerEvent {
    private @Nullable String localOneChannel;
    private @Nullable ChannelState localOneChannelState;
    @AsteriskName("LocalOneChannelStateDesc")
    private @Nullable String localOneChannelStateDescription;
    @AsteriskName("LocalOneCallerIDNum")
    private @Nullable String localOneCallerIdNum;
    @AsteriskName("LocalOneCallerIDName")
    private @Nullable String localOneCallerIdName;
    private @Nullable String localOneConnectedLineNum;
    private @Nullable String localOneConnectedLineName;
    private @Nullable String localOneLanguage;
    private @Nullable String localOneAccountCode;
    private @Nullable String localOneContext;
    @AsteriskName("LocalOneExten")
    private @Nullable String localOneExtension;
    private @Nullable Integer localOnePriority;
    @AsteriskName("LocalOneUniqueid")
    private @Nullable String localOneUniqueId;
    @AsteriskName("LocalOneLinkedid")
    private @Nullable String localOneLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalOneTenantid")
    private @Nullable String localOneTenantId;
    @AsteriskName("LocalOneChanVariable")
    private @Nullable Map<String, String> localOneChannelVariables;
    private @Nullable String localTwoChannel;
    private @Nullable ChannelState localTwoChannelState;
    @AsteriskName("LocalTwoChannelStateDesc")
    private @Nullable String localTwoChannelStateDescription;
    @AsteriskName("LocalTwoCallerIDNum")
    private @Nullable String localTwoCallerIdNum;
    @AsteriskName("LocalTwoCallerIDName")
    private @Nullable String localTwoCallerIdName;
    private @Nullable String localTwoConnectedLineNum;
    private @Nullable String localTwoConnectedLineName;
    private @Nullable String localTwoLanguage;
    private @Nullable String localTwoAccountCode;
    private @Nullable String localTwoContext;
    @AsteriskName("LocalTwoExten")
    private @Nullable String localTwoExtension;
    private @Nullable Integer localTwoPriority;
    @AsteriskName("LocalTwoUniqueid")
    private @Nullable String localTwoUniqueId;
    @AsteriskName("LocalTwoLinkedid")
    private @Nullable String localTwoLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalTwoTenantid")
    private @Nullable String localTwoTenantId;
    @AsteriskName("LocalTwoChanVariable")
    private @Nullable Map<String, String> localTwoChannelVariables;
    private @Nullable String context;
    @AsteriskName("Exten")
    private @Nullable String extension;
    private @Nullable Boolean localOptimization;

    /**
     * Name of the first local channel (;1).
     */
    public @Nullable String getLocalOneChannel() {
        return localOneChannel;
    }

    public LocalBridgeEvent setLocalOneChannel(@Nullable String localOneChannel) {
        this.localOneChannel = localOneChannel;
        return this;
    }

    /**
     * State of the first local channel (;1).
     */
    public @Nullable ChannelState getLocalOneChannelState() {
        return localOneChannelState;
    }

    public LocalBridgeEvent setLocalOneChannelState(@Nullable ChannelState localOneChannelState) {
        this.localOneChannelState = localOneChannelState;
        return this;
    }

    /**
     * State of the first local channel (;1) as text, e.g. {@code Up}.
     */
    public @Nullable String getLocalOneChannelStateDescription() {
        return localOneChannelStateDescription;
    }

    public LocalBridgeEvent setLocalOneChannelStateDescription(@Nullable String localOneChannelStateDescription) {
        this.localOneChannelStateDescription = localOneChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneCallerIdNum() {
        return localOneCallerIdNum;
    }

    public LocalBridgeEvent setLocalOneCallerIdNum(@Nullable String localOneCallerIdNum) {
        this.localOneCallerIdNum = localOneCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneCallerIdName() {
        return localOneCallerIdName;
    }

    public LocalBridgeEvent setLocalOneCallerIdName(@Nullable String localOneCallerIdName) {
        this.localOneCallerIdName = localOneCallerIdName;
        return this;
    }

    /**
     * Connected line number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneConnectedLineNum() {
        return localOneConnectedLineNum;
    }

    public LocalBridgeEvent setLocalOneConnectedLineNum(@Nullable String localOneConnectedLineNum) {
        this.localOneConnectedLineNum = localOneConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneConnectedLineName() {
        return localOneConnectedLineName;
    }

    public LocalBridgeEvent setLocalOneConnectedLineName(@Nullable String localOneConnectedLineName) {
        this.localOneConnectedLineName = localOneConnectedLineName;
        return this;
    }

    /**
     * Language of the first local channel (;1).
     */
    public @Nullable String getLocalOneLanguage() {
        return localOneLanguage;
    }

    public LocalBridgeEvent setLocalOneLanguage(@Nullable String localOneLanguage) {
        this.localOneLanguage = localOneLanguage;
        return this;
    }

    /**
     * Account code of the first local channel (;1).
     */
    public @Nullable String getLocalOneAccountCode() {
        return localOneAccountCode;
    }

    public LocalBridgeEvent setLocalOneAccountCode(@Nullable String localOneAccountCode) {
        this.localOneAccountCode = localOneAccountCode;
        return this;
    }

    /**
     * Dialplan context of the first local channel (;1).
     */
    public @Nullable String getLocalOneContext() {
        return localOneContext;
    }

    public LocalBridgeEvent setLocalOneContext(@Nullable String localOneContext) {
        this.localOneContext = localOneContext;
        return this;
    }

    /**
     * Dialplan extension of the first local channel (;1).
     */
    public @Nullable String getLocalOneExtension() {
        return localOneExtension;
    }

    public LocalBridgeEvent setLocalOneExtension(@Nullable String localOneExtension) {
        this.localOneExtension = localOneExtension;
        return this;
    }

    /**
     * Dialplan priority of the first local channel (;1).
     */
    public @Nullable Integer getLocalOnePriority() {
        return localOnePriority;
    }

    public LocalBridgeEvent setLocalOnePriority(@Nullable Integer localOnePriority) {
        this.localOnePriority = localOnePriority;
        return this;
    }

    /**
     * Unique id of the first local channel (;1).
     */
    public @Nullable String getLocalOneUniqueId() {
        return localOneUniqueId;
    }

    public LocalBridgeEvent setLocalOneUniqueId(@Nullable String localOneUniqueId) {
        this.localOneUniqueId = localOneUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the first local channel (;1).
     */
    public @Nullable String getLocalOneLinkedId() {
        return localOneLinkedId;
    }

    public LocalBridgeEvent setLocalOneLinkedId(@Nullable String localOneLinkedId) {
        this.localOneLinkedId = localOneLinkedId;
        return this;
    }

    /**
     * Tenant id of the first local channel (;1), present when set.
     */
    public @Nullable String getLocalOneTenantId() {
        return localOneTenantId;
    }

    public LocalBridgeEvent setLocalOneTenantId(@Nullable String localOneTenantId) {
        this.localOneTenantId = localOneTenantId;
        return this;
    }

    /**
     * Variables of the first local channel (;1) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getLocalOneChannelVariables() {
        return localOneChannelVariables;
    }

    public LocalBridgeEvent setLocalOneChannelVariables(@Nullable Map<String, String> localOneChannelVariables) {
        this.localOneChannelVariables = localOneChannelVariables;
        return this;
    }

    /**
     * Name of the second local channel (;2).
     */
    public @Nullable String getLocalTwoChannel() {
        return localTwoChannel;
    }

    public LocalBridgeEvent setLocalTwoChannel(@Nullable String localTwoChannel) {
        this.localTwoChannel = localTwoChannel;
        return this;
    }

    /**
     * State of the second local channel (;2).
     */
    public @Nullable ChannelState getLocalTwoChannelState() {
        return localTwoChannelState;
    }

    public LocalBridgeEvent setLocalTwoChannelState(@Nullable ChannelState localTwoChannelState) {
        this.localTwoChannelState = localTwoChannelState;
        return this;
    }

    /**
     * State of the second local channel (;2) as text, e.g. {@code Up}.
     */
    public @Nullable String getLocalTwoChannelStateDescription() {
        return localTwoChannelStateDescription;
    }

    public LocalBridgeEvent setLocalTwoChannelStateDescription(@Nullable String localTwoChannelStateDescription) {
        this.localTwoChannelStateDescription = localTwoChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoCallerIdNum() {
        return localTwoCallerIdNum;
    }

    public LocalBridgeEvent setLocalTwoCallerIdNum(@Nullable String localTwoCallerIdNum) {
        this.localTwoCallerIdNum = localTwoCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoCallerIdName() {
        return localTwoCallerIdName;
    }

    public LocalBridgeEvent setLocalTwoCallerIdName(@Nullable String localTwoCallerIdName) {
        this.localTwoCallerIdName = localTwoCallerIdName;
        return this;
    }

    /**
     * Connected line number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoConnectedLineNum() {
        return localTwoConnectedLineNum;
    }

    public LocalBridgeEvent setLocalTwoConnectedLineNum(@Nullable String localTwoConnectedLineNum) {
        this.localTwoConnectedLineNum = localTwoConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoConnectedLineName() {
        return localTwoConnectedLineName;
    }

    public LocalBridgeEvent setLocalTwoConnectedLineName(@Nullable String localTwoConnectedLineName) {
        this.localTwoConnectedLineName = localTwoConnectedLineName;
        return this;
    }

    /**
     * Language of the second local channel (;2).
     */
    public @Nullable String getLocalTwoLanguage() {
        return localTwoLanguage;
    }

    public LocalBridgeEvent setLocalTwoLanguage(@Nullable String localTwoLanguage) {
        this.localTwoLanguage = localTwoLanguage;
        return this;
    }

    /**
     * Account code of the second local channel (;2).
     */
    public @Nullable String getLocalTwoAccountCode() {
        return localTwoAccountCode;
    }

    public LocalBridgeEvent setLocalTwoAccountCode(@Nullable String localTwoAccountCode) {
        this.localTwoAccountCode = localTwoAccountCode;
        return this;
    }

    /**
     * Dialplan context of the second local channel (;2).
     */
    public @Nullable String getLocalTwoContext() {
        return localTwoContext;
    }

    public LocalBridgeEvent setLocalTwoContext(@Nullable String localTwoContext) {
        this.localTwoContext = localTwoContext;
        return this;
    }

    /**
     * Dialplan extension of the second local channel (;2).
     */
    public @Nullable String getLocalTwoExtension() {
        return localTwoExtension;
    }

    public LocalBridgeEvent setLocalTwoExtension(@Nullable String localTwoExtension) {
        this.localTwoExtension = localTwoExtension;
        return this;
    }

    /**
     * Dialplan priority of the second local channel (;2).
     */
    public @Nullable Integer getLocalTwoPriority() {
        return localTwoPriority;
    }

    public LocalBridgeEvent setLocalTwoPriority(@Nullable Integer localTwoPriority) {
        this.localTwoPriority = localTwoPriority;
        return this;
    }

    /**
     * Unique id of the second local channel (;2).
     */
    public @Nullable String getLocalTwoUniqueId() {
        return localTwoUniqueId;
    }

    public LocalBridgeEvent setLocalTwoUniqueId(@Nullable String localTwoUniqueId) {
        this.localTwoUniqueId = localTwoUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the second local channel (;2).
     */
    public @Nullable String getLocalTwoLinkedId() {
        return localTwoLinkedId;
    }

    public LocalBridgeEvent setLocalTwoLinkedId(@Nullable String localTwoLinkedId) {
        this.localTwoLinkedId = localTwoLinkedId;
        return this;
    }

    /**
     * Tenant id of the second local channel (;2), present when set.
     */
    public @Nullable String getLocalTwoTenantId() {
        return localTwoTenantId;
    }

    public LocalBridgeEvent setLocalTwoTenantId(@Nullable String localTwoTenantId) {
        this.localTwoTenantId = localTwoTenantId;
        return this;
    }

    /**
     * Variables of the second local channel (;2) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getLocalTwoChannelVariables() {
        return localTwoChannelVariables;
    }

    public LocalBridgeEvent setLocalTwoChannelVariables(@Nullable Map<String, String> localTwoChannelVariables) {
        this.localTwoChannelVariables = localTwoChannelVariables;
        return this;
    }

    /**
     * The context in the dialplan that Channel2 starts in.
     */
    public @Nullable String getContext() {
        return context;
    }

    public LocalBridgeEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    /**
     * The extension in the dialplan that Channel2 starts in.
     */
    public @Nullable String getExtension() {
        return extension;
    }

    public LocalBridgeEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable Boolean getLocalOptimization() {
        return localOptimization;
    }

    public LocalBridgeEvent setLocalOptimization(@Nullable Boolean localOptimization) {
        this.localOptimization = localOptimization;
        return this;
    }
}
