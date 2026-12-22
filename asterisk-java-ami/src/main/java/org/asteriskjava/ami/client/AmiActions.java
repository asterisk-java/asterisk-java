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

import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

/**
 * Sends AMI actions and returns their responses, typed by the action: {@code send(new CommandAction(...))} returns a
 * {@code CommandActionResponse}.
 * <p>
 * An action is complete when its whole exchange has come: the response and, for actions that Asterisk answers with
 * events (a list such as {@code CoreShowChannels}), all events with its {@code ActionID} up to the one that ends them.
 * {@code Originate} with {@code Async: true} is complete with its {@code OriginateResponse}, when the event mask of the
 * client lets call events through (it does by default); the user also needs {@code read} permission for
 * {@code call} in {@code manager.conf}, or the exchange ends with a timeout. These events are in
 * {@link ManagerActionResponse#events()} and are not given to event subscribers (see {@link AmiEvents}). Other
 * events that an action causes later, e.g. {@code Hangup} of an originated call, are not part of its exchange.
 * <p>
 * An action without {@code ActionID} is sent with one given by the client ({@code asterisk-java-ami-3f9a1c0b-1},
 * ..., with a random part of the client); an action with one is sent with it. The action object is never changed, so
 * it can be sent again, also from several threads at once.
 * <p>
 * Actions are not queued: when the client is not {@link AmiConnectionState#CONNECTED} they fail at once with
 * {@link AmiNotConnectedException}, and an action that is pending when the connection is lost fails with
 * {@link AmiConnectionLostException}; it is not sent again.
 * <p>
 * The {@code AmiActions} of a client ({@link AmiClient#actions()}) is thread-safe: actions can be sent from any thread,
 * also from several at once.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public interface AmiActions {
    /**
     * Sends the action and waits until its exchange is complete, at most the action timeout of the client. An
     * {@code Originate} with {@code Async: true} that waits for its {@code OriginateResponse} may take its
     * {@code Timeout} (30 seconds when not set, as in Asterisk) plus the action timeout.
     *
     * @see #send(ManagerAction, Duration)
     */
    <R extends ManagerActionResponse> R send(ManagerAction<R> action);

    /**
     * Sends the action and waits until its exchange is complete. A failure that happens on the I/O thread of the
     * client is thrown as a new exception of the same type, with the same message and the failure as the cause.
     *
     * @param timeout how long the whole exchange may take
     * @return the response, with the events of the action in {@link ManagerActionResponse#events()}
     * @throws AmiActionException          when Asterisk answers with {@code Response: Error}
     * @throws AmiTimeoutException         when the exchange is not complete within the timeout
     * @throws AmiNotConnectedException    when the client is not connected
     * @throws AmiConnectionLostException  when the connection is lost before the exchange is complete
     * @throws AmiException                when the thread is interrupted while waiting (with the interrupt flag set
     *                                     again), the response cannot be decoded (its events are decoded
     *                                     when they are read, see {@link ManagerActionResponse#events()}), or sending fails in another way
     * @throws IllegalArgumentException    when the action is {@code Login}, {@code Challenge} or {@code Logoff}
     *                                     (the client sends them itself), its {@code ActionID} is used by a pending
     *                                     action, or a field contains a line break
     */
    <R extends ManagerActionResponse> R send(ManagerAction<R> action, Duration timeout);

    /**
     * Sends the action without waiting, with the timeout of {@link #send(ManagerAction)}.
     *
     * @see #sendAsync(ManagerAction, Duration)
     */
    <R extends ManagerActionResponse> CompletableFuture<R> sendAsync(ManagerAction<R> action);

    /**
     * Sends the action without waiting. The returned future completes when the exchange is complete, or fails with the
     * exceptions {@link #send(ManagerAction, Duration)} throws. The client completes it on its callback thread, the one
     * of the state listeners, never on its I/O thread; the future of an action that cannot be sent at all, e.g. when
     * the client is not connected, is returned already failed. Cancelling it makes the client stop waiting for the
     * exchange. Every call returns a new future.
     * <p>
     * As with any {@link CompletableFuture}, a stage added to the future before it is completed runs on the thread that
     * completes it, the callback thread, and a stage added after that runs at once on the thread that adds it. The
     * {@code *Async} methods without an executor, e.g. {@code thenAcceptAsync(Consumer)}, never run the stage on the
     * callback thread, but on a virtual thread of its own on Java 21 and later, and on the default executor of
     * {@link CompletableFuture} on older Java.
     * <p>
     * A stage on the callback thread runs before the handlers of the events that came after the response, so a list
     * can be stored there and then kept up to date by the handlers, but it holds up all other callbacks. This includes
     * decoding the events of a long list, which happens when {@link ManagerActionResponse#events()} is read. An
     * {@code *Async} stage does not hold them up, but runs in no order with the handlers.
     * <p>
     * Waiting for the future with {@code get} or {@code join} on the callback thread, e.g. in a state listener or in a
     * stage of another response, throws {@link IllegalStateException}: the future could be completed only after the
     * wait. Chain it with {@code thenCompose} there, or use {@link #send(ManagerAction, Duration)}.
     *
     * @param timeout how long the whole exchange may take
     */
    <R extends ManagerActionResponse> CompletableFuture<R> sendAsync(ManagerAction<R> action, Duration timeout);
}
