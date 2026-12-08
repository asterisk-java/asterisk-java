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
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;

import static java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME;

/**
 * Reads an {@link Instant} from Unix time in seconds, with an optional fraction ({@code 1733412345.123456}), or from
 * ISO-8601, also with an offset without a colon as in security events ({@code 2026-12-05T21:13:43.257+0000}). A value
 * that is neither is read as {@code null}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskInstantDeserializer extends StdDeserializer<Instant> {
    private static final DateTimeFormatter ISO_WITH_OFFSET = new DateTimeFormatterBuilder()
            .append(ISO_LOCAL_DATE_TIME)
            .optionalStart().appendOffset("+HH:MM", "Z").optionalEnd()
            .optionalStart().appendOffset("+HHMM", "Z").optionalEnd()
            .toFormatter();

    public AsteriskInstantDeserializer() {
        super(Instant.class);
    }

    @Override
    public @Nullable Instant deserialize(JsonParser p, DeserializationContext ctxt) {
        String text = p.getValueAsString();
        if (text == null || text.isBlank()) {
            return null;
        }
        String value = text.trim();
        try {
            if (Character.isDigit(value.charAt(0)) && value.indexOf('-') < 0) {
                BigDecimal seconds = new BigDecimal(value);
                long wholeSeconds = seconds.longValue();
                long nanos = seconds.subtract(BigDecimal.valueOf(wholeSeconds)).movePointRight(9).longValue();
                return Instant.ofEpochSecond(wholeSeconds, nanos);
            }
            return OffsetDateTime.parse(value, ISO_WITH_OFFSET).toInstant();
        } catch (NumberFormatException | ArithmeticException | DateTimeParseException e) {
            return null;
        }
    }
}
