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

import org.asteriskjava.ami.action.api.ManagerAction;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import static org.asteriskjava.ami.databind.CodersConsts.NAME_VALUE_SEPARATOR;
import static org.asteriskjava.ami.databind.LineDelimiter.CRLF;

/**
 * Encodes actions into AMI frames, one {@code Name: Value} line per field.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class AsteriskEncoder {
    private static final String ACTION = "Action";
    private static final String ACTION_ID = "ActionID";

    private final JsonMapper jsonMapper;
    private final JavaType fieldsType;

    public AsteriskEncoder() {
        jsonMapper = AsteriskJacksonFactory.create();
        fieldsType = jsonMapper.getTypeFactory().constructType(new TypeReference<Map<String, Object>>() {
        });
    }

    public String encode(Object source) {
        return encode(fields(source));
    }

    /**
     * Encodes an action with the given {@code ActionID} in place of its own, right after {@code Action}; the action
     * is not changed.
     */
    public String encode(ManagerAction<?> action, String actionId) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean actionIdAppended = false;
        for (Entry<String, Object> field : fields(action).entrySet()) {
            String name = field.getKey();
            if (!ACTION_ID.equals(name)) {
                appendField(name, field.getValue(), stringBuilder);
                if (ACTION.equals(name)) {
                    appendFieldNameAndValue(ACTION_ID, actionId, stringBuilder);
                    actionIdAppended = true;
                }
            }
        }
        if (!actionIdAppended) {
            appendFieldNameAndValue(ACTION_ID, actionId, stringBuilder);
        }
        // Trailing delimiter.
        stringBuilder.append(CRLF.value());
        return stringBuilder.toString();
    }

    public String encode(Map<String, ? extends @Nullable Object> source) {
        StringBuilder stringBuilder = new StringBuilder();
        if (!source.isEmpty()) {
            for (Entry<String, ? extends @Nullable Object> entry : source.entrySet()) {
                appendField(entry.getKey(), entry.getValue(), stringBuilder);
            }
            // Trailing delimiter.
            stringBuilder.append(CRLF.value());
        }
        return stringBuilder.toString();
    }

    private Map<String, @Nullable Object> fields(Object source) {
        return jsonMapper.convertValue(source, fieldsType);
    }

    private void appendField(String name, @Nullable Object value, StringBuilder stringBuilder) {
        if (value instanceof Map<?, ?> valueMap) {
            encodeMap(valueMap, name, stringBuilder);
        } else if (value instanceof List<?> valueList) {
            encodeList(valueList, name, stringBuilder);
        } else if (value != null) {
            appendFieldNameAndValue(name, value, stringBuilder);
        }
    }

    private void encodeMap(Map<?, ?> valueMap, String name, StringBuilder stringBuilder) {
        valueMap.entrySet()
                .stream()
                .map(entry -> "%s=%s".formatted(entry.getKey(), entry.getValue()))
                .forEach(value -> appendFieldNameAndValue(name, value, stringBuilder));
    }

    private void encodeList(List<?> valueList, String name, StringBuilder stringBuilder) {
        int i = 0;
        for (Object value : valueList) {
            if (value instanceof Map<?, ?> valueMap) {
                for (Entry<?, ?> entry : valueMap.entrySet()) {
                    if (entry.getValue() != null) {
                        appendFieldNameAndValue("%s-%06d".formatted(entry.getKey(), i), entry.getValue(), stringBuilder);
                    }
                }
                i++;
            } else {
                appendFieldNameAndValue(name, value, stringBuilder);
            }
        }
    }

    private void appendFieldNameAndValue(String name, @Nullable Object value, StringBuilder stringBuilder) {
        String text = String.valueOf(value);
        if (containsLineBreak(name) || containsLineBreak(text)) {
            throw new IllegalArgumentException("Field %s contains a line break: %s".formatted(name, text));
        }
        stringBuilder.append(name);
        stringBuilder.append(NAME_VALUE_SEPARATOR);
        stringBuilder.append(text);
        stringBuilder.append(CRLF.value());
    }

    private static boolean containsLineBreak(String text) {
        return text.indexOf('\r') >= 0 || text.indexOf('\n') >= 0;
    }
}
