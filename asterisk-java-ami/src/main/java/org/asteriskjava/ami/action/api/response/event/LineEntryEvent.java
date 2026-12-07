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

import org.asteriskjava.ami.action.api.SkinnyLinesAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code LineEntry}, sent in response to {@link SkinnyLinesAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class LineEntryEvent extends ManagerEvent {
    @AsteriskName("Channeltype")
    private @Nullable String channelType;
    private @Nullable String objectName;
    private @Nullable String channelObjectType;
    private @Nullable String device;
    private @Nullable Integer instance;
    private @Nullable String label;

    public @Nullable String getChannelType() {
        return channelType;
    }

    public LineEntryEvent setChannelType(@Nullable String channelType) {
        this.channelType = channelType;
        return this;
    }

    public @Nullable String getObjectName() {
        return objectName;
    }

    public LineEntryEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    public @Nullable String getChannelObjectType() {
        return channelObjectType;
    }

    public LineEntryEvent setChannelObjectType(@Nullable String channelObjectType) {
        this.channelObjectType = channelObjectType;
        return this;
    }

    public @Nullable String getDevice() {
        return device;
    }

    public LineEntryEvent setDevice(@Nullable String device) {
        this.device = device;
        return this;
    }

    public @Nullable Integer getInstance() {
        return instance;
    }

    public LineEntryEvent setInstance(@Nullable Integer instance) {
        this.instance = instance;
        return this;
    }

    public @Nullable String getLabel() {
        return label;
    }

    public LineEntryEvent setLabel(@Nullable String label) {
        this.label = label;
        return this;
    }
}
