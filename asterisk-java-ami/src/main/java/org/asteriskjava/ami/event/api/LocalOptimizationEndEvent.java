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
 * Raised when two halves of a Local Channel have finished optimizing themselves out of the media path.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/LocalOptimizationEnd/">LocalOptimizationEnd</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/LocalOptimizationEnd/">LocalOptimizationEnd</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/LocalOptimizationEnd/">LocalOptimizationEnd</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/LocalOptimizationEnd/">LocalOptimizationEnd</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Sean Bright
 * @author Robert Sutton
 * @since 1.0.0
 */
public class LocalOptimizationEndEvent extends ManagerEvent {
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
    private Boolean success;
    private Integer id;

    /**
     * Name of the first local channel (;1).
     */
    public String getLocalOneChannel() {
        return localOneChannel;
    }

    public LocalOptimizationEndEvent setLocalOneChannel(String localOneChannel) {
        this.localOneChannel = localOneChannel;
        return this;
    }

    /**
     * State of the first local channel (;1).
     */
    public ChannelState getLocalOneChannelState() {
        return localOneChannelState;
    }

    public LocalOptimizationEndEvent setLocalOneChannelState(ChannelState localOneChannelState) {
        this.localOneChannelState = localOneChannelState;
        return this;
    }

    /**
     * State of the first local channel (;1) as text, e.g. {@code Up}.
     */
    public String getLocalOneChannelStateDescription() {
        return localOneChannelStateDescription;
    }

