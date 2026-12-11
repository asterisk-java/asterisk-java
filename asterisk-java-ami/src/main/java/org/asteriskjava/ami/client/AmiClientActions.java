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

import org.asteriskjava.ami.action.ManagerActionTypes;
import org.asteriskjava.ami.action.api.ChallengeAction;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.LogoffAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.OriginateAction;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.action.api.response.ResponseType;
import org.asteriskjava.ami.client.dispatch.CallbackExecutor;
import org.asteriskjava.ami.client.transport.ActionExchange;
import org.asteriskjava.ami.client.transport.ActionIds;
import org.asteriskjava.ami.client.transport.ActionRequest;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.databind.AsteriskEncoder;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Function;
import java.util.function.Supplier;

import static java.util.Objects.requireNonNull;
import static org.asteriskjava.ami.client.AmiConnectionState.CONNECTED;

/**
 * The {@link AmiActions} of an {@link AmiClient}: prepares an action on the calling thread, has the client send it on
 * its current connection and decodes its response.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class AmiClientActions implements AmiActions {
    private static final Duration ASTERISK_ORIGINATE_TIMEOUT = Duration.ofSeconds(30);

    private final AmiClientConfig config;
    private final boolean receivesCallEvents;
    private final AsteriskEncoder encoder;
    private final AsteriskDecoder decoder;
    private final ActionIds actionIds;
    private final CallbackExecutor callbackExecutor;
    private final Supplier<AmiConnectionState> state;
    private final Function<ActionRequest, CompletableFuture<ActionExchange>> dispatch;

    /**
     * @param state    the state of the client
     * @param dispatch sends a request on the current connection of the client; the returned future completes with
     *                 its exchange, or fails when it cannot be sent
     */
    AmiClientActions(AmiClientConfig config, AsteriskEncoder encoder, AsteriskDecoder decoder, ActionIds actionIds,
            CallbackExecutor callbackExecutor, Supplier<AmiConnectionState> state,
            Function<ActionRequest, CompletableFuture<ActionExchange>> dispatch) {
        this.config = config;
        receivesCallEvents = config.sessionSettings().receivesCallEvents();
        this.encoder = encoder;
        this.decoder = decoder;
        this.actionIds = actionIds;
        this.callbackExecutor = callbackExecutor;
        this.state = state;
        this.dispatch = dispatch;
    }

    @Override
    public <R extends ManagerActionResponse> R send(ManagerAction<R> action) {
        return send(action, defaultTimeout(action));
    }

    @Override
    public <R extends ManagerActionResponse> R send(ManagerAction<R> action, Duration timeout) {
        PreparedAction<R> prepared = prepare(action, timeout);
        CompletableFuture<ActionExchange> exchange = dispatch.apply(prepared.request());
        try {
            return toResponse(prepared, exchange.get());
        } catch (InterruptedException e) {
            exchange.cancel(false);
            Thread.currentThread().interrupt();
            throw new AmiException("Interrupted while waiting for the answer to %s".formatted(prepared.request()), e);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            throw onCallingThread(cause != null ? cause : e);
        }
    }

    @Override
    public <R extends ManagerActionResponse> CompletableFuture<R> sendAsync(ManagerAction<R> action) {
        return sendAsync(action, defaultTimeout(action));
    }

    @Override
    public <R extends ManagerActionResponse> CompletableFuture<R> sendAsync(ManagerAction<R> action, Duration timeout) {
        requireNonNull(action, "action");
        requireNonNull(timeout, "timeout");
        CompletableFuture<R> response = callbackExecutor.newFuture();
        PreparedAction<R> prepared;
        try {
            prepared = prepare(action, timeout);
        } catch (RuntimeException e) {
            response.completeExceptionally(e);
            return response;
        }
        CompletableFuture<ActionExchange> exchange = dispatch.apply(prepared.request());
        exchange.whenComplete((result, error) -> runLaterOrNow(() -> {
            if (error != null) {
                response.completeExceptionally(unwrap(error));
                return;
            }
            try {
                response.complete(toResponse(prepared, requireNonNull(result, "result")));
            } catch (RuntimeException e) {
                response.completeExceptionally(e);
            } catch (Error e) {
                response.completeExceptionally(e);
                throw e;
            }
        }));
        response.whenComplete((result, error) -> {
            if (response.isCancelled()) {
                exchange.cancel(false);
            }
        });
        return response;
    }

    @Override
    public String toString() {
        return "AmiActions[%s@%s]".formatted(config.username(), config.address());
    }

    private Duration defaultTimeout(ManagerAction<?> action) {
        if (action instanceof OriginateAction originate && Boolean.TRUE.equals(originate.getAsync())
                && receivesCallEvents) {
            Duration ringTimeout = originate.getTimeout() != null ? originate.getTimeout() : ASTERISK_ORIGINATE_TIMEOUT;
            return plusSaturated(ringTimeout, config.actionTimeout());
        }
        return config.actionTimeout();
    }

    private <R extends ManagerActionResponse> PreparedAction<R> prepare(ManagerAction<R> action, Duration timeout) {
        requireNonNull(action, "action");
        requirePositive(timeout);
        if (action instanceof LoginAction || action instanceof ChallengeAction || action instanceof LogoffAction) {
            throw new IllegalArgumentException("%s is sent by the client itself".formatted(action.getAction()));
        }
        @SuppressWarnings("unchecked")
        Class<R> responseType = (Class<R>) ManagerActionTypes.responseType(action.getClass());
        String actionId = action.getActionId() != null ? action.getActionId() : actionIds.next();
        AmiConnectionState current = state.get();
        if (current != CONNECTED) {
            throw AmiNotConnectedException.notSent(ActionRequest.describe(action.getAction(), actionId),
                    config.address(), current);
        }
        return new PreparedAction<>(ActionRequest.of(action, actionId, encoder, timeout), responseType);
    }

    private <R extends ManagerActionResponse> R toResponse(PreparedAction<R> prepared, ActionExchange exchange) {
        R response;
        try {
            response = exchange.decode(decoder, prepared.responseType());
        } catch (RuntimeException e) {
            throw new AmiException("Could not decode the answer to %s from %s".formatted(prepared.request(),
                    config.address()), e);
        }
        if (response.getResponse() == ResponseType.ERROR) {
            throw new AmiActionException("Asterisk at %s answered %s with an error: %s".formatted(config.address(),
                    prepared.request(), response.getMessage()), response);
        }
        return response;
    }

    private void runLaterOrNow(Runnable task) {
        try {
            callbackExecutor.execute(task);
        } catch (RejectedExecutionException e) {
            task.run();
        }
    }

    private static Throwable unwrap(Throwable error) {
        if (error instanceof CompletionException && error.getCause() != null) {
            return error.getCause();
        }
        return error;
    }

    private static RuntimeException onCallingThread(Throwable failure) {
        String message = failure.getMessage();
        if (failure instanceof AmiTimeoutException) {
            return new AmiTimeoutException(message, failure);
        }
        if (failure instanceof AmiConnectionLostException) {
            return new AmiConnectionLostException(message, failure);
        }
        if (failure instanceof AmiNotConnectedException) {
            return new AmiNotConnectedException(message, failure);
        }
        if (failure instanceof IllegalArgumentException) {
            return new IllegalArgumentException(message, failure);
        }
        if (failure instanceof Error error) {
            throw error;
        }
        return new AmiException(message, failure);
    }

    private static void requirePositive(Duration timeout) {
        requireNonNull(timeout, "timeout");
        if (timeout.isNegative() || timeout.isZero()) {
            throw new IllegalArgumentException("timeout must be positive, was %s".formatted(timeout));
        }
    }

    private static Duration plusSaturated(Duration duration, Duration other) {
        try {
            return duration.plus(other);
        } catch (ArithmeticException e) {
            return ChronoUnit.FOREVER.getDuration();
        }
    }

    private record PreparedAction<R extends ManagerActionResponse>(ActionRequest request, Class<R> responseType) {
    }
}
