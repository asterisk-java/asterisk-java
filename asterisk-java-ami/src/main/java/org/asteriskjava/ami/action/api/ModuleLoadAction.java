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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Module management.
 * <p>
 * Loads, unloads or reloads an Asterisk module in a running system.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/ModuleLoad/">ModuleLoad</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/ModuleLoad/">ModuleLoad</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/ModuleLoad/">ModuleLoad</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/ModuleLoad/">ModuleLoad</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
public class ModuleLoadAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String module;
    private @Nullable LoadType loadType;
    @Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable Boolean recursive;

    public enum LoadType {
        @AsteriskName("load")
        LOAD,
        @AsteriskName("unload")
        UNLOAD,
        @AsteriskName("reload")
        RELOAD,
        @AsteriskName("refresh")
        REFRESH,
    }

    @Override
    public String getAction() {
        return "ModuleLoad";
    }

    @Override
    public ModuleLoadAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getModule() {
        return module;
    }

    /**
     * Asterisk module name (including .so extension) or subsystem identifier:.
     */
    public ModuleLoadAction setModule(@Nullable String module) {
        this.module = module;
        return this;
    }

    public @Nullable LoadType getLoadType() {
        return loadType;
    }

    /**
     * The operation to be done on module.
     */
    public ModuleLoadAction setLoadType(@Nullable LoadType loadType) {
        this.loadType = loadType;
        return this;
    }

    public @Nullable Boolean getRecursive() {
        return recursive;
    }

    /**
     * For refresh operations, attempt to recursively unload any other modules that are dependent on this module, if
     * that would allow it to successfully unload, and lo.
     */
    public ModuleLoadAction setRecursive(@Nullable Boolean recursive) {
        this.recursive = recursive;
        return this;
    }
}
