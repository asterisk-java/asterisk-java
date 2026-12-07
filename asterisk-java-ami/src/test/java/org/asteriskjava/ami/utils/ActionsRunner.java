/*
 * Copyright 2004-2023 Asterisk Java contributors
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
package org.asteriskjava.ami.utils;

import org.asteriskjava.ami.action.api.ChallengeAction;
import org.asteriskjava.ami.action.api.LoginAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.response.ChallengeActionResponse;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.asteriskjava.ami.event.ManagerEventTypes;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.asteriskjava.ami.event.api.UserEvent;
import org.asteriskjava.ami.test.AmiExchange;
import org.asteriskjava.ami.test.AmiFrame;
import org.asteriskjava.ami.test.AmiTestClient;
import org.asteriskjava.ami.test.AsteriskContainer;

import java.nio.file.Path;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;

import static java.time.ZoneOffset.UTC;
import static java.util.Collections.emptyList;
import static org.apache.commons.codec.digest.DigestUtils.md5Hex;
import static org.asteriskjava.ami.action.api.AuthType.MD5;
import static org.asteriskjava.ami.test.AmiTestClient.SECRET;
import static org.asteriskjava.ami.test.AmiTestClient.USERNAME;

/**
 * Runs a scenario of registered actions on one AMI connection, in order, and records what came back.
 * <p>
 * Each action is sent after the exchange of the previous one is finished (its response, or the event completing its
 * event list), so an action can be built from the previous response. Waiting is limited by a timeout; a missing
 * response fails the run with the whole traffic in the message. The traffic is written to the file given in
 * {@link #recordTrafficTo(Path)}.
 * <p>
 * Events that do not belong to an action are awaited with {@link #awaitEvent(Class, String...)}: the awaited event is
 * decoded into its class and recorded, see {@link ResponseRecorder#getEvent(Class)}. Decoding is strict: a header that
 * the class does not know (it would end up in {@link ManagerEvent#getAttributes()}) fails the run.
 */
public class ActionsRunner {
    private static final AsteriskDecoder asteriskDecoder = new AsteriskDecoder();

    private final List<RegisteredAction> actions = new LinkedList<>();
    private final AsteriskContainer asteriskDocker;

    private Clock clock = Clock.systemUTC();
    private Duration timeout = AmiTestClient.DEFAULT_TIMEOUT;
    private Path trafficFile;

    public ActionsRunner(AsteriskContainer asteriskDocker) {
        this.asteriskDocker = asteriskDocker;
    }

    public ActionsRunner withFixedTime(Instant now) {
        this.clock = Clock.fixed(now, UTC);
        return this;
    }

