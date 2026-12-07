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
import org.asteriskjava.core.ChannelState;
import org.asteriskjava.core.annotation.Since;

import java.util.Map;

/**
 * Raised when a dial action has completed.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/DialEnd/">DialEnd</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/DialEnd/">DialEnd</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/DialEnd/">DialEnd</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/DialEnd/">DialEnd</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @author Adrian Videanu
 * @since 1.0.0
 */
public class DialEndEvent extends AbstractChannelEvent {
    private String destChannel;
    private ChannelState destChannelState;
    @AsteriskName("DestChannelStateDesc")
    private String destChannelStateDescription;
    @AsteriskName("DestCallerIDNum")
    private String destCallerIdNum;
    @AsteriskName("DestCallerIDName")
    private String destCallerIdName;
    private String destConnectedLineNum;
    private String destConnectedLineName;
    private String destLanguage;
    private String destAccountCode;
    private String destContext;
    @AsteriskName("DestExten")
    private String destExtension;
    private Integer destPriority;
    @AsteriskName("DestUniqueid")
    private String destUniqueId;
    @AsteriskName("DestLinkedid")
    private String destLinkedId;
    @Since({"20.10.0", "22.0.0", "23.0.0", "24.0.0"})
    @AsteriskName("DestTenantid")
    private String destTenantId;
    @AsteriskName("DestChanVariable")
    private Map<String, String> destChannelVariables;
    private DialStatus dialStatus;
    private String forward;

    /**
     * Name of the dialed channel.
     */
    public String getDestChannel() {
        return destChannel;
    }

    public DialEndEvent setDestChannel(String destChannel) {
        this.destChannel = destChannel;
        return this;
    }

    /**
     * State of the dialed channel.
     */
    public ChannelState getDestChannelState() {
        return destChannelState;
    }

    public DialEndEvent setDestChannelState(ChannelState destChannelState) {
        this.destChannelState = destChannelState;
        return this;
    }

    /**
     * State of the dialed channel as text, e.g. {@code Up}.
     */
    public String getDestChannelStateDescription() {
        return destChannelStateDescription;
    }

    public DialEndEvent setDestChannelStateDescription(String destChannelStateDescription) {
        this.destChannelStateDescription = destChannelStateDescription;
        return this;
    }

    /**
     * Caller ID number of the dialed channel, {@code <unknown>} when not set.
     */
    public String getDestCallerIdNum() {
        return destCallerIdNum;
    }

    public DialEndEvent setDestCallerIdNum(String destCallerIdNum) {
        this.destCallerIdNum = destCallerIdNum;
        return this;
    }

    /**
     * Caller ID name of the dialed channel, {@code <unknown>} when not set.
     */
    public String getDestCallerIdName() {
        return destCallerIdName;
    }

    public DialEndEvent setDestCallerIdName(String destCallerIdName) {
        this.destCallerIdName = destCallerIdName;
        return this;
    }

    /**
     * Connected line number of the dialed channel, {@code <unknown>} when not set.
     */
    public String getDestConnectedLineNum() {
        return destConnectedLineNum;
    }

    public DialEndEvent setDestConnectedLineNum(String destConnectedLineNum) {
        this.destConnectedLineNum = destConnectedLineNum;
        return this;
    }

    /**
     * Connected line name of the dialed channel, {@code <unknown>} when not set.
     */
    public String getDestConnectedLineName() {
        return destConnectedLineName;
    }

    public DialEndEvent setDestConnectedLineName(String destConnectedLineName) {
        this.destConnectedLineName = destConnectedLineName;
        return this;
    }

    /**
     * Language of the dialed channel.
     */
    public String getDestLanguage() {
        return destLanguage;
    }

    public DialEndEvent setDestLanguage(String destLanguage) {
        this.destLanguage = destLanguage;
        return this;
    }

    /**
     * Account code of the dialed channel.
     */
    public String getDestAccountCode() {
        return destAccountCode;
    }

    public DialEndEvent setDestAccountCode(String destAccountCode) {
        this.destAccountCode = destAccountCode;
        return this;
    }

    /**
     * Dialplan context of the dialed channel.
     */
    public String getDestContext() {
        return destContext;
    }

    public DialEndEvent setDestContext(String destContext) {
        this.destContext = destContext;
        return this;
    }

    /**
     * Dialplan extension of the dialed channel.
     */
    public String getDestExtension() {
        return destExtension;
    }

    public DialEndEvent setDestExtension(String destExtension) {
        this.destExtension = destExtension;
        return this;
    }

    /**
     * Dialplan priority of the dialed channel.
     */
    public Integer getDestPriority() {
        return destPriority;
    }

    public DialEndEvent setDestPriority(Integer destPriority) {
        this.destPriority = destPriority;
        return this;
    }

    /**
     * Unique id of the dialed channel.
     */
    public String getDestUniqueId() {
        return destUniqueId;
    }

    public DialEndEvent setDestUniqueId(String destUniqueId) {
        this.destUniqueId = destUniqueId;
        return this;
    }

    /**
     * Unique id of the oldest channel associated with the dialed channel.
     */
    public String getDestLinkedId() {
        return destLinkedId;
    }

    public DialEndEvent setDestLinkedId(String destLinkedId) {
        this.destLinkedId = destLinkedId;
        return this;
    }

    /**
     * Tenant id of the dialed channel, present when set.
     */
    public String getDestTenantId() {
        return destTenantId;
    }

    public DialEndEvent setDestTenantId(String destTenantId) {
        this.destTenantId = destTenantId;
        return this;
    }

    /**
     * Variables of the dialed channel listed in {@code channelvars} of {@code manager.conf}, by name.
     */
    public Map<String, String> getDestChannelVariables() {
        return destChannelVariables;
    }

    public DialEndEvent setDestChannelVariables(Map<String, String> destChannelVariables) {
        this.destChannelVariables = destChannelVariables;
        return this;
    }

    /**
     * The result of the dial operation.
     */
    public DialStatus getDialStatus() {
        return dialStatus;
    }

    public DialEndEvent setDialStatus(DialStatus dialStatus) {
        this.dialStatus = dialStatus;
        return this;
    }

    /**
     * If the call was forwarded, where the call was forwarded to.
     */
    public String getForward() {
        return forward;
    }

    public DialEndEvent setForward(String forward) {
        this.forward = forward;
        return this;
    }
}
