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
import org.asteriskjava.ami.databind.annotation.AsteriskAttributes;
import org.jspecify.annotations.Nullable;

import java.util.Map;

/**
 * Send an arbitrary event.
 * <p>
 * Send an event to manager sessions.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/UserEvent/">UserEvent</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/UserEvent/">UserEvent</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/UserEvent/">UserEvent</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/UserEvent/">UserEvent</a></li>
 * </ul>
 *
 * @author Martin Smith
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class UserEventAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String userEvent;
    @AsteriskAttributes
    private @Nullable Map<String, String> headers;

    @Override
    public String getAction() {
        return "UserEvent";
    }

    @Override
    public UserEventAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getUserEvent() {
        return userEvent;
    }

    /**
     * Event string to send.
     */
    public UserEventAction setUserEvent(@Nullable String userEvent) {
        this.userEvent = userEvent;
        return this;
    }

    public @Nullable Map<String, String> getHeaders() {
        return headers;
    }

    /**
     * Headers sent with the event, each as {@code Name: value}.
     */
    public UserEventAction setHeaders(@Nullable Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
}
