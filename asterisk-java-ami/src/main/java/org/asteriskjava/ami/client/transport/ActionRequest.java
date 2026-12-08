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
package org.asteriskjava.ami.client.transport;

import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.databind.AsteriskEncoder;
import org.asteriskjava.ami.databind.utils.AsteriskBoolean;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * An action ready to be sent: encoded with its {@code ActionID}, with the rules of its exchange and its timeout.
 * Immutable; made on the thread that sends the action.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ActionRequest {
    private static final String SECRET_LINE = "\r\nSecret: ";

    private final String name;
    private final String actionId;
    private final byte[] encoded;
    private final ExchangeRules rules;
    private final boolean eventFieldSet;
    private final @Nullable Duration timeout;

    private ActionRequest(String name, String actionId, byte[] encoded, ExchangeRules rules, boolean eventFieldSet,
            @Nullable Duration timeout) {
        this.name = name;
        this.actionId = actionId;
        this.encoded = encoded;
        this.rules = rules;
        this.eventFieldSet = eventFieldSet;
        this.timeout = timeout;
    }

    /**
     * Encodes the action with the given {@code ActionID}; the action is not changed.
     *
     * @param timeout how long the whole exchange may take; {@code null} for no limit
     */
    public static ActionRequest of(ManagerAction<?> action, String actionId, AsteriskEncoder encoder,
            @Nullable Duration timeout) {
        String text = encoder.encode(action, actionId);
        ExchangeRules rules = ExchangeRules.of(action.getClass());
        String field = rules.field();
        boolean eventFieldSet = field != null && AsteriskBoolean.toBoolean(fieldValue(text, field));
        return new ActionRequest(action.getAction(), actionId, text.getBytes(UTF_8), rules, eventFieldSet, timeout);
    }

    /**
     * How an action is named in messages, e.g. {@code Ping (ActionID asterisk-java-ami-1)}.
     */
    public static String describe(String name, String actionId) {
        return "%s (ActionID %s)".formatted(name, actionId);
    }

    /**
     * The value of {@code Action}, e.g. {@code CoreShowChannels}.
     */
    public String name() {
        return name;
    }

    public String actionId() {
        return actionId;
    }

    byte[] encoded() {
        return encoded;
    }

    /**
     * The encoded action as text for the wire log, with the value of {@code Secret} replaced by {@code ***}.
     */
    String loggableText() {
        String text = new String(encoded, UTF_8);
        int secretLine = text.indexOf(SECRET_LINE);
        if (secretLine < 0) {
            return text;
        }
        int valueStart = secretLine + SECRET_LINE.length();
        int valueEnd = text.indexOf('\r', valueStart);
        return text.substring(0, valueStart) + "***" + (valueEnd < 0 ? "" : text.substring(valueEnd));
    }

    ExchangeRules rules() {
        return rules;
    }

    /**
     * Whether events follow the response, see {@link ExchangeRules#followedByEvents(AmiFrame, boolean)}. The events
     * that a field of the action turns on ({@code OriginateResponse} of {@code Originate} with {@code Async: true}) are
     * broadcast as call events, so they are awaited only when the session receives call events.
     */
    boolean followedByEvents(AmiFrame response, boolean receivesCallEvents) {
        return rules.followedByEvents(response, eventFieldSet && receivesCallEvents);
    }

    @Nullable Duration timeout() {
        return timeout;
    }

    @Override
    public String toString() {
        return describe(name, actionId);
    }

    private static @Nullable String fieldValue(String text, String field) {
        String fieldLine = "\r\n" + field + ": ";
        int lineStart = text.indexOf(fieldLine);
        if (lineStart < 0) {
            return null;
        }
        int valueStart = lineStart + fieldLine.length();
        int valueEnd = text.indexOf('\r', valueStart);
        return valueEnd < 0 ? text.substring(valueStart) : text.substring(valueStart, valueEnd);
    }
}
