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
 * Event {{@literal @}code JabberStatus}.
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
public class JabberStatusEvent extends ManagerEvent {
    private @Nullable String account;
    @AsteriskName("JID")
    private @Nullable String jid;
    private @Nullable String resource;
    private @Nullable Integer status;
    private @Nullable Integer priority;
    private @Nullable String description;

    public @Nullable String getAccount() {
        return account;
    }

    public JabberStatusEvent setAccount(@Nullable String account) {
        this.account = account;
        return this;
    }

    public @Nullable String getJid() {
        return jid;
    }

    public JabberStatusEvent setJid(@Nullable String jid) {
        this.jid = jid;
        return this;
    }

    public @Nullable String getResource() {
        return resource;
    }

    public JabberStatusEvent setResource(@Nullable String resource) {
        this.resource = resource;
        return this;
    }

    public @Nullable Integer getStatus() {
        return status;
    }

    public JabberStatusEvent setStatus(@Nullable Integer status) {
        this.status = status;
        return this;
    }

    public @Nullable Integer getPriority() {
        return priority;
    }

    public JabberStatusEvent setPriority(@Nullable Integer priority) {
        this.priority = priority;
        return this;
    }

    public @Nullable String getDescription() {
        return description;
    }

    public JabberStatusEvent setDescription(@Nullable String description) {
        this.description = description;
        return this;
    }
}
