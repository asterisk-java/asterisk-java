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
package org.asteriskjava.ami.databind.utils;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.asteriskjava.ami.databind.utils.AsteriskBoolean.toBoolean;
import static org.junit.jupiter.params.provider.Arguments.arguments;

/**
 * @author Piotr Olaszewski
 */
class AsteriskBooleanTest {
    @ParameterizedTest
    @MethodSource("values")
    void testIsTrue(Object value, boolean expected) {
        //when
        boolean actual = toBoolean(value);

        //then
        assertThat(actual).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("formats")
    void shouldWriteBooleanInFormat(Boolean value, BooleanFormat format, String expected) {
        //when
        String actual = AsteriskBoolean.fromBoolean(value, format);

        //then
        assertThat(actual).isEqualTo(expected);
    }

    public static Stream<Arguments> formats() {
        return Stream.of(
                arguments(true, BooleanFormat.TRUE_FALSE, "true"),
                arguments(false, BooleanFormat.TRUE_FALSE, "false"),
                arguments(true, BooleanFormat.YES_NO, "yes"),
                arguments(false, BooleanFormat.YES_NO, "no"),
                arguments(true, BooleanFormat.ON_OFF, "on"),
                arguments(false, BooleanFormat.ON_OFF, "off"),
                arguments(null, BooleanFormat.YES_NO, null)
        );
    }

    public static Stream<Arguments> values() {
        return Stream.of(
                arguments("yes", true),
                arguments("y", true),
                arguments("t", true),
                arguments("1", true),
                arguments("on", true),
                arguments("ON", true),
                arguments("Enabled", true),
                arguments("true", true),

                arguments("no", false),
                arguments("false", false),
                arguments("n", false),
                arguments("f", false),
                arguments("0", false),
                arguments("off", false),
                arguments(null, false)
        );
    }
}
