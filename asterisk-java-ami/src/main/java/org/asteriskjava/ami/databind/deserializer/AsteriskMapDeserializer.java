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
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.KeyDeserializer;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.Deserializers;
import tools.jackson.databind.deser.jdk.JDKKeyDeserializer;
import tools.jackson.databind.jsontype.TypeDeserializer;
import tools.jackson.databind.type.MapType;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Reads a map field from a header that Asterisk repeats with {@code name=value} values, e.g.
 * {@code ChanVariable: A=b=c} (split on the first {@code =}, so the value is {@code b=c}). Keys and values are
 * converted to the declared types (e.g. {@code Map<Integer, String>}). Registered by {@link Lookup} for every map field
 * whose keys and values are simple values (strings, numbers, booleans, enums).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskMapDeserializer extends ValueDeserializer<Map<Object, Object>> {
    private final Class<?> keyType;
    private final Class<?> valueType;

    private AsteriskMapDeserializer(Class<?> keyType, Class<?> valueType) {
        this.keyType = keyType;
        this.valueType = valueType;
    }

    @Override
    public Map<Object, Object> deserialize(JsonParser p, DeserializationContext ctxt) {
        JsonNode treeNode = ctxt.readTree(p);
        Map<Object, Object> map = new LinkedHashMap<>();
        if (treeNode.isValueNode()) {
            put(map, ctxt, treeNode.asString());
        } else {
            for (JsonNode jsonNode : treeNode) {
                put(map, ctxt, jsonNode.asString());
            }
        }
        return map;
    }

    private void put(Map<Object, Object> map, DeserializationContext ctxt, @Nullable String text) {
        if (text == null) {
            return;
        }
        int separator = text.indexOf('=');
        String rawKey = separator < 0 ? text : text.substring(0, separator);
        String rawValue = separator < 0 ? "" : text.substring(separator + 1);
        map.put(convert(keyType, rawKey, ctxt), convert(valueType, rawValue, ctxt));
    }

    private static Object convert(Class<?> type, String text, DeserializationContext ctxt) {
        return type == String.class ? text : JDKKeyDeserializer.forType(type).deserializeKey(text, ctxt);
    }

    public static class Lookup extends Deserializers.Base {
        @Override
        public @Nullable ValueDeserializer<?> findMapDeserializer(MapType type, DeserializationConfig config,
                                                        BeanDescription.Supplier beanDescRef,
                                                        KeyDeserializer keyDeserializer,
                                                        TypeDeserializer elementTypeDeserializer,
                                                        ValueDeserializer<?> elementDeserializer) {
            Class<?> keyType = type.getKeyType().getRawClass();
            Class<?> valueType = type.getContentType().getRawClass();
            return isSimple(keyType) && isSimple(valueType) ? new AsteriskMapDeserializer(keyType, valueType) : null;
        }

        @Override
        public boolean hasDeserializerFor(DeserializationConfig config, Class<?> valueType) {
            return false;
        }

        private static boolean isSimple(Class<?> type) {
            return type == String.class || type.isEnum() || Number.class.isAssignableFrom(type) || type == Boolean.class;
        }
    }
}
