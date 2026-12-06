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
package org.asteriskjava.ami.action.annotation;

import org.asteriskjava.ami.event.api.ManagerEvent;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Events Asterisk sends in response to an annotated action, after its response and with the same {@code ActionID}.
 * <p>
 * Usually they form an event list: the response carries {@code EventList: start} and the list ends with the event
 * declared with {@code complete = true} (which carries {@code EventList: Complete}). Some actions announce their events
 * differently, see {@link #trigger()}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Documented
@Target(TYPE)
@Retention(RUNTIME)
public @interface GeneratedEvents {
    /**
     * The events, matched by the event name of their class (see
     * {@link org.asteriskjava.ami.event.ManagerEventTypes#nameOf(Class)}).
     */
    Event[] value();

    /**
     * When the events follow the response.
     */
    Trigger trigger() default Trigger.EVENT_LIST;

    /**
     * For {@link Trigger#ACTION_FIELD}: the AMI name of the boolean field of the action that turns the events on,
     * e.g. {@code Async}.
     */
    String field() default "";

    @interface Event {
        Class<? extends ManagerEvent> value();

        /**
         * Whether this event ends the events of the action.
         */
        boolean complete() default false;
    }

    enum Trigger {
        /**
         * The response carries {@code EventList: start}, e.g. {@code CoreShowChannels}.
         */
        EVENT_LIST,
        /**
         * Every successful response is followed by the events, without {@code EventList: start}, e.g. {@code FAXStats}.
         */
        SUCCESS,
        /**
         * A successful response is followed by the events when the action field named by {@link #field()} is true,
         * e.g. {@code OriginateResponse} after {@code Originate} with {@code Async: true}.
         */
        ACTION_FIELD,
    }
}
