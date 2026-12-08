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
import org.jspecify.annotations.Nullable;

/**
 * Start recording a Confbridge conference.
 * <p>
 * Start recording a conference. If recording is already present an error will be returned. If RecordFile is not
 * provided, the default record file specified in the conference's bridge profile will be used, if that is not present
 * either a file will automatically be generated in the monitor directory.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/ConfbridgeStartRecord/">ConfbridgeStartRecord</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/ConfbridgeStartRecord/">ConfbridgeStartRecord</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/ConfbridgeStartRecord/">ConfbridgeStartRecord</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/ConfbridgeStartRecord/">ConfbridgeStartRecord</a></li>
 * </ul>
 *
 * @author Jan Boon
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ConfbridgeStartRecordAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String conference;
    private @Nullable String recordFile;

    @Override
    public String getAction() {
        return "ConfbridgeStartRecord";
    }

    @Override
    public ConfbridgeStartRecordAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getConference() {
        return conference;
    }

    public ConfbridgeStartRecordAction setConference(@Nullable String conference) {
        this.conference = conference;
        return this;
    }

    public @Nullable String getRecordFile() {
        return recordFile;
    }

    public ConfbridgeStartRecordAction setRecordFile(@Nullable String recordFile) {
        this.recordFile = recordFile;
        return this;
    }
}
