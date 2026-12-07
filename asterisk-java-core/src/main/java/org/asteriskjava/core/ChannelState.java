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
 * State of an Asterisk channel ({@code enum ast_channel_state}).
 * <p>
 * Asterisk reports it as a number (AMI {@code ChannelState}, AGI {@code CHANNEL STATUS}) or as a description (AMI
 * {@code ChannelStateDesc}, ARI {@code state}).
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public enum ChannelState implements AsteriskCode {
    /**
     * Channel is down and available.
     */
    DOWN(0, "Down"),
    /**
     * Channel is down, but reserved.
     */
    RESERVED(1, "Rsrvd"),
    /**
     * Channel is off hook.
     */
    OFF_HOOK(2, "OffHook"),
    /**
     * Digits (or equivalent) have been dialed.
     */
    DIALING(3, "Dialing"),
    /**
     * Line is ringing.
     */
    RING(4, "Ring"),
    /**
     * Remote end is ringing.
     */
    RINGING(5, "Ringing"),
    /**
     * Line is up.
     */
    UP(6, "Up"),
    /**
     * Line is busy.
     */
    BUSY(7, "Busy"),
    /**
     * Digits (or equivalent) have been dialed while off hook.
     */
    DIALING_OFFHOOK(8, "Dialing Offhook"),
    /**
     * Channel has detected an incoming call and is waiting for ring.
     */
    PRE_RING(9, "Pre-ring"),
    /**
     * A state this version of Asterisk-Java does not know.
     */
    UNKNOWN(-1, "Unknown");

    private final int code;
    private final String description;

    ChannelState(int code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Numeric value of the state, {@code -1} for {@link #UNKNOWN}.
     */
    @Override
    public int code() {
        return code;
    }

    /**
     * Description of the state as Asterisk prints it, e.g. {@code Dialing Offhook}.
     */
    @Override
    public String description() {
        return description;
    }

    /**
     * The constant with the given numeric value, or {@link #UNKNOWN}.
     */
    public static ChannelState fromCode(int code) {
        return AsteriskCode.fromCode(ChannelState.class, code);
    }

    /**
     * The constant with the given description or name (case-insensitive), or {@link #UNKNOWN}.
     */
    public static ChannelState fromText(String text) {
        return AsteriskCode.fromText(ChannelState.class, text);
    }
}
