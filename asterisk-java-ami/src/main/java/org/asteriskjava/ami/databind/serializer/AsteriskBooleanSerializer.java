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
package org.asteriskjava.ami.databind.serializer;

import org.asteriskjava.ami.databind.utils.AsteriskBoolean;
import org.asteriskjava.ami.databind.utils.BooleanFormat;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

/**
 * Writes a {@link Boolean} in a {@link BooleanFormat}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskBooleanSerializer extends StdSerializer<Boolean> {
    private final BooleanFormat format;

    public AsteriskBooleanSerializer(BooleanFormat format) {
        super(Boolean.class);
        this.format = format;
    }

    @Override
    public void serialize(Boolean value, JsonGenerator gen, SerializationContext provider) {
        gen.writeString(AsteriskBoolean.fromBoolean(value, format));
    }
}
