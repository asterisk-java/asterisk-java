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

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

/**
 * @author Piotr Olaszewski
 */
class CallbackExecutorTest {
    private static final boolean JAVA_21 = Runtime.version().feature() >= 21;

    @Test
    void shouldRunTasksOneAtATimeInSubmissionOrder() throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            //given
            CallbackExecutor executor = CallbackExecutor.create(pool);
            List<Integer> order = Collections.synchronizedList(new ArrayList<>());
            AtomicInteger running = new AtomicInteger();
            AtomicInteger maxRunning = new AtomicInteger();
            CountDownLatch done = new CountDownLatch(1000);

            //when
            for (int i = 0; i < 1000; i++) {
                int task = i;
                executor.execute(() -> {
                    maxRunning.accumulateAndGet(running.incrementAndGet(), Math::max);
                    order.add(task);
                    running.decrementAndGet();
                    done.countDown();
                });
            }

            //then
            assertThat(done.await(10, SECONDS)).isTrue();
            assertThat(order).containsExactlyElementsOf(IntStream.range(0, 1000).boxed().toList());
            assertThat(maxRunning).hasValue(1);
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    void shouldGoOnAfterFailedTask() throws Exception {
        //given
        CallbackExecutor executor = CallbackExecutor.create();
        CompletableFuture<String> next = new CompletableFuture<>();

        //when
        executor.execute(() -> {
            throw new IllegalStateException("listener failed");
        });
        executor.execute(() -> next.complete("ran"));

        //then
        assertThat(next.get(10, SECONDS)).isEqualTo("ran");
        executor.shutdown();
    }

    @Test
    void shouldRunOnVirtualThreadOnJava21AndOnPlatformThreadBefore() throws Exception {
        //given
        CallbackExecutor executor = CallbackExecutor.create();
        CompletableFuture<Thread> thread = new CompletableFuture<>();

        //when
        executor.execute(() -> thread.complete(Thread.currentThread()));

        //then
        Thread actual = thread.get(10, SECONDS);
        assertThat(CallbackExecutor.usesVirtualThreads()).isEqualTo(JAVA_21);
        assertThat(isVirtual(actual)).isEqualTo(JAVA_21);
        assertThat(actual.getName()).startsWith("asterisk-java-ami-callback-");
        executor.shutdown();
    }

    @Test
    void shouldRejectWaitingOnCallbackThreadForFutureThatCallbackCompletes() throws Exception {
        //given
        CallbackExecutor executor = CallbackExecutor.create();
        CompletableFuture<String> future = executor.newFuture();
        CompletableFuture<List<Throwable>> failures = new CompletableFuture<>();

        //when
        executor.execute(() -> failures.complete(Arrays.asList(
                catchThrowable(future::join),
                catchThrowable(future::get),
                catchThrowable(() -> future.get(1, SECONDS)),
                catchThrowable(() -> future.thenApply(String::length).join()))));

        //then
        assertThat(failures.get(10, SECONDS)).hasSize(4).allSatisfy(failure -> assertThat(failure)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageStartingWith("Cannot wait on the callback thread"));
        executor.shutdown();
    }

    @Test
    void shouldReturnFutureThatIsDoneOnCallbackThread() throws Exception {
        //given
        CallbackExecutor executor = CallbackExecutor.create();
        CompletableFuture<String> future = executor.newFuture();
        future.complete("done");
        CompletableFuture<String> joined = new CompletableFuture<>();

        //when
        executor.execute(() -> joined.complete(future.join()));

        //then
        assertThat(joined.get(10, SECONDS)).isEqualTo("done");
        executor.shutdown();
    }

    @Test
    void shouldWaitOnOtherThreadForFutureThatCallbackCompletes() throws Exception {
        //given
        CallbackExecutor executor = CallbackExecutor.create();
        CompletableFuture<String> future = executor.newFuture();

        //when
        executor.execute(() -> future.complete("done"));

        //then
        assertThat(future.thenApply(String::toUpperCase).get(10, SECONDS)).isEqualTo("DONE");
        executor.shutdown();
    }

    @Test
    void shouldNotHoldUpCallbacksWithAsyncStageWithoutExecutor() throws Exception {
        //given
        CallbackExecutor executor = CallbackExecutor.create();
        CompletableFuture<String> future = executor.newFuture();
        CompletableFuture<String> nextCallback = new CompletableFuture<>();
        CompletableFuture<Thread> stage = future.thenApply(String::length).thenApplyAsync(length -> {
            nextCallback.orTimeout(10, SECONDS).join();
            return Thread.currentThread();
        });

        //when
        executor.execute(() -> future.complete("done"));
        executor.execute(() -> nextCallback.complete("ran"));

        //then
        Thread actual = stage.get(10, SECONDS);
        assertThat(isVirtual(actual)).isEqualTo(JAVA_21);
        assertThat(actual.getName()).doesNotStartWith("asterisk-java-ami-callback-");
        executor.shutdown();
    }

    @Test
    void shouldNotKeepTaskThatExecutorRejected() {
        //given
        AtomicInteger offers = new AtomicInteger();
        Executor rejectingFirst = task -> {
            if (offers.getAndIncrement() == 0) {
                throw new RejectedExecutionException("rejected");
            }
            task.run();
        };
        CallbackExecutor executor = CallbackExecutor.create(rejectingFirst);
        List<String> ran = new CopyOnWriteArrayList<>();

        //when
        Throwable rejected = catchThrowable(() -> executor.execute(() -> ran.add("first")));
        executor.execute(() -> ran.add("second"));

        //then
        assertThat(rejected).isInstanceOf(RejectedExecutionException.class);
        assertThat(ran).containsExactly("second");
    }

    private static boolean isVirtual(Thread thread) throws ReflectiveOperationException {
        return JAVA_21 && (boolean) Thread.class.getMethod("isVirtual").invoke(thread);
    }
}
