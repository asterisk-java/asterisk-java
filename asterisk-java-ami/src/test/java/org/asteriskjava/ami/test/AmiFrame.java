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
package org.asteriskjava.ami.test;

import org.asteriskjava.ami.databind.AsteriskDecoder;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static java.util.Arrays.asList;
import static java.util.Collections.emptyMap;
import static org.asteriskjava.ami.databind.LineDelimiter.CRLF;

/**
 * One AMI frame exactly as it went over the wire: the banner line, an action, a response or an event.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AmiFrame {
    public enum Direction {
        OUTGOING,
        INCOMING,
    }

    private static final String BANNER_PREFIX = "Asterisk Call Manager/";

    private final Direction direction;
    private final String raw;
    private final Instant timestamp;
    private final Map<String, Object> fields;

    AmiFrame(Direction direction, String raw, Instant timestamp) {
        this.direction = direction;
        this.raw = raw;
        this.timestamp = timestamp;
        this.fields = isBanner(raw) ? emptyMap() : AsteriskDecoder.toMap(asList(raw.split(CRLF.value())));
    }

    static boolean isBanner(String raw) {
        return raw.startsWith(BANNER_PREFIX);
    }

    public Direction direction() {
        return direction;
    }

    /**
     * The frame with its original line endings, including the terminating empty line.
     */
    public String raw() {
        return raw;
    }

    public Instant timestamp() {
        return timestamp;
    }

    public Map<String, Object> fields() {
        return fields;
    }

    /**
     * Value of a field (case-insensitive name); the first one when the field is repeated.
     */
    public String get(String name) {
        for (Map.Entry<String, Object> entry : fields.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) {
                Object value = entry.getValue();
                if (value instanceof List<?> list) {
                    return list.isEmpty() ? null : String.valueOf(list.get(0));
                }
                return value == null ? null : String.valueOf(value);
            }
        }
        return null;
    }

    public boolean isBanner() {
        return isBanner(raw);
    }

    public boolean isResponse() {
        return raw.regionMatches(true, 0, "Response:", 0, "Response:".length());
    }

    public boolean isEvent() {
        return raw.regionMatches(true, 0, "Event:", 0, "Event:".length());
    }

    public String actionId() {
        return get("ActionID");
    }

    public String eventName() {
        return get("Event");
    }

    @Override
    public String toString() {
        return "%s %s%n%s".formatted(direction == Direction.OUTGOING ? ">>>" : "<<<", timestamp, raw);
    }
}
