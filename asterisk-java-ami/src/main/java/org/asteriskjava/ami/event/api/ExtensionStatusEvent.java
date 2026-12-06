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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.action.api.ExtensionStateListAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ExtensionState;

/**
 * Raised when a hint changes due to a device state change.
 * <p>
 * Asterisk also sends it in the event list of {@link ExtensionStateListAction}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/ExtensionStatus/">ExtensionStatus</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/ExtensionStatus/">ExtensionStatus</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/ExtensionStatus/">ExtensionStatus</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/ExtensionStatus/">ExtensionStatus</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ExtensionStatusEvent extends ManagerEvent {
    @AsteriskName("Exten")
    private String extension;
    private String context;
    private String hint;
    private ExtensionState status;
    private String statusText;

    /**
     * Name of the extension.
     */
    public String getExtension() {
        return extension;
    }

    public ExtensionStatusEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    /**
     * Context that owns the extension.
     */
    public String getContext() {
        return context;
    }

    public ExtensionStatusEvent setContext(String context) {
        this.context = context;
        return this;
    }

    /**
     * Hint set for the extension.
     */
    public String getHint() {
        return hint;
    }

    public ExtensionStatusEvent setHint(String hint) {
        this.hint = hint;
        return this;
    }

    /**
     * Numerical value of the extension status.
     */
    public ExtensionState getStatus() {
        return status;
    }

    public ExtensionStatusEvent setStatus(ExtensionState status) {
        this.status = status;
        return this;
    }

    /**
     * Text representation of Status.
     */
    public String getStatusText() {
        return statusText;
    }

    public ExtensionStatusEvent setStatusText(String statusText) {
        this.statusText = statusText;
        return this;
    }
}
