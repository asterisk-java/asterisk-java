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
import org.asteriskjava.ami.test.AmiExchange;
import org.asteriskjava.ami.test.AmiFrame;
import org.asteriskjava.ami.test.AmiTestClient;
import org.asteriskjava.ami.test.AsteriskContainer;

import java.nio.file.Path;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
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
 */
public class ActionsRunner {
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
        if (headers.length % 2 != 0) {
            throw new IllegalArgumentException("Headers must be pairs of a name and a value");
        }
        Predicate<AmiFrame> predicate = frame -> {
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
        String description = "event %s %s".formatted(eventName, String.join(" ", headers));
        actions.add(new RegisteredAction(null, null, client -> client.awaitEvent(predicate, description)));
        return this;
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
                        registeredAction.await().accept(client);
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
            Consumer<AmiTestClient> await
    ) {
    }

    public static class ResponseRecorder {
        private final String amiVersion;
        private final Map<String, AmiExchange> exchanges = new ConcurrentHashMap<>();

        private ResponseRecorder(String amiVersion) {
            this.amiVersion = amiVersion;
        }

        private void record(String actionId, AmiExchange exchange) {
            exchanges.put(actionId, exchange);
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
