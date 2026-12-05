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
package org.asteriskjava.ami.databind.deserializer;

import org.asteriskjava.ami.databind.annotation.AsteriskDeserialize;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.jdk.JDKKeyDeserializer;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskMapDeserializer extends ValueDeserializer<Map<Object, Object>> {
    private final Class<?> keyAs;
    private final Class<?> valueAs;

    public AsteriskMapDeserializer() {
        this(String.class, String.class);
    }

    private AsteriskMapDeserializer(Class<?> keyAs, Class<?> valueAs) {
        this.keyAs = keyAs;
        this.valueAs = valueAs;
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

    @Override
    public ValueDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) {
        AsteriskDeserialize deserialize = property == null ? null : property.getAnnotation(AsteriskDeserialize.class);
        if (deserialize == null) {
            return this;
        }
        Class<?> key = deserialize.keyAs() == Void.class ? String.class : deserialize.keyAs();
        Class<?> value = deserialize.valueAs() == Void.class ? String.class : deserialize.valueAs();
        return new AsteriskMapDeserializer(key, value);
    }

    private void put(Map<Object, Object> map, DeserializationContext ctxt, String text) {
        if (text == null) {
            return;
        }
        int separator = text.indexOf('=');
        String rawKey = separator < 0 ? text : text.substring(0, separator);
        String rawValue = separator < 0 ? "" : text.substring(separator + 1);
        Object key = JDKKeyDeserializer.forType(keyAs).deserializeKey(rawKey, ctxt);
        Object value = valueAs == String.class ? rawValue : JDKKeyDeserializer.forType(valueAs).deserializeKey(rawValue, ctxt);
        map.put(key, value);
    }
}
