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

import org.asteriskjava.ami.action.api.DahdiShowStatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code DAHDIShowStatus}, sent in response to {@link DahdiShowStatusAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
@AsteriskName("DAHDIShowStatus")
public class DahdiShowStatusEvent extends ManagerEvent {
    private @Nullable Integer span;
    private @Nullable String description;
    private @Nullable String alarms;
    @AsteriskName("IRQ")
    private @Nullable Integer irq;
    @AsteriskName("bpviol")
    private @Nullable Integer bipolarViolations;
    @AsteriskName("CRC")
    private @Nullable Integer crc;
    private @Nullable String framing;
    private @Nullable String coding;
    private @Nullable String options;
    @AsteriskName("LBO")
    private @Nullable String lbo;

    public @Nullable Integer getSpan() {
        return span;
    }

    public DahdiShowStatusEvent setSpan(@Nullable Integer span) {
        this.span = span;
        return this;
    }

    public @Nullable String getDescription() {
        return description;
    }

    public DahdiShowStatusEvent setDescription(@Nullable String description) {
        this.description = description;
        return this;
    }

    public @Nullable String getAlarms() {
        return alarms;
    }

    public DahdiShowStatusEvent setAlarms(@Nullable String alarms) {
        this.alarms = alarms;
        return this;
    }

    public @Nullable Integer getIrq() {
        return irq;
    }

    public DahdiShowStatusEvent setIrq(@Nullable Integer irq) {
        this.irq = irq;
        return this;
    }

    public @Nullable Integer getBipolarViolations() {
        return bipolarViolations;
    }

    public DahdiShowStatusEvent setBipolarViolations(@Nullable Integer bipolarViolations) {
        this.bipolarViolations = bipolarViolations;
        return this;
    }

    public @Nullable Integer getCrc() {
        return crc;
    }

    public DahdiShowStatusEvent setCrc(@Nullable Integer crc) {
        this.crc = crc;
        return this;
    }

    public @Nullable String getFraming() {
        return framing;
    }

    public DahdiShowStatusEvent setFraming(@Nullable String framing) {
        this.framing = framing;
        return this;
    }

    public @Nullable String getCoding() {
        return coding;
    }

    public DahdiShowStatusEvent setCoding(@Nullable String coding) {
        this.coding = coding;
        return this;
    }

    public @Nullable String getOptions() {
        return options;
    }

    public DahdiShowStatusEvent setOptions(@Nullable String options) {
        this.options = options;
        return this;
    }

    public @Nullable String getLbo() {
        return lbo;
    }

    public DahdiShowStatusEvent setLbo(@Nullable String lbo) {
        this.lbo = lbo;
        return this;
    }
}
