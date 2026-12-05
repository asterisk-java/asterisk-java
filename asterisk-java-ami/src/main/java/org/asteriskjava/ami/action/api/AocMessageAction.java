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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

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
@ExpectedResponse(DefaultActionResponse.class)
public class AocMessageAction extends AbstractManagerAction {
    private String channel;
    private String channelPrefix;
    @AsteriskName("MsgType")
    private MsgType messageType;
    private ChargeType chargeType;
    @AsteriskName("UnitAmount(0)")
    private Integer unitAmount;
    @AsteriskName("UnitType(0)")
    private Integer unitType;
    private String currencyName;
    private Integer currencyAmount;
    private CurrencyMultiplier currencyMultiplier;
    private TotalType totalType;
    @AsteriskName("AOCBillingId")
    private BillingId aocBillingId;
    private Integer chargingAssociationId;
    private String chargingAssociationNumber;
    private Integer chargingAssociationPlan;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private ChargedItem chargedItem;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private RateType rateType;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private Integer time;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private TimeScale timeScale;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private Integer granularity;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private TimeScale granularityTimeScale;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private ChargingType chargingType;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private VolumeUnit volumeUnit;
    @Since({"20.1.0", "22.0.0", "23.0.0", "24.0.0"})
    private Integer code;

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
    public AocMessageAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel name to generate the AOC message on.
     */
    public AocMessageAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getChannelPrefix() {
        return channelPrefix;
    }

    /**
     * Partial channel prefix.
     */
    public AocMessageAction setChannelPrefix(String channelPrefix) {
        this.channelPrefix = channelPrefix;
        return this;
    }

    public MsgType getMessageType() {
        return messageType;
    }

    /**
     * Defines what type of AOC message to create, AOC-S, AOC-D or AOC-E.
     */
    public AocMessageAction setMessageType(MsgType messageType) {
        this.messageType = messageType;
        return this;
    }

    public ChargeType getChargeType() {
        return chargeType;
    }

    /**
     * Defines what kind of charge this message represents for AOC-D and AOC-E.
     */
    public AocMessageAction setChargeType(ChargeType chargeType) {
        this.chargeType = chargeType;
        return this;
    }

    public Integer getUnitAmount() {
        return unitAmount;
    }

    /**
     * This represents the amount of units charged.
     */
    public AocMessageAction setUnitAmount(Integer unitAmount) {
        this.unitAmount = unitAmount;
        return this;
    }

    public Integer getUnitType() {
        return unitType;
    }

    /**
     * Defines the type of unit.
     */
    public AocMessageAction setUnitType(Integer unitType) {
        this.unitType = unitType;
        return this;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    /**
     * Specifies the currency's name.
     */
    public AocMessageAction setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
        return this;
    }

    public Integer getCurrencyAmount() {
        return currencyAmount;
    }

    /**
     * Specifies the charge unit amount as a positive integer.
     */
    public AocMessageAction setCurrencyAmount(Integer currencyAmount) {
        this.currencyAmount = currencyAmount;
        return this;
    }

    public CurrencyMultiplier getCurrencyMultiplier() {
        return currencyMultiplier;
    }

    /**
     * Specifies the currency multiplier.
     */
    public AocMessageAction setCurrencyMultiplier(CurrencyMultiplier currencyMultiplier) {
        this.currencyMultiplier = currencyMultiplier;
        return this;
    }

    public TotalType getTotalType() {
        return totalType;
    }

    /**
     * Defines what kind of AOC-D total is represented.
     */
    public AocMessageAction setTotalType(TotalType totalType) {
        this.totalType = totalType;
        return this;
    }

    public BillingId getAocBillingId() {
        return aocBillingId;
    }

    /**
     * Represents a billing ID associated with an AOC-D or AOC-E message.
     */
    public AocMessageAction setAocBillingId(BillingId aocBillingId) {
        this.aocBillingId = aocBillingId;
        return this;
    }

    public Integer getChargingAssociationId() {
        return chargingAssociationId;
    }

    /**
     * Charging association identifier.
     */
    public AocMessageAction setChargingAssociationId(Integer chargingAssociationId) {
        this.chargingAssociationId = chargingAssociationId;
        return this;
    }

    public String getChargingAssociationNumber() {
        return chargingAssociationNumber;
    }

    /**
     * Represents the charging association party number.
     */
    public AocMessageAction setChargingAssociationNumber(String chargingAssociationNumber) {
        this.chargingAssociationNumber = chargingAssociationNumber;
        return this;
    }

    public Integer getChargingAssociationPlan() {
        return chargingAssociationPlan;
    }

    /**
     * Integer representing the charging plan associated with the ChargingAssociationNumber.
     */
    public AocMessageAction setChargingAssociationPlan(Integer chargingAssociationPlan) {
        this.chargingAssociationPlan = chargingAssociationPlan;
        return this;
    }

    public ChargedItem getChargedItem() {
        return chargedItem;
    }

    /**
     * Defines what part of the call is charged in AOC-S.
     */
    public AocMessageAction setChargedItem(ChargedItem chargedItem) {
        this.chargedItem = chargedItem;
        return this;
    }

    public RateType getRateType() {
        return rateType;
    }

    /**
     * Defines how an AOC-S ChargedItem is charged.
     */
    public AocMessageAction setRateType(RateType rateType) {
        this.rateType = rateType;
        return this;
    }

    public Integer getTime() {
        return time;
    }

    /**
     * Specifies a positive integer which is the amount of time is paid for by one CurrencyAmount.
     */
    public AocMessageAction setTime(Integer time) {
        this.time = time;
        return this;
    }

    public TimeScale getTimeScale() {
        return timeScale;
    }

    /**
     * Specifies the time multiplier.
     */
    public AocMessageAction setTimeScale(TimeScale timeScale) {
        this.timeScale = timeScale;
        return this;
    }

    public Integer getGranularity() {
        return granularity;
    }

    /**
     * Specifies a positive integer which is the size of the charged time increments.
     */
    public AocMessageAction setGranularity(Integer granularity) {
        this.granularity = granularity;
        return this;
    }

    public TimeScale getGranularityTimeScale() {
        return granularityTimeScale;
    }

    /**
     * Specifies the granularity time multiplier.
     */
    public AocMessageAction setGranularityTimeScale(TimeScale granularityTimeScale) {
        this.granularityTimeScale = granularityTimeScale;
        return this;
    }

    public ChargingType getChargingType() {
        return chargingType;
    }

    /**
     * Specifies whether the charge increases continuously with time or in increments of Time or, if provided,
     * Granularity.
     */
    public AocMessageAction setChargingType(ChargingType chargingType) {
        this.chargingType = chargingType;
        return this;
    }

    public VolumeUnit getVolumeUnit() {
        return volumeUnit;
    }

    /**
     * Specifies the quantity of which one unit is paid for by one CurrencyAmount.
     */
    public AocMessageAction setVolumeUnit(VolumeUnit volumeUnit) {
        this.volumeUnit = volumeUnit;
        return this;
    }

    public Integer getCode() {
        return code;
    }

    /**
     * Specifies the charging code, which can be set to a value between 1 and 10.
     */
    public AocMessageAction setCode(Integer code) {
        this.code = code;
        return this;
    }
}
