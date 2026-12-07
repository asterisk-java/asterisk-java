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
package org.asteriskjava.ami.client;

import org.asteriskjava.ami.action.api.response.ManagerActionResponse;

/**
 * Asterisk answered an action with {@code Response: Error}; {@link #response()} holds its answer, e.g. the
 * {@code Message} that says why.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AmiActionException extends AmiException {
    private final transient ManagerActionResponse response;

    public AmiActionException(String message, ManagerActionResponse response) {
        super(message);
        this.response = response;
    }

    /**
     * The response with {@code Response: Error}, of the response class of the action.
     */
    public ManagerActionResponse response() {
        return response;
    }
}
