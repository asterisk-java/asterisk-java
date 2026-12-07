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
package org.asteriskjava.core;

import static java.util.Objects.requireNonNull;

/**
 * A value Asterisk reports both as a number and as a text, e.g. a channel state ({@code 6} and {@code Up}).
 * <p>
 * Implemented by enums that have an {@code UNKNOWN} constant for values this version of Asterisk-Java does not know.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public interface AsteriskCode {
    /**
     * Numeric value as Asterisk reports it.
     */
    int code();

    /**
     * Text as Asterisk reports it, e.g. {@code Dialing Offhook}.
     */
    String description();

    /**
     * The constant with the given numeric value, or {@code UNKNOWN}.
     */
    static <E extends Enum<E> & AsteriskCode> E fromCode(Class<E> type, int code) {
        for (E value : requireNonNull(type.getEnumConstants())) {
            if (value.code() == code) {
                return value;
            }
        }
        return Enum.valueOf(type, "UNKNOWN");
    }

    /**
     * The constant whose {@link #description()} or name equals the text (case-insensitive), or {@code UNKNOWN}.
     */
    static <E extends Enum<E> & AsteriskCode> E fromText(Class<E> type, String text) {
        for (E value : requireNonNull(type.getEnumConstants())) {
            if (value.description().equalsIgnoreCase(text) || value.name().equalsIgnoreCase(text)) {
                return value;
            }
        }
        return Enum.valueOf(type, "UNKNOWN");
    }
}
