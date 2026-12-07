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

import org.asteriskjava.ami.action.api.CoreShowChannelsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.AbstractChannelEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code CoreShowChannel}, sent in response to {@link CoreShowChannelsAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class CoreShowChannelEvent extends AbstractChannelEvent {
    private @Nullable String application;
    private @Nullable String applicationData;
    @AsteriskDuration
    private @Nullable Duration duration;
    private @Nullable String bridgeId;

    /**
     * Application currently executing on the channel.
     */
    public @Nullable String getApplication() {
        return application;
    }

    public CoreShowChannelEvent setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    /**
     * Data given to the currently executing application.
     */
    public @Nullable String getApplicationData() {
        return applicationData;
    }

    public CoreShowChannelEvent setApplicationData(@Nullable String applicationData) {
        this.applicationData = applicationData;
        return this;
    }

    /**
     * The amount of time the channel has existed.
     */
    public @Nullable Duration getDuration() {
        return duration;
    }

    public CoreShowChannelEvent setDuration(@Nullable Duration duration) {
        this.duration = duration;
        return this;
    }

    /**
     * Identifier of the bridge the channel is in, may be empty if not in one.
     */
    public @Nullable String getBridgeId() {
        return bridgeId;
    }

    public CoreShowChannelEvent setBridgeId(@Nullable String bridgeId) {
        this.bridgeId = bridgeId;
        return this;
    }
}
