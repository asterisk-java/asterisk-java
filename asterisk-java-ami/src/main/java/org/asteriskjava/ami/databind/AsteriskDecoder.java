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

import org.asteriskjava.ami.event.ManagerEventTypes;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.json.JsonMapper;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.regex.Pattern.compile;
import static org.apache.commons.lang3.StringUtils.EMPTY;
import static org.asteriskjava.ami.databind.CodersConsts.NAME_VALUE_SEPARATOR_CHAR;

/**
 * Decodes AMI frames ({@code Name: value} lines) into actions, responses and events.
 * <p>
 * Asterisk writes some dates and times in its local time zone without the zone (e.g. the times of a {@code Cdr}
 * event); they are read in the time zone given to {@link #AsteriskDecoder(ZoneId)}, UTC by default.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskDecoder {
    private static final String EVENT = "Event";

    /**
     * Handles values that look like a list. E.g.:
     * <pre>
     * Category-000001: cat1
     * Category-000002: cat2
     * Category-000003: cat3
     * </pre>
     */
    private static final Pattern LIST_DETECTOR = compile("-\\d\\d\\d\\d\\d\\d$");

    private final JsonMapper jsonMapper;

    public AsteriskDecoder() {
        this(ZoneOffset.UTC);
    }

    /**
     * @param asteriskZone time zone of Asterisk, used for the dates and times it writes without the zone
     */
    public AsteriskDecoder(ZoneId asteriskZone) {
        jsonMapper = AsteriskJacksonFactory.create(asteriskZone);
    }

    /**
     * Decodes a frame given as text; lines may end with {@code \r\n} (AMI) or a bare {@code \n}.
     */
    public <T> T decode(String source, Class<T> target) {
        String[] content = source.split("\n");
        return decode(content, target);
    }

    public <T> T decode(String[] source, Class<T> target) {
        return decode(toMap(source), target);
    }

    public <T> T decode(Map<String, ? extends @Nullable Object> source, Class<T> target) {
        return jsonMapper.convertValue(source, target);
    }

    /**
     * Decodes an event frame into the class registered in {@link ManagerEventTypes} for its {@code Event} header;
     * {@link UnknownEvent} for a name without a class or a frame without the header.
     */
    public ManagerEvent decodeEvent(String source) {
        return decodeEvent(source.split("\n"));
    }

    public ManagerEvent decodeEvent(String[] source) {
        return decodeEvent(toMap(source));
    }

    public ManagerEvent decodeEvent(Map<String, ? extends @Nullable Object> source) {
        return decode(source, ManagerEventTypes.forName(eventName(source)));
    }

    private static @Nullable String eventName(Map<String, ? extends @Nullable Object> source) {
        Object value = source.get(EVENT);
        if (value == null) {
            for (Map.Entry<String, ? extends @Nullable Object> entry : source.entrySet()) {
                if (entry.getKey().equalsIgnoreCase(EVENT)) {
                    value = entry.getValue();
                    break;
                }
            }
        }
        if (value instanceof List<?> list) {
            value = list.isEmpty() ? null : list.get(0);
        }
        return value == null ? null : value.toString();
    }

    public static Map<String, @Nullable Object> toMap(String[] source) {
        Map<String, @Nullable Object> map = new LinkedHashMap<>();
        for (String rawLine : source) {
            String line = stripLineTerminators(rawLine);
            if (line.isBlank()) {
                continue;
            }

            int separator = line.indexOf(NAME_VALUE_SEPARATOR_CHAR);
            String name;
            Object value;
            if (separator < 0) {
                name = line.trim();
                value = null;
            } else {
                name = line.substring(0, separator).trim();
                int valueStart = separator + 1;
                if (valueStart < line.length() && line.charAt(valueStart) == ' ') {
                    valueStart++;
                }
                value = line.substring(valueStart);
            }

            name = cleanupNameWhenIsList(name);

            if (map.containsKey(name)) {
                Object currenValue = map.get(name);
                //noinspection rawtypes
                if (currenValue instanceof List list) {
                    //noinspection unchecked
                    list.add(value);
                } else {
                    List<@Nullable Object> list = new ArrayList<>();
                    list.add(currenValue);
                    list.add(value);
                    map.put(name, list);
                }
            } else {
                map.put(name, value);
            }
        }
        return map;
    }

    private static String stripLineTerminators(String line) {
        int end = line.length();
        while (end > 0 && (line.charAt(end - 1) == '\n' || line.charAt(end - 1) == '\r')) {
            end--;
        }
        return end == line.length() ? line : line.substring(0, end);
    }

    private static String cleanupNameWhenIsList(String name) {
        Matcher matcher = LIST_DETECTOR.matcher(name);
        return matcher.find() ? matcher.replaceAll(EMPTY) : name;
    }
}
