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
package org.asteriskjava.ami.event;

import org.asteriskjava.ami.action.api.response.event.AgentsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.AgentsEvent;
import org.asteriskjava.ami.action.api.response.event.AorDetailEvent;
import org.asteriskjava.ami.action.api.response.event.AorListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.AorListEvent;
import org.asteriskjava.ami.action.api.response.event.AuthDetailEvent;
import org.asteriskjava.ami.action.api.response.event.AuthListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.AuthListEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeInfoChannelEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeInfoCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeListItemEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeTechnologyListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.BridgeTechnologyListItemEvent;
import org.asteriskjava.ami.action.api.response.event.ChannelHungupEvent;
import org.asteriskjava.ami.action.api.response.event.ChannelsHungupListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListRoomsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ConfbridgeListRoomsEvent;
import org.asteriskjava.ami.action.api.response.event.ContactListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ContactListEvent;
import org.asteriskjava.ami.action.api.response.event.ContactStatusDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ContactStatusDetailEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelMapCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelMapEvent;
import org.asteriskjava.ami.action.api.response.event.CoreShowChannelsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DahdiShowChannelsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DahdiShowChannelsEvent;
import org.asteriskjava.ami.action.api.response.event.DahdiShowStatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DahdiShowStatusEvent;
import org.asteriskjava.ami.action.api.response.event.DbGetCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DbGetResponseEvent;
import org.asteriskjava.ami.action.api.response.event.DbGetTreeCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DbGetTreeResponseEvent;
import org.asteriskjava.ami.action.api.response.event.DeviceEntryEvent;
import org.asteriskjava.ami.action.api.response.event.DeviceListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.DeviceStateListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointDetailEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.EndpointListEvent;
import org.asteriskjava.ami.action.api.response.event.ExtensionStateListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.FaxSessionEvent;
import org.asteriskjava.ami.action.api.response.event.FaxSessionsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.FaxSessionsEntryEvent;
import org.asteriskjava.ami.action.api.response.event.FaxStatsEvent;
import org.asteriskjava.ami.action.api.response.event.IdentifyDetailEvent;
import org.asteriskjava.ami.action.api.response.event.InboundRegistrationDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.InboundRegistrationDetailEvent;
import org.asteriskjava.ami.action.api.response.event.InboundSubscriptionDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.InboundSubscriptionDetailEvent;
import org.asteriskjava.ami.action.api.response.event.LineEntryEvent;
import org.asteriskjava.ami.action.api.response.event.LineListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ListDialplanEvent;
import org.asteriskjava.ami.action.api.response.event.MeetMeListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.MeetMeListEvent;
import org.asteriskjava.ami.action.api.response.event.MeetMeListRoomsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.MeetMeListRoomsEvent;
import org.asteriskjava.ami.action.api.response.event.MwiGetCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.MwiGetEvent;
import org.asteriskjava.ami.action.api.response.event.OriginateResponseEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundRegistrationDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundRegistrationDetailEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundSubscriptionDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.OutboundSubscriptionDetailEvent;
import org.asteriskjava.ami.action.api.response.event.ParkedCallsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ParkingLotEvent;
import org.asteriskjava.ami.action.api.response.event.ParkingLotsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PeerEntryEvent;
import org.asteriskjava.ami.action.api.response.event.PeerListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PjsipMaintenanceStatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PresenceStateListCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PriShowSpansCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.PriShowSpansEvent;
import org.asteriskjava.ami.action.api.response.event.QueueEntryEvent;
import org.asteriskjava.ami.action.api.response.event.QueueMemberEvent;
import org.asteriskjava.ami.action.api.response.event.QueueParamsEvent;
import org.asteriskjava.ami.action.api.response.event.QueueStatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.QueueSummaryCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.QueueSummaryEvent;
import org.asteriskjava.ami.action.api.response.event.RegistrationsCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.RegistryEntryEvent;
import org.asteriskjava.ami.action.api.response.event.ResourceListDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.ResourceListDetailEvent;
import org.asteriskjava.ami.action.api.response.event.ShowDialPlanCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.SipPeerStatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.StatusCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.StatusEvent;
import org.asteriskjava.ami.action.api.response.event.TransportDetailEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailBoxDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailBoxDetailEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailUserDetailCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailUserDetailEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailUserEntryCompleteEvent;
import org.asteriskjava.ami.action.api.response.event.VoicemailUserEntryEvent;
import org.asteriskjava.ami.action.api.response.event.WaitEventCompleteEvent;
import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.AgentCalledEvent;
import org.asteriskjava.ami.event.api.AgentCompleteEvent;
import org.asteriskjava.ami.event.api.AgentConnectEvent;
import org.asteriskjava.ami.event.api.AgentDumpEvent;
import org.asteriskjava.ami.event.api.AgentLoginEvent;
import org.asteriskjava.ami.event.api.AgentLogoffEvent;
import org.asteriskjava.ami.event.api.AgentRingNoAnswerEvent;
import org.asteriskjava.ami.event.api.AgiExecEndEvent;
import org.asteriskjava.ami.event.api.AgiExecStartEvent;
import org.asteriskjava.ami.event.api.AlarmClearEvent;
import org.asteriskjava.ami.event.api.AlarmEvent;
import org.asteriskjava.ami.event.api.AocDEvent;
import org.asteriskjava.ami.event.api.AocEEvent;
import org.asteriskjava.ami.event.api.AocSEvent;
import org.asteriskjava.ami.event.api.AsyncAgiEndEvent;
import org.asteriskjava.ami.event.api.AsyncAgiExecEvent;
import org.asteriskjava.ami.event.api.AsyncAgiStartEvent;
import org.asteriskjava.ami.event.api.AttendedTransferEvent;
import org.asteriskjava.ami.event.api.AuthMethodNotAllowedEvent;
import org.asteriskjava.ami.event.api.BlindTransferEvent;
import org.asteriskjava.ami.event.api.BridgeCreateEvent;
import org.asteriskjava.ami.event.api.BridgeDestroyEvent;
import org.asteriskjava.ami.event.api.BridgeEnterEvent;
import org.asteriskjava.ami.event.api.BridgeLeaveEvent;
import org.asteriskjava.ami.event.api.BridgeMergeEvent;
import org.asteriskjava.ami.event.api.BridgeVideoSourceUpdateEvent;
import org.asteriskjava.ami.event.api.CcAvailableEvent;
import org.asteriskjava.ami.event.api.CcCallerRecallingEvent;
import org.asteriskjava.ami.event.api.CcCallerStartMonitoringEvent;
import org.asteriskjava.ami.event.api.CcCallerStopMonitoringEvent;
import org.asteriskjava.ami.event.api.CcFailureEvent;
import org.asteriskjava.ami.event.api.CcMonitorFailedEvent;
import org.asteriskjava.ami.event.api.CcOfferTimerStartEvent;
import org.asteriskjava.ami.event.api.CcRecallCompleteEvent;
import org.asteriskjava.ami.event.api.CcRequestAcknowledgedEvent;
import org.asteriskjava.ami.event.api.CcRequestedEvent;
import org.asteriskjava.ami.event.api.CdrEvent;
import org.asteriskjava.ami.event.api.CelEvent;
import org.asteriskjava.ami.event.api.ChallengeResponseFailedEvent;
import org.asteriskjava.ami.event.api.ChallengeSentEvent;
import org.asteriskjava.ami.event.api.ChanSpyStartEvent;
import org.asteriskjava.ami.event.api.ChanSpyStopEvent;
import org.asteriskjava.ami.event.api.ChannelTalkingStartEvent;
import org.asteriskjava.ami.event.api.ChannelTalkingStopEvent;
import org.asteriskjava.ami.event.api.ConfbridgeEndEvent;
import org.asteriskjava.ami.event.api.ConfbridgeJoinEvent;
import org.asteriskjava.ami.event.api.ConfbridgeLeaveEvent;
import org.asteriskjava.ami.event.api.ConfbridgeMuteEvent;
import org.asteriskjava.ami.event.api.ConfbridgeRecordEvent;
import org.asteriskjava.ami.event.api.ConfbridgeStartEvent;
import org.asteriskjava.ami.event.api.ConfbridgeStopRecordEvent;
import org.asteriskjava.ami.event.api.ConfbridgeTalkingEvent;
import org.asteriskjava.ami.event.api.ConfbridgeUnmuteEvent;
import org.asteriskjava.ami.event.api.ContactStatusEvent;
import org.asteriskjava.ami.event.api.DahdiChannelEvent;
import org.asteriskjava.ami.event.api.DeadlockStartEvent;
import org.asteriskjava.ami.event.api.DeviceStateChangeEvent;
import org.asteriskjava.ami.event.api.DialBeginEvent;
import org.asteriskjava.ami.event.api.DialEndEvent;
import org.asteriskjava.ami.event.api.DialStateEvent;
import org.asteriskjava.ami.event.api.DndStateEvent;
import org.asteriskjava.ami.event.api.DtmfBeginEvent;
import org.asteriskjava.ami.event.api.DtmfEndEvent;
import org.asteriskjava.ami.event.api.ExtensionStatusEvent;
import org.asteriskjava.ami.event.api.FailedAclEvent;
import org.asteriskjava.ami.event.api.FaxStatusEvent;
import org.asteriskjava.ami.event.api.FlashEvent;
import org.asteriskjava.ami.event.api.FullyBootedEvent;
import org.asteriskjava.ami.event.api.HangupEvent;
import org.asteriskjava.ami.event.api.HangupHandlerPopEvent;
import org.asteriskjava.ami.event.api.HangupHandlerPushEvent;
import org.asteriskjava.ami.event.api.HangupHandlerRunEvent;
import org.asteriskjava.ami.event.api.HangupRequestEvent;
import org.asteriskjava.ami.event.api.HoldEvent;
import org.asteriskjava.ami.event.api.InvalidAccountIdEvent;
import org.asteriskjava.ami.event.api.InvalidPasswordEvent;
import org.asteriskjava.ami.event.api.InvalidTransportEvent;
import org.asteriskjava.ami.event.api.JabberStatusEvent;
import org.asteriskjava.ami.event.api.LoadAverageLimitEvent;
import org.asteriskjava.ami.event.api.LoadEvent;
import org.asteriskjava.ami.event.api.LocalBridgeEvent;
import org.asteriskjava.ami.event.api.LocalOptimizationBeginEvent;
import org.asteriskjava.ami.event.api.LocalOptimizationEndEvent;
import org.asteriskjava.ami.event.api.LogChannelEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.McidEvent;
import org.asteriskjava.ami.event.api.MeetMeEndEvent;
import org.asteriskjava.ami.event.api.MeetMeJoinEvent;
import org.asteriskjava.ami.event.api.MeetMeLeaveEvent;
import org.asteriskjava.ami.event.api.MeetMeMuteEvent;
import org.asteriskjava.ami.event.api.MeetMeTalkRequestEvent;
import org.asteriskjava.ami.event.api.MeetMeTalkingEvent;
import org.asteriskjava.ami.event.api.MemoryLimitEvent;
import org.asteriskjava.ami.event.api.MessageWaitingEvent;
import org.asteriskjava.ami.event.api.MiniVoiceMailEvent;
import org.asteriskjava.ami.event.api.MixMonitorMuteEvent;
import org.asteriskjava.ami.event.api.MixMonitorStartEvent;
import org.asteriskjava.ami.event.api.MixMonitorStopEvent;
import org.asteriskjava.ami.event.api.MobileStatusEvent;
import org.asteriskjava.ami.event.api.MonitorStartEvent;
import org.asteriskjava.ami.event.api.MonitorStopEvent;
import org.asteriskjava.ami.event.api.MusicOnHoldStartEvent;
import org.asteriskjava.ami.event.api.MusicOnHoldStopEvent;
import org.asteriskjava.ami.event.api.NewAccountCodeEvent;
import org.asteriskjava.ami.event.api.NewCallerIdEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.NewConnectedLineEvent;
import org.asteriskjava.ami.event.api.NewExtenEvent;
import org.asteriskjava.ami.event.api.NewStateEvent;
import org.asteriskjava.ami.event.api.ParkedCallEvent;
import org.asteriskjava.ami.event.api.ParkedCallGiveUpEvent;
import org.asteriskjava.ami.event.api.ParkedCallSwapEvent;
import org.asteriskjava.ami.event.api.ParkedCallTimeOutEvent;
import org.asteriskjava.ami.event.api.PeerStatusEvent;
import org.asteriskjava.ami.event.api.PickupEvent;
import org.asteriskjava.ami.event.api.PjsipMaintenanceStatusEvent;
import org.asteriskjava.ami.event.api.PresenceStateChangeEvent;
import org.asteriskjava.ami.event.api.PresenceStatusEvent;
import org.asteriskjava.ami.event.api.QueueCallerAbandonEvent;
import org.asteriskjava.ami.event.api.QueueCallerJoinEvent;
import org.asteriskjava.ami.event.api.QueueCallerLeaveEvent;
import org.asteriskjava.ami.event.api.QueueMemberAddedEvent;
import org.asteriskjava.ami.event.api.QueueMemberPauseEvent;
import org.asteriskjava.ami.event.api.QueueMemberPenaltyEvent;
import org.asteriskjava.ami.event.api.QueueMemberRemovedEvent;
import org.asteriskjava.ami.event.api.QueueMemberRingInUseEvent;
import org.asteriskjava.ami.event.api.QueueMemberStatusEvent;
import org.asteriskjava.ami.event.api.ReceiveFaxEvent;
import org.asteriskjava.ami.event.api.RegistryEvent;
import org.asteriskjava.ami.event.api.ReloadEvent;
import org.asteriskjava.ami.event.api.RenameEvent;
import org.asteriskjava.ami.event.api.RequestBadFormatEvent;
import org.asteriskjava.ami.event.api.RequestNotAllowedEvent;
import org.asteriskjava.ami.event.api.RequestNotSupportedEvent;
import org.asteriskjava.ami.event.api.RtcpReceivedEvent;
import org.asteriskjava.ami.event.api.RtcpSentEvent;
import org.asteriskjava.ami.event.api.SendFaxEvent;
import org.asteriskjava.ami.event.api.SessionLimitEvent;
import org.asteriskjava.ami.event.api.SessionTimeoutEvent;
import org.asteriskjava.ami.event.api.ShutdownEvent;
import org.asteriskjava.ami.event.api.SipQualifyPeerDoneEvent;
import org.asteriskjava.ami.event.api.SoftHangupRequestEvent;
import org.asteriskjava.ami.event.api.SpanAlarmClearEvent;
import org.asteriskjava.ami.event.api.SpanAlarmEvent;
import org.asteriskjava.ami.event.api.SuccessfulAuthEvent;
import org.asteriskjava.ami.event.api.TestEvent;
import org.asteriskjava.ami.event.api.UnexpectedAddressEvent;
import org.asteriskjava.ami.event.api.UnholdEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.asteriskjava.ami.event.api.UnloadEvent;
import org.asteriskjava.ami.event.api.UnparkedCallEvent;
import org.asteriskjava.ami.event.api.UserEvent;
import org.asteriskjava.ami.event.api.VarSetEvent;
import org.asteriskjava.ami.event.api.VoicemailPasswordChangeEvent;
import org.asteriskjava.ami.event.api.WinkEvent;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static java.util.Map.entry;

