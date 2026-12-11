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
 * A subscription to events, made with {@link AmiEvents}, or to state changes, made with
 * {@link AmiClient#addStateListener(AmiConnectionStateListener)}. Closing it stops the delivery: after {@link #close()}
 * returns, its handlers get no further event or change; one that a handler is already handling on another thread
 * finishes.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public interface AmiSubscription extends AutoCloseable {
    /**
     * Ends the subscription. Calling it again does nothing.
     */
    @Override
    void close();
}
