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

import static java.util.Objects.requireNonNull;

/**
 * What a subscription does when events start to come after a time in which it could not get them: before the first
 * connection of the client, while the connection was lost, and when its handlers did not keep up and the events that
 * came while its queue was full were dropped (see {@link AmiClient.Builder#maxPendingEvents(int)}). Asterisk does not
 * send those events again, so a subscription that keeps state built from events, e.g. the active channels from
 * {@code Newchannel} and {@code Hangup}, loads that state again with {@link #onConnected(Runnable)}; one that does
 * not, e.g. logging or metrics, uses {@link #ignore()}.
 * <pre>{@code
 * events.subscribe(AmiEventHandlers.builder(AmiReconnects.onConnected(this::loadChannels))
 *         .on(NewChannelEvent.class, event -> channels.put(event.getUniqueId(), event.getChannel()))
 *         .on(HangupEvent.class, event -> channels.remove(event.getUniqueId()))
 *         .build());
 *
 * private void loadChannels() {
 *     EventListActionResponse response = actions.send(new CoreShowChannelsAction());
 *     channels.clear();
 *     response.events(CoreShowChannelEvent.class)
 *             .forEach(event -> channels.put(event.getUniqueId(), event.getChannel()));
 * }
 * }</pre>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiReconnects {
    private static final AmiReconnects IGNORE = new AmiReconnects(null);

    private final @Nullable Runnable onConnected;

    private AmiReconnects(@Nullable Runnable onConnected) {
        this.onConnected = onConnected;
    }

    /**
     * Runs the action before the first event of every connection that the subscription gets: after every login of the
     * client, and at once when the subscription is made while the client is connected. It runs once per connection,
     * on the callback thread, like the handlers.
     * <p>
     * The subscription does not get the events that came before the action ran: the state it loads covers them. Its
     * events wait while the action runs, so it can load the state with a blocking
     * {@link AmiActions#send(org.asteriskjava.ami.action.api.ManagerAction)} and the handlers then apply the events
     * that came meanwhile. An event that happened just before the state was loaded can still come after it, so the
     * handlers should apply events by a key, e.g. the unique ID of the channel.
     * <p>
     * The action runs again when the subscription lost events because its queue was full. The subscription first skips
     * the events that came before the loss and still wait in its queue, then runs the action, and then gets the events
     * that came after the loss: the state it loads covers what it skipped and lost. The queue has to hold the events
     * that come while the action runs (see {@link AmiClient.Builder#maxPendingEvents(int)}).
     * <p>
     * An exception thrown by the action is logged and the subscription gets the events anyway; the action runs again
     * before the first event of the subscription after a delay that doubles from 1 s up to 30 s, each randomized
     * between half and all of its value, until it succeeds or the client connects again.
     */
    public static AmiReconnects onConnected(Runnable action) {
        return new AmiReconnects(requireNonNull(action, "action"));
    }

    /**
     * Does nothing: the subscription gets the events from the moment it is made or the client is connected again, and
     * the events that were not dropped when its queue was full; the client logs how many it lost.
     */
    public static AmiReconnects ignore() {
        return IGNORE;
    }

    @Nullable Runnable connectedAction() {
        return onConnected;
    }

    @Override
    public String toString() {
        return onConnected == null ? "AmiReconnects[ignore]" : "AmiReconnects[onConnected=%s]".formatted(onConnected);
    }
}
