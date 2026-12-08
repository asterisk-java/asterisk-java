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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.BridgeTechnologyListAction;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code BridgeTechnologyListItem}, sent in response to {@link BridgeTechnologyListAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class BridgeTechnologyListItemEvent extends ManagerEvent {
    private @Nullable String bridgeTechnology;
    private @Nullable String bridgeType;
    private @Nullable Integer bridgePriority;
    private @Nullable Boolean bridgeSuspended;

    public @Nullable String getBridgeTechnology() {
        return bridgeTechnology;
    }

    public BridgeTechnologyListItemEvent setBridgeTechnology(@Nullable String bridgeTechnology) {
        this.bridgeTechnology = bridgeTechnology;
        return this;
    }

    public @Nullable String getBridgeType() {
        return bridgeType;
    }

    public BridgeTechnologyListItemEvent setBridgeType(@Nullable String bridgeType) {
        this.bridgeType = bridgeType;
        return this;
    }

    public @Nullable Integer getBridgePriority() {
        return bridgePriority;
    }

    public BridgeTechnologyListItemEvent setBridgePriority(@Nullable Integer bridgePriority) {
        this.bridgePriority = bridgePriority;
        return this;
    }

    public @Nullable Boolean getBridgeSuspended() {
        return bridgeSuspended;
    }

    public BridgeTechnologyListItemEvent setBridgeSuspended(@Nullable Boolean bridgeSuspended) {
        this.bridgeSuspended = bridgeSuspended;
        return this;
    }
}
