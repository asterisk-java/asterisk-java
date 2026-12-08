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
import org.jspecify.annotations.Nullable;

/**
 * Remove an extension from the dialplan.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/DialplanExtensionRemove/">DialplanExtensionRemove</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/DialplanExtensionRemove/">DialplanExtensionRemove</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/DialplanExtensionRemove/">DialplanExtensionRemove</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/DialplanExtensionRemove/">DialplanExtensionRemove</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class DialplanExtensionRemoveAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String context;
    private @Nullable String extension;
    private @Nullable String priority;

    @Override
    public String getAction() {
        return "DialplanExtensionRemove";
    }

    @Override
    public DialplanExtensionRemoveAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * Context of the extension being removed.
     */
    public DialplanExtensionRemoveAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    /**
     * Name of the extension being removed (may include callerid match by separating with '/').
     */
    public DialplanExtensionRemoveAction setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getPriority() {
        return priority;
    }

    /**
     * If provided, only remove this priority from the extension instead of all priorities in the extension.
     */
    public DialplanExtensionRemoveAction setPriority(@Nullable String priority) {
        this.priority = priority;
        return this;
    }
}
