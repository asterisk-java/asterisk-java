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
 * Event {{@literal @}code TestEvent}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - undocumented</li>
 *     <li>22 - undocumented</li>
 *     <li>23 - undocumented</li>
 *     <li>24 - undocumented</li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("TestEvent")
public class TestEvent extends ManagerEvent {
    private @Nullable String type;
    private @Nullable String state;
    private @Nullable String appFile;
    private @Nullable String appFunction;
    private @Nullable Integer appLine;

    public @Nullable String getType() {
        return type;
    }

    public TestEvent setType(@Nullable String type) {
        this.type = type;
        return this;
    }

    public @Nullable String getState() {
        return state;
    }

    public TestEvent setState(@Nullable String state) {
        this.state = state;
        return this;
    }

    public @Nullable String getAppFile() {
        return appFile;
    }

    public TestEvent setAppFile(@Nullable String appFile) {
        this.appFile = appFile;
        return this;
    }

    public @Nullable String getAppFunction() {
        return appFunction;
    }

    public TestEvent setAppFunction(@Nullable String appFunction) {
        this.appFunction = appFunction;
        return this;
    }

    public @Nullable Integer getAppLine() {
        return appLine;
    }

    public TestEvent setAppLine(@Nullable Integer appLine) {
        this.appLine = appLine;
        return this;
    }
}
