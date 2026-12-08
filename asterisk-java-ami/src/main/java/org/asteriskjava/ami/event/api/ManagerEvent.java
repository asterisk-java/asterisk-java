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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.action.api.EventMask;
import org.asteriskjava.ami.databind.annotation.AsteriskAttributes;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

/**
 * Abstract base class for all Events that can be received from the Asterisk
 * server. <br>
 * Events contain data pertaining to an event generated from within the Asterisk
 * core or an extension module. <br>
 * There is one concrete subclass of ManagerEvent per each supported Asterisk
 * Event.
 * <p>
 * Besides the fields of the event, Asterisk adds some headers to every event it sends asynchronously:
 * {@code Privilege}, {@code Timestamp} (with {@code timestampevents = yes} in {@code manager.conf}),
 * {@code SequenceNumber}, {@code File}, {@code Line} and {@code Func} (with {@code debug = on}) and
 * {@code SystemName} (with {@code systemname} set in {@code asterisk.conf}). Headers that the class does not know go to
 * {@link #getAttributes()}.
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author enro
 * @author Robert Sutton
 * @since 1.0.0
 */
public abstract class ManagerEvent {
    private @Nullable String event;
    private @Nullable String actionId;
    private @Nullable Set<EventMask> privilege;
    private @Nullable Instant timestamp;
    private @Nullable Integer sequenceNumber;
    private @Nullable String file;
    private @Nullable Integer line;
    private @Nullable String func;
    private @Nullable String systemName;
    @AsteriskAttributes
    private @Nullable Map<String, String> attributes;

    /**
     * Name of the event, e.g. {@code Newchannel}.
     */
    public @Nullable String getEvent() {
        return event;
    }

    public ManagerEvent setEvent(@Nullable String event) {
        this.event = event;
        return this;
    }

    /**
     * {@code ActionID} of the action this event belongs to; {@code null} for events that Asterisk sends on its own.
     */
    public @Nullable String getActionId() {
        return actionId;
    }

    public ManagerEvent setActionId(@Nullable String actionId) {
        this.actionId = actionId;
        return this;
    }

    /**
     * Classes of the event, e.g. {@code call,all}; empty when Asterisk sends {@code <none>}.
     */
    public @Nullable Set<EventMask> getPrivilege() {
        return privilege;
    }

    public ManagerEvent setPrivilege(@Nullable Set<EventMask> privilege) {
        this.privilege = privilege;
        return this;
    }

    /**
     * Time Asterisk sent the event, present with {@code timestampevents = yes} in {@code manager.conf}.
     */
    public @Nullable Instant getTimestamp() {
        return timestamp;
    }

    public ManagerEvent setTimestamp(@Nullable Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    /**
     * Sequence number of the event, present with {@code debug = on} in {@code manager.conf}.
     */
    public @Nullable Integer getSequenceNumber() {
        return sequenceNumber;
    }

    public ManagerEvent setSequenceNumber(@Nullable Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
        return this;
    }

    /**
     * Source file of Asterisk that sent the event, present with {@code debug = on} in {@code manager.conf}.
     */
    public @Nullable String getFile() {
        return file;
    }

    public ManagerEvent setFile(@Nullable String file) {
        this.file = file;
        return this;
    }

    /**
     * Line in {@link #getFile()} that sent the event, present with {@code debug = on} in {@code manager.conf}.
     */
    public @Nullable Integer getLine() {
        return line;
    }

    public ManagerEvent setLine(@Nullable Integer line) {
        this.line = line;
        return this;
    }

    /**
     * Function of Asterisk that sent the event, present with {@code debug = on} in {@code manager.conf}.
     */
    public @Nullable String getFunc() {
        return func;
    }

    public ManagerEvent setFunc(@Nullable String func) {
        this.func = func;
        return this;
    }

    /**
     * Name of the Asterisk system, present when {@code systemname} is set in {@code asterisk.conf}.
     */
    public @Nullable String getSystemName() {
        return systemName;
    }

    public ManagerEvent setSystemName(@Nullable String systemName) {
        this.systemName = systemName;
        return this;
    }

    /**
     * Headers of the event that the class does not know, e.g. fields added in a newer Asterisk; {@code null} when
     * there are none.
     */
    public @Nullable Map<String, String> getAttributes() {
        return attributes;
    }

    public ManagerEvent setAttributes(@Nullable Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
}
