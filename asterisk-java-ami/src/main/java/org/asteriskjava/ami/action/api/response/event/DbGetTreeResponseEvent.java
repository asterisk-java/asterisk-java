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

import org.asteriskjava.ami.action.api.DbGetTreeAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code DBGetTreeResponse}, sent in response to {@link DbGetTreeAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("DBGetTreeResponse")
public class DbGetTreeResponseEvent extends ManagerEvent {
    private @Nullable String key;
    @AsteriskName("Val")
    private @Nullable String value;

    public @Nullable String getKey() {
        return key;
    }

    public DbGetTreeResponseEvent setKey(@Nullable String key) {
        this.key = key;
        return this;
    }

    public @Nullable String getValue() {
        return value;
    }

    public DbGetTreeResponseEvent setValue(@Nullable String value) {
        this.value = value;
        return this;
    }
}
