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
package org.asteriskjava.ami.databind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Name that Asterisk uses in a frame when it differs from the Java name:
 * <ul>
 *     <li>on a field, the header: {@code @AsteriskName("Exten")} on {@code extension} for {@code Exten: 100};</li>
 *     <li>on an enum constant, the value: {@code @AsteriskName("leastrecent")} on {@code LEAST_RECENT};</li>
 *     <li>on an event class, the event: {@code @AsteriskName("Newchannel")} on {@code NewChannelEvent} for
 *     {@code Event: Newchannel}. Without it the event name is the simple class name without the {@code Event}
 *     suffix ({@code AgentCalledEvent} is {@code AgentCalled}).</li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @see org.asteriskjava.ami.event.ManagerEventTypes
 * @since 4.0.0
 */
@Documented
@Target({TYPE, FIELD})
@Retention(RUNTIME)
public @interface AsteriskName {
    /**
     * The name Asterisk uses.
     */
    String value();
}
