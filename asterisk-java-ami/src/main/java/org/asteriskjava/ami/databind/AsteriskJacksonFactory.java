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
package org.asteriskjava.ami.databind;

import org.asteriskjava.ami.databind.annotation.AsteriskAttributes;
import org.asteriskjava.ami.databind.annotation.AsteriskBoolean;
import org.asteriskjava.ami.databind.annotation.AsteriskCommaSeparated;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskFieldOrder;
import org.asteriskjava.ami.databind.annotation.AsteriskLocalDateTime;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.databind.converter.CommaConverter;
import org.asteriskjava.ami.databind.deserializer.AsteriskDurationDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskLocalDateTimeDeserializer;
import org.asteriskjava.ami.databind.serializer.AsteriskBooleanSerializer;
import org.asteriskjava.ami.databind.serializer.AsteriskDurationSerializer;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.PropertyName;
import tools.jackson.databind.cfg.CoercionAction;
import tools.jackson.databind.cfg.CoercionInputShape;
import tools.jackson.databind.cfg.MapperConfig;
import tools.jackson.databind.cfg.MutableCoercionConfig;
import tools.jackson.databind.introspect.Annotated;
import tools.jackson.databind.introspect.AnnotatedClass;
import tools.jackson.databind.introspect.AnnotatedMember;
import tools.jackson.databind.introspect.AnnotatedMethod;
import tools.jackson.databind.introspect.JacksonAnnotationIntrospector;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.type.LogicalType;

import java.time.ZoneId;
import java.time.ZoneOffset;

import static tools.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
import static tools.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
import static tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
import static tools.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS;
import static tools.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
import static tools.jackson.databind.MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
import static tools.jackson.databind.PropertyNamingStrategies.UPPER_CAMEL_CASE;
import static tools.jackson.databind.cfg.EnumFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE;

