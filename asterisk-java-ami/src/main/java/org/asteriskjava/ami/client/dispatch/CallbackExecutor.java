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

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.Objects.requireNonNull;

/**
 * Runs the callbacks of one client (listeners, completion of returned futures) one at a time and in the order they
 * were submitted, on top of another executor.
 * <p>
 * By default it runs them on virtual threads on Java 21 and later, and on one platform thread of the client on older
 * Java.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class CallbackExecutor implements Executor {
    private static final Logger logger = LoggerFactory.getLogger(CallbackExecutor.class);
    private static final String THREAD_NAME_PREFIX = "asterisk-java-ami-callback-";
    private static final String ASYNC_THREAD_NAME_PREFIX = "asterisk-java-ami-async-";
    private static final AtomicInteger platformThreadSequence = new AtomicInteger();
    private static final @Nullable ThreadFactory virtualThreadFactory = virtualThreadFactory(THREAD_NAME_PREFIX);
    private static final @Nullable Executor asyncExecutor = asyncExecutor();

    private final Queue<Runnable> tasks = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean scheduled = new AtomicBoolean();
    private final Executor delegate;
    private final @Nullable ExecutorService owned;

    private volatile @Nullable Thread drainingThread;

    private CallbackExecutor(Executor delegate, @Nullable ExecutorService owned) {
        this.delegate = delegate;
        this.owned = owned;
    }

    /**
     * Runs the callbacks on the given executor.
     */
    public static CallbackExecutor create(Executor executor) {
        return new CallbackExecutor(requireNonNull(executor, "executor"), null);
    }

    /**
     * Runs the callbacks on a virtual thread on Java 21 and later, and on one platform thread of its own on older Java.
     */
    public static CallbackExecutor create() {
        ThreadFactory factory = virtualThreadFactory;
        if (factory != null) {
            return new CallbackExecutor(threadPerTask(factory), null);
        }
        ExecutorService platformThread = Executors.newSingleThreadExecutor(
                task -> new Thread(task, THREAD_NAME_PREFIX + platformThreadSequence.incrementAndGet()));
        return new CallbackExecutor(platformThread, platformThread);
    }

    public static boolean usesVirtualThreads() {
        return virtualThreadFactory != null;
    }

    /**
     * Queues the task. When the executor underneath rejects running the callbacks, the task is not kept: the rejection
     * is thrown and the task never runs.
     */
    @Override
    public void execute(Runnable task) {
        tasks.add(requireNonNull(task, "task"));
        try {
            schedule();
        } catch (RuntimeException e) {
            if (tasks.remove(task)) {
                throw e;
            }
        }
    }

    /**
     * A new future for a result that a callback of this executor completes. Waiting for it with {@code get} or
     * {@code join} on the thread that runs the callbacks, also through a stage made from it, throws
     * {@link IllegalStateException} while it is not done: the callback that completes it could not run before the wait
     * ends. Its stages added with an {@code *Async} method without an executor do not run on this executor
     * but each on a virtual thread of its own on Java 21 and later, and on the default executor of
     * {@link CompletableFuture} on older Java.
     */
    public <T extends @Nullable Object> CompletableFuture<T> newFuture() {
        return new CallbackFuture<>(this);
    }

    /**
     * Whether the calling thread runs the callbacks of this executor now.
     */
    public boolean isCallbackThread() {
        return drainingThread == Thread.currentThread();
    }

    /**
     * Stops the thread of the client, if it has one, after the tasks submitted so far.
     */
    public void shutdown() {
        if (owned != null) {
            owned.shutdown();
        }
    }

    private void schedule() {
        if (scheduled.compareAndSet(false, true)) {
            try {
                delegate.execute(this::drain);
            } catch (RuntimeException e) {
                scheduled.set(false);
                throw e;
            }
        }
    }

    private void drain() {
        drainingThread = Thread.currentThread();
        try {
            Runnable task;
            while ((task = tasks.poll()) != null) {
                try {
                    task.run();
                } catch (RuntimeException e) {
                    logger.error("Callback {} failed", task, e);
                }
            }
        } finally {
            drainingThread = null;
            scheduled.set(false);
            if (!tasks.isEmpty()) {
                try {
                    schedule();
                } catch (RuntimeException e) {
                    logger.error("Could not run {} pending callbacks", tasks.size(), e);
                }
            }
        }
    }

    private static @Nullable Executor asyncExecutor() {
        ThreadFactory factory = virtualThreadFactory(ASYNC_THREAD_NAME_PREFIX);
        return factory == null ? null : threadPerTask(factory);
    }

    private static Executor threadPerTask(ThreadFactory factory) {
        return task -> {
            Thread thread = requireNonNull(factory.newThread(task), "thread");
            thread.start();
        };
    }

    private static @Nullable ThreadFactory virtualThreadFactory(String namePrefix) {
        if (Runtime.version().feature() < 21) {
            return null;
        }
        try {
            Class<?> builderType = Class.forName("java.lang.Thread$Builder");
            Class<?> virtualBuilderType = Class.forName("java.lang.Thread$Builder$OfVirtual");
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            MethodType ofVirtualType = MethodType.methodType(virtualBuilderType);
            MethodType nameType = MethodType.methodType(builderType, String.class, long.class);
            MethodType factoryType = MethodType.methodType(ThreadFactory.class);
            Object builder = lookup.findStatic(Thread.class, "ofVirtual", ofVirtualType).invoke();
            builder = lookup.findVirtual(builderType, "name", nameType).invoke(builder, namePrefix, 1L);
            return (ThreadFactory) lookup.findVirtual(builderType, "factory", factoryType).invoke(builder);
        } catch (Throwable e) {
            logger.warn("Could not create virtual threads, using a platform thread", e);
            return null;
        }
    }

    private static final class CallbackFuture<T extends @Nullable Object> extends CompletableFuture<T> {
        private final CallbackExecutor executor;

        private CallbackFuture(CallbackExecutor executor) {
            this.executor = executor;
        }

        @Override
        public <U extends @Nullable Object> CompletableFuture<U> newIncompleteFuture() {
            return new CallbackFuture<>(executor);
        }

        @Override
        public Executor defaultExecutor() {
            Executor async = asyncExecutor;
            return async != null ? async : super.defaultExecutor();
        }

        @Override
        public T get() throws InterruptedException, ExecutionException {
            checkNotOnCallbackThread();
            return super.get();
        }

        @Override
        public T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
            checkNotOnCallbackThread();
            return super.get(timeout, unit);
        }

        @Override
        public T join() {
            checkNotOnCallbackThread();
            return super.join();
        }

        private void checkNotOnCallbackThread() {
            if (!isDone() && executor.drainingThread == Thread.currentThread()) {
                throw new IllegalStateException("""
                        Cannot wait on the callback thread for a future that a later callback completes; chain it \
                        with thenCompose instead""");
            }
        }
    }
}
