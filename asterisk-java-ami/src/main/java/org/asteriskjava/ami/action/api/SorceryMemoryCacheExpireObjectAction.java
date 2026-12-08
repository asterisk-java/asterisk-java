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
import org.jspecify.annotations.Nullable;

/**
 * Expire (remove) an object from a sorcery memory cache.
 * <p>
 * Expires (removes) an object from a sorcery memory cache. If full backend caching is enabled this action is not
 * available and will fail. In this case the SorceryMemoryCachePopulate or SorceryMemoryCacheExpire AMI actions must be
 * used instead.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SorceryMemoryCacheExpireObject/">SorceryMemoryCacheExpireObject</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/SorceryMemoryCacheExpireObject/">SorceryMemoryCacheExpireObject</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/SorceryMemoryCacheExpireObject/">SorceryMemoryCacheExpireObject</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/SorceryMemoryCacheExpireObject/">SorceryMemoryCacheExpireObject</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SorceryMemoryCacheExpireObjectAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String cache;
    private @Nullable String object;

    @Override
    public String getAction() {
        return "SorceryMemoryCacheExpireObject";
    }

    @Override
    public SorceryMemoryCacheExpireObjectAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getCache() {
        return cache;
    }

    /**
     * The name of the cache to expire the object from.
     */
    public SorceryMemoryCacheExpireObjectAction setCache(@Nullable String cache) {
        this.cache = cache;
        return this;
    }

    public @Nullable String getObject() {
        return object;
    }

    /**
     * The name of the object to expire.
     */
    public SorceryMemoryCacheExpireObjectAction setObject(@Nullable String object) {
        this.object = object;
        return this;
    }
}
