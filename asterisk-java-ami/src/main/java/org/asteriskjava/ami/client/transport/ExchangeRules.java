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

import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.annotation.GeneratedEvents.Trigger;
import org.asteriskjava.ami.event.ManagerEventTypes;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static org.asteriskjava.ami.action.annotation.GeneratedEvents.Trigger.ACTION_FIELD;
import static org.asteriskjava.ami.action.annotation.GeneratedEvents.Trigger.EVENT_LIST;

/**
 * When the exchange of an action ends, from the {@link GeneratedEvents} of its class: right after the response, or
 * after the event that ends the events of the action. Kept per action class.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
final class ExchangeRules {
    private static final ClassValue<ExchangeRules> RULES = new ClassValue<>() {
        @Override
        protected ExchangeRules computeValue(Class<?> actionClass) {
            return fromAnnotation(actionClass.getAnnotation(GeneratedEvents.class));
        }
    };

    private final Trigger trigger;
    private final @Nullable String field;
    private final List<String> lastEvents;

    private ExchangeRules(Trigger trigger, @Nullable String field, List<String> lastEvents) {
        this.trigger = trigger;
        this.field = field;
        this.lastEvents = lastEvents;
    }

    static ExchangeRules of(Class<?> actionClass) {
        return RULES.get(actionClass);
    }

    /**
     * Rules of an action without {@link GeneratedEvents}: its exchange ends with the response, unless the response
     * starts an event list.
     */
    static ExchangeRules none() {
        return new ExchangeRules(EVENT_LIST, null, List.of());
    }

    /**
     * For {@link Trigger#ACTION_FIELD}: the AMI name of the field of the action that turns the events on; otherwise
     * {@code null}.
     */
    @Nullable String field() {
        return field;
    }

    /**
     * Whether events follow the response: it starts an event list ({@code EventList: start}), or it is a successful
     * response of an action that is followed by events after every success ({@link Trigger#SUCCESS}) or when its field
     * turns them on ({@link Trigger#ACTION_FIELD}).
     *
     * @param fieldSet whether the field of an {@link Trigger#ACTION_FIELD} action turns the events on and they reach
     *                 the session
     */
    boolean followedByEvents(AmiFrame response, boolean fieldSet) {
        if ("start".equalsIgnoreCase(response.get("EventList"))) {
            return true;
        }
        if (!"Success".equalsIgnoreCase(response.get("Response"))) {
            return false;
        }
        return switch (trigger) {
            case EVENT_LIST -> false;
            case SUCCESS -> true;
            case ACTION_FIELD -> fieldSet;
        };
    }

    /**
     * Whether the event ends the events of the action: it carries {@code EventList: Complete}, or its class is declared
     * with {@code complete = true}.
     */
    boolean isLast(AmiFrame event) {
        if ("Complete".equalsIgnoreCase(event.get("EventList"))) {
            return true;
        }
        String eventName = event.get("Event");
        for (String lastEvent : lastEvents) {
            if (lastEvent.equalsIgnoreCase(eventName)) {
                return true;
            }
        }
        return false;
    }

    private static ExchangeRules fromAnnotation(@Nullable GeneratedEvents generatedEvents) {
        if (generatedEvents == null) {
            return none();
        }
        List<String> lastEvents = new ArrayList<>();
        for (GeneratedEvents.Event event : generatedEvents.value()) {
            String eventName = ManagerEventTypes.nameOf(event.value());
            if (event.complete() && eventName != null) {
                lastEvents.add(eventName);
            }
        }
        Trigger trigger = generatedEvents.trigger();
        String field = trigger == ACTION_FIELD ? generatedEvents.field() : null;
        return new ExchangeRules(trigger, field, List.copyOf(lastEvents));
    }
}
