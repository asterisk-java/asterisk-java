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

import org.asteriskjava.ami.action.api.FaxSessionAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code FAXSession}, sent in response to {@link FaxSessionAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("FAXSession")
public class FaxSessionEvent extends ManagerEvent {
    private @Nullable Integer sessionNumber;
    private @Nullable String operation;
    private @Nullable String state;
    private @Nullable Boolean errorCorrectionMode;
    private @Nullable Integer dataRate;
    private @Nullable String imageResolution;
    private @Nullable Integer pageNumber;
    private @Nullable String fileName;
    private @Nullable Integer pagesTransmitted;
    private @Nullable Integer pagesReceived;
    private @Nullable Integer totalBadLines;

    /**
     * The numerical identifier for this particular session.
     */
    public @Nullable Integer getSessionNumber() {
        return sessionNumber;
    }

    public FaxSessionEvent setSessionNumber(@Nullable Integer sessionNumber) {
        this.sessionNumber = sessionNumber;
        return this;
    }

    /**
     * FAX session operation type.
     */
    public @Nullable String getOperation() {
        return operation;
    }

    public FaxSessionEvent setOperation(@Nullable String operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Current state of the FAX session.
     */
    public @Nullable String getState() {
        return state;
    }

    public FaxSessionEvent setState(@Nullable String state) {
        this.state = state;
        return this;
    }

    /**
     * Whether error correcting mode is enabled for the FAX session.
     */
    public @Nullable Boolean getErrorCorrectionMode() {
        return errorCorrectionMode;
    }

    public FaxSessionEvent setErrorCorrectionMode(@Nullable Boolean errorCorrectionMode) {
        this.errorCorrectionMode = errorCorrectionMode;
        return this;
    }

    /**
     * Bit rate of the FAX.
     */
    public @Nullable Integer getDataRate() {
        return dataRate;
    }

    public FaxSessionEvent setDataRate(@Nullable Integer dataRate) {
        this.dataRate = dataRate;
        return this;
    }

    /**
     * Resolution of each page of the FAX.
     */
    public @Nullable String getImageResolution() {
        return imageResolution;
    }

    public FaxSessionEvent setImageResolution(@Nullable String imageResolution) {
        this.imageResolution = imageResolution;
        return this;
    }

    /**
     * Current number of pages transferred during this FAX session.
     */
    public @Nullable Integer getPageNumber() {
        return pageNumber;
    }

    public FaxSessionEvent setPageNumber(@Nullable Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    /**
     * Filename of the image being sent/received for this FAX session.
     */
    public @Nullable String getFileName() {
        return fileName;
    }

    public FaxSessionEvent setFileName(@Nullable String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * Total number of pages sent during this session.
     */
    public @Nullable Integer getPagesTransmitted() {
        return pagesTransmitted;
    }

    public FaxSessionEvent setPagesTransmitted(@Nullable Integer pagesTransmitted) {
        this.pagesTransmitted = pagesTransmitted;
        return this;
    }

    /**
     * Total number of pages received during this session.
     */
    public @Nullable Integer getPagesReceived() {
        return pagesReceived;
    }

    public FaxSessionEvent setPagesReceived(@Nullable Integer pagesReceived) {
        this.pagesReceived = pagesReceived;
        return this;
    }

    /**
     * Total number of bad lines sent/received during this session.
     */
    public @Nullable Integer getTotalBadLines() {
        return totalBadLines;
    }

    public FaxSessionEvent setTotalBadLines(@Nullable Integer totalBadLines) {
        this.totalBadLines = totalBadLines;
        return this;
    }
}
