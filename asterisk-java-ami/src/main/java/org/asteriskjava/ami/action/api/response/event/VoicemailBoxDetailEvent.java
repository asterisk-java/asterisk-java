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
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code VoicemailBoxDetail}, sent in response to {@link VoicemailBoxSummaryAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.5.0", "22.0.0", "23.0.0", "24.0.0"})
public class VoicemailBoxDetailEvent extends ManagerEvent {
    private @Nullable String folder;
    @AsteriskName("CallerID")
    private @Nullable String callerId;
    private @Nullable String date;
    @AsteriskDuration
    private @Nullable Duration duration;
    private @Nullable String flag;
    @AsteriskName("ID")
    private @Nullable String id;

    public @Nullable String getFolder() {
        return folder;
    }

    public VoicemailBoxDetailEvent setFolder(@Nullable String folder) {
        this.folder = folder;
        return this;
    }

    public @Nullable String getCallerId() {
        return callerId;
    }

    public VoicemailBoxDetailEvent setCallerId(@Nullable String callerId) {
        this.callerId = callerId;
        return this;
    }

    public @Nullable String getDate() {
        return date;
    }

    public VoicemailBoxDetailEvent setDate(@Nullable String date) {
        this.date = date;
        return this;
    }

    public @Nullable Duration getDuration() {
        return duration;
    }

    public VoicemailBoxDetailEvent setDuration(@Nullable Duration duration) {
        this.duration = duration;
        return this;
    }

    public @Nullable String getFlag() {
        return flag;
    }

    public VoicemailBoxDetailEvent setFlag(@Nullable String flag) {
        this.flag = flag;
        return this;
    }

    public @Nullable String getId() {
        return id;
    }

    public VoicemailBoxDetailEvent setId(@Nullable String id) {
        this.id = id;
        return this;
    }
}
