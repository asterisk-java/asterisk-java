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
package org.asteriskjava.core.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Availability of an Asterisk feature (an action, an event or one of their fields) across the supported Asterisk
 * series.
 * <p>
 * Each value is the first Asterisk release of one series that has the feature, e.g.
 * {@code @Since({"20.4.0", "22.0.0", "23.0.0", "24.0.0"})}. A series without a value does not have the feature at all.
 * Asterisk adds features to all maintained series at once, so versions of different series are not ordered.
 * <p>
 * A type without this annotation is available in every supported series since the first release of the series; a field
 * without it is available wherever its type is.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Documented
@Target({TYPE, FIELD})
@Retention(RUNTIME)
public @interface Since {
    /**
     * The first release in each series that has the feature, one value per series.
     */
    String[] value();
}
