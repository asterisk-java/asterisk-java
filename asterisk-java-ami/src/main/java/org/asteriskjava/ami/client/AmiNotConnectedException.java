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

import org.jspecify.annotations.Nullable;

/**
 * An action was not sent because the client is not {@link AmiConnectionState#CONNECTED}, e.g. it is reconnecting or
 * closed. The client does not queue actions until it is connected again.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AmiNotConnectedException extends AmiException {
    public AmiNotConnectedException(String message) {
        super(message);
    }

    public AmiNotConnectedException(@Nullable String message, @Nullable Throwable cause) {
        super(message, cause);
    }

    static AmiNotConnectedException notSent(String action, String address, AmiConnectionState state) {
        return new AmiNotConnectedException("%s was not sent, not connected to %s (%s)".formatted(action, address,
                state));
    }
}
