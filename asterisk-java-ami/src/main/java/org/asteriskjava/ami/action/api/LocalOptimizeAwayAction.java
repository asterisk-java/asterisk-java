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
 * Optimize away a local channel when possible.
 * <p>
 * A local channel created with "/n" will not automatically optimize away. Calling this command on the local channel
 * will clear that flag and allow it to optimize away if it's bridged or when it becomes bridged.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/LocalOptimizeAway/">LocalOptimizeAway</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/LocalOptimizeAway/">LocalOptimizeAway</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/LocalOptimizeAway/">LocalOptimizeAway</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/LocalOptimizeAway/">LocalOptimizeAway</a></li>
 * </ul>
 *
 * @author SYON Communications Inc.
 * @author Piotr Olaszewski
 * @author Jun Yamashiro
 * @since 1.0.0
 */
public class LocalOptimizeAwayAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;

    @Override
    public String getAction() {
        return "LocalOptimizeAway";
    }

    @Override
    public LocalOptimizeAwayAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * The channel name to optimize away.
     */
    public LocalOptimizeAwayAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }
}
