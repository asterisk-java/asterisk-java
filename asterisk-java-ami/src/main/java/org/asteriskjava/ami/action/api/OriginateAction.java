/*
 * Copyright 2004-2023 Asterisk Java contributors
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

import org.asteriskjava.ami.action.annotation.ExpectedResponse;
import org.asteriskjava.ami.action.annotation.GeneratedEvents;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent;
import org.asteriskjava.ami.databind.annotation.AsteriskConverter;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.databind.converter.CommaConverter;
import org.asteriskjava.core.annotation.Since;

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
 * @since 1.0.0
 */
@ExpectedResponse(DefaultActionResponse.class)
@GeneratedEvents(value = {
        @GeneratedEvents.Event(name = "OriginateResponse", value = OriginateResponseEvent.class, complete = true)
}, trigger = ACTION_FIELD, field = "Async")
public class OriginateAction extends AbstractManagerAction {
    private String channel;
    @AsteriskName("Exten")
    private String extension;
    private String context;
    private String priority;
    private String application;
    private String data;
    @AsteriskDuration(MILLIS)
    private Duration timeout;
    @AsteriskName("CallerID")
    private String callerId;
    @AsteriskName("Variable")
    private Map<String, String> variables;
    private String account;
    private Boolean earlyMedia;
    private Boolean async;
    @AsteriskConverter(CommaConverter.class)
    private List<String> codecs;
    private String channelId;
    private String otherChannelId;
    @Since({"20.8.0", "22.0.0", "23.0.0", "24.0.0"})
    private String preDialGoSub;

    @Override
    public String getAction() {
        return "Originate";
    }

    @Override
    public OriginateAction setActionId(String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public String getChannel() {
        return channel;
    }

    /**
     * Channel name to call.
     */
    public OriginateAction setChannel(String channel) {
        this.channel = channel;
        return this;
    }

    public String getExtension() {
        return extension;
    }

    /**
     * Extension to use (requires Context and Priority).
     */
    public OriginateAction setExtension(String extension) {
        this.extension = extension;
        return this;
    }

    public String getContext() {
        return context;
    }

    /**
     * Context to use (requires Exten and Priority).
     */
    public OriginateAction setContext(String context) {
        this.context = context;
        return this;
    }

    public String getPriority() {
        return priority;
    }

    /**
     * Priority to use (requires Exten and Context). A number or a label of the priority.
     */
    public OriginateAction setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    /**
     * Priority to use (requires Exten and Context). As a number.
     */
    public OriginateAction setPriority(Integer priority) {
        this.priority = priority == null ? null : priority.toString();
        return this;
    }

    public String getApplication() {
        return application;
    }

    /**
     * Application to execute.
     */
    public OriginateAction setApplication(String application) {
        this.application = application;
        return this;
    }

    public String getData() {
        return data;
    }

    /**
     * Data to use (requires Application).
     */
    public OriginateAction setData(String data) {
        this.data = data;
        return this;
    }

    public Duration getTimeout() {
        return timeout;
    }

    /**
     * How long to wait for call to be answered (in ms.).
     */
    public OriginateAction setTimeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }

    public String getCallerId() {
        return callerId;
    }

    /**
     * Caller ID to be set on the outgoing channel.
     */
    public OriginateAction setCallerId(String callerId) {
        this.callerId = callerId;
        return this;
    }

    public Map<String, String> getVariables() {
        return variables;
    }

    /**
     * Channel variable to set, multiple Variable: headers are allowed.
     */
    public OriginateAction setVariables(Map<String, String> variables) {
        this.variables = variables;
        return this;
    }

    public String getAccount() {
        return account;
    }

    /**
     * Account code.
     */
    public OriginateAction setAccount(String account) {
        this.account = account;
        return this;
    }

    public Boolean getEarlyMedia() {
        return earlyMedia;
    }

    /**
     * Set to true to force call bridge on early media..
     */
    public OriginateAction setEarlyMedia(Boolean earlyMedia) {
        this.earlyMedia = earlyMedia;
        return this;
    }

    public Boolean getAsync() {
        return async;
    }

    /**
     * Set to true for fast origination.
     */
    public OriginateAction setAsync(Boolean async) {
        this.async = async;
        return this;
    }

    public List<String> getCodecs() {
        return codecs;
    }

    /**
     * Comma-separated list of codecs to use for this call.
     */
    public OriginateAction setCodecs(List<String> codecs) {
        this.codecs = codecs;
        return this;
    }

    public String getChannelId() {
        return channelId;
    }

    /**
     * Channel UniqueId to be set on the channel.
     */
    public OriginateAction setChannelId(String channelId) {
        this.channelId = channelId;
        return this;
    }

    public String getOtherChannelId() {
        return otherChannelId;
    }

    /**
     * Channel UniqueId to be set on the second local channel.
     */
    public OriginateAction setOtherChannelId(String otherChannelId) {
        this.otherChannelId = otherChannelId;
        return this;
    }

    public String getPreDialGoSub() {
        return preDialGoSub;
    }

    /**
     * PreDialGoSub Context,Extension,Priority to set options/headers needed before start the outgoing extension.
     */
    public OriginateAction setPreDialGoSub(String preDialGoSub) {
        this.preDialGoSub = preDialGoSub;
        return this;
    }
}
