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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.ExtensionStateAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.ExtensionState;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link ExtensionStateAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author terwarf
 * @since 4.0.0
 */
public class ExtensionStateActionResponse extends ManagerActionResponse {
    @AsteriskName("Exten")
    private @Nullable String extension;
    private @Nullable String context;
    private @Nullable String hint;
    private @Nullable ExtensionState status;
    private @Nullable String statusText;

    public @Nullable String getExtension() {
        return extension;
    }

    public ExtensionStateActionResponse setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public ExtensionStateActionResponse setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    /**
     * Hint of the extension.
     */
    public @Nullable String getHint() {
        return hint;
    }

    public ExtensionStateActionResponse setHint(@Nullable String hint) {
        this.hint = hint;
        return this;
    }

    /**
     * State of the extension.
     */
    public @Nullable ExtensionState getStatus() {
        return status;
    }

    public ExtensionStateActionResponse setStatus(@Nullable ExtensionState status) {
        this.status = status;
        return this;
    }

    /**
     * State of the extension as text, e.g. {@code InUse&Ringing}.
     */
    public @Nullable String getStatusText() {
        return statusText;
    }

    public ExtensionStateActionResponse setStatusText(@Nullable String statusText) {
        this.statusText = statusText;
        return this;
    }
}
