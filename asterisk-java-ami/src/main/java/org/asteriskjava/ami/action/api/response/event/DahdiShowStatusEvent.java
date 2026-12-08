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

/**
 * Event {@code DAHDIShowStatus}, sent in response to {@link DahdiShowStatusAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
@AsteriskName("DAHDIShowStatus")
public class DahdiShowStatusEvent extends ManagerEvent {
    private Integer span;
    private String description;
    private String alarms;
    @AsteriskName("IRQ")
    private Integer irq;
    @AsteriskName("bpviol")
    private Integer bipolarViolations;
    @AsteriskName("CRC")
    private Integer crc;
    private String framing;
    private String coding;
    private String options;
    @AsteriskName("LBO")
    private String lbo;

    public Integer getSpan() {
        return span;
    }

    public DahdiShowStatusEvent setSpan(Integer span) {
        this.span = span;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DahdiShowStatusEvent setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getAlarms() {
        return alarms;
    }

    public DahdiShowStatusEvent setAlarms(String alarms) {
        this.alarms = alarms;
        return this;
    }

    public Integer getIrq() {
        return irq;
    }

    public DahdiShowStatusEvent setIrq(Integer irq) {
        this.irq = irq;
        return this;
    }

    public Integer getBipolarViolations() {
        return bipolarViolations;
    }

    public DahdiShowStatusEvent setBipolarViolations(Integer bipolarViolations) {
        this.bipolarViolations = bipolarViolations;
        return this;
    }

    public Integer getCrc() {
        return crc;
    }

    public DahdiShowStatusEvent setCrc(Integer crc) {
        this.crc = crc;
        return this;
    }

    public String getFraming() {
        return framing;
    }

    public DahdiShowStatusEvent setFraming(String framing) {
        this.framing = framing;
        return this;
    }

    public String getCoding() {
        return coding;
    }

    public DahdiShowStatusEvent setCoding(String coding) {
        this.coding = coding;
        return this;
    }

    public String getOptions() {
        return options;
    }

    public DahdiShowStatusEvent setOptions(String options) {
        this.options = options;
        return this;
    }

    public String getLbo() {
        return lbo;
    }

    public DahdiShowStatusEvent setLbo(String lbo) {
        this.lbo = lbo;
        return this;
    }
}
