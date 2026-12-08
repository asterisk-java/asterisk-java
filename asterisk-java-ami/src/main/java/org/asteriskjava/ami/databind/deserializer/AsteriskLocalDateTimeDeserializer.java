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

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;

import static java.time.format.DateTimeFormatter.ISO_LOCAL_DATE;
import static java.time.format.DateTimeFormatter.ISO_LOCAL_TIME;

/**
 * Reads an {@link Instant} from a date and time that Asterisk writes in its local time zone without the zone, as
 * {@code 2026-12-05 23:50:58} (or with {@code T}), using the given time zone of Asterisk. In the hour that repeats when
 * the clocks go back, the earlier offset is used. A value that is not a date and time is read as {@code null}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskLocalDateTimeDeserializer extends StdDeserializer<Instant> {
    private static final DateTimeFormatter FORMAT = new DateTimeFormatterBuilder()
            .append(ISO_LOCAL_DATE)
            .optionalStart().appendLiteral(' ').optionalEnd()
            .optionalStart().appendLiteral('T').optionalEnd()
            .append(ISO_LOCAL_TIME)
            .toFormatter();

    private final ZoneId asteriskZone;

    public AsteriskLocalDateTimeDeserializer(ZoneId asteriskZone) {
        super(Instant.class);
        this.asteriskZone = asteriskZone;
    }

    @Override
    public @Nullable Instant deserialize(JsonParser p, DeserializationContext ctxt) {
        String text = p.getValueAsString();
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return LocalDateTime.parse(text.trim(), FORMAT).atZone(asteriskZone).toInstant();
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
