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
package org.asteriskjava.ami.client.transport;

import java.util.concurrent.atomic.AtomicLong;

/**
 * The {@code ActionID}s a client gives to the actions it sends without one: {@code asterisk-java-ami-1},
 * {@code asterisk-java-ami-2}, and so on, for the whole life of the client. Thread-safe.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ActionIds {
    static final String PREFIX = "asterisk-java-ami-";

    private final AtomicLong sequence = new AtomicLong();

    public String next() {
        return PREFIX + sequence.incrementAndGet();
    }
}
