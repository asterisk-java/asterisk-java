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
package org.asteriskjava.ami.databind.serializer;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

/**
 * Writes a {@link Duration} as a whole number of a unit.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskDurationSerializer extends StdSerializer<Duration> {
    private final ChronoUnit unit;

    public AsteriskDurationSerializer(ChronoUnit unit) {
        super(Duration.class);
        this.unit = unit;
    }

    @Override
    public void serialize(Duration value, JsonGenerator gen, SerializationContext provider) {
        gen.writeNumber(value.toNanos() / unit.getDuration().toNanos());
    }
}
