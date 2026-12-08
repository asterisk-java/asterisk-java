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

import org.asteriskjava.ami.action.api.DahdiShowChannelsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code DAHDIShowChannels}, sent in response to {@link DahdiShowChannelsAction}.
 *
 * @author Piotr Olaszewski
 * @author Sebastian Gutierrez
 * @since 4.0.0
 */
@AsteriskName("DAHDIShowChannels")
public class DahdiShowChannelsEvent extends ManagerEvent {
    @AsteriskName("DAHDIChannel")
    private @Nullable Integer dahdiChannel;
    private @Nullable String channel;
    @AsteriskName("Uniqueid")
    private @Nullable String uniqueId;
    private @Nullable String accountCode;
    private @Nullable String signalling;
    private @Nullable Integer signallingCode;
    private @Nullable String context;
    @AsteriskName("DND")
    private @Nullable Boolean dnd;
    private @Nullable String alarm;
    private @Nullable String description;

    public @Nullable Integer getDahdiChannel() {
        return dahdiChannel;
    }

    public DahdiShowChannelsEvent setDahdiChannel(@Nullable Integer dahdiChannel) {
        this.dahdiChannel = dahdiChannel;
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    public DahdiShowChannelsEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getUniqueId() {
        return uniqueId;
    }

    public DahdiShowChannelsEvent setUniqueId(@Nullable String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public DahdiShowChannelsEvent setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public @Nullable String getSignalling() {
        return signalling;
    }

    public DahdiShowChannelsEvent setSignalling(@Nullable String signalling) {
        this.signalling = signalling;
        return this;
    }

    public @Nullable Integer getSignallingCode() {
        return signallingCode;
    }

    public DahdiShowChannelsEvent setSignallingCode(@Nullable Integer signallingCode) {
        this.signallingCode = signallingCode;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public DahdiShowChannelsEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable Boolean getDnd() {
        return dnd;
    }

    public DahdiShowChannelsEvent setDnd(@Nullable Boolean dnd) {
        this.dnd = dnd;
        return this;
    }

    public @Nullable String getAlarm() {
        return alarm;
    }

    public DahdiShowChannelsEvent setAlarm(@Nullable String alarm) {
        this.alarm = alarm;
        return this;
    }

    public @Nullable String getDescription() {
        return description;
    }

    public DahdiShowChannelsEvent setDescription(@Nullable String description) {
        this.description = description;
        return this;
    }
}
