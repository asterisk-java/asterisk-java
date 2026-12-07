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
    private String account;
    @AsteriskName("JID")
    private String jid;
    private String resource;
    private Integer status;
    private Integer priority;
    private String description;

    public String getAccount() {
        return account;
    }

    public JabberStatusEvent setAccount(String account) {
        this.account = account;
        return this;
    }

    public String getJid() {
        return jid;
    }

    public JabberStatusEvent setJid(String jid) {
        this.jid = jid;
        return this;
    }

    public String getResource() {
        return resource;
    }

    public JabberStatusEvent setResource(String resource) {
        this.resource = resource;
        return this;
    }

    public Integer getStatus() {
        return status;
    }

    public JabberStatusEvent setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public Integer getPriority() {
        return priority;
    }

    public JabberStatusEvent setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public JabberStatusEvent setDescription(String description) {
        this.description = description;
        return this;
    }
}