/**
 * Classes of all AMI events by their name: the simple name of the class without the {@code Event} suffix
 * ({@code AgentCalledEvent} is {@code AgentCalled}), or the name in {@link AsteriskName} when it differs
 * ({@code NewChannelEvent} is {@code Newchannel}).
 * <p>
 * Asterisk names events in mixed case ({@code Newchannel}, {@code DTMFBegin}); {@link #forName(String)} matches the
 * exact name first and ignores case only when that fails.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ManagerEventTypes {
    private static final Map<String, Class<? extends ManagerEvent>> TYPES = Map.ofEntries(
            entry("AgentCalled", AgentCalledEvent.class),
            entry("AgentComplete", AgentCompleteEvent.class),
            entry("AgentConnect", AgentConnectEvent.class),
            entry("AgentDump", AgentDumpEvent.class),
            entry("AgentLogin", AgentLoginEvent.class),
            entry("AgentLogoff", AgentLogoffEvent.class),
            entry("AgentRingNoAnswer", AgentRingNoAnswerEvent.class),
            entry("Agents", AgentsEvent.class),
            entry("AgentsComplete", AgentsCompleteEvent.class),
            entry("AGIExecEnd", AgiExecEndEvent.class),
            entry("AGIExecStart", AgiExecStartEvent.class),
            entry("Alarm", AlarmEvent.class),
            entry("AlarmClear", AlarmClearEvent.class),
            entry("AOC-D", AocDEvent.class),
            entry("AOC-E", AocEEvent.class),
            entry("AOC-S", AocSEvent.class),
            entry("AorDetail", AorDetailEvent.class),
            entry("AorList", AorListEvent.class),
            entry("AorListComplete", AorListCompleteEvent.class),
            entry("AsyncAGIEnd", AsyncAgiEndEvent.class),
            entry("AsyncAGIExec", AsyncAgiExecEvent.class),
            entry("AsyncAGIStart", AsyncAgiStartEvent.class),
            entry("AttendedTransfer", AttendedTransferEvent.class),
            entry("AuthDetail", AuthDetailEvent.class),
            entry("AuthList", AuthListEvent.class),
            entry("AuthListComplete", AuthListCompleteEvent.class),
            entry("AuthMethodNotAllowed", AuthMethodNotAllowedEvent.class),
            entry("BlindTransfer", BlindTransferEvent.class),
            entry("BridgeCreate", BridgeCreateEvent.class),
            entry("BridgeDestroy", BridgeDestroyEvent.class),
            entry("BridgeEnter", BridgeEnterEvent.class),
            entry("BridgeInfoChannel", BridgeInfoChannelEvent.class),
            entry("BridgeInfoComplete", BridgeInfoCompleteEvent.class),
            entry("BridgeLeave", BridgeLeaveEvent.class),
            entry("BridgeListComplete", BridgeListCompleteEvent.class),
            entry("BridgeListItem", BridgeListItemEvent.class),
            entry("BridgeMerge", BridgeMergeEvent.class),
            entry("BridgeTechnologyListComplete", BridgeTechnologyListCompleteEvent.class),
            entry("BridgeTechnologyListItem", BridgeTechnologyListItemEvent.class),
            entry("BridgeVideoSourceUpdate", BridgeVideoSourceUpdateEvent.class),
            entry("CCAvailable", CcAvailableEvent.class),
            entry("CCCallerRecalling", CcCallerRecallingEvent.class),
            entry("CCCallerStartMonitoring", CcCallerStartMonitoringEvent.class),
            entry("CCCallerStopMonitoring", CcCallerStopMonitoringEvent.class),
            entry("CCFailure", CcFailureEvent.class),
            entry("CCMonitorFailed", CcMonitorFailedEvent.class),
            entry("CCOfferTimerStart", CcOfferTimerStartEvent.class),
            entry("CCRecallComplete", CcRecallCompleteEvent.class),
            entry("CCRequestAcknowledged", CcRequestAcknowledgedEvent.class),
            entry("CCRequested", CcRequestedEvent.class),
            entry("Cdr", CdrEvent.class),
            entry("CEL", CelEvent.class),
            entry("ChallengeResponseFailed", ChallengeResponseFailedEvent.class),
            entry("ChallengeSent", ChallengeSentEvent.class),
            entry("ChannelHungup", ChannelHungupEvent.class),
            entry("ChannelsHungupListComplete", ChannelsHungupListCompleteEvent.class),
            entry("ChannelTalkingStart", ChannelTalkingStartEvent.class),
            entry("ChannelTalkingStop", ChannelTalkingStopEvent.class),
            entry("ChanSpyStart", ChanSpyStartEvent.class),
            entry("ChanSpyStop", ChanSpyStopEvent.class),
            entry("ConfbridgeEnd", ConfbridgeEndEvent.class),
            entry("ConfbridgeJoin", ConfbridgeJoinEvent.class),
            entry("ConfbridgeLeave", ConfbridgeLeaveEvent.class),
            entry("ConfbridgeList", ConfbridgeListEvent.class),
            entry("ConfbridgeListComplete", ConfbridgeListCompleteEvent.class),
            entry("ConfbridgeListRooms", ConfbridgeListRoomsEvent.class),
            entry("ConfbridgeListRoomsComplete", ConfbridgeListRoomsCompleteEvent.class),
            entry("ConfbridgeMute", ConfbridgeMuteEvent.class),
            entry("ConfbridgeRecord", ConfbridgeRecordEvent.class),
            entry("ConfbridgeStart", ConfbridgeStartEvent.class),
            entry("ConfbridgeStopRecord", ConfbridgeStopRecordEvent.class),
            entry("ConfbridgeTalking", ConfbridgeTalkingEvent.class),
            entry("ConfbridgeUnmute", ConfbridgeUnmuteEvent.class),
            entry("ContactList", ContactListEvent.class),
            entry("ContactListComplete", ContactListCompleteEvent.class),
            entry("ContactStatus", ContactStatusEvent.class),
            entry("ContactStatusDetail", ContactStatusDetailEvent.class),
            entry("ContactStatusDetailComplete", ContactStatusDetailCompleteEvent.class),
            entry("CoreShowChannel", CoreShowChannelEvent.class),
            entry("CoreShowChannelMap", CoreShowChannelMapEvent.class),
            entry("CoreShowChannelMapComplete", CoreShowChannelMapCompleteEvent.class),
            entry("CoreShowChannelsComplete", CoreShowChannelsCompleteEvent.class),
            entry("DAHDIChannel", DahdiChannelEvent.class),
            entry("DAHDIShowChannels", DahdiShowChannelsEvent.class),
            entry("DAHDIShowChannelsComplete", DahdiShowChannelsCompleteEvent.class),
            entry("DAHDIShowStatus", DahdiShowStatusEvent.class),
            entry("DAHDIShowStatusComplete", DahdiShowStatusCompleteEvent.class),
            entry("DBGetComplete", DbGetCompleteEvent.class),
            entry("DBGetResponse", DbGetResponseEvent.class),
            entry("DBGetTreeComplete", DbGetTreeCompleteEvent.class),
            entry("DBGetTreeResponse", DbGetTreeResponseEvent.class),
            entry("DeadlockStart", DeadlockStartEvent.class),
            entry("DeviceEntry", DeviceEntryEvent.class),
            entry("DevicelistComplete", DeviceListCompleteEvent.class),
            entry("DeviceStateChange", DeviceStateChangeEvent.class),
            entry("DeviceStateListComplete", DeviceStateListCompleteEvent.class),
            entry("DialBegin", DialBeginEvent.class),
            entry("DialEnd", DialEndEvent.class),
            entry("DialState", DialStateEvent.class),
            entry("DNDState", DndStateEvent.class),
            entry("DTMFBegin", DtmfBeginEvent.class),
            entry("DTMFEnd", DtmfEndEvent.class),
            entry("EndpointDetail", EndpointDetailEvent.class),
            entry("EndpointDetailComplete", EndpointDetailCompleteEvent.class),
            entry("EndpointList", EndpointListEvent.class),
            entry("EndpointListComplete", EndpointListCompleteEvent.class),
            entry("ExtensionStateListComplete", ExtensionStateListCompleteEvent.class),
            entry("ExtensionStatus", ExtensionStatusEvent.class),
            entry("FailedACL", FailedAclEvent.class),
            entry("FAXSession", FaxSessionEvent.class),
            entry("FAXSessionsComplete", FaxSessionsCompleteEvent.class),
            entry("FAXSessionsEntry", FaxSessionsEntryEvent.class),
            entry("FAXStats", FaxStatsEvent.class),
            entry("FAXStatus", FaxStatusEvent.class),
            entry("Flash", FlashEvent.class),
            entry("FullyBooted", FullyBootedEvent.class),
            entry("Hangup", HangupEvent.class),
            entry("HangupHandlerPop", HangupHandlerPopEvent.class),
            entry("HangupHandlerPush", HangupHandlerPushEvent.class),
            entry("HangupHandlerRun", HangupHandlerRunEvent.class),
            entry("HangupRequest", HangupRequestEvent.class),
            entry("Hold", HoldEvent.class),
            entry("IdentifyDetail", IdentifyDetailEvent.class),
            entry("InboundRegistrationDetail", InboundRegistrationDetailEvent.class),
            entry("InboundRegistrationDetailComplete", InboundRegistrationDetailCompleteEvent.class),
            entry("InboundSubscriptionDetail", InboundSubscriptionDetailEvent.class),
            entry("InboundSubscriptionDetailComplete", InboundSubscriptionDetailCompleteEvent.class),
            entry("InvalidAccountID", InvalidAccountIdEvent.class),
            entry("InvalidPassword", InvalidPasswordEvent.class),
            entry("InvalidTransport", InvalidTransportEvent.class),
            entry("JabberStatus", JabberStatusEvent.class),
            entry("LineEntry", LineEntryEvent.class),
            entry("LinelistComplete", LineListCompleteEvent.class),
            entry("ListDialplan", ListDialplanEvent.class),
            entry("Load", LoadEvent.class),
            entry("LoadAverageLimit", LoadAverageLimitEvent.class),
            entry("LocalBridge", LocalBridgeEvent.class),
            entry("LocalOptimizationBegin", LocalOptimizationBeginEvent.class),
            entry("LocalOptimizationEnd", LocalOptimizationEndEvent.class),
            entry("LogChannel", LogChannelEvent.class),
            entry("MCID", McidEvent.class),
            entry("MeetmeEnd", MeetMeEndEvent.class),
            entry("MeetmeJoin", MeetMeJoinEvent.class),
            entry("MeetmeLeave", MeetMeLeaveEvent.class),
            entry("MeetmeList", MeetMeListEvent.class),
            entry("MeetmeListComplete", MeetMeListCompleteEvent.class),
            entry("MeetmeListRooms", MeetMeListRoomsEvent.class),
            entry("MeetmeListRoomsComplete", MeetMeListRoomsCompleteEvent.class),
            entry("MeetmeMute", MeetMeMuteEvent.class),
            entry("MeetmeTalking", MeetMeTalkingEvent.class),
            entry("MeetmeTalkRequest", MeetMeTalkRequestEvent.class),
            entry("MemoryLimit", MemoryLimitEvent.class),
            entry("MessageWaiting", MessageWaitingEvent.class),
            entry("MiniVoiceMail", MiniVoiceMailEvent.class),
            entry("MixMonitorMute", MixMonitorMuteEvent.class),
            entry("MixMonitorStart", MixMonitorStartEvent.class),
            entry("MixMonitorStop", MixMonitorStopEvent.class),
            entry("MobileStatus", MobileStatusEvent.class),
            entry("MonitorStart", MonitorStartEvent.class),
            entry("MonitorStop", MonitorStopEvent.class),
            entry("MusicOnHoldStart", MusicOnHoldStartEvent.class),
            entry("MusicOnHoldStop", MusicOnHoldStopEvent.class),
            entry("MWIGet", MwiGetEvent.class),
            entry("MWIGetComplete", MwiGetCompleteEvent.class),
            entry("NewAccountCode", NewAccountCodeEvent.class),
            entry("NewCallerid", NewCallerIdEvent.class),
            entry("Newchannel", NewChannelEvent.class),
            entry("NewConnectedLine", NewConnectedLineEvent.class),
            entry("Newexten", NewExtenEvent.class),
            entry("Newstate", NewStateEvent.class),
            entry("OriginateResponse", OriginateResponseEvent.class),
            entry("OutboundRegistrationDetail", OutboundRegistrationDetailEvent.class),
            entry("OutboundRegistrationDetailComplete", OutboundRegistrationDetailCompleteEvent.class),
            entry("OutboundSubscriptionDetail", OutboundSubscriptionDetailEvent.class),
            entry("OutboundSubscriptionDetailComplete", OutboundSubscriptionDetailCompleteEvent.class),
            entry("ParkedCall", ParkedCallEvent.class),
            entry("ParkedCallGiveUp", ParkedCallGiveUpEvent.class),
            entry("ParkedCallsComplete", ParkedCallsCompleteEvent.class),
            entry("ParkedCallSwap", ParkedCallSwapEvent.class),
            entry("ParkedCallTimeOut", ParkedCallTimeOutEvent.class),
            entry("Parkinglot", ParkingLotEvent.class),
            entry("ParkinglotsComplete", ParkingLotsCompleteEvent.class),
            entry("PeerEntry", PeerEntryEvent.class),
            entry("PeerlistComplete", PeerListCompleteEvent.class),
            entry("PeerStatus", PeerStatusEvent.class),
            entry("Pickup", PickupEvent.class),
            entry("PJSIPMaintenanceStatus", PjsipMaintenanceStatusEvent.class),
            entry("PJSIPMaintenanceStatusComplete", PjsipMaintenanceStatusCompleteEvent.class),
            entry("PresenceStateChange", PresenceStateChangeEvent.class),
            entry("PresenceStateListComplete", PresenceStateListCompleteEvent.class),
            entry("PresenceStatus", PresenceStatusEvent.class),
            entry("PRIShowSpans", PriShowSpansEvent.class),
            entry("PRIShowSpansComplete", PriShowSpansCompleteEvent.class),
            entry("QueueCallerAbandon", QueueCallerAbandonEvent.class),
            entry("QueueCallerJoin", QueueCallerJoinEvent.class),
            entry("QueueCallerLeave", QueueCallerLeaveEvent.class),
            entry("QueueEntry", QueueEntryEvent.class),
            entry("QueueMember", QueueMemberEvent.class),
            entry("QueueMemberAdded", QueueMemberAddedEvent.class),
            entry("QueueMemberPause", QueueMemberPauseEvent.class),
            entry("QueueMemberPenalty", QueueMemberPenaltyEvent.class),
            entry("QueueMemberRemoved", QueueMemberRemovedEvent.class),
            entry("QueueMemberRinginuse", QueueMemberRingInUseEvent.class),
            entry("QueueMemberStatus", QueueMemberStatusEvent.class),
            entry("QueueParams", QueueParamsEvent.class),
            entry("QueueStatusComplete", QueueStatusCompleteEvent.class),
            entry("QueueSummary", QueueSummaryEvent.class),
            entry("QueueSummaryComplete", QueueSummaryCompleteEvent.class),
            entry("ReceiveFAX", ReceiveFaxEvent.class),
            entry("RegistrationsComplete", RegistrationsCompleteEvent.class),
            entry("Registry", RegistryEvent.class),
            entry("RegistryEntry", RegistryEntryEvent.class),
            entry("Reload", ReloadEvent.class),
            entry("Rename", RenameEvent.class),
            entry("RequestBadFormat", RequestBadFormatEvent.class),
            entry("RequestNotAllowed", RequestNotAllowedEvent.class),
            entry("RequestNotSupported", RequestNotSupportedEvent.class),
            entry("ResourceListDetail", ResourceListDetailEvent.class),
            entry("ResourceListDetailComplete", ResourceListDetailCompleteEvent.class),
            entry("RTCPReceived", RtcpReceivedEvent.class),
            entry("RTCPSent", RtcpSentEvent.class),
            entry("SendFAX", SendFaxEvent.class),
            entry("SessionLimit", SessionLimitEvent.class),
            entry("SessionTimeout", SessionTimeoutEvent.class),
            entry("ShowDialPlanComplete", ShowDialPlanCompleteEvent.class),
            entry("Shutdown", ShutdownEvent.class),
            entry("SIPpeerstatusComplete", SipPeerStatusCompleteEvent.class),
            entry("SIPQualifyPeerDone", SipQualifyPeerDoneEvent.class),
            entry("SoftHangupRequest", SoftHangupRequestEvent.class),
            entry("SpanAlarm", SpanAlarmEvent.class),
            entry("SpanAlarmClear", SpanAlarmClearEvent.class),
            entry("Status", StatusEvent.class),
            entry("StatusComplete", StatusCompleteEvent.class),
            entry("SuccessfulAuth", SuccessfulAuthEvent.class),
            entry("TestEvent", TestEvent.class),
            entry("TransportDetail", TransportDetailEvent.class),
            entry("UnexpectedAddress", UnexpectedAddressEvent.class),
            entry("Unhold", UnholdEvent.class),
            entry("Unload", UnloadEvent.class),
            entry("UnParkedCall", UnparkedCallEvent.class),
            entry("UserEvent", UserEvent.class),
            entry("VarSet", VarSetEvent.class),
            entry("VoicemailBoxDetail", VoicemailBoxDetailEvent.class),
            entry("VoicemailBoxDetailComplete", VoicemailBoxDetailCompleteEvent.class),
            entry("VoicemailPasswordChange", VoicemailPasswordChangeEvent.class),
            entry("VoicemailUserDetail", VoicemailUserDetailEvent.class),
            entry("VoicemailUserDetailComplete", VoicemailUserDetailCompleteEvent.class),
            entry("VoicemailUserEntry", VoicemailUserEntryEvent.class),
            entry("VoicemailUserEntryComplete", VoicemailUserEntryCompleteEvent.class),
            entry("WaitEventComplete", WaitEventCompleteEvent.class),
            entry("Wink", WinkEvent.class)
    );

    private static final Map<String, Class<? extends ManagerEvent>> TYPES_IGNORING_CASE = ignoringCase();
    private static final Map<Class<? extends ManagerEvent>, String> NAMES = names();

    private ManagerEventTypes() {
    }

    /**
     * The class of the event with the given name, {@link UnknownEvent} for a name without a class.
     */
    public static Class<? extends ManagerEvent> forName(@Nullable String eventName) {
        if (eventName == null) {
            return UnknownEvent.class;
        }
        Class<? extends ManagerEvent> type = TYPES.get(eventName);
        if (type == null) {
            type = TYPES_IGNORING_CASE.get(eventName.toLowerCase(Locale.ROOT));
        }
        return type == null ? UnknownEvent.class : type;
    }

    /**
     * The event name of the given class, {@code null} for a class that is not an AMI event of this library.
     */
    public static @Nullable String nameOf(Class<? extends ManagerEvent> type) {
        return NAMES.get(type);
    }

    /**
     * All event names with their classes.
     */
    public static Map<String, Class<? extends ManagerEvent>> all() {
        return TYPES;
    }

    private static Map<String, Class<? extends ManagerEvent>> ignoringCase() {
        Map<String, Class<? extends ManagerEvent>> types = new HashMap<>();
        TYPES.forEach((name, type) -> types.put(name.toLowerCase(Locale.ROOT), type));
        return Map.copyOf(types);
    }

    private static Map<Class<? extends ManagerEvent>, String> names() {
        Map<Class<? extends ManagerEvent>, String> names = new HashMap<>();
        TYPES.forEach((name, type) -> names.put(type, name));
        return Map.copyOf(names);
    }
}
