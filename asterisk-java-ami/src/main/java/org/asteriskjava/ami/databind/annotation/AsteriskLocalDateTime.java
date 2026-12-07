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
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Marks an {@link java.time.Instant} field that Asterisk sends as a date and time in its local time zone, without the
 * zone, e.g. {@code StartTime: 2026-12-05 23:50:58} of a {@code Cdr} event. The value is read in the time zone of
 * Asterisk given to the {@link org.asteriskjava.ami.databind.AsteriskDecoder}, UTC by default.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Documented
@Target(FIELD)
@Retention(RUNTIME)
public @interface AsteriskLocalDateTime {
}
