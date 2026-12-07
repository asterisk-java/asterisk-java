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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent;
import org.asteriskjava.ami.databind.annotation.AsteriskCommaSeparated;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static java.time.temporal.ChronoUnit.MILLIS;
import static org.asteriskjava.ami.action.annotation.GeneratedEvents.Trigger.ACTION_FIELD;

/**
 * Originate a call.
 * <p>
 * Generates an outgoing call to a Extension/Context/Priority or Application/Data.
 * <p>
 * With {@code Async} set to {@code true} the response only says that the call is queued; the result follows as
 * {@link OriginateResponseEvent}.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/Originate/">Originate</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/Originate/">Originate</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/Originate/">Originate</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/Originate/">Originate</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Robert Sutton
 * @author Sebastian Gutierrez
 * @since 1.0.0
 */
@GeneratedEvents(value = {
        @GeneratedEvents.Event(value = OriginateResponseEvent.class, complete = true)
}, trigger = ACTION_FIELD, field = "Async")
public class OriginateAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String channel;
    @AsteriskName("Exten")
    private @Nullable String extension;
    private @Nullable String context;
    private @Nullable String priority;
    private @Nullable String application;
    private @Nullable String data;
    @AsteriskDuration(MILLIS)
    private @Nullable Duration timeout;
    @AsteriskName("CallerID")
    private @Nullable String callerId;
    @AsteriskName("Variable")
    private @Nullable Map<String, String> variables;
    private @Nullable String account;
    private @Nullable Boolean earlyMedia;
    private @Nullable Boolean async;
    @AsteriskCommaSeparated
    private @Nullable List<String> codecs;
    private @Nullable String channelId;
    private @Nullable String otherChannelId;
    @Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
    private @Nullable String preDialGoSub;

    @Override
    public String getAction() {
        return "Originate";
    }

    @Override
    public OriginateAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getChannel() {
        return channel;
    }

    /**
     * Channel name to call.
     */
    public OriginateAction setChannel(@Nullable String channel) {
        this.channel = channel;
        return this;
    }

    public @Nullable String getExtension() {
        return extension;
    }

    /**
     * Extension to use (requires Context and Priority).
     */
    public OriginateAction setExtension(@Nullable String extension) {
        this.extension = extension;
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    /**
     * Context to use (requires Exten and Priority).
     */
    public OriginateAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getPriority() {
        return priority;
    }

    /**
     * Priority to use (requires Exten and Context). A number or a label of the priority.
     */
    public OriginateAction setPriority(@Nullable String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Priority to use (requires Exten and Context). As a number.
     */
    public OriginateAction setPriority(@Nullable Integer priority) {
        this.priority = priority == null ? null : priority.toString();
        return this;
    }

    public @Nullable String getApplication() {
        return application;
    }

    /**
     * Application to execute.
     */
    public OriginateAction setApplication(@Nullable String application) {
        this.application = application;
        return this;
    }

    public @Nullable String getData() {
        return data;
    }

    /**
     * Data to use (requires Application).
     */
    public OriginateAction setData(@Nullable String data) {
        this.data = data;
        return this;
    }

    public @Nullable Duration getTimeout() {
        return timeout;
    }

    /**
     * How long to wait for call to be answered (in ms.).
     */
    public OriginateAction setTimeout(@Nullable Duration timeout) {
        this.timeout = timeout;
        return this;
    }

    public @Nullable String getCallerId() {
        return callerId;
    }

    /**
     * Caller ID to be set on the outgoing channel.
     */
    public OriginateAction setCallerId(@Nullable String callerId) {
        this.callerId = callerId;
        return this;
    }

    public @Nullable Map<String, String> getVariables() {
        return variables;
    }

    /**
     * Channel variable to set, multiple Variable: headers are allowed.
     */
    public OriginateAction setVariables(@Nullable Map<String, String> variables) {
        this.variables = variables;
        return this;
    }

    public @Nullable String getAccount() {
        return account;
    }

    /**
     * Account code.
     */
    public OriginateAction setAccount(@Nullable String account) {
        this.account = account;
        return this;
    }

    public @Nullable Boolean getEarlyMedia() {
        return earlyMedia;
    }

    /**
     * Set to true to force call bridge on early media..
     */
    public OriginateAction setEarlyMedia(@Nullable Boolean earlyMedia) {
        this.earlyMedia = earlyMedia;
        return this;
    }

    public @Nullable Boolean getAsync() {
        return async;
    }

    /**
     * Set to true for fast origination.
     */
    public OriginateAction setAsync(@Nullable Boolean async) {
        this.async = async;
        return this;
    }

    public @Nullable List<String> getCodecs() {
        return codecs;
    }

    /**
     * Comma-separated list of codecs to use for this call.
     */
    public OriginateAction setCodecs(@Nullable List<String> codecs) {
        this.codecs = codecs;
        return this;
    }

    public @Nullable String getChannelId() {
        return channelId;
    }

    /**
     * Channel UniqueId to be set on the channel.
     */
    public OriginateAction setChannelId(@Nullable String channelId) {
        this.channelId = channelId;
        return this;
    }

    public @Nullable String getOtherChannelId() {
        return otherChannelId;
    }

    /**
     * Channel UniqueId to be set on the second local channel.
     */
    public OriginateAction setOtherChannelId(@Nullable String otherChannelId) {
        this.otherChannelId = otherChannelId;
        return this;
    }

    public @Nullable String getPreDialGoSub() {
        return preDialGoSub;
    }

    /**
     * PreDialGoSub Context,Extension,Priority to set options/headers needed before start the outgoing extension.
     */
    public OriginateAction setPreDialGoSub(@Nullable String preDialGoSub) {
        this.preDialGoSub = preDialGoSub;
        return this;
    }
}
