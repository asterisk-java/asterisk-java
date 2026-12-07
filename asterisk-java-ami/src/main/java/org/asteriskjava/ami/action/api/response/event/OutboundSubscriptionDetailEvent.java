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

/**
 * Event {@code OutboundSubscriptionDetail}, sent in response to {@link PjsipShowSubscriptionsOutboundAction}.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class OutboundSubscriptionDetailEvent extends ManagerEvent {
    private String role;
    private String endpoint;
    @AsteriskName("Callid")
    private String callId;
    private String state;
    @AsteriskName("Callerid")
    private String callerId;
    private String subscriptionType;
    private String extension;
    private String extensionStates;
    private String mailboxes;

    /**
     * Asterisk's role for this subscription.
     */
    public String getRole() {
        return role;
    }

    public OutboundSubscriptionDetailEvent setRole(String role) {
        this.role = role;
        return this;
    }

    /**
     * The name of the endpoint associated with this subscription.
     */
    public String getEndpoint() {
        return endpoint;
    }

    public OutboundSubscriptionDetailEvent setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * The CallID of the dialog associated with this subscription.
     */
    public String getCallId() {
        return callId;
    }

    public OutboundSubscriptionDetailEvent setCallId(String callId) {
        this.callId = callId;
        return this;
    }

    /**
     * The current state of the subscription.
     */
    public String getState() {
        return state;
    }

    public OutboundSubscriptionDetailEvent setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * The Caller ID of the endpoint associated with this subscription.
     */
    public String getCallerId() {
        return callerId;
    }

    public OutboundSubscriptionDetailEvent setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    /**
     * Asterisk currently supports the following subscription types, but this could also be extended by third-party
     * modules so this list may not be exhaustive:.
     */
    public String getSubscriptionType() {
        return subscriptionType;
    }

    public OutboundSubscriptionDetailEvent setSubscriptionType(String subscriptionType) {
        this.subscriptionType = subscriptionType;
        return this;
    }

    /**
     * If the SubscriptionType is extension_state this will be the monitored extension.
     */
    public String getExtension() {
        return extension;
    }

    public OutboundSubscriptionDetailEvent setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    /**
     * If the SubscriptionType is extension_state this will be the monitored extension's state.
     */
    public String getExtensionStates() {
        return extensionStates;
    }

    public OutboundSubscriptionDetailEvent setExtensionStates(String extensionStates) {
        this.extensionStates = extensionStates;
        return this;
    }

    /**
     * If the SubscriptionType is mwi this will be a comma-separated list of mailboxes.
     */
    public String getMailboxes() {
        return mailboxes;
    }

    public OutboundSubscriptionDetailEvent setMailboxes(String mailboxes) {
        this.mailboxes = mailboxes;
        return this;
    }
}
