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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Generate an Advice of Charge message on a channel.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/AOCMessage/">AOCMessage</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/AOCMessage/">AOCMessage</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/AOCMessage/">AOCMessage</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/AOCMessage/">AOCMessage</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AocMessageAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    private @Nullable String channelPrefix;
    @AsteriskName("MsgType")
    private @Nullable MsgType messageType;
    private @Nullable ChargeType chargeType;
    @AsteriskName("UnitAmount(0)")
    private @Nullable Integer unitAmount;
    @AsteriskName("UnitType(0)")
    private @Nullable Integer unitType;
    private @Nullable String currencyName;
    private @Nullable Integer currencyAmount;
    private @Nullable CurrencyMultiplier currencyMultiplier;
    private @Nullable TotalType totalType;
    @AsteriskName("AOCBillingId")
    private @Nullable BillingId aocBillingId;
    private @Nullable Integer chargingAssociationId;
    private @Nullable String chargingAssociationNumber;
    private @Nullable Integer chargingAssociationPlan;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable ChargedItem chargedItem;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable RateType rateType;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable Integer time;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable TimeScale timeScale;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable Integer granularity;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable TimeScale granularityTimeScale;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable ChargingType chargingType;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable VolumeUnit volumeUnit;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable Integer code;

    public enum MsgType {
        S,
        D,
        E,
    }

    public enum ChargeType {
        NA,
        FREE,
        @AsteriskName("Currency")
        CURRENCY,
        @AsteriskName("Unit")
        UNIT,
    }

    public enum CurrencyMultiplier {
        @AsteriskName("OneThousandth")
        ONE_THOUSANDTH,
        @AsteriskName("OneHundredth")
        ONE_HUNDREDTH,
        @AsteriskName("OneTenth")
        ONE_TENTH,
        @AsteriskName("One")
        ONE,
        @AsteriskName("Ten")
        TEN,
        @AsteriskName("Hundred")
        HUNDRED,
        @AsteriskName("Thousand")
        THOUSAND,
    }

    public enum TotalType {
        @AsteriskName("Total")
        TOTAL,
        @AsteriskName("SubTotal")
        SUB_TOTAL,
    }

    public enum BillingId {
        @AsteriskName("Normal")
        NORMAL,
        @AsteriskName("ReverseCharge")
        REVERSE_CHARGE,
        @AsteriskName("CreditCard")
        CREDIT_CARD,
        @AsteriskName("CallFwdUnconditional")
        CALL_FORWARD_UNCONDITIONAL,
        @AsteriskName("CallFwdBusy")
        CALL_FORWARD_BUSY,
        @AsteriskName("CallFwdNoReply")
        CALL_FORWARD_NO_REPLY,
        @AsteriskName("CallDeflection")
        CALL_DEFLECTION,
        @AsteriskName("CallTransfer")
        CALL_TRANSFER,
    }

    public enum ChargedItem {
        NA,
        @AsteriskName("SpecialArrangement")
        SPECIAL_ARRANGEMENT,
        @AsteriskName("BasicCommunication")
        BASIC_COMMUNICATION,
        @AsteriskName("CallAttempt")
        CALL_ATTEMPT,
        @AsteriskName("CallSetup")
        CALL_SETUP,
        @AsteriskName("UserUserInfo")
        USER_USER_INFO,
        @AsteriskName("SupplementaryService")
        SUPPLEMENTARY_SERVICE,
    }

    public enum RateType {
        NA,
        @AsteriskName("Free")
        FREE,
        @AsteriskName("FreeFromBeginning")
        FREE_FROM_BEGINNING,
        @AsteriskName("Duration")
        DURATION,
        @AsteriskName("Flat")
        FLAT,
        @AsteriskName("Volume")
        VOLUME,
        @AsteriskName("SpecialCode")
        SPECIAL_CODE,
    }

    public enum TimeScale {
        @AsteriskName("OneHundredthSecond")
        ONE_HUNDREDTH_SECOND,
        @AsteriskName("OneTenthSecond")
        ONE_TENTH_SECOND,
        @AsteriskName("Second")
        SECOND,
        @AsteriskName("TenSeconds")
        TEN_SECONDS,
        @AsteriskName("Minute")
        MINUTE,
        @AsteriskName("Hour")
        HOUR,
        @AsteriskName("Day")
        DAY,
    }

    public enum ChargingType {
        @AsteriskName("ContinuousCharging")
        CONTINUOUS_CHARGING,
        @AsteriskName("StepFunction")
        STEP_FUNCTION,
    }

    public enum VolumeUnit {
        @AsteriskName("Octet")
        OCTET,
        @AsteriskName("Segment")
        SEGMENT,
        @AsteriskName("Message")
        MESSAGE,
    }

    @Override
    public String getAction() {
        return "AOCMessage";
    }

    @Override
    public AocMessageAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel name to generate the AOC message on.
     */
    public AocMessageAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getChannelPrefix() {
        return channelPrefix;
    }

    /**
     * Partial channel prefix.
     */
    public AocMessageAction setChannelPrefix(@Nullable String channelPrefix) {
        this.channelPrefix = channelPrefix;
        return this;
    }

    public @Nullable MsgType getMessageType() {
        return messageType;
    }

    /**
     * Defines what type of AOC message to create, AOC-S, AOC-D or AOC-E.
     */
    public AocMessageAction setMessageType(@Nullable MsgType messageType) {
        this.messageType = messageType;
        return this;
    }

    public @Nullable ChargeType getChargeType() {
        return chargeType;
    }

    /**
     * Defines what kind of charge this message represents for AOC-D and AOC-E.
     */
    public AocMessageAction setChargeType(@Nullable ChargeType chargeType) {
        this.chargeType = chargeType;
        return this;
    }

    public @Nullable Integer getUnitAmount() {
        return unitAmount;
    }

    /**
     * This represents the amount of units charged.
     */
    public AocMessageAction setUnitAmount(@Nullable Integer unitAmount) {
        this.unitAmount = unitAmount;
        return this;
    }

    public @Nullable Integer getUnitType() {
        return unitType;
    }

    /**
     * Defines the type of unit.
     */
    public AocMessageAction setUnitType(@Nullable Integer unitType) {
        this.unitType = unitType;
        return this;
    }

    public @Nullable String getCurrencyName() {
        return currencyName;
    }

    /**
     * Specifies the currency's name.
     */
    public AocMessageAction setCurrencyName(@Nullable String currencyName) {
        this.currencyName = currencyName;
        return this;
    }

    public @Nullable Integer getCurrencyAmount() {
        return currencyAmount;
    }

    /**
     * Specifies the charge unit amount as a positive integer.
     */
    public AocMessageAction setCurrencyAmount(@Nullable Integer currencyAmount) {
        this.currencyAmount = currencyAmount;
        return this;
    }

    public @Nullable CurrencyMultiplier getCurrencyMultiplier() {
        return currencyMultiplier;
    }

    /**
     * Specifies the currency multiplier.
     */
    public AocMessageAction setCurrencyMultiplier(@Nullable CurrencyMultiplier currencyMultiplier) {
        this.currencyMultiplier = currencyMultiplier;
        return this;
    }

    public @Nullable TotalType getTotalType() {
        return totalType;
    }

    /**
     * Defines what kind of AOC-D total is represented.
     */
    public AocMessageAction setTotalType(@Nullable TotalType totalType) {
        this.totalType = totalType;
        return this;
    }

    public @Nullable BillingId getAocBillingId() {
        return aocBillingId;
    }

    /**
     * Represents a billing ID associated with an AOC-D or AOC-E message.
     */
    public AocMessageAction setAocBillingId(@Nullable BillingId aocBillingId) {
        this.aocBillingId = aocBillingId;
        return this;
    }

    public @Nullable Integer getChargingAssociationId() {
        return chargingAssociationId;
    }

    /**
     * Charging association identifier.
     */
    public AocMessageAction setChargingAssociationId(@Nullable Integer chargingAssociationId) {
        this.chargingAssociationId = chargingAssociationId;
        return this;
    }

    public @Nullable String getChargingAssociationNumber() {
        return chargingAssociationNumber;
    }

    /**
     * Represents the charging association party number.
     */
    public AocMessageAction setChargingAssociationNumber(@Nullable String chargingAssociationNumber) {
        this.chargingAssociationNumber = chargingAssociationNumber;
        return this;
    }

    public @Nullable Integer getChargingAssociationPlan() {
        return chargingAssociationPlan;
    }

    /**
     * Integer representing the charging plan associated with the ChargingAssociationNumber.
     */
    public AocMessageAction setChargingAssociationPlan(@Nullable Integer chargingAssociationPlan) {
        this.chargingAssociationPlan = chargingAssociationPlan;
        return this;
    }

    public @Nullable ChargedItem getChargedItem() {
        return chargedItem;
    }

    /**
     * Defines what part of the call is charged in AOC-S.
     */
    public AocMessageAction setChargedItem(@Nullable ChargedItem chargedItem) {
        this.chargedItem = chargedItem;
        return this;
    }

    public @Nullable RateType getRateType() {
        return rateType;
    }

    /**
     * Defines how an AOC-S ChargedItem is charged.
     */
    public AocMessageAction setRateType(@Nullable RateType rateType) {
        this.rateType = rateType;
        return this;
    }

    public @Nullable Integer getTime() {
        return time;
    }

    /**
     * Specifies a positive integer which is the amount of time is paid for by one CurrencyAmount.
     */
    public AocMessageAction setTime(@Nullable Integer time) {
        this.time = time;
        return this;
    }

    public @Nullable TimeScale getTimeScale() {
        return timeScale;
    }

    /**
     * Specifies the time multiplier.
     */
    public AocMessageAction setTimeScale(@Nullable TimeScale timeScale) {
        this.timeScale = timeScale;
        return this;
    }

    public @Nullable Integer getGranularity() {
        return granularity;
    }

    /**
     * Specifies a positive integer which is the size of the charged time increments.
     */
    public AocMessageAction setGranularity(@Nullable Integer granularity) {
        this.granularity = granularity;
        return this;
    }

    public @Nullable TimeScale getGranularityTimeScale() {
        return granularityTimeScale;
    }

    /**
     * Specifies the granularity time multiplier.
     */
    public AocMessageAction setGranularityTimeScale(@Nullable TimeScale granularityTimeScale) {
        this.granularityTimeScale = granularityTimeScale;
        return this;
    }

    public @Nullable ChargingType getChargingType() {
        return chargingType;
    }

    /**
     * Specifies whether the charge increases continuously with time or in increments of Time or, if provided,
     * Granularity.
     */
    public AocMessageAction setChargingType(@Nullable ChargingType chargingType) {
        this.chargingType = chargingType;
        return this;
    }

    public @Nullable VolumeUnit getVolumeUnit() {
        return volumeUnit;
    }

    /**
     * Specifies the quantity of which one unit is paid for by one CurrencyAmount.
     */
    public AocMessageAction setVolumeUnit(@Nullable VolumeUnit volumeUnit) {
        this.volumeUnit = volumeUnit;
        return this;
    }

    public @Nullable Integer getCode() {
        return code;
    }

    /**
     * Specifies the charging code, which can be set to a value between 1 and 10.
     */
    public AocMessageAction setCode(@Nullable Integer code) {
        this.code = code;
        return this;
    }
}
