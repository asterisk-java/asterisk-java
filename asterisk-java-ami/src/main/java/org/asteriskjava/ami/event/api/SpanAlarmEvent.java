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

import org.jspecify.annotations.Nullable;

/**
 * Raised when an alarm is set on a DAHDI span.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/SpanAlarm/">SpanAlarm</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/SpanAlarm/">SpanAlarm</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/SpanAlarm/">SpanAlarm</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/SpanAlarm/">SpanAlarm</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class SpanAlarmEvent extends ManagerEvent {
    private @Nullable Integer span;
    private @Nullable String alarm;

    /**
     * The span on which the alarm occurred.
     */
    public @Nullable Integer getSpan() {
        return span;
    }

    public SpanAlarmEvent setSpan(@Nullable Integer span) {
        this.span = span;
        return this;
    }

    /**
     * A textual description of the alarm that occurred.
     */
    public @Nullable String getAlarm() {
        return alarm;
    }

    public SpanAlarmEvent setAlarm(@Nullable String alarm) {
        this.alarm = alarm;
        return this;
    }
}
