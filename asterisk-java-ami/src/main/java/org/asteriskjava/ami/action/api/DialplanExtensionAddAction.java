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
 * Add an extension to the dialplan.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/DialplanExtensionAdd/">DialplanExtensionAdd</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/DialplanExtensionAdd/">DialplanExtensionAdd</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/DialplanExtensionAdd/">DialplanExtensionAdd</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/DialplanExtensionAdd/">DialplanExtensionAdd</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class DialplanExtensionAddAction extends AbstractManagerAction {
    private String context;
    private String extension;
    private String priority;
    private String application;
    private String applicationData;
    private Boolean replace;

    @Override
    public String getAction() {
        return "DialplanExtensionAdd";
    }

    @Override
    public DialplanExtensionAddAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getContext() {
        return context;
    }

    /**
     * Context where the extension will be created.
     */
    public DialplanExtensionAddAction setContext(String context) {
        this.context = context;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    /**
     * Name of the extension that will be created (may include callerid match by separating with '/').
     */
    public DialplanExtensionAddAction setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getPriority() {
        return priority;
    }

    /**
     * Priority being added to this extension.
     */
    public DialplanExtensionAddAction setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    public String getApplication() {
        return application;
    }

    /**
     * The application to use for this extension at the requested priority.
     */
    public DialplanExtensionAddAction setApplication(String application) {
        this.application = application;
        return this;
    }

    public String getApplicationData() {
        return applicationData;
    }

    /**
     * Arguments to the application.
     */
    public DialplanExtensionAddAction setApplicationData(String applicationData) {
        this.applicationData = applicationData;
        return this;
    }

    public Boolean getReplace() {
        return replace;
    }

    /**
     * If set to 'yes', '1', 'true' or any of the other values we evaluate as true, then if an extension already exists
     * at the requested context, extension, and priori.
     */
    public DialplanExtensionAddAction setReplace(Boolean replace) {
        this.replace = replace;
        return this;
    }
}
