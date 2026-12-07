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
 * Raised when two halves of a Local Channel begin to optimize themselves out of the media path.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/LocalOptimizationBegin/">LocalOptimizationBegin</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/LocalOptimizationBegin/">LocalOptimizationBegin</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/LocalOptimizationBegin/">LocalOptimizationBegin</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/LocalOptimizationBegin/">LocalOptimizationBegin</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @author Robert Sutton
 * @since 1.0.0
 */
public class LocalOptimizationBeginEvent extends ManagerEvent {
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
    private @Nullable String sourceChannel;
    private @Nullable ChannelState sourceChannelState;
    @AsteriskName("SourceChannelStateDesc")
    private @Nullable String sourceChannelStateDescription;
    @AsteriskName("SourceCallerIDNum")
    private @Nullable String sourceCallerIdNum;
    @AsteriskName("SourceCallerIDName")
    private @Nullable String sourceCallerIdName;
    private @Nullable String sourceConnectedLineNum;
    private @Nullable String sourceConnectedLineName;
    private @Nullable String sourceLanguage;
    private @Nullable String sourceAccountCode;
    private @Nullable String sourceContext;
    @AsteriskName("SourceExten")
    private @Nullable String sourceExtension;
    private @Nullable Integer sourcePriority;
    @AsteriskName("SourceUniqueid")
    private @Nullable String sourceUniqueId;
    @AsteriskName("SourceLinkedid")
    private @Nullable String sourceLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SourceTenantid")
    private @Nullable String sourceTenantId;
    @AsteriskName("SourceChanVariable")
    private @Nullable Map<String, String> sourceChannelVariables;
    private @Nullable String destUniqueId;
    private @Nullable Integer id;

    /**
     * Name of the first local channel (;1).
     */
    public @Nullable String getLocalOneChannel() {
        return localOneChannel;
    }

    public LocalOptimizationBeginEvent setLocalOneChannel(@Nullable String localOneChannel) {
        this.localOneChannel = localOneChannel;
        return this;
    }

    /**
     * State of the first local channel (;1).
     */
    public @Nullable ChannelState getLocalOneChannelState() {
        return localOneChannelState;
    }

    public LocalOptimizationBeginEvent setLocalOneChannelState(@Nullable ChannelState localOneChannelState) {
        this.localOneChannelState = localOneChannelState;
        return this;
    }

    /**
     * State of the first local channel (;1) as text, e.g. {@code Up}.
     */
    public @Nullable String getLocalOneChannelStateDescription() {
        return localOneChannelStateDescription;
    }

