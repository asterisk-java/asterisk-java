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
import org.jspecify.annotations.Nullable;

/**
 * Request to withdraw a caller from the queue back to the dialplan.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/QueueWithdrawCaller/">QueueWithdrawCaller</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/QueueWithdrawCaller/">QueueWithdrawCaller</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/QueueWithdrawCaller/">QueueWithdrawCaller</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/QueueWithdrawCaller/">QueueWithdrawCaller</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class QueueWithdrawCallerAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String queue;
    private @Nullable String caller;
    private @Nullable String withdrawInfo;

    @Override
    public String getAction() {
        return "QueueWithdrawCaller";
    }

    @Override
    public QueueWithdrawCallerAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getQueue() {
        return queue;
    }

    /**
     * The name of the queue to take action on.
     */
    public QueueWithdrawCallerAction setQueue(@Nullable String queue) {
        this.queue = queue;
        return this;
    }

    public @Nullable String getCaller() {
        return caller;
    }

    /**
     * The caller (channel) to withdraw from the queue.
     */
    public QueueWithdrawCallerAction setCaller(@Nullable String caller) {
        this.caller = caller;
        return this;
    }

    public @Nullable String getWithdrawInfo() {
        return withdrawInfo;
    }

    /**
     * Optional info to store.
     */
    public QueueWithdrawCallerAction setWithdrawInfo(@Nullable String withdrawInfo) {
        this.withdrawInfo = withdrawInfo;
        return this;
    }
}
