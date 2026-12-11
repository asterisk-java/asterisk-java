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

import org.asteriskjava.ami.client.dispatch.CallbackExecutor;
import org.asteriskjava.ami.client.dispatch.EventSubscriptions;
import org.asteriskjava.ami.client.transport.ReceivedEvent;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.RejectedExecutionException;
import java.util.function.BooleanSupplier;

import static java.util.Objects.requireNonNull;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTED;

/**
 * The {@link AmiEvents} of an {@link AmiClient}: takes the events of its connection on the I/O thread and passes those
 * that a subscription takes to the callback thread, where they are decoded and delivered. The client passes the
 * changes of its state on the callback thread too, before the events of a new connection, so that the actions on
 * connect of the subscriptions run before them.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class AmiClientEvents implements AmiEvents {
    private static final Logger logger = LoggerFactory.getLogger(AmiClientEvents.class);

    private final AmiClientConfig config;
    private final AsteriskDecoder decoder;
    private final CallbackExecutor callbackExecutor;
    private final BooleanSupplier closed;
    private final EventSubscriptions subscriptions = new EventSubscriptions();

    /**
     * @param closed whether {@link AmiClient#close()} was called
     */
    AmiClientEvents(AmiClientConfig config, AsteriskDecoder decoder, CallbackExecutor callbackExecutor,
            BooleanSupplier closed) {
        this.config = config;
        this.decoder = decoder;
        this.callbackExecutor = callbackExecutor;
        this.closed = closed;
    }

    @Override
    public AmiSubscription subscribe(AmiEventHandlers handlers) {
        AmiEventHandlers subscribed = requireNonNull(handlers, "handlers");
        if (closed.getAsBoolean()) {
            throw new IllegalStateException("%s is closed".formatted(this));
        }
        Runnable onConnected = subscribed.reconnects().connectedAction();
        AmiSubscription subscription = subscriptions.add(subscribed.handlers(), onConnected);
        if (onConnected != null) {
            runLater(subscriptions::catchUp);
        }
        return subscription;
    }

    @Override
    public String toString() {
        return "AmiEvents[%s@%s]".formatted(config.username(), config.address());
    }

    /**
     * Takes an event of the current connection of the client; called on the I/O thread.
     */
    void received(ReceivedEvent received) {
        if (subscriptions.accepts(received.type())) {
            runLater(() -> deliver(received));
        }
    }

    /**
     * Takes a change of the state of the client; called on the callback thread.
     */
    void stateChanged(AmiConnectionState state) {
        if (state == CONNECTED) {
            subscriptions.connected();
        } else {
            subscriptions.disconnected();
        }
    }

    private void runLater(Runnable task) {
        try {
            callbackExecutor.execute(task);
        } catch (RejectedExecutionException e) {
            logger.warn("Callback executor of {} rejected a callback", this, e);
        }
    }

    private void deliver(ReceivedEvent received) {
        ManagerEvent event;
        try {
            event = received.decode(decoder);
        } catch (RuntimeException e) {
            logger.warn("Could not decode an event from {}:\n{}", config.address(), received, e);
            return;
        }
        subscriptions.deliver(event);
    }
}
