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
import org.jspecify.annotations.Nullable;

/**
 * Raised when an Advice of Charge message is sent at the beginning of a call.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AOC-S/">AOC-S</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AOC-S/">AOC-S</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AOC-S/">AOC-S</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AOC-S/">AOC-S</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("AOC-S")
public class AocSEvent extends AbstractChannelEvent {
    private @Nullable String chargeable;
    private @Nullable String rateType;
    private @Nullable String currency;
    private @Nullable String name;
    private @Nullable String cost;
    private @Nullable String multiplier;
    private @Nullable String chargingType;
    private @Nullable String stepFunction;
    private @Nullable String granularity;
    private @Nullable String length;
    private @Nullable String scale;
    private @Nullable String unit;
    private @Nullable String specialCode;

    public @Nullable String getChargeable() {
        return chargeable;
    }

    public AocSEvent setChargeable(@Nullable String chargeable) {
        this.chargeable = chargeable;
        return this;
    }

    public @Nullable String getRateType() {
        return rateType;
    }

    public AocSEvent setRateType(@Nullable String rateType) {
        this.rateType = rateType;
        return this;
    }

    public @Nullable String getCurrency() {
        return currency;
    }

    public AocSEvent setCurrency(@Nullable String currency) {
        this.currency = currency;
        return this;
    }

    public @Nullable String getName() {
        return name;
    }

    public AocSEvent setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    public @Nullable String getCost() {
        return cost;
    }

    public AocSEvent setCost(@Nullable String cost) {
        this.cost = cost;
        return this;
    }

    public @Nullable String getMultiplier() {
        return multiplier;
    }

    public AocSEvent setMultiplier(@Nullable String multiplier) {
        this.multiplier = multiplier;
        return this;
    }

    public @Nullable String getChargingType() {
        return chargingType;
    }

    public AocSEvent setChargingType(@Nullable String chargingType) {
        this.chargingType = chargingType;
        return this;
    }

    public @Nullable String getStepFunction() {
        return stepFunction;
    }

    public AocSEvent setStepFunction(@Nullable String stepFunction) {
        this.stepFunction = stepFunction;
        return this;
    }

    public @Nullable String getGranularity() {
        return granularity;
    }

    public AocSEvent setGranularity(@Nullable String granularity) {
        this.granularity = granularity;
        return this;
    }

    public @Nullable String getLength() {
        return length;
    }

    public AocSEvent setLength(@Nullable String length) {
        this.length = length;
        return this;
    }

    public @Nullable String getScale() {
        return scale;
    }

    public AocSEvent setScale(@Nullable String scale) {
        this.scale = scale;
        return this;
    }

    public @Nullable String getUnit() {
        return unit;
    }

    public AocSEvent setUnit(@Nullable String unit) {
        this.unit = unit;
        return this;
    }

    public @Nullable String getSpecialCode() {
        return specialCode;
    }

    public AocSEvent setSpecialCode(@Nullable String specialCode) {
        this.specialCode = specialCode;
        return this;
    }
}
