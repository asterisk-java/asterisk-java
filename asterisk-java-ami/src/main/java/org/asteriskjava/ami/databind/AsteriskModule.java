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

import org.asteriskjava.ami.databind.deserializer.AsteriskBooleanDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskCodeDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskEnumSetDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskInstantDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskMapDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskNumberDeserializer;
import org.asteriskjava.ami.databind.deserializer.AsteriskStringDeserializer;
import org.asteriskjava.ami.databind.deserializer.EmptyEnumAsNullModifier;
import org.asteriskjava.ami.databind.serializer.AsteriskCodeSerializer;
import tools.jackson.databind.module.SimpleModule;

import java.time.Instant;

/**
 * Jackson module with the AMI value formats: Asterisk booleans and numbers, Unix time, repeated headers,
 * {@code name=value} maps, comma-separated sets of enums, and the {@link org.asteriskjava.core.AsteriskCode} enums of
 * {@code asterisk-java-core}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
class AsteriskModule extends SimpleModule {
    AsteriskModule() {
        super("asterisk-java-ami");
        setDeserializerModifier(new EmptyEnumAsNullModifier());
        addDeserializer(Boolean.class, new AsteriskBooleanDeserializer());
        addDeserializer(boolean.class, new AsteriskBooleanDeserializer());
        addDeserializer(Integer.class, AsteriskNumberDeserializer.integers());
        addDeserializer(Long.class, AsteriskNumberDeserializer.longs());
        addDeserializer(Double.class, AsteriskNumberDeserializer.doubles());
        addDeserializer(Instant.class, new AsteriskInstantDeserializer());
        addDeserializer(String.class, new AsteriskStringDeserializer());
    }

    @Override
    public void setupModule(SetupContext context) {
        super.setupModule(context);
        context.addSerializers(new AsteriskCodeSerializer.Lookup());
        context.addDeserializers(new AsteriskCodeDeserializer.Lookup());
        context.addDeserializers(new AsteriskMapDeserializer.Lookup());
        context.addDeserializers(new AsteriskEnumSetDeserializer.Lookup());
    }
}
