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
package org.asteriskjava.ami.client.dispatch;

import org.asteriskjava.ami.client.AmiSubscription;
import org.asteriskjava.ami.event.api.AbstractChannelEvent;
import org.asteriskjava.ami.event.api.FullyBootedEvent;
import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * @author Piotr Olaszewski
 */
class EventSubscriptionsTest {
    private final EventSubscriptions subscriptions = new EventSubscriptions();
    private final List<String> delivered = new ArrayList<>();

    @Test
    void shouldAcceptEventsOfSubscribedClassesAndTheirSubclasses() {
        //given
        subscriptions.add(List.of(handler(AbstractChannelEvent.class, "channel")), null);

        //when/then
        assertThat(subscriptions.accepts(HangupEvent.class)).isTrue();
        assertThat(subscriptions.accepts(NewChannelEvent.class)).isTrue();
        assertThat(subscriptions.accepts(FullyBootedEvent.class)).isFalse();
        assertThat(subscriptions.accepts(UnknownEvent.class)).isFalse();
    }

    @Test
    void shouldAcceptNothingWithoutSubscriptions() {
        //when/then
        assertThat(subscriptions.accepts(HangupEvent.class)).isFalse();
    }

    @Test
    void shouldDeliverToEveryMatchingHandlerInOrder() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup"),
                handler(NewChannelEvent.class, "newchannel"), handler(ManagerEvent.class, "all")), null);
        subscriptions.add(List.of(handler(AbstractChannelEvent.class, "channel")), null);

        //when
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("hangup", "all", "channel");
    }

    @Test
    void shouldDeliverUnknownEventToHandlersOfUnknownEvent() {
        //given
        subscriptions.add(List.of(handler(UnknownEvent.class, "unknown"),
                handler(HangupEvent.class, "hangup")), null);

        //when
        subscriptions.deliver(new UnknownEvent());

        //then
        assertThat(delivered).containsExactly("unknown");
    }

    @Test
    void shouldStopDeliveringAfterClose() {
        //given
        AmiSubscription subscription = subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), null);

        //when
        subscription.close();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).isEmpty();
        assertThat(subscriptions.accepts(HangupEvent.class)).isFalse();
    }

    @Test
    void shouldStopDeliveringToOtherHandlersOfSubscriptionClosedByHandler() {
        //given
        List<AmiSubscription> subscription = new ArrayList<>();
        subscription.add(subscriptions.add(List.of(
                new EventHandler<>(HangupEvent.class, event -> {
                    delivered.add("closing");
                    subscription.get(0).close();
                }),
                handler(HangupEvent.class, "after close")), null));

        //when
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("closing");
    }

    @Test
    void shouldDeliverToOtherHandlersWhenHandlerThrows() {
        //given
        subscriptions.add(List.of(
                new EventHandler<>(HangupEvent.class, event -> {
                    throw new IllegalStateException("handler failed");
                }),
                handler(HangupEvent.class, "hangup")), null);

        //when
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("hangup");
    }

    @Test
    void shouldDeliverOnlyAfterActionOnConnectRan() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> delivered.add("connected"));

        //when
        subscriptions.deliver(new HangupEvent());
        subscriptions.connected();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("connected", "hangup");
    }

    @Test
    void shouldRunActionOnConnectOncePerConnection() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> delivered.add("connected"));

        //when
        subscriptions.connected();
        subscriptions.catchUp();
        subscriptions.disconnected();
        subscriptions.catchUp();
        subscriptions.connected();

        //then
        assertThat(delivered).containsExactly("connected", "connected");
    }

    @Test
    void shouldRunActionOnConnectOfSubscriptionAddedWhileConnected() {
        //given
        subscriptions.connected();
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> delivered.add("connected"));

        //when
        subscriptions.deliver(new HangupEvent());
        subscriptions.catchUp();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("connected", "hangup");
    }

    @Test
    void shouldDeliverWhenActionOnConnectThrows() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> {
            throw new IllegalStateException("action failed");
        });

        //when
        subscriptions.connected();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("hangup");
    }

    @Test
    void shouldNotRunActionOnConnectOfClosedSubscription() {
        //given
        AmiSubscription subscription = subscriptions.add(List.of(handler(HangupEvent.class, "hangup")),
                () -> delivered.add("connected"));

        //when
        subscription.close();
        subscriptions.connected();

        //then
        assertThat(delivered).isEmpty();
    }

    @Test
    void shouldRejectSubscriptionWithoutHandlers() {
        //when/then
        assertThatCode(() -> subscriptions.add(List.of(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("handlers must not be empty");
    }

    private <E extends ManagerEvent> EventHandler<E> handler(Class<E> eventType, String name) {
        return new EventHandler<>(eventType, event -> delivered.add(name));
    }
}
