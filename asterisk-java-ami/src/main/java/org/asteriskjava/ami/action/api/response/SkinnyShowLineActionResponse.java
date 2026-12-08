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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.SkinnyShowLineAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link SkinnyShowLineAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SkinnyShowLineActionResponse extends ManagerActionResponse {
    @AsteriskName("Channeltype")
    private @Nullable String channelType;
    private @Nullable String objectName;
    private @Nullable String channelObjectType;
    private @Nullable String device;
    private @Nullable String lineLabel;
    private @Nullable String extension;
    private @Nullable String context;
    private @Nullable String callGroup;
    private @Nullable String pickupGroup;
    private @Nullable String namedCallGroup;
    private @Nullable String namedPickupGroup;
    private @Nullable String language;
    @AsteriskName("Accountcode")
    private @Nullable String accountCode;
    @AsteriskName("AMAflags")
    private @Nullable String amaFlags;
    @AsteriskName("Callerid")
    private @Nullable String callerId;
    private @Nullable Boolean hideCallerId;
    @AsteriskName("CFwdAll")
    private @Nullable String callForwardAll;
    @AsteriskName("CFwdBusy")
    private @Nullable String callForwardBusy;
    @AsteriskName("CFwdNoAnswer")
    private @Nullable String callForwardNoAnswer;
    private @Nullable String voicemailBox;
    private @Nullable String voicemailNumber;
    @AsteriskName("MWIblink")
    private @Nullable Boolean mwiBlink;
    private @Nullable String regExtension;
    @AsteriskName("Regcontext")
    private @Nullable String regContext;
    @AsteriskName("MoHInterpret")
    private @Nullable String mohInterpret;
    @AsteriskName("MoHSuggest")
    private @Nullable String mohSuggest;
    @AsteriskName("LastDialedNr")
    private @Nullable String lastDialedNumber;
    @AsteriskName("LastCallerID")
    private @Nullable String lastCallerId;
    private @Nullable Boolean transfer;
    @AsteriskName("Callwaiting")
    private @Nullable Boolean callWaiting;
    @AsteriskName("3WayCalling")
    private @Nullable Boolean threeWayCalling;
    private @Nullable Boolean canForward;
    private @Nullable Boolean doNotDisturb;
    @AsteriskName("NAT")
    private @Nullable Boolean nat;
    @AsteriskName("immediate")
    private @Nullable Boolean immediate;
    private @Nullable String group;
    @AsteriskName("Parkinglot")
    private @Nullable String parkingLot;
    private @Nullable String codecs;

    public @Nullable String getChannelType() {
        return channelType;
    }

    public SkinnyShowLineActionResponse setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    public @Nullable String getObjectName() {
        return objectName;
    }

    public SkinnyShowLineActionResponse setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    public @Nullable String getChannelObjectType() {
        return channelObjectType;
    }

    public SkinnyShowLineActionResponse setChannelObjectType(@Nullable String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public @Nullable String getDevice() {
        return device;
    }

    public SkinnyShowLineActionResponse setDevice(@Nullable String device) {
        this.device = device;
        return this;
    }

    public @Nullable String getLineLabel() {
        return lineLabel;
    }

    public SkinnyShowLineActionResponse setLineLabel(@Nullable String lineLabel) {
        this.lineLabel = lineLabel;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    public SkinnyShowLineActionResponse setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public SkinnyShowLineActionResponse setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getCallGroup() {
        return callGroup;
    }

    public SkinnyShowLineActionResponse setCallGroup(@Nullable String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    public @Nullable String getPickupGroup() {
        return pickupGroup;
    }

    public SkinnyShowLineActionResponse setPickupGroup(@Nullable String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    public @Nullable String getNamedCallGroup() {
        return namedCallGroup;
    }

    public SkinnyShowLineActionResponse setNamedCallGroup(@Nullable String namedCallGroup) {
        this.namedCallGroup = namedCallGroup;
        return this;
    }

    public @Nullable String getNamedPickupGroup() {
        return namedPickupGroup;
    }

    public SkinnyShowLineActionResponse setNamedPickupGroup(@Nullable String namedPickupGroup) {
        this.namedPickupGroup = namedPickupGroup;
        return this;
    }

    public @Nullable String getLanguage() {
        return language;
    }

    public SkinnyShowLineActionResponse setLanguage(@Nullable String language) {
        this.language = language;
        return this;
    }

    public @Nullable String getAccountCode() {
        return accountCode;
    }

    public SkinnyShowLineActionResponse setAccountCode(@Nullable String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public @Nullable String getAmaFlags() {
        return amaFlags;
    }

    public SkinnyShowLineActionResponse setAmaFlags(@Nullable String amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    public @Nullable String getCallerId() {
        return callerId;
    }

    public SkinnyShowLineActionResponse setCallerId(@Nullable String callerId) {
        this.callerId = callerId;
        return this;
    }

    public @Nullable Boolean getHideCallerId() {
        return hideCallerId;
    }

    public SkinnyShowLineActionResponse setHideCallerId(@Nullable Boolean hideCallerId) {
        this.hideCallerId = hideCallerId;
        return this;
    }

    public @Nullable String getCallForwardAll() {
        return callForwardAll;
    }

    public SkinnyShowLineActionResponse setCallForwardAll(@Nullable String callForwardAll) {
        this.callForwardAll = callForwardAll;
        return this;
    }

    public @Nullable String getCallForwardBusy() {
        return callForwardBusy;
    }

    public SkinnyShowLineActionResponse setCallForwardBusy(@Nullable String callForwardBusy) {
        this.callForwardBusy = callForwardBusy;
        return this;
    }

    public @Nullable String getCallForwardNoAnswer() {
        return callForwardNoAnswer;
    }

    public SkinnyShowLineActionResponse setCallForwardNoAnswer(@Nullable String callForwardNoAnswer) {
        this.callForwardNoAnswer = callForwardNoAnswer;
        return this;
    }

    public @Nullable String getVoicemailBox() {
        return voicemailBox;
    }

    public SkinnyShowLineActionResponse setVoicemailBox(@Nullable String voicemailBox) {
        this.voicemailBox = voicemailBox;
        return this;
    }

    public @Nullable String getVoicemailNumber() {
        return voicemailNumber;
    }

    public SkinnyShowLineActionResponse setVoicemailNumber(@Nullable String voicemailNumber) {
        this.voicemailNumber = voicemailNumber;
        return this;
    }

    public @Nullable Boolean getMwiBlink() {
        return mwiBlink;
    }

    public SkinnyShowLineActionResponse setMwiBlink(@Nullable Boolean mwiBlink) {
        this.mwiBlink = mwiBlink;
        return this;
    }

    public @Nullable String getRegExtension() {
        return regExtension;
    }

    public SkinnyShowLineActionResponse setRegExtension(@Nullable String regExtension) {
        this.regExtension = regExtension;
        return this;
    }

    public @Nullable String getRegContext() {
        return regContext;
    }

    public SkinnyShowLineActionResponse setRegContext(@Nullable String regContext) {
        this.regContext = regContext;
        return this;
    }

    public @Nullable String getMohInterpret() {
        return mohInterpret;
    }

    public SkinnyShowLineActionResponse setMohInterpret(@Nullable String mohInterpret) {
        this.mohInterpret = mohInterpret;
        return this;
    }

    public @Nullable String getMohSuggest() {
        return mohSuggest;
    }

    public SkinnyShowLineActionResponse setMohSuggest(@Nullable String mohSuggest) {
        this.mohSuggest = mohSuggest;
        return this;
    }

    public @Nullable String getLastDialedNumber() {
        return lastDialedNumber;
    }

    public SkinnyShowLineActionResponse setLastDialedNumber(@Nullable String lastDialedNumber) {
        this.lastDialedNumber = lastDialedNumber;
        return this;
    }

    public @Nullable String getLastCallerId() {
        return lastCallerId;
    }

    public SkinnyShowLineActionResponse setLastCallerId(@Nullable String lastCallerId) {
        this.lastCallerId = lastCallerId;
        return this;
    }

    public @Nullable Boolean getTransfer() {
        return transfer;
    }

    public SkinnyShowLineActionResponse setTransfer(@Nullable Boolean transfer) {
        this.transfer = transfer;
        return this;
    }

    public @Nullable Boolean getCallWaiting() {
        return callWaiting;
    }

    public SkinnyShowLineActionResponse setCallWaiting(@Nullable Boolean callWaiting) {
        this.callWaiting = callWaiting;
        return this;
    }

    public @Nullable Boolean getThreeWayCalling() {
        return threeWayCalling;
    }

    public SkinnyShowLineActionResponse setThreeWayCalling(@Nullable Boolean threeWayCalling) {
        this.threeWayCalling = threeWayCalling;
        return this;
    }

    public @Nullable Boolean getCanForward() {
        return canForward;
    }

    public SkinnyShowLineActionResponse setCanForward(@Nullable Boolean canForward) {
        this.canForward = canForward;
        return this;
    }

    public @Nullable Boolean getDoNotDisturb() {
        return doNotDisturb;
    }

    public SkinnyShowLineActionResponse setDoNotDisturb(@Nullable Boolean doNotDisturb) {
        this.doNotDisturb = doNotDisturb;
        return this;
    }

    public @Nullable Boolean getNat() {
        return nat;
    }

    public SkinnyShowLineActionResponse setNat(@Nullable Boolean nat) {
        this.nat = nat;
        return this;
    }

    public @Nullable Boolean getImmediate() {
        return immediate;
    }

    public SkinnyShowLineActionResponse setImmediate(@Nullable Boolean immediate) {
        this.immediate = immediate;
        return this;
    }

    public @Nullable String getGroup() {
        return group;
    }

    public SkinnyShowLineActionResponse setGroup(@Nullable String group) {
        this.group = group;
        return this;
    }

    public @Nullable String getParkingLot() {
        return parkingLot;
    }

    public SkinnyShowLineActionResponse setParkingLot(@Nullable String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    public @Nullable String getCodecs() {
        return codecs;
    }

    public SkinnyShowLineActionResponse setCodecs(@Nullable String codecs) {
        this.codecs = codecs;
        return this;
    }
}
