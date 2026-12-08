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

import org.asteriskjava.ami.action.api.GetVarAction;
import org.jspecify.annotations.Nullable;

/**
 * Corresponds to a {@link GetVarAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class GetVarActionResponse extends ManagerActionResponse {
    private @Nullable String variable;
    private @Nullable String value;

    /**
     * Name of the variable, function or expression.
     */
    public @Nullable String getVariable() {
        return variable;
    }

    public GetVarActionResponse setVariable(@Nullable String variable) {
        this.variable = variable;
        return this;
    }

    /**
     * Its value.
     */
    public @Nullable String getValue() {
        return value;
    }

    public GetVarActionResponse setValue(@Nullable String value) {
        this.value = value;
        return this;
    }
}
