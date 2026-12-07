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

import static org.asteriskjava.ami.databind.utils.AsteriskBoolean.toBoolean;

/**
 * Reads a boolean the way Asterisk does (like {@code ast_true} in Asterisk); a blank value is {@code null}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskBooleanDeserializer extends StdDeserializer<Boolean> {
    public AsteriskBooleanDeserializer() {
        super(Boolean.class);
    }

    @Override
    public @Nullable Boolean deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        String text = jsonParser.getValueAsString();
        if (text == null || text.isBlank()) {
            return null;
        }
        return toBoolean(text.trim());
    }
}
