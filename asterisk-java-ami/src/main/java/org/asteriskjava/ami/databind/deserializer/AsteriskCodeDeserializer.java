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
package org.asteriskjava.ami.databind.deserializer;

import org.asteriskjava.core.AsteriskCode;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.Deserializers;
import tools.jackson.databind.deser.std.StdDeserializer;

import java.util.Map;
import java.util.TreeMap;

import static java.lang.String.CASE_INSENSITIVE_ORDER;
import static java.util.Objects.requireNonNull;

/**
 * Reads an {@link AsteriskCode} enum from its number ({@code ChannelState: 6}) or its text ({@code ChannelStateDesc: Up},
 * {@code State: NOT_INUSE}); a value the enum does not know becomes its {@code UNKNOWN}.
 *
 * @param <E> type of the enum
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskCodeDeserializer<E extends Enum<E> & AsteriskCode> extends StdDeserializer<E> {
    private final Class<E> type;
    private final Map<String, E> constants;

    public AsteriskCodeDeserializer(Class<E> type) {
        super(type);
        this.type = type;
        this.constants = constants(type);
    }

    @Override
    public @Nullable E deserialize(JsonParser p, DeserializationContext ctxt) {
        String text = p.getValueAsString();
        if (text == null || text.isBlank()) {
            return null;
        }
        String value = text.trim();
        E constant = constants.get(value);
        if (constant != null) {
            return constant;
        }
        try {
            return AsteriskCode.fromCode(type, Integer.parseInt(value));
        } catch (NumberFormatException e) {
            return AsteriskCode.fromText(type, value);
        }
    }

    /**
     * The constants by their code, description and name, ignoring case; for a key that fits more constants the one
     * {@link AsteriskCode#fromCode} or {@link AsteriskCode#fromText} would give.
     */
    private static <E extends Enum<E> & AsteriskCode> Map<String, E> constants(Class<E> type) {
        E[] values = requireNonNull(type.getEnumConstants(), "enum constants");
        Map<String, E> constants = new TreeMap<>(CASE_INSENSITIVE_ORDER);
        for (E value : values) {
            constants.putIfAbsent(Integer.toString(value.code()), value);
        }
        for (E value : values) {
            constants.putIfAbsent(value.description(), value);
            constants.putIfAbsent(value.name(), value);
        }
        return constants;
    }

    /**
     * Gives {@link AsteriskCodeDeserializer} for every enum that implements {@link AsteriskCode}.
     */
    public static class Lookup extends Deserializers.Base {
        @Override
        public @Nullable ValueDeserializer<?> findEnumDeserializer(JavaType type, DeserializationConfig config,
                                                         BeanDescription.Supplier beanDescRef) {
            return AsteriskCode.class.isAssignableFrom(type.getRawClass()) ? create(type.getRawClass()) : null;
        }

        @Override
        public boolean hasDeserializerFor(DeserializationConfig config, Class<?> valueType) {
            return valueType.isEnum() && AsteriskCode.class.isAssignableFrom(valueType);
        }

        @SuppressWarnings({"unchecked", "rawtypes"})
        private static ValueDeserializer<?> create(Class<?> type) {
            return new AsteriskCodeDeserializer(type);
        }
    }
}
