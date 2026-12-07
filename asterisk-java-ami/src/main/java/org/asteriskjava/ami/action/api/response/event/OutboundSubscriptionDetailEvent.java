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

import org.asteriskjava.ami.action.api.PjsipShowSubscriptionsOutboundAction;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.jspecify.annotations.Nullable;

/**
 * Event {@code OutboundSubscriptionDetail}, sent in response to {@link PjsipShowSubscriptionsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class OutboundSubscriptionDetailEvent extends ManagerEvent {
    private @Nullable String role;
    private @Nullable String endpoint;
    @AsteriskName("Callid")
    private @Nullable String callId;
    private @Nullable String state;
    @AsteriskName("Callerid")
    private @Nullable String callerId;
    private @Nullable String subscriptionType;
    private @Nullable String extension;
    private @Nullable String extensionStates;
    private @Nullable String mailboxes;

    /**
     * Asterisk's role for this subscription.
     */
    public @Nullable String getRole() {
        return role;
    }

    public OutboundSubscriptionDetailEvent setRole(@Nullable String role) {
        this.role = role;
        return this;
    }

    /**
     * The name of the endpoint associated with this subscription.
     */
    public @Nullable String getEndpoint() {
        return endpoint;
    }

    public OutboundSubscriptionDetailEvent setEndpoint(@Nullable String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * The CallID of the dialog associated with this subscription.
     */
    public @Nullable String getCallId() {
        return callId;
    }

    public OutboundSubscriptionDetailEvent setCallId(@Nullable String callId) {
        this.callId = callId;
        return this;
    }

    /**
     * The current state of the subscription.
     */
    public @Nullable String getState() {
        return state;
    }

    public OutboundSubscriptionDetailEvent setState(@Nullable String state) {
        this.state = state;
        return this;
    }

    /**
     * The Caller ID of the endpoint associated with this subscription.
     */
    public @Nullable String getCallerId() {
        return callerId;
    }

    public OutboundSubscriptionDetailEvent setCallerId(@Nullable String callerId) {
        this.callerId = callerId;
        return this;
    }

    /**
     * Asterisk currently supports the following subscription types, but this could also be extended by third-party
     * modules so this list may not be exhaustive:.
     */
    public @Nullable String getSubscriptionType() {
        return subscriptionType;
    }

    public OutboundSubscriptionDetailEvent setSubscriptionType(@Nullable String subscriptionType) {
        this.subscriptionType = subscriptionType;
        return this;
    }

    /**
     * If the SubscriptionType is extension_state this will be the monitored extension.
     */
    public @Nullable String getExtension() {
        return extension;
    }

    public OutboundSubscriptionDetailEvent setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    /**
     * If the SubscriptionType is extension_state this will be the monitored extension's state.
     */
    public @Nullable String getExtensionStates() {
        return extensionStates;
    }

    public OutboundSubscriptionDetailEvent setExtensionStates(@Nullable String extensionStates) {
        this.extensionStates = extensionStates;
        return this;
    }

    /**
     * If the SubscriptionType is mwi this will be a comma-separated list of mailboxes.
     */
    public @Nullable String getMailboxes() {
        return mailboxes;
    }

    public OutboundSubscriptionDetailEvent setMailboxes(@Nullable String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }
}
