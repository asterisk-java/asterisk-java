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
package org.asteriskjava.core;

/**
 * State of an extension with a hint ({@code enum ast_extension_states}).
 * <p>
 * Asterisk reports it as a number (AMI {@code Status}) or as a text (AMI {@code StatusText}).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum ExtensionState implements AsteriskCode {
    /**
     * Extension removed.
     */
    REMOVED(-2, "Removed"),
    /**
     * Extension hint removed.
     */
    DEACTIVATED(-1, "Deactivated"),
    /**
     * No device in use or busy.
     */
    IDLE(0, "Idle"),
    /**
     * One or more devices in use.
     */
    INUSE(1, "InUse"),
    /**
     * All devices busy.
     */
    BUSY(2, "Busy"),
    /**
     * All devices unavailable or unregistered.
     */
    UNAVAILABLE(4, "Unavailable"),
    /**
     * All devices ringing.
     */
    RINGING(8, "Ringing"),
    /**
     * In use and ringing.
     */
    INUSE_RINGING(9, "InUse&Ringing"),
    /**
     * All devices on hold.
     */
    ONHOLD(16, "Hold"),
    /**
     * In use and on hold.
     */
    INUSE_ONHOLD(17, "InUse&Hold"),
    /**
     * A state this version of Asterisk-Java does not know.
     */
    UNKNOWN(-3, "Unknown");

    private final int code;
    private final String description;

    ExtensionState(int code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Numeric value of the state (combined states are a sum of bits), {@code -3} for {@link #UNKNOWN}.
     */
    @Override
    public int code() {
        return code;
    }

    /**
     * The state as Asterisk prints it, e.g. {@code InUse&Ringing}.
     */
    @Override
    public String description() {
        return description;
    }

    /**
     * The constant with the given numeric value, or {@link #UNKNOWN}.
     */
    public static ExtensionState fromCode(int code) {
        return AsteriskCode.fromCode(ExtensionState.class, code);
    }

    /**
     * The constant with the given description or name (case-insensitive), or {@link #UNKNOWN}.
     */
    public static ExtensionState fromText(String text) {
        return AsteriskCode.fromText(ExtensionState.class, text);
    }
}
