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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;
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
        subscriptions.markConnected();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("connected", "hangup");
    }

    @Test
    void shouldRunActionOnConnectOncePerConnection() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> delivered.add("connected"));

        //when
        subscriptions.markConnected();
        subscriptions.catchUp();
        subscriptions.markDisconnected();
        subscriptions.catchUp();
        subscriptions.markConnected();

        //then
        assertThat(delivered).containsExactly("connected", "connected");
    }

    @Test
    void shouldRunActionOnConnectOfSubscriptionAddedWhileConnected() {
        //given
        subscriptions.markConnected();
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
        subscriptions.markConnected();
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
        subscriptions.markConnected();

        //then
        assertThat(delivered).isEmpty();
    }

    @Test
    void shouldReportStartOfLossOnlyForSubscriptionsThatTakeEvent() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), null);

        //when/then
        assertThat(subscriptions.markLost(NewChannelEvent.class)).isFalse();
        assertThat(subscriptions.markLost(HangupEvent.class)).isTrue();
        assertThat(subscriptions.markLost(HangupEvent.class)).isFalse();
    }

    @Test
    void shouldDecodeOnlyWhenHandlerTakesEvent() {
        //given
        List<String> decoded = new ArrayList<>();
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), null);

        //when
        subscriptions.deliver(NewChannelEvent.class, () -> {
            decoded.add("newchannel");
            return new NewChannelEvent();
        });
        subscriptions.deliver(HangupEvent.class, () -> {
            decoded.add("hangup");
            return new HangupEvent();
        });

        //then
        assertThat(decoded).containsExactly("hangup");
        assertThat(delivered).containsExactly("hangup");
    }

    @Test
    void shouldSkipEventsAfterLossUntilGapsAreHandledAndLoadStateAgainThere() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> delivered.add("load"));
        subscriptions.markConnected();
        subscriptions.markLost(HangupEvent.class);

        //when
        subscriptions.deliver(new HangupEvent());
        subscriptions.handleGaps();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("load", "load", "hangup");
    }

    @Test
    void shouldDeliverEventsAfterLossToSubscriptionWithoutActionOnConnect() {
        //given
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), null);
        subscriptions.markLost(HangupEvent.class);

        //when
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("hangup");
    }

    @Test
    void shouldDeliverEventsWhenLoadingStateAgainAfterLossFails() {
        //given
        AtomicInteger loads = new AtomicInteger();
        subscriptions.add(List.of(handler(HangupEvent.class, "hangup")), () -> {
            if (loads.incrementAndGet() > 1) {
                throw new IllegalStateException("action failed");
            }
            delivered.add("load");
        });
        subscriptions.markConnected();
        subscriptions.markLost(HangupEvent.class);

        //when
        subscriptions.handleGaps();
        subscriptions.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("load", "hangup");
    }

    @Test
    void shouldRunFailedActionOnConnectAgainAfterGrowingDelay() {
        //given
        AtomicLong now = new AtomicLong();
        AtomicInteger failures = new AtomicInteger(2);
        EventSubscriptions retrying = new EventSubscriptions(now::get, () -> 0);
        retrying.add(List.of(handler(HangupEvent.class, "hangup")), () -> {
            if (failures.getAndDecrement() > 0) {
                throw new IllegalStateException("action failed");
            }
            delivered.add("load");
        });
        retrying.markConnected();

        //when
        now.set(MILLISECONDS.toNanos(500) - 1);
        retrying.deliver(new HangupEvent());
        now.set(MILLISECONDS.toNanos(500));
        retrying.deliver(new HangupEvent());
        now.set(MILLISECONDS.toNanos(1500) - 1);
        retrying.deliver(new HangupEvent());
        now.set(MILLISECONDS.toNanos(1500));
        retrying.deliver(new HangupEvent());
        now.set(SECONDS.toNanos(100));
        retrying.deliver(new HangupEvent());

        //then
        assertThat(delivered).containsExactly("hangup", "hangup", "hangup", "load", "hangup", "hangup");
    }

    @Test
    void shouldNotRunFailedActionOnConnectAgainWhileDisconnected() {
        //given
        AtomicLong now = new AtomicLong();
        AtomicInteger loads = new AtomicInteger();
        EventSubscriptions retrying = new EventSubscriptions(now::get, () -> 0);
        retrying.add(List.of(handler(HangupEvent.class, "hangup")), () -> {
            loads.incrementAndGet();
            throw new IllegalStateException("action failed");
        });
        retrying.markConnected();
        retrying.markDisconnected();

        //when
        now.set(SECONDS.toNanos(10));
        retrying.deliver(new HangupEvent());

        //then
        assertThat(loads).hasValue(1);
        assertThat(delivered).containsExactly("hangup");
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
