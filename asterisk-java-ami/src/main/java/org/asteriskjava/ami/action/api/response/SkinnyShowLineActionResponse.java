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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.SkinnyShowLineAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Corresponds to a {@link SkinnyShowLineAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SkinnyShowLineActionResponse extends ManagerActionResponse {
    @AsteriskName("Channeltype")
    private String channelType;
    private String objectName;
    private String channelObjectType;
    private String device;
    private String lineLabel;
    private String extension;
    private String context;
    private String callGroup;
    private String pickupGroup;
    private String namedCallGroup;
    private String namedPickupGroup;
    private String language;
    @AsteriskName("Accountcode")
    private String accountCode;
    @AsteriskName("AMAflags")
    private String amaFlags;
    @AsteriskName("Callerid")
    private String callerId;
    private Boolean hideCallerId;
    @AsteriskName("CFwdAll")
    private String callForwardAll;
    @AsteriskName("CFwdBusy")
    private String callForwardBusy;
    @AsteriskName("CFwdNoAnswer")
    private String callForwardNoAnswer;
    private String voicemailBox;
    private String voicemailNumber;
    @AsteriskName("MWIblink")
    private Boolean mwiBlink;
    private String regExtension;
    @AsteriskName("Regcontext")
    private String regContext;
    @AsteriskName("MoHInterpret")
    private String mohInterpret;
    @AsteriskName("MoHSuggest")
    private String mohSuggest;
    @AsteriskName("LastDialedNr")
    private String lastDialedNumber;
    @AsteriskName("LastCallerID")
    private String lastCallerId;
    private Boolean transfer;
    @AsteriskName("Callwaiting")
    private Boolean callWaiting;
    @AsteriskName("3WayCalling")
    private Boolean threeWayCalling;
    private Boolean canForward;
    private Boolean doNotDisturb;
    @AsteriskName("NAT")
    private Boolean nat;
    @AsteriskName("immediate")
    private Boolean immediate;
    private String group;
    @AsteriskName("Parkinglot")
    private String parkingLot;
    private String codecs;

    public String getChannelType() {
        return channelType;
    }

    public SkinnyShowLineActionResponse setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }

    public String getObjectName() {
        return objectName;
    }

    public SkinnyShowLineActionResponse setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    public String getChannelObjectType() {
        return channelObjectType;
    }

    public SkinnyShowLineActionResponse setChannelObjectType(String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public String getDevice() {
        return device;
    }

    public SkinnyShowLineActionResponse setDevice(String device) {
        this.device = device;
        return this;
    }

    public String getLineLabel() {
        return lineLabel;
    }

    public SkinnyShowLineActionResponse setLineLabel(String lineLabel) {
        this.lineLabel = lineLabel;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    public SkinnyShowLineActionResponse setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getContext() {
        return context;
    }

    public SkinnyShowLineActionResponse setContext(String context) {
        this.context = context;
        return this;
    }

    public String getCallGroup() {
        return callGroup;
    }

    public SkinnyShowLineActionResponse setCallGroup(String callGroup) {
        this.callGroup = callGroup;
        return this;
    }

    public String getPickupGroup() {
        return pickupGroup;
    }

    public SkinnyShowLineActionResponse setPickupGroup(String pickupGroup) {
        this.pickupGroup = pickupGroup;
        return this;
    }

    public String getNamedCallGroup() {
        return namedCallGroup;
    }

    public SkinnyShowLineActionResponse setNamedCallGroup(String namedCallGroup) {
        this.namedCallGroup = namedCallGroup;
        return this;
    }

    public String getNamedPickupGroup() {
        return namedPickupGroup;
    }

    public SkinnyShowLineActionResponse setNamedPickupGroup(String namedPickupGroup) {
        this.namedPickupGroup = namedPickupGroup;
        return this;
    }

    public String getLanguage() {
        return language;
    }

    public SkinnyShowLineActionResponse setLanguage(String language) {
        this.language = language;
        return this;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public SkinnyShowLineActionResponse setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    public String getAmaFlags() {
        return amaFlags;
    }

    public SkinnyShowLineActionResponse setAmaFlags(String amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    public String getCallerId() {
        return callerId;
    }

    public SkinnyShowLineActionResponse setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    public Boolean getHideCallerId() {
        return hideCallerId;
    }

    public SkinnyShowLineActionResponse setHideCallerId(Boolean hideCallerId) {
        this.hideCallerId = hideCallerId;
        return this;
    }

    public String getCallForwardAll() {
        return callForwardAll;
    }

    public SkinnyShowLineActionResponse setCallForwardAll(String callForwardAll) {
        this.callForwardAll = callForwardAll;
        return this;
    }

    public String getCallForwardBusy() {
        return callForwardBusy;
    }

    public SkinnyShowLineActionResponse setCallForwardBusy(String callForwardBusy) {
        this.callForwardBusy = callForwardBusy;
        return this;
    }

    public String getCallForwardNoAnswer() {
        return callForwardNoAnswer;
    }

    public SkinnyShowLineActionResponse setCallForwardNoAnswer(String callForwardNoAnswer) {
        this.callForwardNoAnswer = callForwardNoAnswer;
        return this;
    }

    public String getVoicemailBox() {
        return voicemailBox;
    }

    public SkinnyShowLineActionResponse setVoicemailBox(String voicemailBox) {
        this.voicemailBox = voicemailBox;
        return this;
    }

    public String getVoicemailNumber() {
        return voicemailNumber;
    }

    public SkinnyShowLineActionResponse setVoicemailNumber(String voicemailNumber) {
        this.voicemailNumber = voicemailNumber;
        return this;
    }

    public Boolean getMwiBlink() {
        return mwiBlink;
    }

    public SkinnyShowLineActionResponse setMwiBlink(Boolean mwiBlink) {
        this.mwiBlink = mwiBlink;
        return this;
    }

    public String getRegExtension() {
        return regExtension;
    }

    public SkinnyShowLineActionResponse setRegExtension(String regExtension) {
        this.regExtension = regExtension;
        return this;
    }

    public String getRegContext() {
        return regContext;
    }

    public SkinnyShowLineActionResponse setRegContext(String regContext) {
        this.regContext = regContext;
        return this;
    }

    public String getMohInterpret() {
        return mohInterpret;
    }

    public SkinnyShowLineActionResponse setMohInterpret(String mohInterpret) {
        this.mohInterpret = mohInterpret;
        return this;
    }

    public String getMohSuggest() {
        return mohSuggest;
    }

    public SkinnyShowLineActionResponse setMohSuggest(String mohSuggest) {
        this.mohSuggest = mohSuggest;
        return this;
    }

    public String getLastDialedNumber() {
        return lastDialedNumber;
    }

    public SkinnyShowLineActionResponse setLastDialedNumber(String lastDialedNumber) {
        this.lastDialedNumber = lastDialedNumber;
        return this;
    }

    public String getLastCallerId() {
        return lastCallerId;
    }

    public SkinnyShowLineActionResponse setLastCallerId(String lastCallerId) {
        this.lastCallerId = lastCallerId;
        return this;
    }

    public Boolean getTransfer() {
        return transfer;
    }

    public SkinnyShowLineActionResponse setTransfer(Boolean transfer) {
        this.transfer = transfer;
        return this;
    }

    public Boolean getCallWaiting() {
        return callWaiting;
    }

    public SkinnyShowLineActionResponse setCallWaiting(Boolean callWaiting) {
        this.callWaiting = callWaiting;
        return this;
    }

    public Boolean getThreeWayCalling() {
        return threeWayCalling;
    }

    public SkinnyShowLineActionResponse setThreeWayCalling(Boolean threeWayCalling) {
        this.threeWayCalling = threeWayCalling;
        return this;
    }

    public Boolean getCanForward() {
        return canForward;
    }

    public SkinnyShowLineActionResponse setCanForward(Boolean canForward) {
        this.canForward = canForward;
        return this;
    }

    public Boolean getDoNotDisturb() {
        return doNotDisturb;
    }

    public SkinnyShowLineActionResponse setDoNotDisturb(Boolean doNotDisturb) {
        this.doNotDisturb = doNotDisturb;
        return this;
    }

    public Boolean getNat() {
        return nat;
    }

    public SkinnyShowLineActionResponse setNat(Boolean nat) {
        this.nat = nat;
        return this;
    }

    public Boolean getImmediate() {
        return immediate;
    }

    public SkinnyShowLineActionResponse setImmediate(Boolean immediate) {
        this.immediate = immediate;
        return this;
    }

    public String getGroup() {
        return group;
    }

    public SkinnyShowLineActionResponse setGroup(String group) {
        this.group = group;
        return this;
    }

    public String getParkingLot() {
        return parkingLot;
    }

    public SkinnyShowLineActionResponse setParkingLot(String parkingLot) {
        this.parkingLot = parkingLot;
        return this;
    }

    public String getCodecs() {
        return codecs;
    }

    public SkinnyShowLineActionResponse setCodecs(String codecs) {
        this.codecs = codecs;
        return this;
    }
}