/**
 * Creates the Jackson mapper that reads and writes AMI fields.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskJacksonFactory {
    private AsteriskJacksonFactory() {
    }

    public static JsonMapper create() {
        return create(ZoneOffset.UTC);
    }

    /**
     * A mapper that reads the local dates and times of Asterisk ({@link AsteriskLocalDateTime}) in the given time zone.
     */
    public static JsonMapper create(ZoneId asteriskZone) {
        return JsonMapper
                .builder()
                .addModule(new AsteriskModule())
                .configure(READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE, true)
                .withCoercionConfig(LogicalType.Enum, AsteriskJacksonFactory::emptyStringAsNull)
                .withCoercionConfig(LogicalType.Integer, AsteriskJacksonFactory::emptyStringAsNull)
                .withCoercionConfig(LogicalType.Float, AsteriskJacksonFactory::emptyStringAsNull)
                .withCoercionConfig(LogicalType.Boolean, AsteriskJacksonFactory::emptyStringAsNull)
                .withCoercionConfig(LogicalType.DateTime, AsteriskJacksonFactory::emptyStringAsNull)
                .configure(ACCEPT_CASE_INSENSITIVE_ENUMS, true)
                .configure(ACCEPT_CASE_INSENSITIVE_PROPERTIES, true)
                .configure(ACCEPT_SINGLE_VALUE_AS_ARRAY, true)
                .configure(FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(SORT_PROPERTIES_ALPHABETICALLY, false)
                .configure(FAIL_ON_NULL_FOR_PRIMITIVES, false)
                .propertyNamingStrategy(UPPER_CAMEL_CASE)
                .annotationIntrospector(new AsteriskJacksonAnnotationIntrospector(asteriskZone))
                .build();
    }

    private static void emptyStringAsNull(MutableCoercionConfig config) {
        config.setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
    }

    static class AsteriskJacksonAnnotationIntrospector extends JacksonAnnotationIntrospector {
        private static final String UNKNOWN_ENUM_VALUE = "UNKNOWN";

        private final ZoneId asteriskZone;

        AsteriskJacksonAnnotationIntrospector(ZoneId asteriskZone) {
            this.asteriskZone = asteriskZone;
        }

        @Override
        public String[] findEnumValues(MapperConfig<?> config, AnnotatedClass annotatedClass, Enum<?>[] enumValues, String[] names) {
            String[] result = super.findEnumValues(config, annotatedClass, enumValues, names);
            for (int i = 0; i < enumValues.length; i++) {
                AsteriskName asteriskName = enumConstantAnnotation(enumValues[i]);
                if (asteriskName != null) {
                    result[i] = asteriskName.value();
                }
            }
            return result;
        }

        @Override
        public Enum<?> findDefaultEnumValue(MapperConfig<?> config, AnnotatedClass annotatedClass, Enum<?>[] enumValues) {
            for (Enum<?> enumValue : enumValues) {
                if (enumValue.name().equals(UNKNOWN_ENUM_VALUE)) {
                    return enumValue;
                }
            }
            return super.findDefaultEnumValue(config, annotatedClass, enumValues);
        }

        @Override
        public Object findSerializer(MapperConfig<?> config, Annotated a) {
            AsteriskDuration asteriskDuration = a.getAnnotation(AsteriskDuration.class);
            if (asteriskDuration != null) {
                return new AsteriskDurationSerializer(asteriskDuration.value());
            }
            AsteriskBoolean asteriskBoolean = a.getAnnotation(AsteriskBoolean.class);
            if (asteriskBoolean != null) {
                return new AsteriskBooleanSerializer(asteriskBoolean.value());
            }
            return super.findSerializer(config, a);
        }

        private static @Nullable AsteriskName enumConstantAnnotation(Enum<?> enumValue) {
            try {
                return enumValue.getDeclaringClass().getField(enumValue.name()).getAnnotation(AsteriskName.class);
            } catch (NoSuchFieldException e) {
                return null;
            }
        }

        @Override
        public PropertyName findNameForSerialization(MapperConfig<?> config, Annotated a) {
            AsteriskName asteriskName = a.getAnnotation(AsteriskName.class);
            if (asteriskName != null) {
                return PropertyName.construct(asteriskName.value());
            }
            return super.findNameForSerialization(config, a);
        }

        @Override
        public String[] findSerializationPropertyOrder(MapperConfig<?> config, AnnotatedClass ac) {
            AsteriskFieldOrder asteriskFieldOrder = ac.getAnnotation(AsteriskFieldOrder.class);
            if (asteriskFieldOrder != null) {
                return asteriskFieldOrder.value();
            }
            return super.findSerializationPropertyOrder(config, ac);
        }

        @Override
        public PropertyName findNameForDeserialization(MapperConfig<?> config, Annotated a) {
            AsteriskName asteriskName = a.getAnnotation(AsteriskName.class);
            if (asteriskName != null) {
                return PropertyName.construct(asteriskName.value());
            }
            return super.findNameForDeserialization(config, a);
        }

        @Override
        public Object findDeserializer(MapperConfig<?> config, Annotated a) {
            AsteriskDuration asteriskDuration = a.getAnnotation(AsteriskDuration.class);
            if (asteriskDuration != null) {
                return new AsteriskDurationDeserializer(asteriskDuration.value());
            }
            if (a.hasAnnotation(AsteriskLocalDateTime.class)) {
                return new AsteriskLocalDateTimeDeserializer(asteriskZone);
            }
            return super.findDeserializer(config, a);
        }

        @Override
        public Object findSerializationConverter(MapperConfig<?> config, Annotated a) {
            if (a.hasAnnotation(AsteriskCommaSeparated.class)) {
                return CommaConverter.class;
            }
            return super.findSerializationConverter(config, a);
        }

        @Override
        public boolean hasIgnoreMarker(MapperConfig<?> config, AnnotatedMember m) {
            if (m instanceof AnnotatedMethod method && isAttributesAccessor(method)) {
                return true;
            }
            return super.hasIgnoreMarker(config, m);
        }

        private static boolean isAttributesAccessor(AnnotatedMethod method) {
            String name = method.getName();
            int prefix = name.startsWith("get") || name.startsWith("set") ? 3 : name.startsWith("is") ? 2 : 0;
            if (prefix == 0 || name.length() == prefix) {
                return false;
            }
            String fieldName = Character.toLowerCase(name.charAt(prefix)) + name.substring(prefix + 1);
            for (Class<?> type = method.getDeclaringClass(); type != null; type = type.getSuperclass()) {
                try {
                    return type.getDeclaredField(fieldName).isAnnotationPresent(AsteriskAttributes.class);
                } catch (NoSuchFieldException e) {
                    // look in the superclass
                }
            }
            return false;
        }

        @Override
        public Boolean hasAnyGetter(MapperConfig<?> config, Annotated a) {
            AsteriskAttributes asteriskAttributes = a.getAnnotation(AsteriskAttributes.class);
            if (asteriskAttributes != null) {
                return true;
            }
            return super.hasAnyGetter(config, a);
        }

        @Override
        public Boolean hasAnySetter(MapperConfig<?> config, Annotated a) {
            AsteriskAttributes asteriskAttributes = a.getAnnotation(AsteriskAttributes.class);
            if (asteriskAttributes != null) {
                return true;
            }
            return super.hasAnySetter(config, a);
        }
    }
}
