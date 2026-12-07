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
    String get(String name) {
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

    boolean isResponse() {
        return get("Response") != null;
    }

    String actionId() {
        return get("ActionID");
    }

    /**
     * The fields in the form {@link AsteriskDecoder#decode(Map, Class)} reads.
     */
    Map<String, Object> fields() {
        return AsteriskDecoder.toMap(lines.toArray(String[]::new));
    }

    @Override
    public String toString() {
        return String.join("\n", lines);
    }
}
