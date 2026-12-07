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

/**
 * Receives the changes of the {@link AmiConnectionState} of an {@link AmiClient}, in order, on a callback thread of the
 * client, never on its I/O thread.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@FunctionalInterface
public interface AmiConnectionStateListener {
    void stateChanged(AmiConnectionStateChange change);
}
