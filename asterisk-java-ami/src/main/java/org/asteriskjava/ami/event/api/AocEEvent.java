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
 * Raised when an Advice of Charge message is sent at the end of a call.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AOC-E/">AOC-E</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AOC-E/">AOC-E</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AOC-E/">AOC-E</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AOC-E/">AOC-E</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("AOC-E")
public class AocEEvent extends AbstractChannelEvent {
    private @Nullable String chargingAssociation;
    private @Nullable String number;
    private @Nullable String plan;
    @AsteriskName("ID")
    private @Nullable String id;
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

    public @Nullable String getChargingAssociation() {
        return chargingAssociation;
    }

    public AocEEvent setChargingAssociation(@Nullable String chargingAssociation) {
        this.chargingAssociation = chargingAssociation;
        return this;
    }

    public @Nullable String getNumber() {
        return number;
    }

    public AocEEvent setNumber(@Nullable String number) {
        this.number = number;
        return this;
    }

    public @Nullable String getPlan() {
        return plan;
    }

    public AocEEvent setPlan(@Nullable String plan) {
        this.plan = plan;
        return this;
    }

    public @Nullable String getId() {
        return id;
    }

    public AocEEvent setId(@Nullable String id) {
        this.id = id;
        return this;
    }

    public @Nullable String getCharge() {
        return charge;
    }

    public AocEEvent setCharge(@Nullable String charge) {
        this.charge = charge;
        return this;
    }

    public @Nullable String getType() {
        return type;
    }

    public AocEEvent setType(@Nullable String type) {
        this.type = type;
        return this;
    }

    public @Nullable String getBillingId() {
        return billingId;
    }

    public AocEEvent setBillingId(@Nullable String billingId) {
        this.billingId = billingId;
        return this;
    }

    public @Nullable String getTotalType() {
        return totalType;
    }

    public AocEEvent setTotalType(@Nullable String totalType) {
        this.totalType = totalType;
        return this;
    }

    public @Nullable String getCurrency() {
        return currency;
    }

    public AocEEvent setCurrency(@Nullable String currency) {
        this.currency = currency;
        return this;
    }

    public @Nullable String getName() {
        return name;
    }

    public AocEEvent setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    public @Nullable String getCost() {
        return cost;
    }

    public AocEEvent setCost(@Nullable String cost) {
        this.cost = cost;
        return this;
    }

    public @Nullable String getMultiplier() {
        return multiplier;
    }

    public AocEEvent setMultiplier(@Nullable String multiplier) {
        this.multiplier = multiplier;
        return this;
    }

    public @Nullable String getUnits() {
        return units;
    }

    public AocEEvent setUnits(@Nullable String units) {
        this.units = units;
        return this;
    }

    public @Nullable String getNumberOf() {
        return numberOf;
    }

    public AocEEvent setNumberOf(@Nullable String numberOf) {
        this.numberOf = numberOf;
        return this;
    }

    public @Nullable String getTypeOf() {
        return typeOf;
    }

    public AocEEvent setTypeOf(@Nullable String typeOf) {
        this.typeOf = typeOf;
        return this;
    }
}
