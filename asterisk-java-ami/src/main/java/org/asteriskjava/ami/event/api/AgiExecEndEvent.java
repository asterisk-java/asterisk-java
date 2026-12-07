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
 * Raised when a received AGI command completes processing.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/AGIExecEnd/">AGIExecEnd</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/AGIExecEnd/">AGIExecEnd</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/AGIExecEnd/">AGIExecEnd</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/AGIExecEnd/">AGIExecEnd</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("AGIExecEnd")
public class AgiExecEndEvent extends AbstractChannelEvent {
    private @Nullable String command;
    private @Nullable String commandId;
    private @Nullable Integer resultCode;
    private @Nullable String result;

    /**
     * The AGI command as received from the external source.
     */
    public @Nullable String getCommand() {
        return command;
    }

    public AgiExecEndEvent setCommand(@Nullable String command) {
        this.command = command;
        return this;
    }

    /**
     * Random identification number assigned to the execution of this command.
     */
    public @Nullable String getCommandId() {
        return commandId;
    }

    public AgiExecEndEvent setCommandId(@Nullable String commandId) {
        this.commandId = commandId;
        return this;
    }

    /**
     * The numeric result code from AGI.
     */
    public @Nullable Integer getResultCode() {
        return resultCode;
    }

    public AgiExecEndEvent setResultCode(@Nullable Integer resultCode) {
        this.resultCode = resultCode;
        return this;
    }

    /**
     * The text result reason from AGI.
     */
    public @Nullable String getResult() {
        return result;
    }

    public AgiExecEndEvent setResult(@Nullable String result) {
        this.result = result;
        return this;
    }
}
