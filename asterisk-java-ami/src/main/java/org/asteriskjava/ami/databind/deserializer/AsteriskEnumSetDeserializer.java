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

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.Deserializers;
import tools.jackson.databind.jsontype.TypeDeserializer;
import tools.jackson.databind.type.CollectionType;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static java.util.Objects.requireNonNull;

/**
 * Reads a comma-separated list of enum values, e.g. {@code Privilege: call,all}, into an {@link EnumSet}. Values are
 * matched with the {@link AsteriskName} of a constant (or its name), ignoring case. A value without a constant is read
 * as {@code UNKNOWN} when the enum has it and skipped otherwise; {@code <none>} is an empty set. Registered for every
 * {@code Set} (or {@code EnumSet}) of an enum by {@link Lookup}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskEnumSetDeserializer extends ValueDeserializer<Set<? extends Enum<?>>> {
    private static final String NONE = "<none>";

    private final Class<? extends Enum<?>> enumType;
    private final Map<String, Enum<?>> constants;
    private final @Nullable Enum<?> unknown;

    private AsteriskEnumSetDeserializer(Class<? extends Enum<?>> enumType) {
        this.enumType = enumType;
        this.constants = new HashMap<>();
        Enum<?> unknownConstant = null;
        for (Enum<?> constant : requireNonNull(enumType.getEnumConstants())) {
            constants.put(wireName(constant).toLowerCase(Locale.ROOT), constant);
            if (constant.name().equals("UNKNOWN")) {
                unknownConstant = constant;
            }
        }
        this.unknown = unknownConstant;
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public @Nullable Set<? extends Enum<?>> deserialize(JsonParser p, DeserializationContext ctxt) {
        String text = p.getValueAsString();
        if (text == null || text.isEmpty()) {
            return null;
        }
        EnumSet result = EnumSet.noneOf((Class) enumType);
        if (text.equals(NONE)) {
            return result;
        }
        int start = 0;
        while (start <= text.length()) {
            int end = text.indexOf(',', start);
            if (end < 0) {
                end = text.length();
            }
            String value = text.substring(start, end).trim();
            if (!value.isEmpty()) {
                Enum<?> constant = constants.get(value.toLowerCase(Locale.ROOT));
                if (constant == null) {
                    constant = unknown;
                }
                if (constant != null) {
                    result.add(constant);
                }
            }
            start = end + 1;
        }
        return result;
    }

    private static String wireName(Enum<?> constant) {
        try {
            AsteriskName asteriskName = constant.getDeclaringClass().getField(constant.name())
                    .getAnnotation(AsteriskName.class);
            return asteriskName == null ? constant.name() : asteriskName.value();
        } catch (NoSuchFieldException e) {
            return constant.name();
        }
    }

    public static class Lookup extends Deserializers.Base {
        @Override
        @SuppressWarnings("unchecked")
        public @Nullable ValueDeserializer<?> findCollectionDeserializer(CollectionType type, DeserializationConfig config,
                                                               BeanDescription.Supplier beanDescRef,
                                                               TypeDeserializer elementTypeDeserializer,
                                                               ValueDeserializer<?> elementDeserializer) {
            boolean set = type.getRawClass() == Set.class || type.getRawClass() == EnumSet.class;
            if (!set || !type.getContentType().isEnumType()) {
                return null;
            }
            return new AsteriskEnumSetDeserializer((Class<? extends Enum<?>>) type.getContentType().getRawClass());
        }

        @Override
        public boolean hasDeserializerFor(DeserializationConfig config, Class<?> valueType) {
            return false;
        }
    }
}
