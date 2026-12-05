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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;

/**
 * Dynamically add filters for the current manager session.
 * <p>
 * See the manager.conf.sample file in the configs/samples directory of the Asterisk source tree for a full description
 * and examples.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Filter/">Filter</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Filter/">Filter</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Filter/">Filter</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Filter/">Filter</a></li>
 * </ul>
 *
 * @author aavaz
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
public class FilterAction extends AbstractManagerAction {
    private Operation operation;
    @Since({"20.11.0", "22.1.0", "23.0.0", "24.0.0"})
    private String matchCriteria;
    private String filter;

    public enum Operation {
        @AsteriskName("Add")
        ADD,
    }

    @Override
    public String getAction() {
        return "Filter";
    }

    @Override
    public FilterAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public Operation getOperation() {
        return operation;
    }

    public FilterAction setOperation(Operation operation) {
        this.operation = operation;
        return this;
    }

    public String getMatchCriteria() {
        return matchCriteria;
    }

    /**
     * Advanced match criteria.
     */
    public FilterAction setMatchCriteria(String matchCriteria) {
        this.matchCriteria = matchCriteria;
        return this;
    }

    public String getFilter() {
        return filter;
    }

    /**
     * The match expression to be applied to the event.
     */
    public FilterAction setFilter(String filter) {
        this.filter = filter;
        return this;
    }
}
