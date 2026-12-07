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
 * Raised when AsyncAGI completes an AGI command.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AsyncAGIExec/">AsyncAGIExec</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AsyncAGIExec/">AsyncAGIExec</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AsyncAGIExec/">AsyncAGIExec</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AsyncAGIExec/">AsyncAGIExec</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("AsyncAGIExec")
public class AsyncAgiExecEvent extends AbstractChannelEvent {
    @AsteriskName("CommandID")
    private @Nullable String commandId;
    private @Nullable String result;

    /**
     * Optional command ID sent by the AsyncAGI server to identify the command.
     */
    public @Nullable String getCommandId() {
        return commandId;
    }

    public AsyncAgiExecEvent setCommandId(@Nullable String commandId) {
        this.commandId = commandId;
        return this;
    }

    /**
     * URL encoded result string from the executed AGI command.
     */
    public @Nullable String getResult() {
        return result;
    }

    public AsyncAgiExecEvent setResult(@Nullable String result) {
        this.result = result;
        return this;
    }
}
