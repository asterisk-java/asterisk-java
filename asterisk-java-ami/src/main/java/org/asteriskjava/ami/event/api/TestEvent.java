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

import org.asteriskjava.ami.databind.annotation.AsteriskName;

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
    private String type;
    private String state;
    private String appFile;
    private String appFunction;
    private Integer appLine;

    public String getType() {
        return type;
    }

    public TestEvent setType(String type) {
        this.type = type;
        return this;
    }

    public String getState() {
        return state;
    }

    public TestEvent setState(String state) {
        this.state = state;
        return this;
    }

    public String getAppFile() {
        return appFile;
    }

    public TestEvent setAppFile(String appFile) {
        this.appFile = appFile;
        return this;
    }

    public String getAppFunction() {
        return appFunction;
    }

    public TestEvent setAppFunction(String appFunction) {
        this.appFunction = appFunction;
        return this;
    }

    public Integer getAppLine() {
        return appLine;
    }

    public TestEvent setAppLine(Integer appLine) {
        this.appLine = appLine;
        return this;
    }
}
