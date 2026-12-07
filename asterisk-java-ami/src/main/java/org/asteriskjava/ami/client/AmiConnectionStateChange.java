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
 * A change of the {@link AmiConnectionState} of an {@link AmiClient}.
 *
 * @param previous the state before the change
 * @param current  the state after the change
 * @param cause    why the connection was lost or could not be opened; {@code null} when nothing failed
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public record AmiConnectionStateChange(AmiConnectionState previous, AmiConnectionState current,
        @Nullable Throwable cause) {
}
