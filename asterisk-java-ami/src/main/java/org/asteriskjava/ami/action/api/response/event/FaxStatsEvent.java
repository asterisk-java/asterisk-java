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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.FaxStatsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code FAXStats}, sent in response to {@link FaxStatsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("FAXStats")
public class FaxStatsEvent extends ManagerEvent {
    private @Nullable Integer currentSessions;
    private @Nullable Integer reservedSessions;
    private @Nullable Integer transmitAttempts;
    private @Nullable Integer receiveAttempts;
    @AsteriskName("CompletedFAXes")
    private @Nullable Integer completedFaxes;
    @AsteriskName("FailedFAXes")
    private @Nullable Integer failedFaxes;

    /**
     * Number of active FAX sessions.
     */
    public @Nullable Integer getCurrentSessions() {
        return currentSessions;
    }

    public FaxStatsEvent setCurrentSessions(@Nullable Integer currentSessions) {
        this.currentSessions = currentSessions;
        return this;
    }

    /**
     * Number of reserved FAX sessions.
     */
    public @Nullable Integer getReservedSessions() {
        return reservedSessions;
    }

    public FaxStatsEvent setReservedSessions(@Nullable Integer reservedSessions) {
        this.reservedSessions = reservedSessions;
        return this;
    }

    /**
     * Total FAX sessions for which Asterisk is/was the transmitter.
     */
    public @Nullable Integer getTransmitAttempts() {
        return transmitAttempts;
    }

    public FaxStatsEvent setTransmitAttempts(@Nullable Integer transmitAttempts) {
        this.transmitAttempts = transmitAttempts;
        return this;
    }

    /**
     * Total FAX sessions for which Asterisk is/was the recipient.
     */
    public @Nullable Integer getReceiveAttempts() {
        return receiveAttempts;
    }

    public FaxStatsEvent setReceiveAttempts(@Nullable Integer receiveAttempts) {
        this.receiveAttempts = receiveAttempts;
        return this;
    }

    /**
     * Total FAX sessions which have been completed successfully.
     */
    public @Nullable Integer getCompletedFaxes() {
        return completedFaxes;
    }

    public FaxStatsEvent setCompletedFaxes(@Nullable Integer completedFaxes) {
        this.completedFaxes = completedFaxes;
        return this;
    }

    /**
     * Total FAX sessions which failed to complete successfully.
     */
    public @Nullable Integer getFailedFaxes() {
        return failedFaxes;
    }

    public FaxStatsEvent setFailedFaxes(@Nullable Integer failedFaxes) {
        this.failedFaxes = failedFaxes;
        return this;
    }
}
