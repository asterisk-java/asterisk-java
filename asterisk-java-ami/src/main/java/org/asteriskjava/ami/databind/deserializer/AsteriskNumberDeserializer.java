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

import org.jspecify.annotations.Nullable;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdDeserializer;

import java.math.BigDecimal;
import java.util.function.Function;

/**
 * Reads a number leniently: a value that is not a number (e.g. {@code N/A}) is read as {@code null} instead of failing
 * the whole message.
 *
 * @param <T> type of the number
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskNumberDeserializer<T extends Number> extends StdDeserializer<T> {
    private final Function<BigDecimal, T> converter;

    private AsteriskNumberDeserializer(Class<T> type, Function<BigDecimal, T> converter) {
        super(type);
        this.converter = converter;
    }

    public static AsteriskNumberDeserializer<Integer> integers() {
        return new AsteriskNumberDeserializer<>(Integer.class, BigDecimal::intValue);
    }

    public static AsteriskNumberDeserializer<Long> longs() {
        return new AsteriskNumberDeserializer<>(Long.class, BigDecimal::longValue);
    }

    public static AsteriskNumberDeserializer<Double> doubles() {
        return new AsteriskNumberDeserializer<>(Double.class, BigDecimal::doubleValue);
    }

    @Override
    public @Nullable T deserialize(JsonParser p, DeserializationContext ctxt) {
        String text = p.getValueAsString();
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return converter.apply(new BigDecimal(text.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
