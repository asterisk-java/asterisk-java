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

import org.asteriskjava.ami.action.api.ShowDialPlanAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

/**
 * Event {@code ListDialplan}, sent in response to {@link ShowDialPlanAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class ListDialplanEvent extends ManagerEvent {
    private String context;
    private String extension;
    private String priority;
    private String application;
    private String registrar;
    @AsteriskName("AppData")
    private String applicationData;
    private String includeContext;
    @AsteriskName("Switch")
    private String switchValue;

    public String getContext() {
        return context;
    }

    public ListDialplanEvent setContext(String context) {
        this.context = context;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    public ListDialplanEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getPriority() {
        return priority;
    }

    public ListDialplanEvent setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    public String getApplication() {
        return application;
    }

    public ListDialplanEvent setApplication(String application) {
        this.application = application;
        return this;
    }

    public String getRegistrar() {
        return registrar;
    }

    public ListDialplanEvent setRegistrar(String registrar) {
        this.registrar = registrar;
        return this;
    }

    public String getApplicationData() {
        return applicationData;
    }

    public ListDialplanEvent setApplicationData(String applicationData) {
        this.applicationData = applicationData;
        return this;
    }

    public String getIncludeContext() {
        return includeContext;
    }

    public ListDialplanEvent setIncludeContext(String includeContext) {
        this.includeContext = includeContext;
        return this;
    }

    public String getSwitchValue() {
        return switchValue;
    }

    public ListDialplanEvent setSwitchValue(String switchValue) {
        this.switchValue = switchValue;
        return this;
    }
}
