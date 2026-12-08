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

import org.asteriskjava.ami.action.api.PriShowSpansAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code PRIShowSpans}, sent in response to {@link PriShowSpansAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("PRIShowSpans")
public class PriShowSpansEvent extends ManagerEvent {
    private @Nullable Integer span;
    private @Nullable Integer dChannel;
    private @Nullable String order;
    private @Nullable Boolean active;
    private @Nullable Boolean alarm;
    private @Nullable Boolean up;

    public @Nullable Integer getSpan() {
        return span;
    }

    public PriShowSpansEvent setSpan(@Nullable Integer span) {
        this.span = span;
        return this;
    }

    public @Nullable Integer getDChannel() {
        return dChannel;
    }

    public PriShowSpansEvent setDChannel(@Nullable Integer dChannel) {
        this.dChannel = dChannel;
        return this;
    }

    public @Nullable String getOrder() {
        return order;
    }

    public PriShowSpansEvent setOrder(@Nullable String order) {
        this.order = order;
        return this;
    }

    public @Nullable Boolean getActive() {
        return active;
    }

    public PriShowSpansEvent setActive(@Nullable Boolean active) {
        this.active = active;
        return this;
    }

    public @Nullable Boolean getAlarm() {
        return alarm;
    }

    public PriShowSpansEvent setAlarm(@Nullable Boolean alarm) {
        this.alarm = alarm;
        return this;
    }

    public @Nullable Boolean getUp() {
        return up;
    }

    public PriShowSpansEvent setUp(@Nullable Boolean up) {
        this.up = up;
        return this;
    }
}
