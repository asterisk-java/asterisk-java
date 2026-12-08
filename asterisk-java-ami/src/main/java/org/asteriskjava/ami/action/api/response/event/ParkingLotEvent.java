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

import org.asteriskjava.ami.action.api.ParkinglotsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

/**
 * Event {@code Parkinglot}, sent in response to {@link ParkinglotsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("Parkinglot")
public class ParkingLotEvent extends ManagerEvent {
    private @Nullable String name;
    private @Nullable String startSpace;
    private @Nullable String stopSpace;
    @AsteriskDuration
    private @Nullable Duration timeout;

    public @Nullable String getName() {
        return name;
    }

    public ParkingLotEvent setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    public @Nullable String getStartSpace() {
        return startSpace;
    }

    public ParkingLotEvent setStartSpace(@Nullable String startSpace) {
        this.startSpace = startSpace;
        return this;
    }

    public @Nullable String getStopSpace() {
        return stopSpace;
    }

    public ParkingLotEvent setStopSpace(@Nullable String stopSpace) {
        this.stopSpace = stopSpace;
        return this;
    }

    public @Nullable Duration getTimeout() {
        return timeout;
    }

    public ParkingLotEvent setTimeout(@Nullable Duration timeout) {
        this.timeout = timeout;
        return this;
    }
}
