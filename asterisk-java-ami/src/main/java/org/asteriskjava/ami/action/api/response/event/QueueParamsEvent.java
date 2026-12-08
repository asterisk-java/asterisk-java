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

import org.asteriskjava.ami.action.api.QueueStatusAction;
import org.asteriskjava.ami.databind.annotation.AsteriskDuration;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.ManagerEvent;

import java.time.Duration;

/**
 * Event {@code QueueParams}, sent in response to {@link QueueStatusAction}.
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @author Sebastian Gutierrez
 * @since 4.0.0
 */
public class QueueParamsEvent extends ManagerEvent {
    private String queue;
    private Integer max;
    private Strategy strategy;
    private Integer calls;
    @AsteriskName("Holdtime")
    @AsteriskDuration
    private Duration holdTime;
    @AsteriskDuration
    private Duration talkTime;
    private Integer completed;
    private Integer abandoned;
    @AsteriskDuration
    private Duration serviceLevel;
    @AsteriskName("ServicelevelPerf")
    private Double serviceLevelPerf;
    @AsteriskName("ServicelevelPerf2")
    private Double serviceLevelPerf2;
    private Integer weight;

    public enum Strategy {
        @AsteriskName("ringall")
        RING_ALL,
        @AsteriskName("leastrecent")
        LEAST_RECENT,
        @AsteriskName("fewestcalls")
        FEWEST_CALLS,
        @AsteriskName("random")
        RANDOM,
        @AsteriskName("rrmemory")
        ROUND_ROBIN_MEMORY,
        @AsteriskName("rrordered")
        ROUND_ROBIN_ORDERED,
        @AsteriskName("linear")
        LINEAR,
        @AsteriskName("wrandom")
        WEIGHTED_RANDOM,
        UNKNOWN,
    }

    public String getQueue() {
        return queue;
    }

    public QueueParamsEvent setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    /**
     * The name of the queue.
     */
    public Integer getMax() {
        return max;
    }

    public QueueParamsEvent setMax(Integer max) {
        this.max = max;
        return this;
    }

    /**
     * The strategy of the queue.
     */
    public Strategy getStrategy() {
        return strategy;
    }

    public QueueParamsEvent setStrategy(Strategy strategy) {
        this.strategy = strategy;
        return this;
    }

    /**
     * The queue member's channel technology or location.
     */
    public Integer getCalls() {
        return calls;
    }

    public QueueParamsEvent setCalls(Integer calls) {
        this.calls = calls;
        return this;
    }

    /**
     * The queue's hold time.
     */
    public Duration getHoldTime() {
        return holdTime;
    }

    public QueueParamsEvent setHoldTime(Duration holdTime) {
        this.holdTime = holdTime;
        return this;
    }

    /**
     * The queue's talk time.
     */
    public Duration getTalkTime() {
        return talkTime;
    }

    public QueueParamsEvent setTalkTime(Duration talkTime) {
        this.talkTime = talkTime;
        return this;
    }

    /**
     * The queue's completion time.
     */
    public Integer getCompleted() {
        return completed;
    }

    public QueueParamsEvent setCompleted(Integer completed) {
        this.completed = completed;
        return this;
    }

    /**
     * The queue's call abandonment metric.
     */
    public Integer getAbandoned() {
        return abandoned;
    }

    public QueueParamsEvent setAbandoned(Integer abandoned) {
        this.abandoned = abandoned;
        return this;
    }

    public Duration getServiceLevel() {
        return serviceLevel;
    }

    public QueueParamsEvent setServiceLevel(Duration serviceLevel) {
        this.serviceLevel = serviceLevel;
        return this;
    }

    public Double getServiceLevelPerf() {
        return serviceLevelPerf;
    }

    public QueueParamsEvent setServiceLevelPerf(Double serviceLevelPerf) {
        this.serviceLevelPerf = serviceLevelPerf;
        return this;
    }

    public Double getServiceLevelPerf2() {
        return serviceLevelPerf2;
    }

    public QueueParamsEvent setServiceLevelPerf2(Double serviceLevelPerf2) {
        this.serviceLevelPerf2 = serviceLevelPerf2;
        return this;
    }

    public Integer getWeight() {
        return weight;
    }

    public QueueParamsEvent setWeight(Integer weight) {
        this.weight = weight;
        return this;
    }
}
