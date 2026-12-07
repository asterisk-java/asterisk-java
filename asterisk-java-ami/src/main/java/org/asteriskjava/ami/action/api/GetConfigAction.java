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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.api.response.GetConfigActionResponse;
import org.jspecify.annotations.Nullable;

/**
 * Retrieve configuration.
 * <p>
 * This action will dump the contents of a configuration file by category and contents or optionally by specified
 * category only. In the case where a category name is non-unique, a filter may be specified to match only categories
 * with matching variable values.
 * <p>
 * The response lists the categories and their lines, see {@link GetConfigActionResponse}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/GetConfig/">GetConfig</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/GetConfig/">GetConfig</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/GetConfig/">GetConfig</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/GetConfig/">GetConfig</a></li>
 * </ul>
 *
 * @author Martin Smith
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 1.0.0
 */
public class GetConfigAction extends AbstractManagerAction<GetConfigActionResponse> {
    private @Nullable String filename;
    private @Nullable String category;
    private @Nullable String filter;

    @Override
    public String getAction() {
        return "GetConfig";
    }

    @Override
    public GetConfigAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getFilename() {
        return filename;
    }

    /**
     * Configuration filename (e.g.
     */
    public GetConfigAction setFilename(@Nullable String filename) {
        this.filename = filename;
        return this;
    }

    public @Nullable String getCategory() {
        return category;
    }

    /**
     * Category in configuration file.
     */
    public GetConfigAction setCategory(@Nullable String category) {
        this.category = category;
        return this;
    }

    public @Nullable String getFilter() {
        return filter;
    }

    /**
     * A comma separated list of name_regex=value_regex expressions which will cause only categories whose variables
     * match all expressions to be considered.
     */
    public GetConfigAction setFilter(@Nullable String filter) {
        this.filter = filter;
        return this;
    }
}
