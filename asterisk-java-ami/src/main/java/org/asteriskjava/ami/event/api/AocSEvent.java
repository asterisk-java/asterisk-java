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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;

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
    private String chargeable;
    private String rateType;
    private String currency;
    private String name;
    private String cost;
    private String multiplier;
    private String chargingType;
    private String stepFunction;
    private String granularity;
    private String length;
    private String scale;
    private String unit;
    private String specialCode;

    public String getChargeable() {
        return chargeable;
    }

    public AocSEvent setChargeable(String chargeable) {
        this.chargeable = chargeable;
        return this;
    }

    public String getRateType() {
        return rateType;
    }

    public AocSEvent setRateType(String rateType) {
        this.rateType = rateType;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public AocSEvent setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public String getName() {
        return name;
    }

    public AocSEvent setName(String name) {
        this.name = name;
        return this;
    }

    public String getCost() {
        return cost;
    }

    public AocSEvent setCost(String cost) {
        this.cost = cost;
        return this;
    }

    public String getMultiplier() {
        return multiplier;
    }

    public AocSEvent setMultiplier(String multiplier) {
        this.multiplier = multiplier;
        return this;
    }

    public String getChargingType() {
        return chargingType;
    }

    public AocSEvent setChargingType(String chargingType) {
        this.chargingType = chargingType;
        return this;
    }

    public String getStepFunction() {
        return stepFunction;
    }

    public AocSEvent setStepFunction(String stepFunction) {
        this.stepFunction = stepFunction;
        return this;
    }

    public String getGranularity() {
        return granularity;
    }

    public AocSEvent setGranularity(String granularity) {
        this.granularity = granularity;
        return this;
    }

    public String getLength() {
        return length;
    }

    public AocSEvent setLength(String length) {
        this.length = length;
        return this;
    }

    public String getScale() {
        return scale;
    }

    public AocSEvent setScale(String scale) {
        this.scale = scale;
        return this;
    }

    public String getUnit() {
        return unit;
    }

    public AocSEvent setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    public String getSpecialCode() {
        return specialCode;
    }

    public AocSEvent setSpecialCode(String specialCode) {
        this.specialCode = specialCode;
        return this;
    }
}
