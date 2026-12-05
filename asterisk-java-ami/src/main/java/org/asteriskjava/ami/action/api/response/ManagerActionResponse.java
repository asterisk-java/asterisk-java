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
package org.asteriskjava.ami.action.api.response;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;

import java.time.Instant;

/**
 * Represents a response received from the Asterisk server as the result of a previously sent {@link ManagerAction}.
 * <p>
 * The response can be linked with the action that caused it by looking at the {@code ActionID} attribute, which will
 * match the action id of the corresponding action.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ManagerActionResponse {
    private ResponseType response;
    private Instant dateReceived;
    @AsteriskName("ActionID")
    private String actionId;
    private String message;

    public ResponseType getResponse() {
        return response;
    }

    public ManagerActionResponse setResponse(ResponseType response) {
        this.response = response;
        return this;
    }

    public Instant getDateReceived() {
        return dateReceived;
    }

    public ManagerActionResponse setDateReceived(Instant dateReceived) {
        this.dateReceived = dateReceived;
        return this;
    }

    public String getActionId() {
        return actionId;
    }

    public ManagerActionResponse setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public ManagerActionResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("response", response)
                .append("dateReceived", dateReceived)
                .append("actionId", actionId)
                .append("message", message)
                .toString();
    }
}
