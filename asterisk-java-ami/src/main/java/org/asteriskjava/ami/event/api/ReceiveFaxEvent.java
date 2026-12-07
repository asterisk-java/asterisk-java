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
 * Raised when a receive fax operation has completed.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ReceiveFAX/">ReceiveFAX</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ReceiveFAX/">ReceiveFAX</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ReceiveFAX/">ReceiveFAX</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ReceiveFAX/">ReceiveFAX</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 1.0.0
 */
@AsteriskName("ReceiveFAX")
public class ReceiveFaxEvent extends AbstractChannelEvent {
    @AsteriskName("LocalStationID")
    private @Nullable String localStationId;
    @AsteriskName("RemoteStationID")
    private @Nullable String remoteStationId;
    private @Nullable Integer pagesTransferred;
    private @Nullable String resolution;
    private @Nullable Integer transferRate;
    private @Nullable String fileName;

    /**
     * The value of the LOCALSTATIONID channel variable.
     */
    public @Nullable String getLocalStationId() {
        return localStationId;
    }

    public ReceiveFaxEvent setLocalStationId(@Nullable String localStationId) {
        this.localStationId = localStationId;
        return this;
    }

    /**
     * The value of the REMOTESTATIONID channel variable.
     */
    public @Nullable String getRemoteStationId() {
        return remoteStationId;
    }

    public ReceiveFaxEvent setRemoteStationId(@Nullable String remoteStationId) {
        this.remoteStationId = remoteStationId;
        return this;
    }

    /**
     * The number of pages that have been transferred.
     */
    public @Nullable Integer getPagesTransferred() {
        return pagesTransferred;
    }

    public ReceiveFaxEvent setPagesTransferred(@Nullable Integer pagesTransferred) {
        this.pagesTransferred = pagesTransferred;
        return this;
    }

    /**
     * The negotiated resolution.
     */
    public @Nullable String getResolution() {
        return resolution;
    }

    public ReceiveFaxEvent setResolution(@Nullable String resolution) {
        this.resolution = resolution;
        return this;
    }

    /**
     * The negotiated transfer rate.
     */
    public @Nullable Integer getTransferRate() {
        return transferRate;
    }

    public ReceiveFaxEvent setTransferRate(@Nullable Integer transferRate) {
        this.transferRate = transferRate;
        return this;
    }

    /**
     * The files being affected by the fax operation.
     */
    public @Nullable String getFileName() {
        return fileName;
    }

    public ReceiveFaxEvent setFileName(@Nullable String fileName) {
        this.fileName = fileName;
        return this;
    }
}
