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
package org.asteriskjava.ami.action.api.response.event;

import org.asteriskjava.ami.action.api.DahdiShowStatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code DAHDIShowStatusComplete}, completes the event list of {@link DahdiShowStatusAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
@AsteriskName("DAHDIShowStatusComplete")
public class DahdiShowStatusCompleteEvent extends ListCompleteEvent {
    private @Nullable Integer items;

    public @Nullable Integer getItems() {
        return items;
    }

    public DahdiShowStatusCompleteEvent setItems(@Nullable Integer items) {
        this.items = items;
        return this;
    }
}
