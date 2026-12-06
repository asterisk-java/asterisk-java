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
 * Event {{@literal @}code CCAvailable}.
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
@AsteriskName("CCAvailable")
public class CcAvailableEvent extends ManagerEvent {
    @AsteriskName("CoreID")
    private Integer coreId;
    private String callee;
    private String service;

    public Integer getCoreId() {
        return coreId;
    }

    public CcAvailableEvent setCoreId(Integer coreId) {
        this.coreId = coreId;
        return this;
    }

    public String getCallee() {
        return callee;
    }

    public CcAvailableEvent setCallee(String callee) {
        this.callee = callee;
        return this;
    }

    public String getService() {
        return service;
    }

    public CcAvailableEvent setService(String service) {
        this.service = service;
        return this;
    }
}