    public LocalOptimizationEndEvent setLocalOneChannelStateDescription(String localOneChannelStateDescription) {
        this.localOneChannelStateDescription = localOneChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneCallerIdNum() {
        return localOneCallerIdNum;
    }

    public LocalOptimizationEndEvent setLocalOneCallerIdNum(String localOneCallerIdNum) {
        this.localOneCallerIdNum = localOneCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneCallerIdName() {
        return localOneCallerIdName;
    }

    public LocalOptimizationEndEvent setLocalOneCallerIdName(String localOneCallerIdName) {
        this.localOneCallerIdName = localOneCallerIdName;
        return this;
    }

    /**
     * Connected line number of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneConnectedLineNum() {
        return localOneConnectedLineNum;
    }

    public LocalOptimizationEndEvent setLocalOneConnectedLineNum(String localOneConnectedLineNum) {
        this.localOneConnectedLineNum = localOneConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the first local channel (;1), {@code <unknown>} when not set.
     */
    public String getLocalOneConnectedLineName() {
        return localOneConnectedLineName;
    }

    public LocalOptimizationEndEvent setLocalOneConnectedLineName(String localOneConnectedLineName) {
        this.localOneConnectedLineName = localOneConnectedLineName;
        return this;
    }

    /**
     * Language of the first local channel (;1).
     */
    public String getLocalOneLanguage() {
        return localOneLanguage;
    }

    public LocalOptimizationEndEvent setLocalOneLanguage(String localOneLanguage) {
        this.localOneLanguage = localOneLanguage;
        return this;
    }

    /**
     * Account code of the first local channel (;1).
     */
    public String getLocalOneAccountCode() {
        return localOneAccountCode;
    }

    public LocalOptimizationEndEvent setLocalOneAccountCode(String localOneAccountCode) {
        this.localOneAccountCode = localOneAccountCode;
        return this;
    }

    /**
     * Dialplan context of the first local channel (;1).
     */
    public String getLocalOneContext() {
        return localOneContext;
    }

    public LocalOptimizationEndEvent setLocalOneContext(String localOneContext) {
        this.localOneContext = localOneContext;
        return this;
    }

    /**
     * Dialplan extension of the first local channel (;1).
     */
    public String getLocalOneExtension() {
        return localOneExtension;
    }

    public LocalOptimizationEndEvent setLocalOneExtension(String localOneExtension) {
        this.localOneExtension = localOneExtension;
        return this;
    }

    /**
     * Dialplan priority of the first local channel (;1).
     */
    public Integer getLocalOnePriority() {
        return localOnePriority;
    }

    public LocalOptimizationEndEvent setLocalOnePriority(Integer localOnePriority) {
        this.localOnePriority = localOnePriority;
        return this;
    }

    /**
     * Unique id of the first local channel (;1).
     */
    public String getLocalOneUniqueId() {
        return localOneUniqueId;
    }

    public LocalOptimizationEndEvent setLocalOneUniqueId(String localOneUniqueId) {
        this.localOneUniqueId = localOneUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the first local channel (;1).
     */
    public String getLocalOneLinkedId() {
        return localOneLinkedId;
    }

    public LocalOptimizationEndEvent setLocalOneLinkedId(String localOneLinkedId) {
        this.localOneLinkedId = localOneLinkedId;
        return this;
    }

    /**
     * Tenant id of the first local channel (;1), present when set.
     */
    public String getLocalOneTenantId() {
        return localOneTenantId;
    }

    public LocalOptimizationEndEvent setLocalOneTenantId(String localOneTenantId) {
        this.localOneTenantId = localOneTenantId;
        return this;
    }

    /**
     * Variables of the first local channel (;1) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getLocalOneChannelVariables() {
        return localOneChannelVariables;
    }

    public LocalOptimizationEndEvent setLocalOneChannelVariables(Map<String, String> localOneChannelVariables) {
        this.localOneChannelVariables = localOneChannelVariables;
        return this;
    }

    /**
     * Name of the second local channel (;2).
     */
    public String getLocalTwoChannel() {
        return localTwoChannel;
    }

    public LocalOptimizationEndEvent setLocalTwoChannel(String localTwoChannel) {
        this.localTwoChannel = localTwoChannel;
        return this;
    }

    /**
     * State of the second local channel (;2).
     */
    public ChannelState getLocalTwoChannelState() {
        return localTwoChannelState;
    }

    public LocalOptimizationEndEvent setLocalTwoChannelState(ChannelState localTwoChannelState) {
        this.localTwoChannelState = localTwoChannelState;
        return this;
    }

    /**
     * State of the second local channel (;2) as text, e.g. {@code Up}.
     */
    public String getLocalTwoChannelStateDescription() {
        return localTwoChannelStateDescription;
    }

    public LocalOptimizationEndEvent setLocalTwoChannelStateDescription(String localTwoChannelStateDescription) {
        this.localTwoChannelStateDescription = localTwoChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoCallerIdNum() {
        return localTwoCallerIdNum;
    }

    public LocalOptimizationEndEvent setLocalTwoCallerIdNum(String localTwoCallerIdNum) {
        this.localTwoCallerIdNum = localTwoCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoCallerIdName() {
        return localTwoCallerIdName;
    }

    public LocalOptimizationEndEvent setLocalTwoCallerIdName(String localTwoCallerIdName) {
        this.localTwoCallerIdName = localTwoCallerIdName;
        return this;
    }

    /**
     * Connected line number of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoConnectedLineNum() {
        return localTwoConnectedLineNum;
    }

    public LocalOptimizationEndEvent setLocalTwoConnectedLineNum(String localTwoConnectedLineNum) {
        this.localTwoConnectedLineNum = localTwoConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the second local channel (;2), {@code <unknown>} when not set.
     */
    public String getLocalTwoConnectedLineName() {
        return localTwoConnectedLineName;
    }

    public LocalOptimizationEndEvent setLocalTwoConnectedLineName(String localTwoConnectedLineName) {
        this.localTwoConnectedLineName = localTwoConnectedLineName;
        return this;
    }

    /**
     * Language of the second local channel (;2).
     */
    public String getLocalTwoLanguage() {
        return localTwoLanguage;
    }

    public LocalOptimizationEndEvent setLocalTwoLanguage(String localTwoLanguage) {
        this.localTwoLanguage = localTwoLanguage;
        return this;
    }

    /**
     * Account code of the second local channel (;2).
     */
    public String getLocalTwoAccountCode() {
        return localTwoAccountCode;
    }

    public LocalOptimizationEndEvent setLocalTwoAccountCode(String localTwoAccountCode) {
        this.localTwoAccountCode = localTwoAccountCode;
        return this;
    }

    /**
     * Dialplan context of the second local channel (;2).
     */
    public String getLocalTwoContext() {
        return localTwoContext;
    }

    public LocalOptimizationEndEvent setLocalTwoContext(String localTwoContext) {
        this.localTwoContext = localTwoContext;
        return this;
    }

    /**
     * Dialplan extension of the second local channel (;2).
     */
    public String getLocalTwoExtension() {
        return localTwoExtension;
    }

    public LocalOptimizationEndEvent setLocalTwoExtension(String localTwoExtension) {
        this.localTwoExtension = localTwoExtension;
        return this;
    }

    /**
     * Dialplan priority of the second local channel (;2).
     */
    public Integer getLocalTwoPriority() {
        return localTwoPriority;
    }

    public LocalOptimizationEndEvent setLocalTwoPriority(Integer localTwoPriority) {
        this.localTwoPriority = localTwoPriority;
        return this;
    }

    /**
     * Unique id of the second local channel (;2).
     */
    public String getLocalTwoUniqueId() {
        return localTwoUniqueId;
    }

    public LocalOptimizationEndEvent setLocalTwoUniqueId(String localTwoUniqueId) {
        this.localTwoUniqueId = localTwoUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the second local channel (;2).
     */
    public String getLocalTwoLinkedId() {
        return localTwoLinkedId;
    }

    public LocalOptimizationEndEvent setLocalTwoLinkedId(String localTwoLinkedId) {
        this.localTwoLinkedId = localTwoLinkedId;
        return this;
    }

    /**
     * Tenant id of the second local channel (;2), present when set.
     */
    public String getLocalTwoTenantId() {
        return localTwoTenantId;
    }

    public LocalOptimizationEndEvent setLocalTwoTenantId(String localTwoTenantId) {
        this.localTwoTenantId = localTwoTenantId;
        return this;
    }

    /**
     * Variables of the second local channel (;2) listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getLocalTwoChannelVariables() {
        return localTwoChannelVariables;
    }

    public LocalOptimizationEndEvent setLocalTwoChannelVariables(Map<String, String> localTwoChannelVariables) {
        this.localTwoChannelVariables = localTwoChannelVariables;
        return this;
    }

    /**
     * Indicates whether the local optimization succeeded.
     */
    public Boolean getSuccess() {
        return success;
    }

    public LocalOptimizationEndEvent setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    /**
     * Identification for the optimization operation.
     */
    public Integer getId() {
        return id;
    }

    public LocalOptimizationEndEvent setId(Integer id) {
        this.id = id;
        return this;
    }
}
