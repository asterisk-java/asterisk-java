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
 * Base class for events that describe a channel (Asterisk's channel snapshot: {@code Channel},
 * {@code ChannelState}, ..., {@code Linkedid}).
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Robert Sutton
 * @since 4.0.0
 */
public abstract class AbstractChannelEvent extends ManagerEvent {
    private @Nullable String channel;
    private @Nullable ChannelState channelState;
    @AsteriskName("ChannelStateDesc")
    private @Nullable String channelStateDescription;
    @AsteriskName("CallerIDNum")
    private @Nullable String callerIdNum;
    @AsteriskName("CallerIDName")
    private @Nullable String callerIdName;
    private @Nullable String connectedLineNum;
    private @Nullable String connectedLineName;
    private @Nullable String language;
    private @Nullable String accountCode;
    private @Nullable String context;
    @AsteriskName("Exten")
    private @Nullable String extension;
    private @Nullable Integer priority;
    @AsteriskName("Uniqueid")
    private @Nullable String uniqueId;
    @AsteriskName("Linkedid")
    private @Nullable String linkedId;
    @AsteriskName("Tenantid")
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable String tenantId;
    @AsteriskName("ChanVariable")
    private @Nullable Map<String, String> channelVariables;

    public @Nullable String getChannel() {
        return channel;
    }

    public AbstractChannelEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable ChannelState getChannelState() {
        return channelState;
    }

    public AbstractChannelEvent setChannelState(@Nullable ChannelState channelState) {
        this.channelState = channelState;
        return this;
    }

    public @Nullable String getChannelStateDescription() {
        return channelStateDescription;
    }

    public AbstractChannelEvent setChannelStateDescription(@Nullable String channelStateDescription) {
        this.channelStateDescription = channelStateDescription;
        return this;
    }

    public @Nullable String getCallerIdNum() {
        return callerIdNum;
    }

    public AbstractChannelEvent setCallerIdNum(@Nullable String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    public @Nullable String getCallerIdName() {
        return callerIdName;
    }

    public AbstractChannelEvent setCallerIdName(@Nullable String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    public @Nullable String getConnectedLineNum() {
        return connectedLineNum;
    }

    public AbstractChannelEvent setConnectedLineNum(@Nullable String connectedLineNum) {
        this.connectedLineNum = connectedLineNum;
        return this;
    }

    public @Nullable String getConnectedLineName() {
        return connectedLineName;
    }

    public AbstractChannelEvent setConnectedLineName(@Nullable String connectedLineName) {
        this.connectedLineName = connectedLineName;
        return this;
    }

    public @Nullable String getLanguage() {
        return language;
    }

    public AbstractChannelEvent setLanguage(@Nullable String language) {
        this.language = language;
        return this;
    }

    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public AbstractChannelEvent setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public AbstractChannelEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    public AbstractChannelEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable Integer getPriority() {
        return priority;
    }

    public AbstractChannelEvent setPriority(@Nullable Integer priority) {
        this.priority = priority;
        return this;
    }

    public @Nullable String getUniqueId() {
        return uniqueId;
    }

    public AbstractChannelEvent setUniqueId(@Nullable String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public @Nullable String getLinkedId() {
        return linkedId;
    }

    public AbstractChannelEvent setLinkedId(@Nullable String linkedId) {
        this.linkedId = linkedId;
        return this;
    }

    /**
     * Tenant of the channel, present when one is set.
     */
    public @Nullable String getTenantId() {
        return tenantId;
    }

    public AbstractChannelEvent setTenantId(@Nullable String tenantId) {
        this.tenantId = tenantId;
        return this;
    }

    /**
     * Variables listed in {@code channelvars} of {@code manager.conf}.
     */
    public @Nullable Map<String, String> getChannelVariables() {
        return channelVariables;
    }

    public AbstractChannelEvent setChannelVariables(@Nullable Map<String, String> channelVariables) {
        this.channelVariables = channelVariables;
        return this;
    }
}
