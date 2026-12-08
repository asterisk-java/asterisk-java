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
package org.asteriskjava.ami.databind.converter;

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import tools.jackson.databind.util.StdConverter;

import java.util.Collection;

import static java.util.stream.Collectors.joining;
import static org.asteriskjava.ami.databind.CodersConsts.LIST_SEPARATOR;

/**
 * Writes a collection as one comma-separated field value; an enum constant is written as its
 * {@link AsteriskName}, if it has one.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class CommaConverter extends StdConverter<Collection<Object>, String> {
    @Override
    public String convert(Collection<Object> value) {
        return value.stream()
                .map(CommaConverter::toText)
                .collect(joining(LIST_SEPARATOR));
    }

    private static String toText(Object value) {
        if (value instanceof Enum<?> enumValue) {
            try {
                AsteriskName asteriskName = enumValue.getDeclaringClass().getField(enumValue.name()).getAnnotation(AsteriskName.class);
                if (asteriskName != null) {
                    return asteriskName.value();
                }
            } catch (NoSuchFieldException e) {
                return enumValue.name();
            }
        }
        return String.valueOf(value);
    }
}
