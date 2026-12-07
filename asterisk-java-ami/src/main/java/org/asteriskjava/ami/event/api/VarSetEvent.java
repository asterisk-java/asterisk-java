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

import org.jspecify.annotations.Nullable;

/**
 * Raised when a variable local to the gosub stack frame is set due to a subroutine call.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/VarSet/">VarSet</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/VarSet/">VarSet</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/VarSet/">VarSet</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/VarSet/">VarSet</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class VarSetEvent extends AbstractChannelEvent {
    private @Nullable String variable;
    private @Nullable String value;

    /**
     * The LOCAL variable being set.
     */
    public @Nullable String getVariable() {
        return variable;
    }

    public VarSetEvent setVariable(@Nullable String variable) {
        this.variable = variable;
        return this;
    }

    /**
     * The new value of the variable.
     */
    public @Nullable String getValue() {
        return value;
    }

    public VarSetEvent setValue(@Nullable String value) {
        this.value = value;
        return this;
    }
}
