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

import org.asteriskjava.ami.action.api.response.QueueRuleActionResponse;
import org.jspecify.annotations.Nullable;

/**
 * Queue Rules.
 * <p>
 * Asterisk lists the rules in the response itself. When more than one rule list is listed, the response does not say
 * which rule belongs to which list, so set {@code Rule} to list one of them.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueRule/">QueueRule</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueRule/">QueueRule</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueRule/">QueueRule</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueRule/">QueueRule</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class QueueRuleAction extends AbstractManagerAction<QueueRuleActionResponse> {
    private @Nullable String rule;

    @Override
    public String getAction() {
        return "QueueRule";
    }

    @Override
    public QueueRuleAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getRule() {
        return rule;
    }

    /**
     * The name of the rule in queuerules.conf whose contents to list.
     */
    public QueueRuleAction setRule(@Nullable String rule) {
        this.rule = rule;
        return this;
    }
}
