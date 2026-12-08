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
import org.jspecify.annotations.Nullable;

/**
 * Event {@code ListDialplan}, sent in response to {@link ShowDialPlanAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class ListDialplanEvent extends ManagerEvent {
    private @Nullable String context;
    private @Nullable String extension;
    private @Nullable String priority;
    private @Nullable String application;
    private @Nullable String registrar;
    @AsteriskName("AppData")
    private @Nullable String applicationData;
    private @Nullable String includeContext;
    @AsteriskName("Switch")
    private @Nullable String switchValue;

    public @Nullable String getContext() {
        return context;
    }

    public ListDialplanEvent setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    public ListDialplanEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getPriority() {
        return priority;
    }

    public ListDialplanEvent setPriority(@Nullable String priority) {
        this.priority = priority;
        return this;
    }

    public @Nullable String getApplication() {
        return application;
    }

    public ListDialplanEvent setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    public @Nullable String getRegistrar() {
        return registrar;
    }

    public ListDialplanEvent setRegistrar(@Nullable String registrar) {
        this.registrar = registrar;
        return this;
    }

    public @Nullable String getApplicationData() {
        return applicationData;
    }

    public ListDialplanEvent setApplicationData(@Nullable String applicationData) {
        this.applicationData = applicationData;
        return this;
    }

    public @Nullable String getIncludeContext() {
        return includeContext;
    }

    public ListDialplanEvent setIncludeContext(@Nullable String includeContext) {
        this.includeContext = includeContext;
        return this;
    }

    public @Nullable String getSwitchValue() {
        return switchValue;
    }

    public ListDialplanEvent setSwitchValue(@Nullable String switchValue) {
        this.switchValue = switchValue;
        return this;
    }
}
