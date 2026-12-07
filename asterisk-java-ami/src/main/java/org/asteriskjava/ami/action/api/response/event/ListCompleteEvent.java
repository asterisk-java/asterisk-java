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

import org.asteriskjava.ami.action.api.response.EventList;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Base class for the event that completes an event list ({@code EventList: Complete}).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public abstract class ListCompleteEvent extends ManagerEvent {
    private @Nullable EventList eventList;
    private @Nullable Integer listItems;

    public @Nullable EventList getEventList() {
        return eventList;
    }

    public ListCompleteEvent setEventList(@Nullable EventList eventList) {
        this.eventList = eventList;
        return this;
    }

    /**
     * Number of items in the list.
     */
    public @Nullable Integer getListItems() {
        return listItems;
    }

    public ListCompleteEvent setListItems(@Nullable Integer listItems) {
        this.listItems = listItems;
        return this;
    }
}
