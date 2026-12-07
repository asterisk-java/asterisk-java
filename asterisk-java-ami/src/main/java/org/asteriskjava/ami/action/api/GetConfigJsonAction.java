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

import org.asteriskjava.ami.action.api.response.GetConfigJsonActionResponse;
import org.jspecify.annotations.Nullable;

/**
 * Retrieve configuration (JSON format).
 * <p>
 * This action will dump the contents of a configuration file by category and contents in JSON format or optionally by
 * specified category only. This only makes sense to be used rawman over the HTTP interface. In the case where a
 * category name is non-unique, a filter may be specified to match only categories with matching variable values.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/GetConfigJSON/">GetConfigJSON</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/GetConfigJSON/">GetConfigJSON</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/GetConfigJSON/">GetConfigJSON</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/GetConfigJSON/">GetConfigJSON</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class GetConfigJsonAction extends AbstractManagerAction<GetConfigJsonActionResponse> {
    private @Nullable String filename;
    private @Nullable String category;
    private @Nullable String filter;

    @Override
    public String getAction() {
        return "GetConfigJSON";
    }

    @Override
    public GetConfigJsonAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getFilename() {
        return filename;
    }

    public GetConfigJsonAction setFilename(@Nullable String filename) {
        this.filename = filename;
        return this;
    }

    public @Nullable String getCategory() {
        return category;
    }

    public GetConfigJsonAction setCategory(@Nullable String category) {
        this.category = category;
        return this;
    }

    public @Nullable String getFilter() {
        return filter;
    }

    public GetConfigJsonAction setFilter(@Nullable String filter) {
        this.filter = filter;
        return this;
    }
}
