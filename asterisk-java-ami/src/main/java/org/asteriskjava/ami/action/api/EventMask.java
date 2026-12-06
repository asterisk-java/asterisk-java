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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Manager event flags.
 * <p>
 * This flags allows filter what kind of events will be received for this connection.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum EventMask {
    /**
     * System events such as module load/unload.
     */
    @AsteriskName("system")
    SYSTEM,
    /**
     * Call event, such as state change, etc.
     */
    @AsteriskName("call")
    CALL,
    /**
     * Log events.
     */
    @AsteriskName("log")
    LOG,
    /**
     * Verbose messages.
     */
    @AsteriskName("verbose")
    VERBOSE,
    /**
     * Ability to read/set commands.
     */
    @AsteriskName("command")
    COMMAND,
    /**
     * Ability to read/set agent info.
     */
    @AsteriskName("agent")
    AGENT,
    /**
     * Ability to read/set user info.
     */
    @AsteriskName("user")
    USER,
    /**
     * Ability to modify configurations.
     */
    @AsteriskName("config")
    CONFIG,
    /**
     * Ability to read DTMF events.
     */
    @AsteriskName("dtmf")
    DTMF,
    /**
     * Reporting events such as rtcp sent.
     */
    @AsteriskName("reporting")
    REPORTING,
    /**
     * CDR events.
     */
    @AsteriskName("cdr")
    CDR,
    /**
     * Dialplan events ({@code VarSet}, {@code NewExten}).
     */
    @AsteriskName("dialplan")
    DIALPLAN,
    /**
     * Originate a call to an extension.
     */
    @AsteriskName("originate")
    ORIGINATE,
    /**
     * AGI events.
     */
    @AsteriskName("agi")
    AGI,
    /**
     * Call Completion events.
     */
    @AsteriskName("cc")
    CC,
    /**
     * Advice Of Charge events.
     */
    @AsteriskName("aoc")
    AOC,
    /**
     * Test event used to signal the Asterisk Test Suite.
     */
    @AsteriskName("test")
    TEST,
    /**
     * Security Message as AMI Event.
     */
    @AsteriskName("security")
    SECURITY,
    /**
     * MESSAGE events.
     */
    @AsteriskName("message")
    MESSAGE,
    /**
     * All classes. Asterisk adds it to the {@code Privilege} of every event.
     */
    @AsteriskName("all")
    ALL,
    /**
     * Allows to receive all events.
     */
    @AsteriskName("on")
    ON,
    /**
     * Disable receiving events.
     */
    @AsteriskName("off")
    OFF,
    /**
     * A class this library does not know, read from the {@code Privilege} of an event; never sent.
     */
    UNKNOWN,
}
