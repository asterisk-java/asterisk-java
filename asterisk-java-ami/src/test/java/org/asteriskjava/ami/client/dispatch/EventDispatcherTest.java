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

import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.UserEvent;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * @author Piotr Olaszewski
 */
@NullMarked
class EventDispatcherTest {
    private static final int LIMIT = 3;
    private static final EventDecoder<ManagerEvent> AS_IS = new EventDecoder<>() {
        @Override
        public Class<? extends ManagerEvent> type(ManagerEvent event) {
            return event.getClass();
        }

        @Override
        public ManagerEvent decode(ManagerEvent event) {
            return event;
        }
    };

    private final List<Runnable> drains = new ArrayList<>();
    private final CallbackExecutor executor = CallbackExecutor.create(drains::add);
    private final EventDispatcher<ManagerEvent> dispatcher = new EventDispatcher<>("test", executor, LIMIT, AS_IS);
    private final List<String> calls = new ArrayList<>();

    @Test
    void shouldDeliverQueuedEventsInOrder() {
        //given
        dispatcher.add(List.of(userEvents()), null);

        //when
        dispatch("a", "b", "c");
        runCallbacks();

        //then
        assertThat(calls).containsExactly("a", "b", "c");
    }

    @Test
    void shouldDropEventsThatComeWhenQueueIsFull() {
        //given
        dispatcher.add(List.of(userEvents()), null);

        //when
        dispatch("a", "b", "c", "d", "e");
        runCallbacks();
        dispatch("f");
        runCallbacks();

        //then
        assertThat(calls).containsExactly("a", "b", "c", "f");
    }

    @Test
    void shouldCountOnlyEventsAgainstLimit() {
        //given
        dispatcher.add(List.of(userEvents()), null);
        for (int i = 0; i < LIMIT; i++) {
            executor.execute(() -> calls.add("callback"));
        }

        //when
        dispatch("a", "b", "c");
        runCallbacks();

        //then
        assertThat(calls).containsExactly("callback", "callback", "callback", "a", "b", "c");
    }

    @Test
    void shouldRunActionOnConnectAgainAndSkipQueuedEventsAfterLoss() {
        //given
        dispatcher.add(List.of(userEvents()), () -> calls.add("load"));
        dispatcher.markConnected();
        runCallbacks();

        //when
        dispatch("a", "b", "c", "dropped");
        runCallbacks();
        dispatch("after");
        runCallbacks();

        //then
        assertThat(calls).containsExactly("load", "load", "after");
    }

    @Test
    void shouldRunActionOnConnectAgainOnlyForSubscriptionsThatLostEvents() {
        //given
        dispatcher.add(List.of(userEvents()), () -> calls.add("load users"));
        dispatcher.add(List.of(new EventHandler<>(HangupEvent.class, event -> calls.add("hangup"))),
                () -> calls.add("load channels"));
        dispatcher.markConnected();
        runCallbacks();

        //when
        dispatch(new HangupEvent(), new HangupEvent(), new HangupEvent(), new UserEvent().setUserEvent("dropped"));
        runCallbacks();

        //then
        assertThat(calls).containsExactly("load users", "load channels", "hangup", "hangup", "hangup", "load users");
    }

    @Test
    void shouldLoadStateAgainAfterSkippingQueuedEventsSoThatEventsComingMeanwhileFit() {
        //given
        AtomicInteger loads = new AtomicInteger();
        dispatcher.add(List.of(userEvents()), () -> {
            calls.add("load");
            if (loads.incrementAndGet() == 2) {
                dispatch("meanwhile 1", "meanwhile 2", "meanwhile 3");
            }
        });
        dispatcher.markConnected();
        runCallbacks();

        //when
        dispatch("a", "b", "c", "dropped");
        runCallbacks();

        //then
        assertThat(calls).containsExactly("load", "load", "meanwhile 1", "meanwhile 2", "meanwhile 3");
    }

