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

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
/**
 * The value of a database key, sent in answer to a {@code DBGet} action.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
@AsteriskName("DBGetResponse")
public class DbGetResponseEvent extends ManagerEvent {
    private String family;
    private String key;
    @AsteriskName("Val")
    private String value;

    public String getFamily() {
        return family;
    }

    public DbGetResponseEvent setFamily(String family) {
        this.family = family;
        return this;
    }

    public String getKey() {
        return key;
    }

    public DbGetResponseEvent setKey(String key) {
        this.key = key;
        return this;
    }

    public String getValue() {
        return value;
    }

    public DbGetResponseEvent setValue(String value) {
        this.value = value;
        return this;
    }
}
