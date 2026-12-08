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
 * The client could not connect: the TCP connection failed, the peer is not the Asterisk Manager Interface, or the
 * connection was closed or timed out before the login completed.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AmiConnectException extends AmiException {
    public AmiConnectException(String message) {
        super(message);
    }

    public AmiConnectException(@Nullable String message, @Nullable Throwable cause) {
        super(message, cause);
    }
}
