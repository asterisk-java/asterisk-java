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
package org.asteriskjava.ami.databind;

import org.asteriskjava.ami.databind.annotation.*;
import tools.jackson.databind.PropertyName;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.cfg.MapperConfig;
import tools.jackson.databind.introspect.Annotated;
import tools.jackson.databind.introspect.AnnotatedClass;
import tools.jackson.databind.introspect.JacksonAnnotationIntrospector;
import tools.jackson.databind.json.JsonMapper;

import static tools.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
import static tools.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
import static tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
import static tools.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS;
import static tools.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
import static tools.jackson.databind.MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
import static tools.jackson.databind.PropertyNamingStrategies.UPPER_CAMEL_CASE;

/**
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskJacksonFactory {
    private AsteriskJacksonFactory() {
    }

    public static JsonMapper create() {
        return JsonMapper
                .builder()
                .configure(ACCEPT_CASE_INSENSITIVE_ENUMS, true)
                .configure(ACCEPT_CASE_INSENSITIVE_PROPERTIES, true)
                .configure(ACCEPT_SINGLE_VALUE_AS_ARRAY, true)
                .configure(FAIL_ON_UNKNOWN_PROPERTIES, false)
                // Jackson 3 defaults differ from Jackson 2; keep the AMI wire behaviour: fields without
                // @AsteriskFieldOrder are written in declaration order, and a missing value leaves a primitive
                // field at its default instead of failing the whole message.
                .configure(SORT_PROPERTIES_ALPHABETICALLY, false)
                .configure(FAIL_ON_NULL_FOR_PRIMITIVES, false)
                .propertyNamingStrategy(UPPER_CAMEL_CASE)
                .annotationIntrospector(new AsteriskJacksonAnnotationIntrospector())
                .build();
    }

    static class AsteriskJacksonAnnotationIntrospector extends JacksonAnnotationIntrospector {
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
            AsteriskDeserialize asteriskDeserialize = a.getAnnotation(AsteriskDeserialize.class);
            if (asteriskDeserialize != null) {
                @SuppressWarnings("rawtypes")
                Class<? extends ValueDeserializer> deserClass = asteriskDeserialize.deserializer();
                if (deserClass != ValueDeserializer.None.class) {
                    return deserClass;
                }
            }
            return super.findDeserializer(config, a);
        }

        @Override
        public Object findSerializationConverter(MapperConfig<?> config, Annotated a) {
            AsteriskConverter asteriskConverter = a.getAnnotation(AsteriskConverter.class);
            if (asteriskConverter != null) {
                return asteriskConverter.value();
            }
            return super.findSerializationConverter(config, a);
        }

        @Override
        public Boolean hasAnySetter(MapperConfig<?> config, Annotated a) {
            AsteriskAttributesBucket asteriskAttributesBucket = a.getAnnotation(AsteriskAttributesBucket.class);
            if (asteriskAttributesBucket != null) {
                return true;
            }
            return super.hasAnySetter(config, a);
        }
    }
}
