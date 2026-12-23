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

import org.asteriskjava.ami.event.api.ManagerEvent;

import java.util.function.Consumer;

import static org.asteriskjava.ami.client.AmiReconnects.ignore;

/**
 * Delivers the events Asterisk sends on its own, e.g. {@code Newchannel} or {@code Hangup}, to subscribers.
 * <pre>{@code
 * AmiEvents events = client.events();
 * AmiSubscription hangups = events.subscribe(HangupEvent.class, event -> System.out.println(event.getChannel()));
 *
 * AmiSubscription calls = events.subscribe(AmiEventHandlers.builder(AmiReconnects.onConnected(this::loadChannels))
 *         .on(NewChannelEvent.class, this::onNewChannel)
 *         .on(HangupEvent.class, this::onHangup)
 *         .build());
 * }</pre>
 * A handler of a class gets the events of that class and of its subclasses: {@code ManagerEvent.class} gets all
 * events, {@link org.asteriskjava.ami.event.api.UnknownEvent} the events without a class of their own (e.g. from a
 * newer Asterisk or a third-party module). An event that several handlers take is given to each of them, in the order
 * of the subscriptions and, within one subscription, of its handlers; a subscription with a thread of its own gets it
 * on that thread, at its own pace. Only events that some handler takes are decoded.
 * <p>
 * Events with the {@code ActionID} of an action whose exchange is still pending, such as the events of a list or
 * {@code OriginateResponse} of an {@code Originate} with {@code Async: true}, are part of its response (see
 * {@link AmiActions}) and are not given to subscribers. An event that comes after the exchange of its action ended,
 * e.g. after a timeout, is.
 * <p>
 * Handlers run one at a time, in the order the events came, on the callback thread of the client: the thread of the
 * state listeners and of the completions of {@code sendAsync}, never the I/O thread. A slow handler holds up all
 * callbacks of the client while the events wait in memory, so longer work belongs on an executor of its own, or the
 * subscription on a thread of its own ({@link AmiEventHandlers.Builder#ownThread()}). At most
 * {@link AmiClient.Builder#maxPendingEvents(int)} events wait in one queue; the client logs a warning when events wait
 * longer than a second, and drops the events that come while the queue is full: the subscriptions that would take them
 * lose them and do what their {@link AmiReconnects} says. An exception thrown by a handler is logged; the other
 * handlers still get the event.
 * <p>
 * Subscriptions can be made before {@link AmiClient#start()}, not after {@link AmiClient#close()}, and are kept when
 * the connection is lost. Events sent while the client is not connected are lost. Handlers subscribed with
 * {@link AmiEventHandlers} say with {@link AmiReconnects} what they do about it, a handler subscribed with
 * {@link #subscribe(Class, Consumer)} ignores it.
 * <p>
 * {@link AmiClient#close()} lets the handlers finish the events that came before the client logged off, within its
 * shutdown timeout. The client sends no actions then: an action sent by a handler fails with
 * {@link AmiNotConnectedException}.
 * <p>
 * Which events Asterisk sends depends on the event mask of the client
 * ({@link AmiClient.Builder#eventMask(org.asteriskjava.ami.action.api.EventMask...)}) and on the {@code read}
 * permissions and {@code eventfilter} of its user in {@code manager.conf}.
 * <p>
 * The {@code AmiEvents} of a client ({@link AmiClient#events()}) is thread-safe: subscriptions can be made and closed
 * on any thread.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public interface AmiEvents {
    /**
     * Subscribes a handler to the events of the given class and its subclasses, with {@link AmiReconnects#ignore()}.
     *
     * @throws IllegalStateException when the client is closed
     */
    default <E extends ManagerEvent> AmiSubscription subscribe(Class<E> eventType, Consumer<? super E> handler) {
        return subscribe(AmiEventHandlers.builder(ignore()).on(eventType, handler).build());
    }

    /**
     * Subscribes several handlers with one subscription; closing it ends all of them.
     *
     * @throws IllegalStateException when the client is closed
     */
    AmiSubscription subscribe(AmiEventHandlers handlers);
}
