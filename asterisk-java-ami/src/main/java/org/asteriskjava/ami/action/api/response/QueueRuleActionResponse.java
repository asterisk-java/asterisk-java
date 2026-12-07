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

import org.asteriskjava.ami.action.api.QueueRuleAction;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Corresponds to a {@link QueueRuleAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class QueueRuleActionResponse extends ManagerActionResponse {
    private @Nullable List<String> ruleList;
    private @Nullable List<String> rule;

    /**
     * Names of the rule lists, in order.
     */
    public @Nullable List<String> getRuleList() {
        return ruleList;
    }

    public QueueRuleActionResponse setRuleList(@Nullable List<String> ruleList) {
        this.ruleList = ruleList;
        return this;
    }

    /**
     * Rules of all listed rule lists, in order, e.g. {@code 30,+3,+0}.
     */
    public @Nullable List<String> getRule() {
        return rule;
    }

    public QueueRuleActionResponse setRule(@Nullable List<String> rule) {
        this.rule = rule;
        return this;
    }
}
