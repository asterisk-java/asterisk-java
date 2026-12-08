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
 * Raised when an Advice of Charge message is sent during a call.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AOC-D/">AOC-D</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AOC-D/">AOC-D</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AOC-D/">AOC-D</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AOC-D/">AOC-D</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("AOC-D")
public class AocDEvent extends AbstractChannelEvent {
    private @Nullable String charge;
    private @Nullable String type;
    @AsteriskName("BillingID")
    private @Nullable String billingId;
    private @Nullable String totalType;
    private @Nullable String currency;
    private @Nullable String name;
    private @Nullable String cost;
    private @Nullable String multiplier;
    private @Nullable String units;
    private @Nullable String numberOf;
    private @Nullable String typeOf;

    public @Nullable String getCharge() {
        return charge;
    }

    public AocDEvent setCharge(@Nullable String charge) {
        this.charge = charge;
        return this;
    }

    public @Nullable String getType() {
        return type;
    }

    public AocDEvent setType(@Nullable String type) {
        this.type = type;
        return this;
    }

    public @Nullable String getBillingId() {
        return billingId;
    }

    public AocDEvent setBillingId(@Nullable String billingId) {
        this.billingId = billingId;
        return this;
    }

    public @Nullable String getTotalType() {
        return totalType;
    }

    public AocDEvent setTotalType(@Nullable String totalType) {
        this.totalType = totalType;
        return this;
    }

    public @Nullable String getCurrency() {
        return currency;
    }

    public AocDEvent setCurrency(@Nullable String currency) {
        this.currency = currency;
        return this;
    }

    public @Nullable String getName() {
        return name;
    }

    public AocDEvent setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    public @Nullable String getCost() {
        return cost;
    }

    public AocDEvent setCost(@Nullable String cost) {
        this.cost = cost;
        return this;
    }

    public @Nullable String getMultiplier() {
        return multiplier;
    }

    public AocDEvent setMultiplier(@Nullable String multiplier) {
        this.multiplier = multiplier;
        return this;
    }

    public @Nullable String getUnits() {
        return units;
    }

    public AocDEvent setUnits(@Nullable String units) {
        this.units = units;
        return this;
    }

    public @Nullable String getNumberOf() {
        return numberOf;
    }

    public AocDEvent setNumberOf(@Nullable String numberOf) {
        this.numberOf = numberOf;
        return this;
    }

    public @Nullable String getTypeOf() {
        return typeOf;
    }

    public AocDEvent setTypeOf(@Nullable String typeOf) {
        this.typeOf = typeOf;
        return this;
    }
}
