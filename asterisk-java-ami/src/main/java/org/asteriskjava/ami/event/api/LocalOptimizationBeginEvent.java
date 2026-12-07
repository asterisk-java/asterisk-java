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
    private String localOneChannel;
    private ChannelState localOneChannelState;
    @AsteriskName("LocalOneChannelStateDesc")
    private String localOneChannelStateDescription;
    @AsteriskName("LocalOneCallerIDNum")
    private String localOneCallerIdNum;
    @AsteriskName("LocalOneCallerIDName")
    private String localOneCallerIdName;
    private String localOneConnectedLineNum;
    private String localOneConnectedLineName;
    private String localOneLanguage;
    private String localOneAccountCode;
    private String localOneContext;
    @AsteriskName("LocalOneExten")
    private String localOneExtension;
    private Integer localOnePriority;
    @AsteriskName("LocalOneUniqueid")
    private String localOneUniqueId;
    @AsteriskName("LocalOneLinkedid")
    private String localOneLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalOneTenantid")
    private String localOneTenantId;
    @AsteriskName("LocalOneChanVariable")
    private Map<String, String> localOneChannelVariables;
    private String localTwoChannel;
    private ChannelState localTwoChannelState;
    @AsteriskName("LocalTwoChannelStateDesc")
    private String localTwoChannelStateDescription;
    @AsteriskName("LocalTwoCallerIDNum")
    private String localTwoCallerIdNum;
    @AsteriskName("LocalTwoCallerIDName")
    private String localTwoCallerIdName;
    private String localTwoConnectedLineNum;
    private String localTwoConnectedLineName;
    private String localTwoLanguage;
    private String localTwoAccountCode;
    private String localTwoContext;
    @AsteriskName("LocalTwoExten")
    private String localTwoExtension;
    private Integer localTwoPriority;
    @AsteriskName("LocalTwoUniqueid")
    private String localTwoUniqueId;
    @AsteriskName("LocalTwoLinkedid")
    private String localTwoLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("LocalTwoTenantid")
    private String localTwoTenantId;
    @AsteriskName("LocalTwoChanVariable")
    private Map<String, String> localTwoChannelVariables;
    private String sourceChannel;
    private ChannelState sourceChannelState;
    @AsteriskName("SourceChannelStateDesc")
    private String sourceChannelStateDescription;
    @AsteriskName("SourceCallerIDNum")
    private String sourceCallerIdNum;
    @AsteriskName("SourceCallerIDName")
    private String sourceCallerIdName;
    private String sourceConnectedLineNum;
    private String sourceConnectedLineName;
    private String sourceLanguage;
    private String sourceAccountCode;
    private String sourceContext;
    @AsteriskName("SourceExten")
    private String sourceExtension;
    private Integer sourcePriority;
    @AsteriskName("SourceUniqueid")
    private String sourceUniqueId;
    @AsteriskName("SourceLinkedid")
    private String sourceLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("SourceTenantid")
    private String sourceTenantId;
    @AsteriskName("SourceChanVariable")
    private Map<String, String> sourceChannelVariables;
    private String destUniqueId;
    private Integer id;

    /**
     * Name of the first local channel (;1).
     */
    public String getLocalOneChannel() {
        return localOneChannel;
    }

    public LocalOptimizationBeginEvent setLocalOneChannel(String localOneChannel) {
        this.localOneChannel = localOneChannel;
        return this;
    }

    /**
     * State of the first local channel (;1).
     */
    public ChannelState getLocalOneChannelState() {
        return localOneChannelState;
    }

    public LocalOptimizationBeginEvent setLocalOneChannelState(ChannelState localOneChannelState) {
        this.localOneChannelState = localOneChannelState;
        return this;
    }

    /**
     * State of the first local channel (;1) as text, e.g. {@code Up}.
     */
    public String getLocalOneChannelStateDescription() {
        return localOneChannelStateDescription;
    }

    public LocalOptimizationBeginEvent setLocalOneChannelStateDescription(String localOneChannelStateDescription) {
        this.localOneChannelStateDescription = localOneChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneCallerIdNum() {
        return localOneCallerIdNum;
    }

    public LocalOptimizationBeginEvent setLocalOneCallerIdNum(String localOneCallerIdNum) {
        this.localOneCallerIdNum = localOneCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneCallerIdName() {
        return localOneCallerIdName;
    }

    public LocalOptimizationBeginEvent setLocalOneCallerIdName(String localOneCallerIdName) {
        this.localOneCallerIdName = localOneCallerIdName;
        return this;
    }

    /**
     * Connected line number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneConnectedLineNum() {
        return localOneConnectedLineNum;
    }

    public LocalOptimizationBeginEvent setLocalOneConnectedLineNum(String localOneConnectedLineNum) {
        this.localOneConnectedLineNum = localOneConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneConnectedLineName() {
        return localOneConnectedLineName;
    }

    public LocalOptimizationBeginEvent setLocalOneConnectedLineName(String localOneConnectedLineName) {
        this.localOneConnectedLineName = localOneConnectedLineName;
        return this;
    }

    /**
     * Language of the first local channel (;1).
     */
    public String getLocalOneLanguage() {
        return localOneLanguage;
    }

    public LocalOptimizationBeginEvent setLocalOneLanguage(String localOneLanguage) {
        this.localOneLanguage = localOneLanguage;
        return this;
    }

    /**
     * Account code of the first local channel (;1).
     */
    public String getLocalOneAccountCode() {
        return localOneAccountCode;
    }

    public LocalOptimizationBeginEvent setLocalOneAccountCode(String localOneAccountCode) {
        this.localOneAccountCode = localOneAccountCode;
        return this;
    }

    /**
     * Dialplan context of the first local channel (;1).
     */
    public String getLocalOneContext() {
        return localOneContext;
    }

    public LocalOptimizationBeginEvent setLocalOneContext(String localOneContext) {
        this.localOneContext = localOneContext;
        return this;
    }

    /**
     * Dialplan extension of the first local channel (;1).
     */
    public String getLocalOneExtension() {
        return localOneExtension;
    }

    public LocalOptimizationBeginEvent setLocalOneExtension(String localOneExtension) {
        this.localOneExtension = localOneExtension;
        return this;
    }

    /**
     * Dialplan priority of the first local channel (;1).
     */
    public Integer getLocalOnePriority() {
        return localOnePriority;
    }

    public LocalOptimizationBeginEvent setLocalOnePriority(Integer localOnePriority) {
        this.localOnePriority = localOnePriority;
        return this;
    }

    /**
     * Unique id of the first local channel (;1).
     */
    public String getLocalOneUniqueId() {
        return localOneUniqueId;
    }

    public LocalOptimizationBeginEvent setLocalOneUniqueId(String localOneUniqueId) {
        this.localOneUniqueId = localOneUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the first local channel (;1).
     */
    public String getLocalOneLinkedId() {
        return localOneLinkedId;
    }

    public LocalOptimizationBeginEvent setLocalOneLinkedId(String localOneLinkedId) {
        this.localOneLinkedId = localOneLinkedId;
        return this;
    }

    /**
     * Tenant id of the first local channel (;1), present when set.
     */
    public String getLocalOneTenantId() {
        return localOneTenantId;
    }

    public LocalOptimizationBeginEvent setLocalOneTenantId(String localOneTenantId) {
        this.localOneTenantId = localOneTenantId;
        return this;
    }

    /**
     * Variables of the first local channel (;1) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getLocalOneChannelVariables() {
        return localOneChannelVariables;
    }

    public LocalOptimizationBeginEvent setLocalOneChannelVariables(Map<String, String> localOneChannelVariables) {
        this.localOneChannelVariables = localOneChannelVariables;
        return this;
    }

    /**
     * Name of the second local channel (;2).
     */
    public String getLocalTwoChannel() {
        return localTwoChannel;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannel(String localTwoChannel) {
        this.localTwoChannel = localTwoChannel;
        return this;
    }

    /**
     * State of the second local channel (;2).
     */
    public ChannelState getLocalTwoChannelState() {
        return localTwoChannelState;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannelState(ChannelState localTwoChannelState) {
        this.localTwoChannelState = localTwoChannelState;
        return this;
    }

    /**
     * State of the second local channel (;2) as text, e.g. {@code Up}.
     */
    public String getLocalTwoChannelStateDescription() {
        return localTwoChannelStateDescription;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannelStateDescription(String localTwoChannelStateDescription) {
        this.localTwoChannelStateDescription = localTwoChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoCallerIdNum() {
        return localTwoCallerIdNum;
    }

    public LocalOptimizationBeginEvent setLocalTwoCallerIdNum(String localTwoCallerIdNum) {
        this.localTwoCallerIdNum = localTwoCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoCallerIdName() {
        return localTwoCallerIdName;
    }

    public LocalOptimizationBeginEvent setLocalTwoCallerIdName(String localTwoCallerIdName) {
        this.localTwoCallerIdName = localTwoCallerIdName;
        return this;
    }

    /**
     * Connected line number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoConnectedLineNum() {
        return localTwoConnectedLineNum;
    }

    public LocalOptimizationBeginEvent setLocalTwoConnectedLineNum(String localTwoConnectedLineNum) {
        this.localTwoConnectedLineNum = localTwoConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoConnectedLineName() {
        return localTwoConnectedLineName;
    }

    public LocalOptimizationBeginEvent setLocalTwoConnectedLineName(String localTwoConnectedLineName) {
        this.localTwoConnectedLineName = localTwoConnectedLineName;
        return this;
    }

    /**
     * Language of the second local channel (;2).
     */
    public String getLocalTwoLanguage() {
        return localTwoLanguage;
    }

    public LocalOptimizationBeginEvent setLocalTwoLanguage(String localTwoLanguage) {
        this.localTwoLanguage = localTwoLanguage;
        return this;
    }

    /**
     * Account code of the second local channel (;2).
     */
    public String getLocalTwoAccountCode() {
        return localTwoAccountCode;
    }

    public LocalOptimizationBeginEvent setLocalTwoAccountCode(String localTwoAccountCode) {
        this.localTwoAccountCode = localTwoAccountCode;
        return this;
    }

    /**
     * Dialplan context of the second local channel (;2).
     */
    public String getLocalTwoContext() {
        return localTwoContext;
    }

    public LocalOptimizationBeginEvent setLocalTwoContext(String localTwoContext) {
        this.localTwoContext = localTwoContext;
        return this;
    }

    /**
     * Dialplan extension of the second local channel (;2).
     */
    public String getLocalTwoExtension() {
        return localTwoExtension;
    }

    public LocalOptimizationBeginEvent setLocalTwoExtension(String localTwoExtension) {
        this.localTwoExtension = localTwoExtension;
        return this;
    }

    /**
     * Dialplan priority of the second local channel (;2).
     */
    public Integer getLocalTwoPriority() {
        return localTwoPriority;
    }

    public LocalOptimizationBeginEvent setLocalTwoPriority(Integer localTwoPriority) {
        this.localTwoPriority = localTwoPriority;
        return this;
    }

    /**
     * Unique id of the second local channel (;2).
     */
    public String getLocalTwoUniqueId() {
        return localTwoUniqueId;
    }

    public LocalOptimizationBeginEvent setLocalTwoUniqueId(String localTwoUniqueId) {
        this.localTwoUniqueId = localTwoUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the second local channel (;2).
     */
    public String getLocalTwoLinkedId() {
        return localTwoLinkedId;
    }

    public LocalOptimizationBeginEvent setLocalTwoLinkedId(String localTwoLinkedId) {
        this.localTwoLinkedId = localTwoLinkedId;
        return this;
    }

    /**
     * Tenant id of the second local channel (;2), present when set.
     */
    public String getLocalTwoTenantId() {
        return localTwoTenantId;
    }

    public LocalOptimizationBeginEvent setLocalTwoTenantId(String localTwoTenantId) {
        this.localTwoTenantId = localTwoTenantId;
        return this;
    }

    /**
     * Variables of the second local channel (;2) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getLocalTwoChannelVariables() {
        return localTwoChannelVariables;
    }

    public LocalOptimizationBeginEvent setLocalTwoChannelVariables(Map<String, String> localTwoChannelVariables) {
        this.localTwoChannelVariables = localTwoChannelVariables;
        return this;
    }

    /**
     * Name of the channel that is optimized away.
     */
    public String getSourceChannel() {
        return sourceChannel;
    }

    public LocalOptimizationBeginEvent setSourceChannel(String sourceChannel) {
        this.sourceChannel = sourceChannel;
        return this;
    }

    /**
     * State of the channel that is optimized away.
     */
    public ChannelState getSourceChannelState() {
        return sourceChannelState;
    }

    public LocalOptimizationBeginEvent setSourceChannelState(ChannelState sourceChannelState) {
        this.sourceChannelState = sourceChannelState;
        return this;
    }

    /**
     * State of the channel that is optimized away as text, e.g. {@code Up}.
     */
    public String getSourceChannelStateDescription() {
        return sourceChannelStateDescription;
    }

    public LocalOptimizationBeginEvent setSourceChannelStateDescription(String sourceChannelStateDescription) {
        this.sourceChannelStateDescription = sourceChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public String getSourceCallerIdNum() {
        return sourceCallerIdNum;
    }

    public LocalOptimizationBeginEvent setSourceCallerIdNum(String sourceCallerIdNum) {
        this.sourceCallerIdNum = sourceCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public String getSourceCallerIdName() {
        return sourceCallerIdName;
    }

    public LocalOptimizationBeginEvent setSourceCallerIdName(String sourceCallerIdName) {
        this.sourceCallerIdName = sourceCallerIdName;
        return this;
    }

    /**
     * Connected line number of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public String getSourceConnectedLineNum() {
        return sourceConnectedLineNum;
    }

    public LocalOptimizationBeginEvent setSourceConnectedLineNum(String sourceConnectedLineNum) {
        this.sourceConnectedLineNum = sourceConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the channel that is optimized away, {@code <unknown>} when not set.
     */
    public String getSourceConnectedLineName() {
        return sourceConnectedLineName;
    }

    public LocalOptimizationBeginEvent setSourceConnectedLineName(String sourceConnectedLineName) {
        this.sourceConnectedLineName = sourceConnectedLineName;
        return this;
    }

    /**
     * Language of the channel that is optimized away.
     */
    public String getSourceLanguage() {
        return sourceLanguage;
    }

    public LocalOptimizationBeginEvent setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
        return this;
    }

    /**
     * Account code of the channel that is optimized away.
     */
    public String getSourceAccountCode() {
        return sourceAccountCode;
    }

    public LocalOptimizationBeginEvent setSourceAccountCode(String sourceAccountCode) {
        this.sourceAccountCode = sourceAccountCode;
        return this;
    }

    /**
     * Dialplan context of the channel that is optimized away.
     */
    public String getSourceContext() {
        return sourceContext;
    }

    public LocalOptimizationBeginEvent setSourceContext(String sourceContext) {
        this.sourceContext = sourceContext;
        return this;
    }

    /**
     * Dialplan extension of the channel that is optimized away.
     */
    public String getSourceExtension() {
        return sourceExtension;
    }

    public LocalOptimizationBeginEvent setSourceExtension(String sourceExtension) {
        this.sourceExtension = sourceExtension;
        return this;
    }

    /**
     * Dialplan priority of the channel that is optimized away.
     */
    public Integer getSourcePriority() {
        return sourcePriority;
    }

    public LocalOptimizationBeginEvent setSourcePriority(Integer sourcePriority) {
        this.sourcePriority = sourcePriority;
        return this;
    }

    /**
     * Unique id of the channel that is optimized away.
     */
    public String getSourceUniqueId() {
        return sourceUniqueId;
    }

    public LocalOptimizationBeginEvent setSourceUniqueId(String sourceUniqueId) {
        this.sourceUniqueId = sourceUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the channel that is optimized away.
     */
    public String getSourceLinkedId() {
        return sourceLinkedId;
    }

    public LocalOptimizationBeginEvent setSourceLinkedId(String sourceLinkedId) {
        this.sourceLinkedId = sourceLinkedId;
        return this;
    }

    /**
     * Tenant id of the channel that is optimized away, present when set.
     */
    public String getSourceTenantId() {
        return sourceTenantId;
    }

    public LocalOptimizationBeginEvent setSourceTenantId(String sourceTenantId) {
        this.sourceTenantId = sourceTenantId;
        return this;
    }

    /**
     * Variables of the channel that is optimized away listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getSourceChannelVariables() {
        return sourceChannelVariables;
    }

    public LocalOptimizationBeginEvent setSourceChannelVariables(Map<String, String> sourceChannelVariables) {
        this.sourceChannelVariables = sourceChannelVariables;
        return this;
    }

    /**
     * The unique ID of the bridge into which the local channel is optimizing.
     */
    public String getDestUniqueId() {
        return destUniqueId;
    }

    public LocalOptimizationBeginEvent setDestUniqueId(String destUniqueId) {
        this.destUniqueId = destUniqueId;
        return this;
    }

    /**
     * Identification for the optimization operation.
     */
    public Integer getId() {
        return id;
    }

    public LocalOptimizationBeginEvent setId(Integer id) {
        this.id = id;
        return this;
    }
}
