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

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * This class implements the {@link ManagerAction} interface and can serve as the base class for your concrete action
 * implementations.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public abstract class AbstractManagerAction<R extends ManagerActionResponse> implements ManagerAction<R> {
    @AsteriskName("ActionID")
    private @Nullable String actionId;

    @Override
    public @Nullable String getActionId() {
        return actionId;
    }

    @Override
    public AbstractManagerAction<R> setActionId(@Nullable String actionId) {
        this.actionId = actionId;
        return this;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("action", getAction())
                .append("actionId", actionId)
                .toString();
    }
}
