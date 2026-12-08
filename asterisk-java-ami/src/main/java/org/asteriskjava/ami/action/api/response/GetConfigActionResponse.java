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
package org.asteriskjava.ami.action.api.response;

import org.asteriskjava.ami.action.api.GetConfigAction;
import org.asteriskjava.ami.databind.annotation.AsteriskAttributes;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

import static java.util.Collections.emptyList;

/**
 * Corresponds to a {@link GetConfigAction}: the categories of the file and the lines of each of them.
 * <p>
 * Asterisk numbers both: {@code Category-000000: general} and {@code Line-000000-000001: bindport=5060} (the second
 * line of the first category).
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class GetConfigActionResponse extends ManagerActionResponse {
    private static final String LINE_PREFIX = "Line-";

    @AsteriskName("Category")
    private @Nullable List<String> categories;
    @AsteriskAttributes
    private @Nullable Map<String, List<String>> attributes;

    /**
     * Names of the categories, in the order of the file.
     */
    public @Nullable List<String> getCategories() {
        return categories;
    }

    public GetConfigActionResponse setCategories(@Nullable List<String> categories) {
        this.categories = categories;
        return this;
    }

    /**
     * Lines of the category with the given index in {@link #getCategories()}, each as {@code name=value}.
     */
    public List<String> getLines(int categoryIndex) {
        if (attributes == null) {
            return emptyList();
        }
        List<String> lines = attributes.get(LINE_PREFIX + "%06d".formatted(categoryIndex));
        return lines == null ? emptyList() : lines;
    }

    /**
     * Headers of the response that have no field of their own, e.g. {@code Line-000000} with the lines of the first
     * category, or {@code IsTemplate} and {@code Templates}.
     */
    public @Nullable Map<String, List<String>> getAttributes() {
        return attributes;
    }

    public GetConfigActionResponse setAttributes(@Nullable Map<String, List<String>> attributes) {
        this.attributes = attributes;
        return this;
    }
}
