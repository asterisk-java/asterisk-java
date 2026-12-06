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

import org.asteriskjava.ami.action.api.PriShowSpansAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * Event {@code PRIShowSpans}, sent in response to {@link PriShowSpansAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("PRIShowSpans")
public class PriShowSpansEvent extends ManagerEvent {
    private Integer span;
    private Integer dChannel;
    private String order;
    private Boolean active;
    private Boolean alarm;
    private Boolean up;

    public Integer getSpan() {
        return span;
    }

    public PriShowSpansEvent setSpan(Integer span) {
        this.span = span;
        return this;
    }

    public Integer getDChannel() {
        return dChannel;
    }

    public PriShowSpansEvent setDChannel(Integer dChannel) {
        this.dChannel = dChannel;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public PriShowSpansEvent setOrder(String order) {
        this.order = order;
        return this;
    }

    public Boolean getActive() {
        return active;
    }

    public PriShowSpansEvent setActive(Boolean active) {
        this.active = active;
        return this;
    }

    public Boolean getAlarm() {
        return alarm;
    }

    public PriShowSpansEvent setAlarm(Boolean alarm) {
        this.alarm = alarm;
        return this;
    }

    public Boolean getUp() {
        return up;
    }

    public PriShowSpansEvent setUp(Boolean up) {
        this.up = up;
        return this;
    }
}