    public LocalOptimizationBeginEvent setLocalOneChannelStateDescription(@Nullable String localOneChannelStateDescription) {
        this.localOneChannelStateDescription = localOneChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneCallerIdNum() {
        return localOneCallerIdNum;
    }

    public LocalOptimizationBeginEvent setLocalOneCallerIdNum(@Nullable String localOneCallerIdNum) {
        this.localOneCallerIdNum = localOneCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneCallerIdName() {
        return localOneCallerIdName;
    }

    public LocalOptimizationBeginEvent setLocalOneCallerIdName(@Nullable String localOneCallerIdName) {
        this.localOneCallerIdName = localOneCallerIdName;
        return this;
    }

    /**
     * Connected line number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneConnectedLineNum() {
        return localOneConnectedLineNum;
    }

    public LocalOptimizationBeginEvent setLocalOneConnectedLineNum(@Nullable String localOneConnectedLineNum) {
        this.localOneConnectedLineNum = localOneConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalOneConnectedLineName() {
        return localOneConnectedLineName;
    }

    public LocalOptimizationBeginEvent setLocalOneConnectedLineName(@Nullable String localOneConnectedLineName) {
        this.localOneConnectedLineName = localOneConnectedLineName;
        return this;
    }

    /**
     * Language of the first local channel (;1).
     */
    public @Nullable String getLocalOneLanguage() {
        return localOneLanguage;
    }

    public LocalOptimizationBeginEvent setLocalOneLanguage(@Nullable String localOneLanguage) {
        this.localOneLanguage = localOneLanguage;
        return this;
    }

    /**
     * Account code of the first local channel (;1).
     */
    public @Nullable String getLocalOneAccountCode() {
        return localOneAccountCode;
    }

    public LocalOptimizationBeginEvent setLocalOneAccountCode(@Nullable String localOneAccountCode) {
        this.localOneAccountCode = localOneAccountCode;
        return this;
    }

    /**
     * Dialplan context of the first local channel (;1).
     */
    public @Nullable String getLocalOneContext() {
        return localOneContext;
    }

    public LocalOptimizationBeginEvent setLocalOneContext(@Nullable String localOneContext) {
        this.localOneContext = localOneContext;
        return this;
    }

    /**
     * Dialplan extension of the first local channel (;1).
     */
    public @Nullable String getLocalOneExtension() {
        return localOneExtension;
    }

    public LocalOptimizationBeginEvent setLocalOneExtension(@Nullable String localOneExtension) {
        this.localOneExtension = localOneExtension;
        return this;
    }

    /**
     * Dialplan priority of the first local channel (;1).
     */
    public @Nullable Integer getLocalOnePriority() {
        return localOnePriority;
    }

    public LocalOptimizationBeginEvent setLocalOnePriority(@Nullable Integer localOnePriority) {
        this.localOnePriority = localOnePriority;
        return this;
    }

    /**
     * Unique id of the first local channel (;1).
     */
    public @Nullable String getLocalOneUniqueId() {
        return localOneUniqueId;
    }

    public LocalOptimizationBeginEvent setLocalOneUniqueId(@Nullable String localOneUniqueId) {
        this.localOneUniqueId = localOneUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the first local channel (;1).
     */
    public @Nullable String getLocalOneLinkedId() {
        return localOneLinkedId;
    }

    public LocalOptimizationBeginEvent setLocalOneLinkedId(@Nullable String localOneLinkedId) {
        this.localOneLinkedId = localOneLinkedId;
        return this;
    }

    /**
     * Tenant id of the first local channel (;1), present when set.
     */
    public @Nullable String getLocalOneTenantId() {
        return localOneTenantId;
    }

    public LocalOptimizationBeginEvent setLocalOneTenantId(@Nullable String localOneTenantId) {
        this.localOneTenantId = localOneTenantId;
        return this;
    }

    /**
     * Variables of the first local channel (;1) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getLocalOneChannelVariables() {
        return localOneChannelVariables;
    }

    public LocalOptimizationBeginEvent setLocalOneChannelVariables(@Nullable Map<String, String> localOneChannelVariables) {
        this.localOneChannelVariables = localOneChannelVariables;
        return this;
    }

    /**
     * Name of the second local channel (;2).
     */
    public @Nullable String getLocalTwoChannel() {
        return localTwoChannel;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannel(@Nullable String localTwoChannel) {
        this.localTwoChannel = localTwoChannel;
        return this;
    }

    /**
     * State of the second local channel (;2).
     */
    public @Nullable ChannelState getLocalTwoChannelState() {
        return localTwoChannelState;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannelState(@Nullable ChannelState localTwoChannelState) {
        this.localTwoChannelState = localTwoChannelState;
        return this;
    }

    /**
     * State of the second local channel (;2) as text, e.g. {@code Up}.
     */
    public @Nullable String getLocalTwoChannelStateDescription() {
        return localTwoChannelStateDescription;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannelStateDescription(@Nullable String localTwoChannelStateDescription) {
        this.localTwoChannelStateDescription = localTwoChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoCallerIdNum() {
        return localTwoCallerIdNum;
    }

    public LocalOptimizationBeginEvent setLocalTwoCallerIdNum(@Nullable String localTwoCallerIdNum) {
        this.localTwoCallerIdNum = localTwoCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoCallerIdName() {
        return localTwoCallerIdName;
    }

    public LocalOptimizationBeginEvent setLocalTwoCallerIdName(@Nullable String localTwoCallerIdName) {
        this.localTwoCallerIdName = localTwoCallerIdName;
        return this;
    }

    /**
     * Connected line number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoConnectedLineNum() {
        return localTwoConnectedLineNum;
    }

    public LocalOptimizationBeginEvent setLocalTwoConnectedLineNum(@Nullable String localTwoConnectedLineNum) {
        this.localTwoConnectedLineNum = localTwoConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public @Nullable String getLocalTwoConnectedLineName() {
        return localTwoConnectedLineName;
    }

    public LocalOptimizationBeginEvent setLocalTwoConnectedLineName(@Nullable String localTwoConnectedLineName) {
        this.localTwoConnectedLineName = localTwoConnectedLineName;
        return this;
    }

    /**
     * Language of the second local channel (;2).
     */
    public @Nullable String getLocalTwoLanguage() {
        return localTwoLanguage;
    }

    public LocalOptimizationBeginEvent setLocalTwoLanguage(@Nullable String localTwoLanguage) {
        this.localTwoLanguage = localTwoLanguage;
        return this;
    }

    /**
     * Account code of the second local channel (;2).
     */
    public @Nullable String getLocalTwoAccountCode() {
        return localTwoAccountCode;
    }

    public LocalOptimizationBeginEvent setLocalTwoAccountCode(@Nullable String localTwoAccountCode) {
        this.localTwoAccountCode = localTwoAccountCode;
        return this;
    }

    /**
     * Dialplan context of the second local channel (;2).
     */
    public @Nullable String getLocalTwoContext() {
        return localTwoContext;
    }

    public LocalOptimizationBeginEvent setLocalTwoContext(@Nullable String localTwoContext) {
        this.localTwoContext = localTwoContext;
        return this;
    }

    /**
     * Dialplan extension of the second local channel (;2).
     */
    public @Nullable String getLocalTwoExtension() {
        return localTwoExtension;
    }

    public LocalOptimizationBeginEvent setLocalTwoExtension(@Nullable String localTwoExtension) {
        this.localTwoExtension = localTwoExtension;
        return this;
    }

    /**
     * Dialplan priority of the second local channel (;2).
     */
    public @Nullable Integer getLocalTwoPriority() {
        return localTwoPriority;
    }

    public LocalOptimizationBeginEvent setLocalTwoPriority(@Nullable Integer localTwoPriority) {
        this.localTwoPriority = localTwoPriority;
        return this;
    }

    /**
     * Unique id of the second local channel (;2).
     */
    public @Nullable String getLocalTwoUniqueId() {
        return localTwoUniqueId;
    }

    public LocalOptimizationBeginEvent setLocalTwoUniqueId(@Nullable String localTwoUniqueId) {
        this.localTwoUniqueId = localTwoUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the second local channel (;2).
     */
    public @Nullable String getLocalTwoLinkedId() {
        return localTwoLinkedId;
    }

    public LocalOptimizationBeginEvent setLocalTwoLinkedId(@Nullable String localTwoLinkedId) {
        this.localTwoLinkedId = localTwoLinkedId;
        return this;
    }

    /**
     * Tenant id of the second local channel (;2), present when set.
     */
    public @Nullable String getLocalTwoTenantId() {
        return localTwoTenantId;
    }

    public LocalOptimizationBeginEvent setLocalTwoTenantId(@Nullable String localTwoTenantId) {
        this.localTwoTenantId = localTwoTenantId;
        return this;
    }

    /**
     * Variables of the second local channel (;2) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getLocalTwoChannelVariables() {
        return localTwoChannelVariables;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannelVariables(@Nullable Map<String, String> localTwoChannelVariables) {
        this.localTwoChannelVariables = localTwoChannelVariables;
        return this;
    }

    /**
     * Name of the channel that is optimized away.
     */
    public @Nullable String getSourceChannel() {
        return sourceChannel;
    }

    public LocalOptimizationBeginEvent setSourceChannel(@Nullable String sourceChannel) {
        this.sourceChannel = sourceChannel;
        return this;
    }

    /**
     * State of the channel that is optimized away.
     */
    public @Nullable ChannelState getSourceChannelState() {
        return sourceChannelState;
    }

    public LocalOptimizationBeginEvent setSourceChannelState(@Nullable ChannelState sourceChannelState) {
        this.sourceChannelState = sourceChannelState;
        return this;
    }

    /**
     * State of the channel that is optimized away as text, e.g. {@code Up}.
     */
    public @Nullable String getSourceChannelStateDescription() {
        return sourceChannelStateDescription;
    }

    public LocalOptimizationBeginEvent setSourceChannelStateDescription(@Nullable String sourceChannelStateDescription) {
        this.sourceChannelStateDescription = sourceChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public @Nullable String getSourceCallerIdNum() {
        return sourceCallerIdNum;
    }

    public LocalOptimizationBeginEvent setSourceCallerIdNum(@Nullable String sourceCallerIdNum) {
        this.sourceCallerIdNum = sourceCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public @Nullable String getSourceCallerIdName() {
        return sourceCallerIdName;
    }

    public LocalOptimizationBeginEvent setSourceCallerIdName(@Nullable String sourceCallerIdName) {
        this.sourceCallerIdName = sourceCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public @Nullable String getSourceConnectedLineNum() {
        return sourceConnectedLineNum;
    }

    public LocalOptimizationBeginEvent setSourceConnectedLineNum(@Nullable String sourceConnectedLineNum) {
        this.sourceConnectedLineNum = sourceConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public @Nullable String getSourceConnectedLineName() {
        return sourceConnectedLineName;
    }

    public LocalOptimizationBeginEvent setSourceConnectedLineName(@Nullable String sourceConnectedLineName) {
        this.sourceConnectedLineName = sourceConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that is optimized away.
     */
    public @Nullable String getSourceLanguage() {
        return sourceLanguage;
    }

    public LocalOptimizationBeginEvent setSourceLanguage(@Nullable String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }

    /**
     * Account code of the channel that is optimized away.
     */
    public @Nullable String getSourceAccountCode() {
        return sourceAccountCode;
    }

    public LocalOptimizationBeginEvent setSourceAccountCode(@Nullable String sourceAccountCode) {
        this.sourceAccountCode = sourceAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that is optimized away.
     */
    public @Nullable String getSourceContext() {
        return sourceContext;
    }

    public LocalOptimizationBeginEvent setSourceContext(@Nullable String sourceContext) {
        this.sourceContext = sourceContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that is optimized away.
     */
    public @Nullable String getSourceExtension() {
        return sourceExtension;
    }

    public LocalOptimizationBeginEvent setSourceExtension(@Nullable String sourceExtension) {
        this.sourceExtension = sourceExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that is optimized away.
     */
    public @Nullable Integer getSourcePriority() {
        return sourcePriority;
    }

    public LocalOptimizationBeginEvent setSourcePriority(@Nullable Integer sourcePriority) {
        this.sourcePriority = sourcePriority;
        return this;
    }

    /**
     * Unique id of the channel that is optimized away.
     */
    public @Nullable String getSourceUniqueId() {
        return sourceUniqueId;
    }

    public LocalOptimizationBeginEvent setSourceUniqueId(@Nullable String sourceUniqueId) {
        this.sourceUniqueId = sourceUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that is optimized away.
     */
    public @Nullable String getSourceLinkedId() {
        return sourceLinkedId;
    }

    public LocalOptimizationBeginEvent setSourceLinkedId(@Nullable String sourceLinkedId) {
        this.sourceLinkedId = sourceLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that is optimized away, present when set.
     */
    public @Nullable String getSourceTenantId() {
        return sourceTenantId;
    }

    public LocalOptimizationBeginEvent setSourceTenantId(@Nullable String sourceTenantId) {
        this.sourceTenantId = sourceTenantId;
        return this;
    }

    /**
     * Variables of the channel that is optimized away listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public @Nullable Map<String, String> getSourceChannelVariables() {
        return sourceChannelVariables;
    }

    public LocalOptimizationBeginEvent setSourceChannelVariables(@Nullable Map<String, String> sourceChannelVariables) {
        this.sourceChannelVariables = sourceChannelVariables;
        return this;
    }

    /**
     * The unique ID of the bridge into which the local channel is optimizing.
     */
    public @Nullable String getDestUniqueId() {
        return destUniqueId;
    }

    public LocalOptimizationBeginEvent setDestUniqueId(@Nullable String destUniqueId) {
        this.destUniqueId = destUniqueId;
        return this;
    }

    /**
     * Identification for the optimization operation.
     */
    public @Nullable Integer getId() {
        return id;
    }

    public LocalOptimizationBeginEvent setId(@Nullable Integer id) {
        this.id = id;
        return this;
    }
}
