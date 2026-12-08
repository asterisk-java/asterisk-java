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

/**
 * Event {@code OriginateResponse}, sent in response to {@link OriginateAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Sebastian Gutierrez
 * @since 4.0.0
 */
public class OriginateResponseEvent extends ManagerEvent {
    private OriginateResult response;
    private String channel;
    private String application;
    private String data;
    private Integer reason;
    @AsteriskName("Uniqueid")
    private String uniqueId;
    @AsteriskName("CallerIDNum")
    private String callerIdNum;
    @AsteriskName("CallerIDName")
    private String callerIdName;
    private String context;
    @AsteriskName("Exten")
    private String extension;

    public enum OriginateResult {
        @AsteriskName("Success")
        SUCCESS,
        @AsteriskName("Failure")
        FAILURE,
        UNKNOWN,
    }

    public OriginateResult getResponse() {
        return response;
    }

    public OriginateResponseEvent setResponse(OriginateResult response) {
        this.response = response;
        return this;
    }

    public String getChannel() {
        return channel;
    }

    public OriginateResponseEvent setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getApplication() {
        return application;
    }

    public OriginateResponseEvent setApplication(String application) {
        this.application = application;
        return this;
    }

    public String getData() {
        return data;
    }

    public OriginateResponseEvent setData(String data) {
        this.data = data;
        return this;
    }

    public Integer getReason() {
        return reason;
    }

    public OriginateResponseEvent setReason(Integer reason) {
        this.reason = reason;
        return this;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public OriginateResponseEvent setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }

    public String getCallerIdNum() {
        return callerIdNum;
    }

    public OriginateResponseEvent setCallerIdNum(String callerIdNum) {
        this.callerIdNum = callerIdNum;
        return this;
    }

    public String getCallerIdName() {
        return callerIdName;
    }

    public OriginateResponseEvent setCallerIdName(String callerIdName) {
        this.callerIdName = callerIdName;
        return this;
    }

    public String getContext() {
        return context;
    }

    public OriginateResponseEvent setContext(String context) {
        this.context = context;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    public OriginateResponseEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }
}
