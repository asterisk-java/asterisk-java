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

import org.asteriskjava.ami.action.api.PjsipShowResourceListsAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

import java.time.Duration;

import static java.time.temporal.ChronoUnit.MILLIS;

/**
 * Event {@code ResourceListDetail}, sent in response to {@link PjsipShowResourceListsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class ResourceListDetailEvent extends ManagerEvent {
    private @Nullable String objectType;
    private @Nullable String objectName;
    private @Nullable Boolean fullState;
    private @Nullable String listItem;
    @AsteriskDuration(MILLIS)
    private @Nullable Duration notificationBatchInterval;
    private @Nullable Boolean resourceDisplayName;

    /**
     * The object's type.
     */
    public @Nullable String getObjectType() {
        return objectType;
    }

    public ResourceListDetailEvent setObjectType(@Nullable String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public @Nullable String getObjectName() {
        return objectName;
    }

    public ResourceListDetailEvent setObjectName(@Nullable String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Indicates if the entire list's state should be sent out.
     */
    public @Nullable Boolean getFullState() {
        return fullState;
    }

    public ResourceListDetailEvent setFullState(@Nullable Boolean fullState) {
        this.fullState = fullState;
        return this;
    }

    /**
     * A comma-separated list of resources that belong to this resource list.
     */
    public @Nullable String getListItem() {
        return listItem;
    }

    public ResourceListDetailEvent setListItem(@Nullable String listItem) {
        this.listItem = listItem;
        return this;
    }

    /**
     * Time Asterisk should wait, in milliseconds, before sending notifications.
     */
    public @Nullable Duration getNotificationBatchInterval() {
        return notificationBatchInterval;
    }

    public ResourceListDetailEvent setNotificationBatchInterval(@Nullable Duration notificationBatchInterval) {
        this.notificationBatchInterval = notificationBatchInterval;
        return this;
    }

    /**
     * Indicates whether display name of resource or the resource name being reported.
     */
    public @Nullable Boolean getResourceDisplayName() {
        return resourceDisplayName;
    }

    public ResourceListDetailEvent setResourceDisplayName(@Nullable Boolean resourceDisplayName) {
        this.resourceDisplayName = resourceDisplayName;
        return this;
    }
}