    @Test
    void shouldDropWaitingAndLaterEventsWhenClosed() {
        //given
        dispatcher.add(List.of(userEvents()), null);
        dispatch("a", "b");

        //when
        int dropped = dispatcher.close();
        dispatch("c");
        runCallbacks();

        //then
        assertThat(calls).isEmpty();
        assertThat(dropped).isEqualTo(2);
    }

    @Test
    void shouldBeDrainedWhenHandlersFinishedQueuedEvents() {
        //given
        dispatcher.add(List.of(userEvents()), null);
        dispatch("a", "b");

        //when
        CompletableFuture<Void> drained = dispatcher.whenDrained();
        boolean drainedAtOnce = drained.isDone();
        runCallbacks();

        //then
        assertThat(drainedAtOnce).isFalse();
        assertThat(drained).isCompleted();
        assertThat(calls).containsExactly("a", "b");
        assertThat(dispatcher.close()).isZero();
    }

    @Test
    void shouldNotRunActionOnConnectWhenClosed() {
        //given
        dispatcher.add(List.of(userEvents()), () -> calls.add("load"));
        dispatcher.markConnected();

        //when
        dispatcher.close();
        runCallbacks();

        //then
        assertThat(calls).isEmpty();
    }

    @Test
    void shouldNotWaitForItselfToDrainOnCallbackThread() {
        //given
        executor.execute(() -> calls.add("drained at once: " + dispatcher.whenDrained().isDone()));

        //when
        runCallbacks();

        //then
        assertThat(calls).containsExactly("drained at once: true");
    }

    @Test
    void shouldNotRunActionOnConnectAfterLossWhileDisconnected() {
        //given
        dispatcher.add(List.of(userEvents()), () -> calls.add("load"));
        dispatcher.markConnected();
        runCallbacks();
        dispatcher.markDisconnected();

        //when
        dispatch("a", "b", "c", "dropped");
        runCallbacks();

        //then
        assertThat(calls).containsExactly("load", "a", "b", "c");
    }

    @Test
    void shouldDeliverNothingWhenEventCannotBeDecoded() {
        //given
        EventDispatcher<String> undecodable = new EventDispatcher<>("test", executor, LIMIT, new EventDecoder<>() {
            @Override
            public Class<? extends ManagerEvent> type(String event) {
                return UserEvent.class;
            }

            @Override
            public @Nullable ManagerEvent decode(String event) {
                return null;
            }
        });
        undecodable.add(List.of(userEvents()), null);

        //when
        undecodable.offer("a");
        runCallbacks();

        //then
        assertThat(calls).isEmpty();
    }

    @Test
    void shouldRunFailedActionOnConnectAgainBeforeEventThatComesAfterDelay() {
        //given
        AtomicLong now = new AtomicLong();
        AtomicInteger failures = new AtomicInteger(1);
        EventDispatcher<ManagerEvent> timed = new EventDispatcher<>("test", executor, false, LIMIT, AS_IS, now::get);
        timed.add(List.of(userEvents()), () -> {
            if (failures.getAndDecrement() > 0) {
                throw new IllegalStateException("action failed");
            }
            calls.add("load");
        });
        timed.markConnected();
        runCallbacks();

        //when
        timed.offer(new UserEvent().setUserEvent("before"));
        runCallbacks();
        now.set(SECONDS.toNanos(1));
        timed.offer(new UserEvent().setUserEvent("after"));
        runCallbacks();

        //then
        assertThat(calls).containsExactly("before", "load", "after");
    }

    @Test
    void shouldRejectLimitThatIsNotPositive() {
        //when/then
        assertThatCode(() -> new EventDispatcher<>("test", executor, 0, AS_IS))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("limit must be positive, was 0");
    }

    private EventHandler<UserEvent> userEvents() {
        return new EventHandler<>(UserEvent.class, event -> calls.add(event.getUserEvent()));
    }

    private void dispatch(String... names) {
        for (String name : names) {
            dispatch(new UserEvent().setUserEvent(name));
        }
    }

    private void dispatch(ManagerEvent... events) {
        for (ManagerEvent event : events) {
            dispatcher.offer(event);
        }
    }

    private void runCallbacks() {
        while (!drains.isEmpty()) {
            drains.remove(0).run();
        }
    }
}
