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
    private String chargingAssociation;
    private String number;
    private String plan;
    @AsteriskName("ID")
    private String id;
    private String charge;
    private String type;
    @AsteriskName("BillingID")
    private String billingId;
    private String totalType;
    private String currency;
    private String name;
    private String cost;
    private String multiplier;
    private String units;
    private String numberOf;
    private String typeOf;

    public String getChargingAssociation() {
        return chargingAssociation;
    }

    public AocEEvent setChargingAssociation(String chargingAssociation) {
        this.chargingAssociation = chargingAssociation;
        return this;
    }

    public String getNumber() {
        return number;
    }

    public AocEEvent setNumber(String number) {
        this.number = number;
        return this;
    }

    public String getPlan() {
        return plan;
    }

    public AocEEvent setPlan(String plan) {
        this.plan = plan;
        return this;
    }

    public String getId() {
        return id;
    }

    public AocEEvent setId(String id) {
        this.id = id;
        return this;
    }

    public String getCharge() {
        return charge;
    }

    public AocEEvent setCharge(String charge) {
        this.charge = charge;
        return this;
    }

    public String getType() {
        return type;
    }

    public AocEEvent setType(String type) {
        this.type = type;
        return this;
    }

    public String getBillingId() {
        return billingId;
    }

    public AocEEvent setBillingId(String billingId) {
        this.billingId = billingId;
        return this;
    }

    public String getTotalType() {
        return totalType;
    }

    public AocEEvent setTotalType(String totalType) {
        this.totalType = totalType;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public AocEEvent setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public String getName() {
        return name;
    }

    public AocEEvent setName(String name) {
        this.name = name;
        return this;
    }

    public String getCost() {
        return cost;
    }

    public AocEEvent setCost(String cost) {
        this.cost = cost;
        return this;
    }

    public String getMultiplier() {
        return multiplier;
    }

    public AocEEvent setMultiplier(String multiplier) {
        this.multiplier = multiplier;
        return this;
    }

    public String getUnits() {
        return units;
    }

    public AocEEvent setUnits(String units) {
        this.units = units;
        return this;
    }

    public String getNumberOf() {
        return numberOf;
    }

    public AocEEvent setNumberOf(String numberOf) {
        this.numberOf = numberOf;
        return this;
    }

    public String getTypeOf() {
        return typeOf;
    }

    public AocEEvent setTypeOf(String typeOf) {
        this.typeOf = typeOf;
        return this;
    }
}
