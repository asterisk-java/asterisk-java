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
 * Raised periodically during a fax transmission.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/FAXStatus/">FAXStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/FAXStatus/">FAXStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/FAXStatus/">FAXStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/FAXStatus/">FAXStatus</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Peter Katzmann
 * @since 1.0.0
 */
@AsteriskName("FAXStatus")
public class FaxStatusEvent extends AbstractChannelEvent {
    private @Nullable Operation operation;
    private @Nullable String status;
    @AsteriskName("LocalStationID")
    private @Nullable String localStationId;
    private @Nullable String fileName;

    public enum Operation {
        @AsteriskName("gateway")
        GATEWAY,
        @AsteriskName("receive")
        RECEIVE,
        @AsteriskName("send")
        SEND,
        UNKNOWN,
    }

    public @Nullable Operation getOperation() {
        return operation;
    }

    public FaxStatusEvent setOperation(@Nullable Operation operation) {
        this.operation = operation;
        return this;
    }

    /**
     * A text message describing the current status of the fax.
     */
    public @Nullable String getStatus() {
        return status;
    }

    public FaxStatusEvent setStatus(@Nullable String status) {
        this.status = status;
        return this;
    }

    /**
     * The value of the LOCALSTATIONID channel variable.
     */
    public @Nullable String getLocalStationId() {
        return localStationId;
    }

    public FaxStatusEvent setLocalStationId(@Nullable String localStationId) {
        this.localStationId = localStationId;
        return this;
    }

    /**
     * The files being affected by the fax operation.
     */
    public @Nullable String getFileName() {
        return fileName;
    }

    public FaxStatusEvent setFileName(@Nullable String fileName) {
        this.fileName = fileName;
        return this;
    }
}
