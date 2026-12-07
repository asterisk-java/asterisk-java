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
import java.time.Duration;
import java.time.temporal.ChronoUnit;

/**
 * Reads a {@link Duration} from a number of a unit ({@code 30}, {@code 3.000000}) or from {@code HH:MM:SS}.
 * A value that is neither is read as {@code null}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskDurationDeserializer extends StdDeserializer<Duration> {
    private final ChronoUnit unit;

    public AsteriskDurationDeserializer(ChronoUnit unit) {
        super(Duration.class);
        this.unit = unit;
    }

    @Override
    public @Nullable Duration deserialize(JsonParser p, DeserializationContext ctxt) {
        return parse(p.getValueAsString(), unit);
    }

    static @Nullable Duration parse(@Nullable String text, ChronoUnit unit) {
        if (text == null || text.isBlank()) {
            return null;
        }
        String value = text.trim();
        try {
            if (value.indexOf(':') >= 0) {
                String[] parts = value.split(":", -1);
                long seconds = 0;
                for (String part : parts) {
                    seconds = seconds * 60 + Long.parseLong(part);
                }
                return Duration.ofSeconds(seconds);
            }
            BigDecimal nanos = new BigDecimal(value).multiply(BigDecimal.valueOf(unit.getDuration().toNanos()));
            return Duration.ofNanos(nanos.longValue());
        } catch (NumberFormatException | ArithmeticException e) {
            return null;
        }
    }
}
