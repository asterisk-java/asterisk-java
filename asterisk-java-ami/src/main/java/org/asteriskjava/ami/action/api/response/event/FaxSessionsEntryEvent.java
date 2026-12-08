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

import org.asteriskjava.ami.action.api.FaxSessionsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code FAXSessionsEntry}, sent in response to {@link FaxSessionsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("FAXSessionsEntry")
public class FaxSessionsEntryEvent extends ManagerEvent {
    private @Nullable String channel;
    private @Nullable String technology;
    private @Nullable Integer sessionNumber;
    private @Nullable String sessionType;
    private @Nullable String operation;
    private @Nullable String state;
    private @Nullable String files;

    /**
     * Name of the channel responsible for the FAX session.
     */
    public @Nullable String getChannel() {
        return channel;
    }

    public FaxSessionsEntryEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    /**
     * The FAX technology that the FAX session is using.
     */
    public @Nullable String getTechnology() {
        return technology;
    }

    public FaxSessionsEntryEvent setTechnology(@Nullable String technology) {
        this.technology = technology;
        return this;
    }

    /**
     * The numerical identifier for this particular session.
     */
    public @Nullable Integer getSessionNumber() {
        return sessionNumber;
    }

    public FaxSessionsEntryEvent setSessionNumber(@Nullable Integer sessionNumber) {
        this.sessionNumber = sessionNumber;
        return this;
    }

    /**
     * FAX session passthru/relay type.
     */
    public @Nullable String getSessionType() {
        return sessionType;
    }

    public FaxSessionsEntryEvent setSessionType(@Nullable String sessionType) {
        this.sessionType = sessionType;
        return this;
    }

    /**
     * FAX session operation type.
     */
    public @Nullable String getOperation() {
        return operation;
    }

    public FaxSessionsEntryEvent setOperation(@Nullable String operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Current state of the FAX session.
     */
    public @Nullable String getState() {
        return state;
    }

    public FaxSessionsEntryEvent setState(@Nullable String state) {
        this.state = state;
        return this;
    }

    /**
     * File or list of files associated with this FAX session.
     */
    public @Nullable String getFiles() {
        return files;
    }

    public FaxSessionsEntryEvent setFiles(@Nullable String files) {
        this.files = files;
        return this;
    }
}
