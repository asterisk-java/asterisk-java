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

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/**
 * The {@code ActionID}s a client gives to the actions it sends without one: {@link #LIBRARY_PREFIX}, a random part of
 * the client and a number, for the whole life of the client. The random part keeps the {@code ActionID}s of clients
 * connected to one Asterisk apart. Thread-safe.
 * <pre>
 * LIBRARY_PREFIX           asterisk-java-ami-
 * clientPrefix of client A asterisk-java-ami-3f9a1c0b-   next(): asterisk-java-ami-3f9a1c0b-1, -2, -3, ...
 * clientPrefix of client B asterisk-java-ami-7c02e4d1-   next(): asterisk-java-ami-7c02e4d1-1, -2, ...
 * </pre>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ActionIds {
    static final String LIBRARY_PREFIX = "asterisk-java-ami-";

    private final String clientPrefix;
    private final AtomicLong sequence = new AtomicLong();

    public ActionIds() {
        this(LIBRARY_PREFIX + "%08x-".formatted(ThreadLocalRandom.current().nextInt()));
    }

    /**
     * Gives {@code ActionID}s with a fixed prefix, e.g. {@code new ActionIds(LIBRARY_PREFIX)} gives
     * {@code asterisk-java-ami-1}, {@code asterisk-java-ami-2}, ...
     */
    ActionIds(String clientPrefix) {
        this.clientPrefix = clientPrefix;
    }

    public String next() {
        return clientPrefix + sequence.incrementAndGet();
    }
}
