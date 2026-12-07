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
package org.asteriskjava.ami.client.transport;

import org.asteriskjava.ami.databind.AsteriskDecoder;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

/**
 * One AMI message as received: its {@code Name: value} lines without the line terminators.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
record AmiFrame(List<String> lines) {
    /**
     * Value of the first field with the given name, compared ignoring case; {@code null} when there is no such field.
     */
    @Nullable String get(String name) {
        int nameLength = name.length();
        for (String line : lines) {
            if (line.length() > nameLength && line.charAt(nameLength) == ':'
                    && line.regionMatches(true, 0, name, 0, nameLength)) {
                int valueStart = nameLength + 1;
                if (valueStart < line.length() && line.charAt(valueStart) == ' ') {
                    valueStart++;
                }
                return line.substring(valueStart);
            }
        }
        return null;
    }

    /**
     * Whether the frame is a response to an action: its first field is {@code Response}.
     */
    boolean isResponse() {
        return startsWithField("Response");
    }

    /**
     * Whether the frame is an event: its first field is {@code Event}.
     */
    boolean isEvent() {
        return startsWithField("Event");
    }

    @Nullable String actionId() {
        return get("ActionID");
    }

    /**
     * The fields in the form {@link AsteriskDecoder#decode(Map, Class)} reads.
     */
    Map<String, @Nullable Object> fields() {
        return AsteriskDecoder.toMap(lines.toArray(String[]::new));
    }

    private boolean startsWithField(String name) {
        if (lines.isEmpty()) {
            return false;
        }
        String first = lines.get(0);
        return first.length() > name.length() && first.charAt(name.length()) == ':'
                && first.regionMatches(true, 0, name, 0, name.length());
    }

    @Override
    public String toString() {
        return String.join("\n", lines);
    }
}
