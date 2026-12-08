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
import tools.jackson.core.JsonToken;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdScalarDeserializer;

/**
 * Reads a {@link String}; when a header is repeated in a message whose field holds one value, the first value wins
 * instead of failing the whole message.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskStringDeserializer extends StdScalarDeserializer<String> {
    public AsteriskStringDeserializer() {
        super(String.class);
    }

    @Override
    public @Nullable String deserialize(JsonParser p, DeserializationContext ctxt) {
        if (p.isExpectedStartArrayToken()) {
            String first = null;
            JsonToken token;
            while ((token = p.nextToken()) != JsonToken.END_ARRAY) {
                if (first == null && token.isScalarValue()) {
                    first = p.getValueAsString();
                } else {
                    p.skipChildren();
                }
            }
            return first;
        }
        return p.getValueAsString();
    }
}
