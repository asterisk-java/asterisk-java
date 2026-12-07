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

import org.asteriskjava.ami.action.api.ShowDialPlanAction;

/**
 * Event {@code ShowDialPlanComplete}, completes the event list of {@link ShowDialPlanAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public class ShowDialPlanCompleteEvent extends ListCompleteEvent {
    private Integer listExtensions;
    private Integer listPriorities;
    private Integer listContexts;

    public Integer getListExtensions() {
        return listExtensions;
    }

    public ShowDialPlanCompleteEvent setListExtensions(Integer listExtensions) {
        this.listExtensions = listExtensions;
        return this;
    }

    public Integer getListPriorities() {
        return listPriorities;
    }

    public ShowDialPlanCompleteEvent setListPriorities(Integer listPriorities) {
        this.listPriorities = listPriorities;
        return this;
    }

    public Integer getListContexts() {
        return listContexts;
    }

    public ShowDialPlanCompleteEvent setListContexts(Integer listContexts) {
        this.listContexts = listContexts;
        return this;
    }
}
