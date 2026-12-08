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
import org.jspecify.annotations.Nullable;

/**
 * Set PRI debug levels for a span.
 * <p>
 * Equivalent to the CLI command "pri set debug &lt;level&gt; span &lt;span&gt;".
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/PRIDebugSet/">PRIDebugSet</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/PRIDebugSet/">PRIDebugSet</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/PRIDebugSet/">PRIDebugSet</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/PRIDebugSet/">PRIDebugSet</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class PriDebugSetAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable Integer span;
    private @Nullable Level level;

    public enum Level {
        @AsteriskName("off")
        OFF,
        @AsteriskName("on")
        ON,
        @AsteriskName("hex")
        HEX,
        @AsteriskName("intense")
        INTENSE,
    }

    @Override
    public String getAction() {
        return "PRIDebugSet";
    }

    @Override
    public PriDebugSetAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable Integer getSpan() {
        return span;
    }

    /**
     * Which span to affect.
     */
    public PriDebugSetAction setSpan(@Nullable Integer span) {
        this.span = span;
        return this;
    }

    public @Nullable Level getLevel() {
        return level;
    }

    /**
     * What debug level to set.
     */
    public PriDebugSetAction setLevel(@Nullable Level level) {
        this.level = level;
        return this;
    }
}
