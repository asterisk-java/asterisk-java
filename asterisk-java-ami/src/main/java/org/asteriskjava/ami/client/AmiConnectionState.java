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
 * State of the connection of an {@link AmiClient} to Asterisk.
 * <pre>
 * DISCONNECTED → CONNECTING → CONNECTED     (start)
 * CONNECTED → RECONNECTING → CONNECTED      (connection lost, reconnect on)
 * CONNECTED → DISCONNECTED                  (connection lost, reconnect off)
 * CONNECTING → DISCONNECTED                 (connect failed, reconnect off)
 * any state → CLOSING → CLOSED              (close)
 * </pre>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum AmiConnectionState {
    /**
     * Not connected and not trying: before {@link AmiClient#start()}, or after the connection failed or was lost with
     * reconnect off. {@link AmiClient#start()} starts again.
     */
    DISCONNECTED,
    /**
     * Connecting and logging in for the first time after {@link AmiClient#start()}; failed attempts are repeated with
     * the reconnect delays.
     */
    CONNECTING,
    /**
     * Logged in.
     */
    CONNECTED,
    /**
     * The connection was lost; the client connects and logs in again until it succeeds or is closed.
     */
    RECONNECTING,
    /**
     * {@link AmiClient#close()} waits for the pending actions and logs off; no new action is sent.
     */
    CLOSING,
    /**
     * The connection is closed for good; the handlers may still finish the events that came before.
     */
    CLOSED,
}
