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

import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskLocalDateTime;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

import java.time.Duration;
import java.time.Instant;

/**
 * Raised when a CDR is generated.
 * <p>
 * The Cdr event is only raised when the cdr_manager backend is loaded and registered with the CDR engine.
 * <p>
 * Asterisk sends the times in its local time zone without the zone; they are read in the time zone given to
 * {@link org.asteriskjava.ami.databind.AsteriskDecoder}, UTC by default.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/Cdr/">Cdr</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/Cdr/">Cdr</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/Cdr/">Cdr</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/Cdr/">Cdr</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class CdrEvent extends ManagerEvent {
    private String accountCode;
    private String source;
    private String destination;
    private String destinationContext;
    @AsteriskName("CallerID")
    private String callerId;
    private String channel;
    private String destinationChannel;
    private String lastApplication;
    private String lastData;
    @AsteriskLocalDateTime
    private Instant startTime;
    @AsteriskLocalDateTime
    private Instant answerTime;
    @AsteriskLocalDateTime
    private Instant endTime;
    @AsteriskDuration
    private Duration duration;
    @AsteriskDuration
    private Duration billableSeconds;
    private Disposition disposition;
    @AsteriskName("AMAFlags")
    private AmaFlags amaFlags;
    @AsteriskName("UniqueID")
    private String uniqueId;
    private String userField;

    public enum Disposition {
        @AsteriskName("NO ANSWER")
        NO_ANSWER,
        FAILED,
        BUSY,
        ANSWERED,
        CONGESTION,
        UNKNOWN,
    }

    /**
     * The account code of the Party A channel.
     */
    public String getAccountCode() {
        return accountCode;
    }

    public CdrEvent setAccountCode(String accountCode) {
        this.accountCode = accountCode;
        return this;
    }

    /**
     * The Caller ID number associated with the Party A in the CDR.
     */
    public String getSource() {
        return source;
    }

    public CdrEvent setSource(String source) {
        this.source = source;
        return this;
    }

    /**
     * The dialplan extension the Party A was executing.
     */
    public String getDestination() {
        return destination;
    }

    public CdrEvent setDestination(String destination) {
        this.destination = destination;
        return this;
    }

    /**
     * The dialplan context the Party A was executing.
     */
    public String getDestinationContext() {
        return destinationContext;
    }

    public CdrEvent setDestinationContext(String destinationContext) {
        this.destinationContext = destinationContext;
        return this;
    }

    /**
     * The Caller ID name associated with the Party A in the CDR.
     */
    public String getCallerId() {
        return callerId;
    }

    public CdrEvent setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    /**
     * The channel name of the Party A.
     */
    public String getChannel() {
        return channel;
    }

    public CdrEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * The channel name of the Party B.
     */
    public String getDestinationChannel() {
        return destinationChannel;
    }

    public CdrEvent setDestinationChannel(String destinationChannel) {
        this.destinationChannel = destinationChannel;
        return this;
    }

    /**
     * The last dialplan application the Party A executed.
     */
    public String getLastApplication() {
        return lastApplication;
    }

    public CdrEvent setLastApplication(String lastApplication) {
        this.lastApplication = lastApplication;
        return this;
    }

    /**
     * The parameters passed to the last dialplan application the Party A executed.
     */
    public String getLastData() {
        return lastData;
    }

    public CdrEvent setLastData(String lastData) {
        this.lastData = lastData;
        return this;
    }

    /**
     * The time the CDR was created.
     */
    public Instant getStartTime() {
        return startTime;
    }

    public CdrEvent setStartTime(Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * The earliest of either the time when Party A answered, or the start time of this CDR.
     */
    public Instant getAnswerTime() {
        return answerTime;
    }

    public CdrEvent setAnswerTime(Instant answerTime) {
        this.answerTime = answerTime;
        return this;
    }

    /**
     * The time when the CDR was finished.
     */
    public Instant getEndTime() {
        return endTime;
    }

    public CdrEvent setEndTime(Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * The time, in seconds, of EndTime - StartTime.
     */
    public Duration getDuration() {
        return duration;
    }

    public CdrEvent setDuration(Duration duration) {
        this.duration = duration;
        return this;
    }

    /**
     * The time, in seconds, of AnswerTime - StartTime.
     */
    public Duration getBillableSeconds() {
        return billableSeconds;
    }

    public CdrEvent setBillableSeconds(Duration billableSeconds) {
        this.billableSeconds = billableSeconds;
        return this;
    }

    /**
     * The final known disposition of the CDR.
     */
    public Disposition getDisposition() {
        return disposition;
    }

    public CdrEvent setDisposition(Disposition disposition) {
        this.disposition = disposition;
        return this;
    }

    /**
     * A flag that informs a billing system how to treat the CDR.
     */
    public AmaFlags getAmaFlags() {
        return amaFlags;
    }

    public CdrEvent setAmaFlags(AmaFlags amaFlags) {
        this.amaFlags = amaFlags;
        return this;
    }

    /**
     * A unique identifier for the Party A channel.
     */
    public String getUniqueId() {
        return uniqueId;
    }

    public CdrEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    /**
     * A user defined field set on the channels.
     */
    public String getUserField() {
        return userField;
    }

    public CdrEvent setUserField(String userField) {
        this.userField = userField;
        return this;
    }
}