    public ActionsRunner withTimeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }

    public ActionsRunner recordTrafficTo(Path trafficFile) {
        this.trafficFile = trafficFile;
        return this;
    }

    public ActionsRunner registerLoginSequence() {
        ChallengeAction challengeAction = new ChallengeAction()
                .setActionId("login-seq-1")
                .setAuthType(MD5);

        Function<ManagerActionResponse, ManagerAction> loginActionProvider = prevResponse -> {
            ChallengeActionResponse challengeActionResponse = (ChallengeActionResponse) prevResponse;

            String challenge = challengeActionResponse.getChallenge();
            String bytes = md5Hex(challenge + SECRET);

            return new LoginAction(USERNAME, MD5, bytes)
                    .setActionId("login-seq-2");
        };
        return registerAction(ChallengeAction.class, challengeAction)
                .registerAction(LoginAction.class, loginActionProvider);
    }

    public <A extends ManagerAction> ActionsRunner registerAction(Class<A> actionClass, Function<ManagerActionResponse, ManagerAction> actionProvider) {
        actions.add(new RegisteredAction(actionClass, actionProvider, null));
        return this;
    }

    /**
     * Waits, before the next registered action is sent, for an event that does not belong to an action, e.g. the
     * {@code BridgeEnter} of a channel. {@code headers} are pairs of a header name and its expected value.
     */
    public ActionsRunner awaitEvent(String eventName, String... headers) {
        Predicate<AmiFrame> predicate = eventPredicate(eventName, headers);
        String description = "event %s %s".formatted(eventName, String.join(" ", headers));
        actions.add(new RegisteredAction(null, null, (client, recorder) -> client.awaitEvent(predicate, description)));
        return this;
    }

    /**
     * Waits, before the next registered action is sent, for an event of the given class (matched by its event name,
     * see {@link ManagerEventTypes#nameOf(Class)}) that does not belong to an action. {@code headers} are pairs of a
     * header name and its expected value. The event is decoded strictly and recorded, see
     * {@link ResponseRecorder#getEvent(Class)}.
     */
    public ActionsRunner awaitEvent(Class<? extends ManagerEvent> eventClass, String... headers) {
        String eventName = eventName(eventClass);
        return awaitDecodedEvent(eventClass, eventPredicate(eventName, headers),
                "event %s %s".formatted(eventName, String.join(" ", headers)));
    }

    /**
     * Like {@link #awaitEvent(Class, String...)}, for an event of the given class that matches the predicate, e.g.
     * when no single header that identifies it is always present.
     */
    public ActionsRunner awaitEvent(Class<? extends ManagerEvent> eventClass, Predicate<AmiFrame> predicate,
            String description) {
        String eventName = eventName(eventClass);
        return awaitDecodedEvent(eventClass, eventPredicate(eventName).and(predicate),
                "event %s %s".formatted(eventName, description));
    }

    /**
     * Runs a step, e.g. a login on another connection, after the previous action or event and before the next one.
     */
    public ActionsRunner perform(Step step) {
        actions.add(new RegisteredAction(null, null, (client, recorder) -> {
            try {
                step.run();
            } catch (RuntimeException | Error e) {
                throw e;
            } catch (Exception e) {
                throw new IllegalStateException("Step failed", e);
            }
        }));
        return this;
    }

    private ActionsRunner awaitDecodedEvent(Class<? extends ManagerEvent> eventClass, Predicate<AmiFrame> predicate,
            String description) {
        actions.add(new RegisteredAction(null, null, (client, recorder) -> {
            AmiFrame frame = client.awaitEvent(predicate, description);
            recorder.recordEvent(decodeStrictly(frame, eventClass));
        }));
        return this;
    }

    private static String eventName(Class<? extends ManagerEvent> eventClass) {
        String eventName = ManagerEventTypes.nameOf(eventClass);
        if (eventName == null) {
            throw new IllegalArgumentException("%s is not in ManagerEventTypes".formatted(eventClass.getName()));
        }
        return eventName;
    }

    private static Predicate<AmiFrame> eventPredicate(String eventName, String... headers) {
        if (headers.length % 2 != 0) {
            throw new IllegalArgumentException("Headers must be pairs of a name and a value");
        }
        return frame -> {
            if (!eventName.equalsIgnoreCase(frame.eventName())) {
                return false;
            }
            for (int i = 0; i < headers.length; i += 2) {
                if (!headers[i + 1].equals(frame.get(headers[i]))) {
                    return false;
                }
            }
            return true;
        };
    }

    private static <T extends ManagerEvent> T decodeStrictly(AmiFrame frame, Class<T> eventClass) {
        T event = asteriskDecoder.decode(frame.fields(), eventClass);
        Map<String, String> unknown = event.getAttributes();
        boolean free = event instanceof UserEvent || event instanceof UnknownEvent;
        if (!free && unknown != null && !unknown.isEmpty()) {
            throw new AssertionError("%s does not know the headers %s of:%n%s"
                    .formatted(eventClass.getSimpleName(), unknown.keySet(), frame.raw()));
        }
        return event;
    }

    public <A extends ManagerAction> ActionsRunner registerAction(Class<A> actionClass, ManagerAction managerAction) {
        registerAction(actionClass, managerActionResponse -> managerAction);
        return this;
    }

    public <A extends ManagerAction> ActionsRunner registerAction(ManagerAction managerAction) {
        registerAction(managerAction.getClass(), managerAction);
        return this;
    }

    public ResponseRecorder run() throws InterruptedException {
        try (AmiTestClient client = AmiTestClient.connect(asteriskDocker).withClock(clock).withTimeout(timeout)) {
            try {
                ResponseRecorder responseRecorder = new ResponseRecorder(client.amiVersion());
                ManagerActionResponse previousResponse = null;
                for (RegisteredAction registeredAction : actions) {
                    if (registeredAction.await() != null) {
                        registeredAction.await().accept(client, responseRecorder);
                        continue;
                    }
                    ManagerAction managerAction = registeredAction.provider().apply(previousResponse);
                    Class<? extends ManagerAction> actionClass = registeredAction.actionClass();
                    if (!actionClass.isInstance(managerAction)) {
                        throw new IllegalStateException("Registered %s, but got %s"
                                .formatted(actionClass.getSimpleName(), managerAction.getClass().getSimpleName()));
                    }
                    AmiExchange exchange = client.send(managerAction);
                    responseRecorder.record(managerAction.getActionId(), exchange);
                    previousResponse = exchange.response(ManagerActionResponse.class);
                }
                return responseRecorder;
            } finally {
                if (trafficFile != null) {
                    client.writeTraffic(trafficFile);
                }
            }
        } catch (IllegalStateException e) {
            if (e.getCause() instanceof InterruptedException interruptedException) {
                throw interruptedException;
            }
            throw e;
        }
    }

    private record RegisteredAction(
            Class<? extends ManagerAction> actionClass,
            Function<ManagerActionResponse, ManagerAction> provider,
            BiConsumer<AmiTestClient, ResponseRecorder> await
    ) {
    }

    @FunctionalInterface
    public interface Step {
        void run() throws Exception;
    }

    public static class ResponseRecorder {
        private final String amiVersion;
        private final Map<String, AmiExchange> exchanges = new ConcurrentHashMap<>();
        private final List<ManagerEvent> events = new CopyOnWriteArrayList<>();

        private ResponseRecorder(String amiVersion) {
            this.amiVersion = amiVersion;
        }

        private void record(String actionId, AmiExchange exchange) {
            exchanges.put(actionId, exchange);
        }

        private void recordEvent(ManagerEvent event) {
            events.add(event);
        }

        /**
         * The first event of the given class awaited with {@link ActionsRunner#awaitEvent(Class, String...)}.
         */
        public <T extends ManagerEvent> T getEvent(Class<T> clazz) {
            List<T> matching = getEvents(clazz);
            if (matching.isEmpty()) {
                throw new AssertionError("No %s was awaited".formatted(clazz.getSimpleName()));
            }
            return matching.get(0);
        }

        /**
         * Events of the given class awaited with {@link ActionsRunner#awaitEvent(Class, String...)}, in order.
         */
        public <T extends ManagerEvent> List<T> getEvents(Class<T> clazz) {
            List<T> matching = new ArrayList<>();
            for (ManagerEvent event : events) {
                if (clazz.isInstance(event)) {
                    matching.add(clazz.cast(event));
                }
            }
            return matching;
        }

        /**
         * AMI version from the banner of the connection, e.g. {@code 9.0.0}.
         */
        public String getAmiVersion() {
            return amiVersion;
        }

        public Provider getForAction(String actionId) {
            return new Provider(actionId);
        }

        public <T extends ManagerActionResponse> T getRecorderResponse(String actionId, Class<T> clazz) {
            return getForAction(actionId).getResponse(clazz);
        }

        public class Provider {
            private final String actionId;

            Provider(String actionId) {
                this.actionId = actionId;
            }

            public <T extends ManagerActionResponse> T getResponse(Class<T> clazz) {
                AmiExchange exchange = exchanges.get(actionId);
                return exchange == null ? null : exchange.response(clazz);
            }

            public <T> List<T> getResponseEvents(Class<T> clazz) {
                AmiExchange exchange = exchanges.get(actionId);
                return exchange == null ? emptyList() : exchange.events(clazz);
            }

            /**
             * The raw frames of the exchange, e.g. to use as fixtures.
             */
            public AmiExchange getExchange() {
                return exchanges.get(actionId);
            }
        }
    }
}
