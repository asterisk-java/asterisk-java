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

import org.apache.commons.lang3.tuple.Pair;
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
    private Class<?> keyAs;
    private Class<?> valueAs;

    @Override
    public Map<Object, Object> deserialize(JsonParser p, DeserializationContext ctxt) {
        JsonNode treeNode = ctxt.readTree(p);
        if (treeNode.isValueNode()) {
            String text = treeNode.asString();
            Pair<Object, Object> result = getObjectObjectPair(ctxt, text);
            return Map.of(result.getKey(), result.getValue());
        } else {
            Map<Object, Object> map = new LinkedHashMap<>();
            for (JsonNode jsonNode : treeNode) {
                String text = jsonNode.asString();
                Pair<Object, Object> result = getObjectObjectPair(ctxt, text);
                map.put(result.getKey(), result.getValue());
            }
            return map;
        }
    }

    @Override
    public ValueDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) {
        AsteriskDeserialize deserialize = property.getAnnotation(AsteriskDeserialize.class);
        keyAs = deserialize.keyAs();
        valueAs = deserialize.valueAs();
        return this;
    }

    private Pair<Object, Object> getObjectObjectPair(DeserializationContext ctxt, String text) {
        String[] split = text.split("=");
        Object key = JDKKeyDeserializer.forType(keyAs).deserializeKey(split[0], ctxt);
        Object value = JDKKeyDeserializer.forType(valueAs).deserializeKey(split[1], ctxt);
        return Pair.of(key, value);
    }
}
