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

import org.asteriskjava.ami.databind.annotation.AsteriskDeserialize;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.databind.deserializer.AsteriskMapDeserializer;
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.annotation.Since;

import java.util.Map;

/**
 * Base class for response events that describe a channel (Asterisk's channel snapshot: {@code Channel},
 * {@code ChannelState}, ..., {@code Linkedid}).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public abstract class AbstractChannelResponseEvent extends ResponseEvent {
    private String channel;
    private ChannelState channelState;
    @AsteriskName("ChannelStateDesc")
    private String channelStateDescription;
    @AsteriskName("CallerIDNum")
    private String callerIdNum;
    @AsteriskName("CallerIDName")
    private String callerIdName;
    private String connectedLineNum;
    private String connectedLineName;
    private String language;
    private String accountCode;
    private String context;
    @AsteriskName("Exten")
    private String extension;
    private Integer priority;
    @AsteriskName("Uniqueid")
    private String uniqueId;
    @AsteriskName("Linkedid")
    private String linkedId;
    @AsteriskName("Tenantid")
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    private String tenantId;
    @AsteriskName("ChanVariable")
    @AsteriskDeserialize(deserializer = AsteriskMapDeserializer.class)
    private Map<String, String> channelVariables;

    public String getChannel() {
        return channel;
    }

    public AbstractChannelResponseEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public ChannelState getChannelState() {
        return channelState;
    }

    public AbstractChannelResponseEvent setChannelState(ChannelState channelState) {
        this.channelState = channelState;
        return this;
    }

    public String getChannelStateDescription() {
        return channelStateDescription;
    }

    public AbstractChannelResponseEvent setChannelStateDescription(String channelStateDescription) {
        this.channelStateDescription = channelStateDescription;
        return this;
    }

    public String getCallerIdNum() {
        return callerIdNum;
    }

    public AbstractChannelResponseEvent setCallerIdNum(String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    public String getCallerIdName() {
        return callerIdName;
    }

    public AbstractChannelResponseEvent setCallerIdName(String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    public String getConnectedLineNum() {
        return connectedLineNum;
    }

    public AbstractChannelResponseEvent setConnectedLineNum(String connectedLineNum) {
        this.connectedLineNum = connectedLineNum;
        return this;
    }

    public String getConnectedLineName() {
        return connectedLineName;
    }

    public AbstractChannelResponseEvent setConnectedLineName(String connectedLineName) {
        this.connectedLineName = connectedLineName;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public AbstractChannelResponseEvent setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public AbstractChannelResponseEvent setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public String getContext() {
        return context;
    }

    public AbstractChannelResponseEvent setContext(String context) {
        this.context = context;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    public AbstractChannelResponseEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public Integer getPriority() {
        return priority;
    }

    public AbstractChannelResponseEvent setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public AbstractChannelResponseEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public String getLinkedId() {
        return linkedId;
    }

    public AbstractChannelResponseEvent setLinkedId(String linkedId) {
        this.linkedId = linkedId;
        return this;
    }

    /**
     * Tenant of the channel, present when one is set.
     */
    public String getTenantId() {
        return tenantId;
    }

    public AbstractChannelResponseEvent setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    /**
     * Variables listed in {@code channelvars} of {@code manager.conf}.
     */
    public Map<String, String> getChannelVariables() {
        return channelVariables;
    }

    public AbstractChannelResponseEvent setChannelVariables(Map<String, String> channelVariables) {
        this.channelVariables = channelVariables;
        return this;
    }
}
