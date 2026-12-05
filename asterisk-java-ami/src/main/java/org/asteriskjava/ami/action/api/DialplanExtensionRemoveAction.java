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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;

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
@ExpectedResponse(DefaultActionResponse.class)
public class DialplanExtensionRemoveAction extends AbstractManagerAction {
    private String context;
    private String extension;
    private String priority;

    @Override
    public String getAction() {
        return "DialplanExtensionRemove";
    }

    @Override
    public DialplanExtensionRemoveAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getContext() {
        return context;
    }

    /**
     * Context of the extension being removed.
     */
    public DialplanExtensionRemoveAction setContext(String context) {
        this.context = context;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    /**
     * Name of the extension being removed (may include callerid match by separating with '/').
     */
    public DialplanExtensionRemoveAction setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getPriority() {
        return priority;
    }

    /**
     * If provided, only remove this priority from the extension instead of all priorities in the extension.
     */
    public DialplanExtensionRemoveAction setPriority(String priority) {
        this.priority = priority;
        return this;
    }
}
