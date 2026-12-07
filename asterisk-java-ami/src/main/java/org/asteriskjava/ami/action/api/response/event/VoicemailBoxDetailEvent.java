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

import org.asteriskjava.ami.action.api.VoicemailBoxSummaryAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.annotation.Since;

import java.time.Duration;

/**
 * Event {@code VoicemailBoxDetail}, sent in response to {@link VoicemailBoxSummaryAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
public class VoicemailBoxDetailEvent extends ManagerEvent {
    private String folder;
    @AsteriskName("CallerID")
    private String callerId;
    private String date;
    @AsteriskDuration
    private Duration duration;
    private String flag;
    @AsteriskName("ID")
    private String id;

    public String getFolder() {
        return folder;
    }

    public VoicemailBoxDetailEvent setFolder(String folder) {
        this.folder = folder;
        return this;
    }

    public String getCallerId() {
        return callerId;
    }

    public VoicemailBoxDetailEvent setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    public String getDate() {
        return date;
    }

    public VoicemailBoxDetailEvent setDate(String date) {
        this.date = date;
        return this;
    }

    public Duration getDuration() {
        return duration;
    }

    public VoicemailBoxDetailEvent setDuration(Duration duration) {
        this.duration = duration;
        return this;
    }

    public String getFlag() {
        return flag;
    }

    public VoicemailBoxDetailEvent setFlag(String flag) {
        this.flag = flag;
        return this;
    }

    public String getId() {
        return id;
    }

    public VoicemailBoxDetailEvent setId(String id) {
        this.id = id;
        return this;
    }
}
