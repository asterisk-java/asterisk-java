/*
 * Copyright 2004-2023 Asterisk Java contributors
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
package org.asteriskjava.core;

/**
 * State of a device ({@code enum ast_device_state}).
 * <p>
 * Asterisk reports it as a name ({@code NOT_INUSE}, AMI {@code DeviceStateChange}, ARI; the name of the constant),
 * as a description ({@code Not in use}, PJSIP endpoint listings) or as a number.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum DeviceState implements AsteriskCode {
    /**
     * Valid, but unknown state (also used for a state this version of Asterisk-Java does not know).
     */
    UNKNOWN(0, "Unknown"),
    /**
     * Not used.
     */
    NOT_INUSE(1, "Not in use"),
    /**
     * In use.
     */
    INUSE(2, "In use"),
    /**
     * Busy.
     */
    BUSY(3, "Busy"),
    /**
     * Invalid, not known to Asterisk.
     */
    INVALID(4, "Invalid"),
    /**
     * Unavailable (not registered).
     */
    UNAVAILABLE(5, "Unavailable"),
    /**
     * Ringing.
     */
    RINGING(6, "Ringing"),
    /**
     * Ringing and in use.
     */
    RINGINUSE(7, "Ring+Inuse"),
    /**
     * On hold.
     */
    ONHOLD(8, "On Hold");

    private final int code;
    private final String description;

    DeviceState(int code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Numeric value of the state.
     */
    @Override
    public int code() {
        return code;
    }

    /**
     * Description of the state as Asterisk prints it, e.g. {@code Not in use}.
     */
    @Override
    public String description() {
        return description;
    }

    /**
     * The constant with the given numeric value, or {@link #UNKNOWN}.
     */
    public static DeviceState fromCode(int code) {
        return AsteriskCode.fromCode(DeviceState.class, code);
    }

    /**
     * The constant with the given description or name (case-insensitive), or {@link #UNKNOWN}.
     */
    public static DeviceState fromText(String text) {
        return AsteriskCode.fromText(DeviceState.class, text);
    }
}
