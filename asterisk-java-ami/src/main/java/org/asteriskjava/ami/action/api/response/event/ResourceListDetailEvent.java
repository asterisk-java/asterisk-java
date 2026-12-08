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

import java.time.Duration;

import static java.time.temporal.ChronoUnit.MILLIS;

/**
 * Event {@code ResourceListDetail}, sent in response to {@link PjsipShowResourceListsAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class ResourceListDetailEvent extends ManagerEvent {
    private String objectType;
    private String objectName;
    private Boolean fullState;
    private String listItem;
    @AsteriskDuration(MILLIS)
    private Duration notificationBatchInterval;
    private Boolean resourceDisplayName;

    /**
     * The object's type.
     */
    public String getObjectType() {
        return objectType;
    }

    public ResourceListDetailEvent setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    /**
     * The name of this object.
     */
    public String getObjectName() {
        return objectName;
    }

    public ResourceListDetailEvent setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }

    /**
     * Indicates if the entire list's state should be sent out.
     */
    public Boolean getFullState() {
        return fullState;
    }

    public ResourceListDetailEvent setFullState(Boolean fullState) {
        this.fullState = fullState;
        return this;
    }

    /**
     * A comma-separated list of resources that belong to this resource list.
     */
    public String getListItem() {
        return listItem;
    }

    public ResourceListDetailEvent setListItem(String listItem) {
        this.listItem = listItem;
        return this;
    }

    /**
     * Time Asterisk should wait, in milliseconds, before sending notifications.
     */
    public Duration getNotificationBatchInterval() {
        return notificationBatchInterval;
    }

    public ResourceListDetailEvent setNotificationBatchInterval(Duration notificationBatchInterval) {
        this.notificationBatchInterval = notificationBatchInterval;
        return this;
    }

    /**
     * Indicates whether display name of resource or the resource name being reported.
     */
    public Boolean getResourceDisplayName() {
        return resourceDisplayName;
    }

    public ResourceListDetailEvent setResourceDisplayName(Boolean resourceDisplayName) {
        this.resourceDisplayName = resourceDisplayName;
        return this;
    }
}
