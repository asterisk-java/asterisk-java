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
    private Integer dahdiChannel;
    private String channel;
    @AsteriskName("Uniqueid")
    private String uniqueId;
    private String accountCode;
    private String signalling;
    private Integer signallingCode;
    private String context;
    @AsteriskName("DND")
    private Boolean dnd;
    private String alarm;
    private String description;

    public Integer getDahdiChannel() {
        return dahdiChannel;
    }

    public DahdiShowChannelsEvent setDahdiChannel(Integer dahdiChannel) {
        this.dahdiChannel = dahdiChannel;
        return this;
    }

    public String getChannel() {
        return channel;
    }

    public DahdiShowChannelsEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public DahdiShowChannelsEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public DahdiShowChannelsEvent setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public String getSignalling() {
        return signalling;
    }

    public DahdiShowChannelsEvent setSignalling(String signalling) {
        this.signalling = signalling;
        return this;
    }

    public Integer getSignallingCode() {
        return signallingCode;
    }

    public DahdiShowChannelsEvent setSignallingCode(Integer signallingCode) {
        this.signallingCode = signallingCode;
        return this;
    }

    public String getContext() {
        return context;
    }

    public DahdiShowChannelsEvent setContext(String context) {
        this.context = context;
        return this;
    }

    public Boolean getDnd() {
        return dnd;
    }

    public DahdiShowChannelsEvent setDnd(Boolean dnd) {
        this.dnd = dnd;
        return this;
    }

    public String getAlarm() {
        return alarm;
    }

    public DahdiShowChannelsEvent setAlarm(String alarm) {
        this.alarm = alarm;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DahdiShowChannelsEvent setDescription(String description) {
        this.description = description;
        return this;
    }
}
