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

/**
 * State or result of a dial attempt ({@code DIALSTATUS}).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public enum DialStatus {
    ABORT,
    ANSWER,
    BUSY,
    CANCEL,
    CHANUNAVAIL,
    CONGESTION,
    CONTINUE,
    GOTO,
    NOANSWER,
    RINGING,
    PROCEEDING,
    PROGRESS,
    UNKNOWN,
}
