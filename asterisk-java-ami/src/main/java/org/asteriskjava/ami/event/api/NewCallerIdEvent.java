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

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Raised when a channel receives new Caller ID information.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/NewCallerid/">NewCallerid</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/NewCallerid/">NewCallerid</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/NewCallerid/">NewCallerid</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/NewCallerid/">NewCallerid</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @since 1.0.0
 */
@AsteriskName("NewCallerid")
public class NewCallerIdEvent extends AbstractChannelEvent {
    @AsteriskName("CID-CallingPres")
    private @Nullable String callerIdCallingPresentation;

    /**
     * A description of the Caller ID presentation.
     */
    public @Nullable String getCallerIdCallingPresentation() {
        return callerIdCallingPresentation;
    }

    public NewCallerIdEvent setCallerIdCallingPresentation(@Nullable String callerIdCallingPresentation) {
        this.callerIdCallingPresentation = callerIdCallingPresentation;
        return this;
    }
}
