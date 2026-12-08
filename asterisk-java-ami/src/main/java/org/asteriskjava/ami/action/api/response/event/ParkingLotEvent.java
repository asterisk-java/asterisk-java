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

import java.time.Duration;

/**
 * Event {@code Parkinglot}, sent in response to {@link ParkinglotsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("Parkinglot")
public class ParkingLotEvent extends ManagerEvent {
    private String name;
    private String startSpace;
    private String stopSpace;
    @AsteriskDuration
    private Duration timeout;

    public String getName() {
        return name;
    }

    public ParkingLotEvent setName(String name) {
        this.name = name;
        return this;
    }

    public String getStartSpace() {
        return startSpace;
    }

    public ParkingLotEvent setStartSpace(String startSpace) {
        this.startSpace = startSpace;
        return this;
    }

    public String getStopSpace() {
        return stopSpace;
    }

    public ParkingLotEvent setStopSpace(String stopSpace) {
        this.stopSpace = stopSpace;
        return this;
    }

    public Duration getTimeout() {
        return timeout;
    }

    public ParkingLotEvent setTimeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }
}
