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

import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskFieldOrder;
import org.jspecify.annotations.Nullable;

/**
 * Interface that all actions that can be sent to the Asterisk server must implement.
 * <p>
 * Instances of this class represent a command sent to Asterisk via AMI, requesting a particular action be performed.
 * The numbers of actions available to the client are determined by the modules presently loaded in the Asterisk engine.
 * <p>
 * There is one concrete subclass of ManagerAction per each supported Asterisk action.
 *
 * @param <R> the response to the action; every action class gives it a class, see
 *            {@link org.asteriskjava.ami.action.ManagerActionTypes}
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskFieldOrder({"Action", "ActionID"})
public interface ManagerAction<R extends ManagerActionResponse> {
    String getAction();

    @Nullable String getActionId();

    /**
     * Sets the Asterisk argument: {@code ActionID}.
     * <p>
     * Asterisk repeats the {@code ActionID} in the response and in the events of the action. The client sends the
     * action with this {@code ActionID}, which must not be used by another action that is still pending, or with one
     * of its own ({@code asterisk-java-ami-1}, ...) when it is not set; it does not change the action. Either way, the
     * response carries the {@code ActionID} the action was sent with.
     * <p>
     * Do not reuse the {@code ActionID} of an action the client stopped waiting for, because it timed out or was
     * cancelled: Asterisk may still answer it, and that late answer would be taken as the answer of the new action.
     */
    ManagerAction<R> setActionId(@Nullable String actionId);
}
