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

import com.fasterxml.jackson.annotation.JsonFormat;
import org.asteriskjava.core.AsteriskCode;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.SerializationConfig;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.ser.Serializers;
import tools.jackson.databind.ser.std.StdSerializer;

/**
 * Writes an {@link AsteriskCode} (e.g. {@code ChannelState}, {@code HangupCause}) as its numeric code.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskCodeSerializer extends StdSerializer<AsteriskCode> {
    public AsteriskCodeSerializer() {
        super(AsteriskCode.class);
    }

    @Override
    public void serialize(AsteriskCode value, JsonGenerator gen, SerializationContext provider) {
        gen.writeNumber(value.code());
    }

    /**
     * Gives {@link AsteriskCodeSerializer} for every enum that implements {@link AsteriskCode}.
     */
    public static class Lookup extends Serializers.Base {
        private static final AsteriskCodeSerializer SERIALIZER = new AsteriskCodeSerializer();

        @Override
        public @Nullable ValueSerializer<?> findEnumSerializer(SerializationConfig config, JavaType type,
                                                     BeanDescription.Supplier beanDescRef, JsonFormat.Value formatOverrides) {
            return AsteriskCode.class.isAssignableFrom(type.getRawClass()) ? SERIALIZER : null;
        }
    }
}
