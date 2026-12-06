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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.FaxSessionsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * Event {@code FAXSessionsEntry}, sent in response to {@link FaxSessionsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("FAXSessionsEntry")
public class FaxSessionsEntryEvent extends ManagerEvent {
    private String channel;
    private String technology;
    private Integer sessionNumber;
    private String sessionType;
    private String operation;
    private String state;
    private String files;

    /**
     * Name of the channel responsible for the FAX session.
     */
    public String getChannel() {
        return channel;
    }

    public FaxSessionsEntryEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * The FAX technology that the FAX session is using.
     */
    public String getTechnology() {
        return technology;
    }

    public FaxSessionsEntryEvent setTechnology(String technology) {
        this.technology = technology;
        return this;
    }

    /**
     * The numerical identifier for this particular session.
     */
    public Integer getSessionNumber() {
        return sessionNumber;
    }

    public FaxSessionsEntryEvent setSessionNumber(Integer sessionNumber) {
        this.sessionNumber = sessionNumber;
        return this;
    }

    /**
     * FAX session passthru/relay type.
     */
    public String getSessionType() {
        return sessionType;
    }

    public FaxSessionsEntryEvent setSessionType(String sessionType) {
        this.sessionType = sessionType;
        return this;
    }

    /**
     * FAX session operation type.
     */
    public String getOperation() {
        return operation;
    }

    public FaxSessionsEntryEvent setOperation(String operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Current state of the FAX session.
     */
    public String getState() {
        return state;
    }

    public FaxSessionsEntryEvent setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * File or list of files associated with this FAX session.
     */
    public String getFiles() {
        return files;
    }

    public FaxSessionsEntryEvent setFiles(String files) {
        this.files = files;
        return this;
    }
}
