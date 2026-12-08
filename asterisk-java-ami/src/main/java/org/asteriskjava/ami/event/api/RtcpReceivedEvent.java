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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;

/**
 * Raised when an RTCP packet is received.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/RTCPReceived/">RTCPReceived</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/RTCPReceived/">RTCPReceived</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/RTCPReceived/">RTCPReceived</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/RTCPReceived/">RTCPReceived</a></li>
 * </ul>
 *
 * @author Stefan Reuter
 * @author Piotr Olaszewski
 * @author Adrian Videanu
 * @since 1.0.0
 */
@AsteriskName("RTCPReceived")
public class RtcpReceivedEvent extends AbstractChannelEvent {
    @AsteriskName("SSRC")
    private String ssrc;
    @AsteriskName("PT")
    private String packetType;
    private String from;
    @AsteriskName("RTT")
    private String roundTripTime;
    private String reportCount;
    @AsteriskName("SentNTP")
    private String sentNtp;
    @AsteriskName("SentRTP")
    private String sentRtp;
    private String sentPackets;
    private String sentOctets;
    @AsteriskName("ReportXSourceSSRC")
    private String reportXSourceSsrc;
    private String reportXFractionLost;
    private String reportXCumulativeLost;
    private String reportXHighestSequence;
    private String reportXSequenceNumberCycles;
    @AsteriskName("ReportXIAJitter")
    private String reportXiaJitter;
    @AsteriskName("ReportXLSR")
    private String reportXlsr;
    @AsteriskName("ReportXDLSR")
    private String reportXdlsr;

    /**
     * The SSRC identifier for the remote system.
     */
    public String getSsrc() {
        return ssrc;
    }

    public RtcpReceivedEvent setSsrc(String ssrc) {
        this.ssrc = ssrc;
        return this;
    }

    /**
     * The type of packet for this RTCP report.
     */
    public String getPacketType() {
        return packetType;
    }

    public RtcpReceivedEvent setPacketType(String packetType) {
        this.packetType = packetType;
        return this;
    }

    /**
     * The address the report was received from.
     */
    public String getFrom() {
        return from;
    }

    public RtcpReceivedEvent setFrom(String from) {
        this.from = from;
        return this;
    }

    /**
     * Calculated Round-Trip Time in seconds.
     */
    public String getRoundTripTime() {
        return roundTripTime;
    }

    public RtcpReceivedEvent setRoundTripTime(String roundTripTime) {
        this.roundTripTime = roundTripTime;
        return this;
    }

    /**
     * The number of reports that were received.
     */
    public String getReportCount() {
        return reportCount;
    }

    public RtcpReceivedEvent setReportCount(String reportCount) {
        this.reportCount = reportCount;
        return this;
    }

    /**
     * The time the sender generated the report.
     */
    public String getSentNtp() {
        return sentNtp;
    }

    public RtcpReceivedEvent setSentNtp(String sentNtp) {
        this.sentNtp = sentNtp;
        return this;
    }

    /**
     * The sender's last RTP timestamp.
     */
    public String getSentRtp() {
        return sentRtp;
    }

    public RtcpReceivedEvent setSentRtp(String sentRtp) {
        this.sentRtp = sentRtp;
        return this;
    }

    /**
     * The number of packets the sender has sent.
     */
    public String getSentPackets() {
        return sentPackets;
    }

    public RtcpReceivedEvent setSentPackets(String sentPackets) {
        this.sentPackets = sentPackets;
        return this;
    }

    /**
     * The number of bytes the sender has sent.
     */
    public String getSentOctets() {
        return sentOctets;
    }

    public RtcpReceivedEvent setSentOctets(String sentOctets) {
        this.sentOctets = sentOctets;
        return this;
    }

    /**
     * The SSRC for the source of this report block.
     */
    public String getReportXSourceSsrc() {
        return reportXSourceSsrc;
    }

    public RtcpReceivedEvent setReportXSourceSsrc(String reportXSourceSsrc) {
        this.reportXSourceSsrc = reportXSourceSsrc;
        return this;
    }

    /**
     * The fraction of RTP data packets from ReportXSourceSSRC lost since the previous SR or RR report was sent.
     */
    public String getReportXFractionLost() {
        return reportXFractionLost;
    }

    public RtcpReceivedEvent setReportXFractionLost(String reportXFractionLost) {
        this.reportXFractionLost = reportXFractionLost;
        return this;
    }

    /**
     * The total number of RTP data packets from ReportXSourceSSRC lost since the beginning of reception.
     */
    public String getReportXCumulativeLost() {
        return reportXCumulativeLost;
    }

    public RtcpReceivedEvent setReportXCumulativeLost(String reportXCumulativeLost) {
        this.reportXCumulativeLost = reportXCumulativeLost;
        return this;
    }

    /**
     * The highest sequence number received in an RTP data packet from ReportXSourceSSRC.
     */
    public String getReportXHighestSequence() {
        return reportXHighestSequence;
    }

    public RtcpReceivedEvent setReportXHighestSequence(String reportXHighestSequence) {
        this.reportXHighestSequence = reportXHighestSequence;
        return this;
    }

    /**
     * The number of sequence number cycles seen for the RTP data received from ReportXSourceSSRC.
     */
    public String getReportXSequenceNumberCycles() {
        return reportXSequenceNumberCycles;
    }

    public RtcpReceivedEvent setReportXSequenceNumberCycles(String reportXSequenceNumberCycles) {
        this.reportXSequenceNumberCycles = reportXSequenceNumberCycles;
        return this;
    }

    /**
     * An estimate of the statistical variance of the RTP data packet interarrival time, measured in timestamp units.
     */
    public String getReportXiaJitter() {
        return reportXiaJitter;
    }

    public RtcpReceivedEvent setReportXiaJitter(String reportXiaJitter) {
        this.reportXiaJitter = reportXiaJitter;
        return this;
    }

    /**
     * The last SR timestamp received from ReportXSourceSSRC.
     */
    public String getReportXlsr() {
        return reportXlsr;
    }

    public RtcpReceivedEvent setReportXlsr(String reportXlsr) {
        this.reportXlsr = reportXlsr;
        return this;
    }

    /**
     * The delay, expressed in units of 1/65536 seconds, between receiving the last SR packet from ReportXSourceSSRC and
     * sending this report.
     */
    public String getReportXdlsr() {
        return reportXdlsr;
    }

    public RtcpReceivedEvent setReportXdlsr(String reportXdlsr) {
        this.reportXdlsr = reportXdlsr;
        return this;
    }
}
