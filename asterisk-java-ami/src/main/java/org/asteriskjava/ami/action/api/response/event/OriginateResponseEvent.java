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

import org.asteriskjava.ami.action.api.OriginateAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code OriginateResponse}, sent in response to {@link OriginateAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Sebastian Gutierrez
 * @since 4.0.0
 */
public class OriginateResponseEvent extends ManagerEvent {
    private @Nullable OriginateResult response;
    private @Nullable String channel;
    private @Nullable String application;
    private @Nullable String data;
    private @Nullable Integer reason;
    @AsteriskName("Uniqueid")
    private @Nullable String uniqueId;
    @AsteriskName("CallerIDNum")
    private @Nullable String callerIdNum;
    @AsteriskName("CallerIDName")
    private @Nullable String callerIdName;
    private @Nullable String context;
    @AsteriskName("Exten")
    private @Nullable String extension;

    public enum OriginateResult {
        @AsteriskName("Success")
        SUCCESS,
        @AsteriskName("Failure")
        FAILURE,
        UNKNOWN,
    }

    public @Nullable OriginateResult getResponse() {
        return response;
    }

    public OriginateResponseEvent setResponse(@Nullable OriginateResult response) {
        this.response = response;
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    public OriginateResponseEvent setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getApplication() {
        return application;
    }

    public OriginateResponseEvent setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    public @Nullable String getData() {
        return data;
    }

    public OriginateResponseEvent setData(@Nullable String data) {
        this.data = data;
        return this;
    }

    public @Nullable Integer getReason() {
        return reason;
    }

    public OriginateResponseEvent setReason(@Nullable Integer reason) {
        this.reason = reason;
        return this;
    }

    public @Nullable String getUniqueId() {
        return uniqueId;
    }

    public OriginateResponseEvent setUniqueId(@Nullable String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public @Nullable String getCallerIdNum() {
        return callerIdNum;
    }

    public OriginateResponseEvent setCallerIdNum(@Nullable String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    public @Nullable String getCallerIdName() {
        return callerIdName;
    }

    public OriginateResponseEvent setCallerIdName(@Nullable String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public OriginateResponseEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    public OriginateResponseEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }
}
