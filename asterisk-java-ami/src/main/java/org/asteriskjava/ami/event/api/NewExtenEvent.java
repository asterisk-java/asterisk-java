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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a channel enters a new context, extension, priority.
 * <p>
 * Asterisk sends the extension twice: as {@code Exten} and, for backward compatibility, as {@code Extension}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/NewExten/">Newexten</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/NewExten/">Newexten</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/NewExten/">Newexten</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/NewExten/">Newexten</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("Newexten")
public class NewExtenEvent extends AbstractChannelEvent {
    @AsteriskName("Extension")
    private @Nullable String legacyExtension;
    private @Nullable String application;
    @AsteriskName("AppData")
    private @Nullable String applicationData;

    /**
     * The extension again, as {@link #getExtension()}; Asterisk keeps it for backward compatibility.
     */
    public @Nullable String getLegacyExtension() {
        return legacyExtension;
    }

    public NewExtenEvent setLegacyExtension(@Nullable String legacyExtension) {
        this.legacyExtension = legacyExtension;
        return this;
    }

    /**
     * The application about to be executed.
     */
    public @Nullable String getApplication() {
        return application;
    }

    public NewExtenEvent setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    /**
     * The data to be passed to the application.
     */
    public @Nullable String getApplicationData() {
        return applicationData;
    }

    public NewExtenEvent setApplicationData(@Nullable String applicationData) {
        this.applicationData = applicationData;
        return this;
    }
}
