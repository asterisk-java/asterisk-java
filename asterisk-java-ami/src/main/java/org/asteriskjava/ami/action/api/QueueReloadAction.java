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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskBoolean;
import org.jspecify.annotations.Nullable;

import static org.asteriskjava.ami.databind.utils.BooleanFormat.YES_NO;

/**
 * Reload a queue, queues, or any sub-section of a queue or queues.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueReload/">QueueReload</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueReload/">QueueReload</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueReload/">QueueReload</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueReload/">QueueReload</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class QueueReloadAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String queue;
    @AsteriskBoolean(YES_NO)
    private @Nullable Boolean members;
    @AsteriskBoolean(YES_NO)
    private @Nullable Boolean rules;
    @AsteriskBoolean(YES_NO)
    private @Nullable Boolean parameters;

    @Override
    public String getAction() {
        return "QueueReload";
    }

    @Override
    public QueueReloadAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getQueue() {
        return queue;
    }

    /**
     * The name of the queue to take action on.
     */
    public QueueReloadAction setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    public @Nullable Boolean getMembers() {
        return members;
    }

    /**
     * Whether to reload the queue's members.
     */
    public QueueReloadAction setMembers(@Nullable Boolean members) {
        this.members = members;
        return this;
    }

    public @Nullable Boolean getRules() {
        return rules;
    }

    /**
     * Whether to reload queuerules.conf.
     */
    public QueueReloadAction setRules(@Nullable Boolean rules) {
        this.rules = rules;
        return this;
    }

    public @Nullable Boolean getParameters() {
        return parameters;
    }

    /**
     * Whether to reload the other queue options.
     */
    public QueueReloadAction setParameters(@Nullable Boolean parameters) {
        this.parameters = parameters;
        return this;
    }
}
