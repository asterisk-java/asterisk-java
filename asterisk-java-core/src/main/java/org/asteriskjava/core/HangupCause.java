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
package org.asteriskjava.core;

/**
 * Hangup cause of a channel (Q.850 cause codes used by Asterisk, {@code include/asterisk/causes.h}).
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
public enum HangupCause implements AsteriskCode {
    /**
     * Cause not defined.
     */
    NOT_DEFINED(0, "Not defined"),
    /**
     * Unallocated (unassigned) number.
     */
    UNALLOCATED(1, "Unallocated (unassigned) number"),
    /**
     * No route to specified transmit network.
     */
    NO_ROUTE_TRANSIT_NET(2, "No route to specified transmit network"),
    /**
     * No route to destination.
     */
    NO_ROUTE_DESTINATION(3, "No route to destination"),
    /**
     * Misdialed trunk prefix.
     */
    MISDIALLED_TRUNK_PREFIX(5, "Misdialed trunk prefix"),
    /**
     * Channel unacceptable.
     */
    CHANNEL_UNACCEPTABLE(6, "Channel unacceptable"),
    /**
     * Call awarded and being delivered in an established channel.
     */
    CALL_AWARDED_DELIVERED(7, "Call awarded and being delivered in an established channel"),
    /**
     * Pre-empted.
     */
    PRE_EMPTED(8, "Pre-empted"),
    /**
     * Number ported elsewhere.
     */
    NUMBER_PORTED_NOT_HERE(14, "Number ported elsewhere"),
    /**
     * Normal Clearing.
     */
    NORMAL_CLEARING(16, "Normal Clearing"),
    /**
     * User busy.
     */
    USER_BUSY(17, "User busy"),
    /**
     * No user responding.
     */
    NO_USER_RESPONSE(18, "No user responding"),
    /**
     * User alerting, no answer.
     */
    NO_ANSWER(19, "User alerting, no answer"),
    /**
     * Subscriber absent.
     */
    SUBSCRIBER_ABSENT(20, "Subscriber absent"),
    /**
     * Call Rejected.
     */
    CALL_REJECTED(21, "Call Rejected"),
    /**
     * Number changed.
     */
    NUMBER_CHANGED(22, "Number changed"),
    /**
     * Redirected to new destination.
     */
    REDIRECTED_TO_NEW_DESTINATION(23, "Redirected to new destination"),
    /**
     * Answered elsewhere.
     */
    ANSWERED_ELSEWHERE(26, "Answered elsewhere"),
    /**
     * Destination out of order.
     */
    DESTINATION_OUT_OF_ORDER(27, "Destination out of order"),
    /**
     * Invalid number format.
     */
    INVALID_NUMBER_FORMAT(28, "Invalid number format"),
    /**
     * Facility rejected.
     */
    FACILITY_REJECTED(29, "Facility rejected"),
    /**
     * Response to STATus ENQuiry.
     */
    RESPONSE_TO_STATUS_ENQUIRY(30, "Response to STATus ENQuiry"),
    /**
     * Normal, unspecified.
     */
    NORMAL_UNSPECIFIED(31, "Normal, unspecified"),
    /**
     * Circuit/channel congestion.
     */
    NORMAL_CIRCUIT_CONGESTION(34, "Circuit/channel congestion"),
    /**
     * Network out of order.
     */
    NETWORK_OUT_OF_ORDER(38, "Network out of order"),
    /**
     * Temporary failure.
     */
    NORMAL_TEMPORARY_FAILURE(41, "Temporary failure"),
    /**
     * Switching equipment congestion.
     */
    SWITCH_CONGESTION(42, "Switching equipment congestion"),
    /**
     * Access information discarded.
     */
    ACCESS_INFO_DISCARDED(43, "Access information discarded"),
    /**
     * Requested channel not available.
     */
    REQUESTED_CHAN_UNAVAIL(44, "Requested channel not available"),
    /**
     * Facility not subscribed.
     */
    FACILITY_NOT_SUBSCRIBED(50, "Facility not subscribed"),
    /**
     * Outgoing call barred.
     */
    OUTGOING_CALL_BARRED(52, "Outgoing call barred"),
    /**
     * Incoming call barred.
     */
    INCOMING_CALL_BARRED(54, "Incoming call barred"),
    /**
     * Bearer capability not authorized.
     */
    BEARERCAPABILITY_NOTAUTH(57, "Bearer capability not authorized"),
    /**
     * Bearer capability not available.
     */
    BEARERCAPABILITY_NOTAVAIL(58, "Bearer capability not available"),
    /**
     * Bearer capability not implemented.
     */
    BEARERCAPABILITY_NOTIMPL(65, "Bearer capability not implemented"),
    /**
     * Channel not implemented.
     */
    CHAN_NOT_IMPLEMENTED(66, "Channel not implemented"),
    /**
     * Facility not implemented.
     */
    FACILITY_NOT_IMPLEMENTED(69, "Facility not implemented"),
    /**
     * Invalid call reference value.
     */
    INVALID_CALL_REFERENCE(81, "Invalid call reference value"),
    /**
     * Incompatible destination.
     */
    INCOMPATIBLE_DESTINATION(88, "Incompatible destination"),
    /**
     * Invalid message unspecified.
     */
    INVALID_MSG_UNSPECIFIED(95, "Invalid message unspecified"),
    /**
     * Mandatory information element is missing.
     */
    MANDATORY_IE_MISSING(96, "Mandatory information element is missing"),
    /**
     * Message type nonexist.
     */
    MESSAGE_TYPE_NONEXIST(97, "Message type nonexist."),
    /**
     * Wrong message.
     */
    WRONG_MESSAGE(98, "Wrong message"),
    /**
     * Info. element nonexist or not implemented.
     */
    IE_NONEXIST(99, "Info. element nonexist or not implemented"),
    /**
     * Invalid information element contents.
     */
    INVALID_IE_CONTENTS(100, "Invalid information element contents"),
    /**
     * Message not compatible with call state.
     */
    WRONG_CALL_STATE(101, "Message not compatible with call state"),
    /**
     * Recover on timer expiry.
     */
    RECOVERY_ON_TIMER_EXPIRE(102, "Recover on timer expiry"),
    /**
     * Mandatory IE length error.
     */
    MANDATORY_IE_LENGTH_ERROR(103, "Mandatory IE length error"),
    /**
     * Protocol error, unspecified.
     */
    PROTOCOL_ERROR(111, "Protocol error, unspecified"),
    /**
     * Interworking, unspecified.
     */
    INTERWORKING(127, "Interworking, unspecified"),
    /**
     * A cause this version of Asterisk-Java does not know.
     */
    UNKNOWN(-1, "Unknown");

    private final int code;
    private final String description;

    HangupCause(int code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Q.850 cause code, {@code -1} for {@link #UNKNOWN}.
     */
    @Override
    public int code() {
        return code;
    }

    /**
     * Description of the cause as Asterisk prints it, e.g. {@code Normal Clearing}.
     */
    @Override
    public String description() {
        return description;
    }

    /**
     * The constant with the given numeric value, or {@link #UNKNOWN}.
     */
    public static HangupCause fromCode(int code) {
        return AsteriskCode.fromCode(HangupCause.class, code);
    }

    /**
     * The constant with the given description or name (case-insensitive), or {@link #UNKNOWN}.
     */
    public static HangupCause fromText(String text) {
        return AsteriskCode.fromText(HangupCause.class, text);
    }
}
