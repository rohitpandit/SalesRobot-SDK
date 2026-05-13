// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CampaignDto
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val acceptedConnectionLevels: JsonField<String>,
    private val aiFilterEnabled: JsonField<Boolean>,
    private val aiFilterId: JsonField<Long>,
    private val aiFilterName: JsonField<String>,
    private val aiInboxManagerSopMode: JsonField<AiInboxManagerSopMode>,
    private val aiReplySopUuid: JsonField<String>,
    private val aiUnsureNotificationEmail: JsonField<String>,
    private val blackListedCount: JsonField<Int>,
    private val calendlyMeetingBookingEnabled: JsonField<Boolean>,
    private val calendlyMeetingsBookedCount: JsonField<Int>,
    private val calendlyProposalsSentCount: JsonField<Int>,
    private val campaignFamily: JsonField<CampaignFamily>,
    private val campaignProgress: JsonField<Int>,
    private val campaignStatus: JsonField<CampaignStatus>,
    private val campaignType: JsonField<CampaignType>,
    private val canBeStarted: JsonField<Boolean>,
    private val collectContactInfo: JsonField<Boolean>,
    private val connectionFailedCount: JsonField<Int>,
    private val connectionRequestAcceptedCount: JsonField<Int>,
    private val connectionRequestSentCount: JsonField<Int>,
    private val continueStartedCampaign: JsonField<Boolean>,
    private val dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>,
    private val duplicateProspectsSkipped: JsonField<Int>,
    private val emailFollowUpsCount: JsonField<Int>,
    private val emailRepliedCount: JsonField<Int>,
    private val endorseCount: JsonField<Int>,
    private val enrichData: JsonField<Boolean>,
    private val eventMessageSentCount: JsonField<Int>,
    private val eventMessagingEnabled: JsonField<Boolean>,
    private val failureCount: JsonField<Int>,
    private val fetchAllAtOnce: JsonField<Boolean>,
    private val fetchFinished: JsonField<Boolean>,
    private val firstEmailSentCount: JsonField<Int>,
    private val followCount: JsonField<Int>,
    private val followUpSentCount: JsonField<Int>,
    private val followUpsFailedCount: JsonField<Int>,
    private val groupMessageAcceptedCount: JsonField<Int>,
    private val groupMessageSentCount: JsonField<Int>,
    private val groupMessagingEnabled: JsonField<Boolean>,
    private val importFailed: JsonField<Boolean>,
    private val importFailureReason: JsonField<String>,
    private val inMailCampaign: JsonField<Boolean>,
    private val inMailMessageCount: JsonField<Int>,
    private val inviteToEventCount: JsonField<Int>,
    private val isArchived: JsonField<Boolean>,
    private val likeCommentCount: JsonField<Int>,
    private val name: JsonField<String>,
    private val openInmailDiscover: JsonField<Boolean>,
    private val originalUrl: JsonField<String>,
    private val pauseReason: JsonField<String>,
    private val premiumOnly: JsonField<Boolean>,
    private val prospectExecuted: JsonField<Int>,
    private val prospectsAdded: JsonField<Int>,
    private val prospectScrappedCount: JsonField<Int>,
    private val prospectsSkippedDueToConnectionLevel: JsonField<Int>,
    private val prospectsSkippedDueToPremiumFilter: JsonField<Int>,
    private val repliedCount: JsonField<Int>,
    private val scheduledPauseDate: JsonField<OffsetDateTime>,
    private val source: JsonField<Source>,
    private val startedTime: JsonField<OffsetDateTime>,
    private val stopWhenUnsure: JsonField<Boolean>,
    private val totalProspectCount: JsonField<Int>,
    private val uuid: JsonField<String>,
    private val videoMessageSentCount: JsonField<Int>,
    private val viewedCount: JsonField<Int>,
    private val voiceMessageSentCount: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("acceptedConnectionLevels")
        @ExcludeMissing
        acceptedConnectionLevels: JsonField<String> = JsonMissing.of(),
        @JsonProperty("aiFilterEnabled")
        @ExcludeMissing
        aiFilterEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("aiFilterId") @ExcludeMissing aiFilterId: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("aiFilterName")
        @ExcludeMissing
        aiFilterName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("aiInboxManagerSopMode")
        @ExcludeMissing
        aiInboxManagerSopMode: JsonField<AiInboxManagerSopMode> = JsonMissing.of(),
        @JsonProperty("aiReplySopUuid")
        @ExcludeMissing
        aiReplySopUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("aiUnsureNotificationEmail")
        @ExcludeMissing
        aiUnsureNotificationEmail: JsonField<String> = JsonMissing.of(),
        @JsonProperty("blackListedCount")
        @ExcludeMissing
        blackListedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("calendlyMeetingBookingEnabled")
        @ExcludeMissing
        calendlyMeetingBookingEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("calendlyMeetingsBookedCount")
        @ExcludeMissing
        calendlyMeetingsBookedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("calendlyProposalsSentCount")
        @ExcludeMissing
        calendlyProposalsSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("campaignFamily")
        @ExcludeMissing
        campaignFamily: JsonField<CampaignFamily> = JsonMissing.of(),
        @JsonProperty("campaignProgress")
        @ExcludeMissing
        campaignProgress: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("campaignStatus")
        @ExcludeMissing
        campaignStatus: JsonField<CampaignStatus> = JsonMissing.of(),
        @JsonProperty("campaignType")
        @ExcludeMissing
        campaignType: JsonField<CampaignType> = JsonMissing.of(),
        @JsonProperty("canBeStarted")
        @ExcludeMissing
        canBeStarted: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("collectContactInfo")
        @ExcludeMissing
        collectContactInfo: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("connectionFailedCount")
        @ExcludeMissing
        connectionFailedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("connectionRequestAcceptedCount")
        @ExcludeMissing
        connectionRequestAcceptedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("connectionRequestSentCount")
        @ExcludeMissing
        connectionRequestSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("continueStartedCampaign")
        @ExcludeMissing
        continueStartedCampaign: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
        @ExcludeMissing
        dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("duplicateProspectsSkipped")
        @ExcludeMissing
        duplicateProspectsSkipped: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("emailFollowUpsCount")
        @ExcludeMissing
        emailFollowUpsCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("emailRepliedCount")
        @ExcludeMissing
        emailRepliedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("endorseCount")
        @ExcludeMissing
        endorseCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("enrichData")
        @ExcludeMissing
        enrichData: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("eventMessageSentCount")
        @ExcludeMissing
        eventMessageSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("eventMessagingEnabled")
        @ExcludeMissing
        eventMessagingEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("failureCount")
        @ExcludeMissing
        failureCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("fetchAllAtOnce")
        @ExcludeMissing
        fetchAllAtOnce: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("fetchFinished")
        @ExcludeMissing
        fetchFinished: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("firstEmailSentCount")
        @ExcludeMissing
        firstEmailSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("followCount") @ExcludeMissing followCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("followUpSentCount")
        @ExcludeMissing
        followUpSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("followUpsFailedCount")
        @ExcludeMissing
        followUpsFailedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("groupMessageAcceptedCount")
        @ExcludeMissing
        groupMessageAcceptedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("groupMessageSentCount")
        @ExcludeMissing
        groupMessageSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("groupMessagingEnabled")
        @ExcludeMissing
        groupMessagingEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("importFailed")
        @ExcludeMissing
        importFailed: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("importFailureReason")
        @ExcludeMissing
        importFailureReason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("inMailCampaign")
        @ExcludeMissing
        inMailCampaign: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inMailMessageCount")
        @ExcludeMissing
        inMailMessageCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("inviteToEventCount")
        @ExcludeMissing
        inviteToEventCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("isArchived")
        @ExcludeMissing
        isArchived: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("likeCommentCount")
        @ExcludeMissing
        likeCommentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("openInmailDiscover")
        @ExcludeMissing
        openInmailDiscover: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("originalUrl")
        @ExcludeMissing
        originalUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("pauseReason")
        @ExcludeMissing
        pauseReason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("premiumOnly")
        @ExcludeMissing
        premiumOnly: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("prospectExecuted")
        @ExcludeMissing
        prospectExecuted: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("prospectsAdded")
        @ExcludeMissing
        prospectsAdded: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("prospectScrappedCount")
        @ExcludeMissing
        prospectScrappedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("prospectsSkippedDueToConnectionLevel")
        @ExcludeMissing
        prospectsSkippedDueToConnectionLevel: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("prospectsSkippedDueToPremiumFilter")
        @ExcludeMissing
        prospectsSkippedDueToPremiumFilter: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("repliedCount")
        @ExcludeMissing
        repliedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("scheduledPauseDate")
        @ExcludeMissing
        scheduledPauseDate: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("source") @ExcludeMissing source: JsonField<Source> = JsonMissing.of(),
        @JsonProperty("startedTime")
        @ExcludeMissing
        startedTime: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("stopWhenUnsure")
        @ExcludeMissing
        stopWhenUnsure: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("totalProspectCount")
        @ExcludeMissing
        totalProspectCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("uuid") @ExcludeMissing uuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("videoMessageSentCount")
        @ExcludeMissing
        videoMessageSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("viewedCount") @ExcludeMissing viewedCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("voiceMessageSentCount")
        @ExcludeMissing
        voiceMessageSentCount: JsonField<Int> = JsonMissing.of(),
    ) : this(
        acceptedConnectionLevels,
        aiFilterEnabled,
        aiFilterId,
        aiFilterName,
        aiInboxManagerSopMode,
        aiReplySopUuid,
        aiUnsureNotificationEmail,
        blackListedCount,
        calendlyMeetingBookingEnabled,
        calendlyMeetingsBookedCount,
        calendlyProposalsSentCount,
        campaignFamily,
        campaignProgress,
        campaignStatus,
        campaignType,
        canBeStarted,
        collectContactInfo,
        connectionFailedCount,
        connectionRequestAcceptedCount,
        connectionRequestSentCount,
        continueStartedCampaign,
        dontAddIfInAnotherLinkedinAccountForMyUser,
        duplicateProspectsSkipped,
        emailFollowUpsCount,
        emailRepliedCount,
        endorseCount,
        enrichData,
        eventMessageSentCount,
        eventMessagingEnabled,
        failureCount,
        fetchAllAtOnce,
        fetchFinished,
        firstEmailSentCount,
        followCount,
        followUpSentCount,
        followUpsFailedCount,
        groupMessageAcceptedCount,
        groupMessageSentCount,
        groupMessagingEnabled,
        importFailed,
        importFailureReason,
        inMailCampaign,
        inMailMessageCount,
        inviteToEventCount,
        isArchived,
        likeCommentCount,
        name,
        openInmailDiscover,
        originalUrl,
        pauseReason,
        premiumOnly,
        prospectExecuted,
        prospectsAdded,
        prospectScrappedCount,
        prospectsSkippedDueToConnectionLevel,
        prospectsSkippedDueToPremiumFilter,
        repliedCount,
        scheduledPauseDate,
        source,
        startedTime,
        stopWhenUnsure,
        totalProspectCount,
        uuid,
        videoMessageSentCount,
        viewedCount,
        voiceMessageSentCount,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun acceptedConnectionLevels(): Optional<String> =
        acceptedConnectionLevels.getOptional("acceptedConnectionLevels")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun aiFilterEnabled(): Optional<Boolean> = aiFilterEnabled.getOptional("aiFilterEnabled")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun aiFilterId(): Optional<Long> = aiFilterId.getOptional("aiFilterId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun aiFilterName(): Optional<String> = aiFilterName.getOptional("aiFilterName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun aiInboxManagerSopMode(): Optional<AiInboxManagerSopMode> =
        aiInboxManagerSopMode.getOptional("aiInboxManagerSopMode")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun aiReplySopUuid(): Optional<String> = aiReplySopUuid.getOptional("aiReplySopUuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun aiUnsureNotificationEmail(): Optional<String> =
        aiUnsureNotificationEmail.getOptional("aiUnsureNotificationEmail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun blackListedCount(): Optional<Int> = blackListedCount.getOptional("blackListedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun calendlyMeetingBookingEnabled(): Optional<Boolean> =
        calendlyMeetingBookingEnabled.getOptional("calendlyMeetingBookingEnabled")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun calendlyMeetingsBookedCount(): Optional<Int> =
        calendlyMeetingsBookedCount.getOptional("calendlyMeetingsBookedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun calendlyProposalsSentCount(): Optional<Int> =
        calendlyProposalsSentCount.getOptional("calendlyProposalsSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignFamily(): Optional<CampaignFamily> = campaignFamily.getOptional("campaignFamily")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignProgress(): Optional<Int> = campaignProgress.getOptional("campaignProgress")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignStatus(): Optional<CampaignStatus> = campaignStatus.getOptional("campaignStatus")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignType(): Optional<CampaignType> = campaignType.getOptional("campaignType")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun canBeStarted(): Optional<Boolean> = canBeStarted.getOptional("canBeStarted")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun collectContactInfo(): Optional<Boolean> =
        collectContactInfo.getOptional("collectContactInfo")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun connectionFailedCount(): Optional<Int> =
        connectionFailedCount.getOptional("connectionFailedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun connectionRequestAcceptedCount(): Optional<Int> =
        connectionRequestAcceptedCount.getOptional("connectionRequestAcceptedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun connectionRequestSentCount(): Optional<Int> =
        connectionRequestSentCount.getOptional("connectionRequestSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun continueStartedCampaign(): Optional<Boolean> =
        continueStartedCampaign.getOptional("continueStartedCampaign")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dontAddIfInAnotherLinkedinAccountForMyUser(): Optional<Boolean> =
        dontAddIfInAnotherLinkedinAccountForMyUser.getOptional(
            "dontAddIfInAnotherLinkedinAccountForMyUser"
        )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun duplicateProspectsSkipped(): Optional<Int> =
        duplicateProspectsSkipped.getOptional("duplicateProspectsSkipped")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailFollowUpsCount(): Optional<Int> =
        emailFollowUpsCount.getOptional("emailFollowUpsCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailRepliedCount(): Optional<Int> = emailRepliedCount.getOptional("emailRepliedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun endorseCount(): Optional<Int> = endorseCount.getOptional("endorseCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun enrichData(): Optional<Boolean> = enrichData.getOptional("enrichData")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun eventMessageSentCount(): Optional<Int> =
        eventMessageSentCount.getOptional("eventMessageSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun eventMessagingEnabled(): Optional<Boolean> =
        eventMessagingEnabled.getOptional("eventMessagingEnabled")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun failureCount(): Optional<Int> = failureCount.getOptional("failureCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fetchAllAtOnce(): Optional<Boolean> = fetchAllAtOnce.getOptional("fetchAllAtOnce")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fetchFinished(): Optional<Boolean> = fetchFinished.getOptional("fetchFinished")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun firstEmailSentCount(): Optional<Int> =
        firstEmailSentCount.getOptional("firstEmailSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun followCount(): Optional<Int> = followCount.getOptional("followCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun followUpSentCount(): Optional<Int> = followUpSentCount.getOptional("followUpSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun followUpsFailedCount(): Optional<Int> =
        followUpsFailedCount.getOptional("followUpsFailedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun groupMessageAcceptedCount(): Optional<Int> =
        groupMessageAcceptedCount.getOptional("groupMessageAcceptedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun groupMessageSentCount(): Optional<Int> =
        groupMessageSentCount.getOptional("groupMessageSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun groupMessagingEnabled(): Optional<Boolean> =
        groupMessagingEnabled.getOptional("groupMessagingEnabled")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun importFailed(): Optional<Boolean> = importFailed.getOptional("importFailed")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun importFailureReason(): Optional<String> =
        importFailureReason.getOptional("importFailureReason")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun inMailCampaign(): Optional<Boolean> = inMailCampaign.getOptional("inMailCampaign")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun inMailMessageCount(): Optional<Int> = inMailMessageCount.getOptional("inMailMessageCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun inviteToEventCount(): Optional<Int> = inviteToEventCount.getOptional("inviteToEventCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isArchived(): Optional<Boolean> = isArchived.getOptional("isArchived")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun likeCommentCount(): Optional<Int> = likeCommentCount.getOptional("likeCommentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun openInmailDiscover(): Optional<Boolean> =
        openInmailDiscover.getOptional("openInmailDiscover")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun originalUrl(): Optional<String> = originalUrl.getOptional("originalUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun pauseReason(): Optional<String> = pauseReason.getOptional("pauseReason")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun premiumOnly(): Optional<Boolean> = premiumOnly.getOptional("premiumOnly")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectExecuted(): Optional<Int> = prospectExecuted.getOptional("prospectExecuted")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectsAdded(): Optional<Int> = prospectsAdded.getOptional("prospectsAdded")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectScrappedCount(): Optional<Int> =
        prospectScrappedCount.getOptional("prospectScrappedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectsSkippedDueToConnectionLevel(): Optional<Int> =
        prospectsSkippedDueToConnectionLevel.getOptional("prospectsSkippedDueToConnectionLevel")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectsSkippedDueToPremiumFilter(): Optional<Int> =
        prospectsSkippedDueToPremiumFilter.getOptional("prospectsSkippedDueToPremiumFilter")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun repliedCount(): Optional<Int> = repliedCount.getOptional("repliedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun scheduledPauseDate(): Optional<OffsetDateTime> =
        scheduledPauseDate.getOptional("scheduledPauseDate")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun source(): Optional<Source> = source.getOptional("source")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun startedTime(): Optional<OffsetDateTime> = startedTime.getOptional("startedTime")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun stopWhenUnsure(): Optional<Boolean> = stopWhenUnsure.getOptional("stopWhenUnsure")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun totalProspectCount(): Optional<Int> = totalProspectCount.getOptional("totalProspectCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun uuid(): Optional<String> = uuid.getOptional("uuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun videoMessageSentCount(): Optional<Int> =
        videoMessageSentCount.getOptional("videoMessageSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun viewedCount(): Optional<Int> = viewedCount.getOptional("viewedCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun voiceMessageSentCount(): Optional<Int> =
        voiceMessageSentCount.getOptional("voiceMessageSentCount")

    /**
     * Returns the raw JSON value of [acceptedConnectionLevels].
     *
     * Unlike [acceptedConnectionLevels], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("acceptedConnectionLevels")
    @ExcludeMissing
    fun _acceptedConnectionLevels(): JsonField<String> = acceptedConnectionLevels

    /**
     * Returns the raw JSON value of [aiFilterEnabled].
     *
     * Unlike [aiFilterEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("aiFilterEnabled")
    @ExcludeMissing
    fun _aiFilterEnabled(): JsonField<Boolean> = aiFilterEnabled

    /**
     * Returns the raw JSON value of [aiFilterId].
     *
     * Unlike [aiFilterId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("aiFilterId") @ExcludeMissing fun _aiFilterId(): JsonField<Long> = aiFilterId

    /**
     * Returns the raw JSON value of [aiFilterName].
     *
     * Unlike [aiFilterName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("aiFilterName")
    @ExcludeMissing
    fun _aiFilterName(): JsonField<String> = aiFilterName

    /**
     * Returns the raw JSON value of [aiInboxManagerSopMode].
     *
     * Unlike [aiInboxManagerSopMode], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("aiInboxManagerSopMode")
    @ExcludeMissing
    fun _aiInboxManagerSopMode(): JsonField<AiInboxManagerSopMode> = aiInboxManagerSopMode

    /**
     * Returns the raw JSON value of [aiReplySopUuid].
     *
     * Unlike [aiReplySopUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("aiReplySopUuid")
    @ExcludeMissing
    fun _aiReplySopUuid(): JsonField<String> = aiReplySopUuid

    /**
     * Returns the raw JSON value of [aiUnsureNotificationEmail].
     *
     * Unlike [aiUnsureNotificationEmail], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("aiUnsureNotificationEmail")
    @ExcludeMissing
    fun _aiUnsureNotificationEmail(): JsonField<String> = aiUnsureNotificationEmail

    /**
     * Returns the raw JSON value of [blackListedCount].
     *
     * Unlike [blackListedCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("blackListedCount")
    @ExcludeMissing
    fun _blackListedCount(): JsonField<Int> = blackListedCount

    /**
     * Returns the raw JSON value of [calendlyMeetingBookingEnabled].
     *
     * Unlike [calendlyMeetingBookingEnabled], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("calendlyMeetingBookingEnabled")
    @ExcludeMissing
    fun _calendlyMeetingBookingEnabled(): JsonField<Boolean> = calendlyMeetingBookingEnabled

    /**
     * Returns the raw JSON value of [calendlyMeetingsBookedCount].
     *
     * Unlike [calendlyMeetingsBookedCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("calendlyMeetingsBookedCount")
    @ExcludeMissing
    fun _calendlyMeetingsBookedCount(): JsonField<Int> = calendlyMeetingsBookedCount

    /**
     * Returns the raw JSON value of [calendlyProposalsSentCount].
     *
     * Unlike [calendlyProposalsSentCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("calendlyProposalsSentCount")
    @ExcludeMissing
    fun _calendlyProposalsSentCount(): JsonField<Int> = calendlyProposalsSentCount

    /**
     * Returns the raw JSON value of [campaignFamily].
     *
     * Unlike [campaignFamily], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("campaignFamily")
    @ExcludeMissing
    fun _campaignFamily(): JsonField<CampaignFamily> = campaignFamily

    /**
     * Returns the raw JSON value of [campaignProgress].
     *
     * Unlike [campaignProgress], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("campaignProgress")
    @ExcludeMissing
    fun _campaignProgress(): JsonField<Int> = campaignProgress

    /**
     * Returns the raw JSON value of [campaignStatus].
     *
     * Unlike [campaignStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("campaignStatus")
    @ExcludeMissing
    fun _campaignStatus(): JsonField<CampaignStatus> = campaignStatus

    /**
     * Returns the raw JSON value of [campaignType].
     *
     * Unlike [campaignType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("campaignType")
    @ExcludeMissing
    fun _campaignType(): JsonField<CampaignType> = campaignType

    /**
     * Returns the raw JSON value of [canBeStarted].
     *
     * Unlike [canBeStarted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("canBeStarted")
    @ExcludeMissing
    fun _canBeStarted(): JsonField<Boolean> = canBeStarted

    /**
     * Returns the raw JSON value of [collectContactInfo].
     *
     * Unlike [collectContactInfo], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("collectContactInfo")
    @ExcludeMissing
    fun _collectContactInfo(): JsonField<Boolean> = collectContactInfo

    /**
     * Returns the raw JSON value of [connectionFailedCount].
     *
     * Unlike [connectionFailedCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("connectionFailedCount")
    @ExcludeMissing
    fun _connectionFailedCount(): JsonField<Int> = connectionFailedCount

    /**
     * Returns the raw JSON value of [connectionRequestAcceptedCount].
     *
     * Unlike [connectionRequestAcceptedCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("connectionRequestAcceptedCount")
    @ExcludeMissing
    fun _connectionRequestAcceptedCount(): JsonField<Int> = connectionRequestAcceptedCount

    /**
     * Returns the raw JSON value of [connectionRequestSentCount].
     *
     * Unlike [connectionRequestSentCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("connectionRequestSentCount")
    @ExcludeMissing
    fun _connectionRequestSentCount(): JsonField<Int> = connectionRequestSentCount

    /**
     * Returns the raw JSON value of [continueStartedCampaign].
     *
     * Unlike [continueStartedCampaign], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("continueStartedCampaign")
    @ExcludeMissing
    fun _continueStartedCampaign(): JsonField<Boolean> = continueStartedCampaign

    /**
     * Returns the raw JSON value of [dontAddIfInAnotherLinkedinAccountForMyUser].
     *
     * Unlike [dontAddIfInAnotherLinkedinAccountForMyUser], this method doesn't throw if the JSON
     * field has an unexpected type.
     */
    @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
    @ExcludeMissing
    fun _dontAddIfInAnotherLinkedinAccountForMyUser(): JsonField<Boolean> =
        dontAddIfInAnotherLinkedinAccountForMyUser

    /**
     * Returns the raw JSON value of [duplicateProspectsSkipped].
     *
     * Unlike [duplicateProspectsSkipped], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("duplicateProspectsSkipped")
    @ExcludeMissing
    fun _duplicateProspectsSkipped(): JsonField<Int> = duplicateProspectsSkipped

    /**
     * Returns the raw JSON value of [emailFollowUpsCount].
     *
     * Unlike [emailFollowUpsCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emailFollowUpsCount")
    @ExcludeMissing
    fun _emailFollowUpsCount(): JsonField<Int> = emailFollowUpsCount

    /**
     * Returns the raw JSON value of [emailRepliedCount].
     *
     * Unlike [emailRepliedCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emailRepliedCount")
    @ExcludeMissing
    fun _emailRepliedCount(): JsonField<Int> = emailRepliedCount

    /**
     * Returns the raw JSON value of [endorseCount].
     *
     * Unlike [endorseCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("endorseCount") @ExcludeMissing fun _endorseCount(): JsonField<Int> = endorseCount

    /**
     * Returns the raw JSON value of [enrichData].
     *
     * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enrichData") @ExcludeMissing fun _enrichData(): JsonField<Boolean> = enrichData

    /**
     * Returns the raw JSON value of [eventMessageSentCount].
     *
     * Unlike [eventMessageSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("eventMessageSentCount")
    @ExcludeMissing
    fun _eventMessageSentCount(): JsonField<Int> = eventMessageSentCount

    /**
     * Returns the raw JSON value of [eventMessagingEnabled].
     *
     * Unlike [eventMessagingEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("eventMessagingEnabled")
    @ExcludeMissing
    fun _eventMessagingEnabled(): JsonField<Boolean> = eventMessagingEnabled

    /**
     * Returns the raw JSON value of [failureCount].
     *
     * Unlike [failureCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("failureCount") @ExcludeMissing fun _failureCount(): JsonField<Int> = failureCount

    /**
     * Returns the raw JSON value of [fetchAllAtOnce].
     *
     * Unlike [fetchAllAtOnce], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fetchAllAtOnce")
    @ExcludeMissing
    fun _fetchAllAtOnce(): JsonField<Boolean> = fetchAllAtOnce

    /**
     * Returns the raw JSON value of [fetchFinished].
     *
     * Unlike [fetchFinished], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fetchFinished")
    @ExcludeMissing
    fun _fetchFinished(): JsonField<Boolean> = fetchFinished

    /**
     * Returns the raw JSON value of [firstEmailSentCount].
     *
     * Unlike [firstEmailSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("firstEmailSentCount")
    @ExcludeMissing
    fun _firstEmailSentCount(): JsonField<Int> = firstEmailSentCount

    /**
     * Returns the raw JSON value of [followCount].
     *
     * Unlike [followCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("followCount") @ExcludeMissing fun _followCount(): JsonField<Int> = followCount

    /**
     * Returns the raw JSON value of [followUpSentCount].
     *
     * Unlike [followUpSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("followUpSentCount")
    @ExcludeMissing
    fun _followUpSentCount(): JsonField<Int> = followUpSentCount

    /**
     * Returns the raw JSON value of [followUpsFailedCount].
     *
     * Unlike [followUpsFailedCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("followUpsFailedCount")
    @ExcludeMissing
    fun _followUpsFailedCount(): JsonField<Int> = followUpsFailedCount

    /**
     * Returns the raw JSON value of [groupMessageAcceptedCount].
     *
     * Unlike [groupMessageAcceptedCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("groupMessageAcceptedCount")
    @ExcludeMissing
    fun _groupMessageAcceptedCount(): JsonField<Int> = groupMessageAcceptedCount

    /**
     * Returns the raw JSON value of [groupMessageSentCount].
     *
     * Unlike [groupMessageSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("groupMessageSentCount")
    @ExcludeMissing
    fun _groupMessageSentCount(): JsonField<Int> = groupMessageSentCount

    /**
     * Returns the raw JSON value of [groupMessagingEnabled].
     *
     * Unlike [groupMessagingEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("groupMessagingEnabled")
    @ExcludeMissing
    fun _groupMessagingEnabled(): JsonField<Boolean> = groupMessagingEnabled

    /**
     * Returns the raw JSON value of [importFailed].
     *
     * Unlike [importFailed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("importFailed")
    @ExcludeMissing
    fun _importFailed(): JsonField<Boolean> = importFailed

    /**
     * Returns the raw JSON value of [importFailureReason].
     *
     * Unlike [importFailureReason], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("importFailureReason")
    @ExcludeMissing
    fun _importFailureReason(): JsonField<String> = importFailureReason

    /**
     * Returns the raw JSON value of [inMailCampaign].
     *
     * Unlike [inMailCampaign], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inMailCampaign")
    @ExcludeMissing
    fun _inMailCampaign(): JsonField<Boolean> = inMailCampaign

    /**
     * Returns the raw JSON value of [inMailMessageCount].
     *
     * Unlike [inMailMessageCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("inMailMessageCount")
    @ExcludeMissing
    fun _inMailMessageCount(): JsonField<Int> = inMailMessageCount

    /**
     * Returns the raw JSON value of [inviteToEventCount].
     *
     * Unlike [inviteToEventCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("inviteToEventCount")
    @ExcludeMissing
    fun _inviteToEventCount(): JsonField<Int> = inviteToEventCount

    /**
     * Returns the raw JSON value of [isArchived].
     *
     * Unlike [isArchived], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isArchived") @ExcludeMissing fun _isArchived(): JsonField<Boolean> = isArchived

    /**
     * Returns the raw JSON value of [likeCommentCount].
     *
     * Unlike [likeCommentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("likeCommentCount")
    @ExcludeMissing
    fun _likeCommentCount(): JsonField<Int> = likeCommentCount

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [openInmailDiscover].
     *
     * Unlike [openInmailDiscover], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("openInmailDiscover")
    @ExcludeMissing
    fun _openInmailDiscover(): JsonField<Boolean> = openInmailDiscover

    /**
     * Returns the raw JSON value of [originalUrl].
     *
     * Unlike [originalUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("originalUrl") @ExcludeMissing fun _originalUrl(): JsonField<String> = originalUrl

    /**
     * Returns the raw JSON value of [pauseReason].
     *
     * Unlike [pauseReason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("pauseReason") @ExcludeMissing fun _pauseReason(): JsonField<String> = pauseReason

    /**
     * Returns the raw JSON value of [premiumOnly].
     *
     * Unlike [premiumOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("premiumOnly")
    @ExcludeMissing
    fun _premiumOnly(): JsonField<Boolean> = premiumOnly

    /**
     * Returns the raw JSON value of [prospectExecuted].
     *
     * Unlike [prospectExecuted], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prospectExecuted")
    @ExcludeMissing
    fun _prospectExecuted(): JsonField<Int> = prospectExecuted

    /**
     * Returns the raw JSON value of [prospectsAdded].
     *
     * Unlike [prospectsAdded], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prospectsAdded")
    @ExcludeMissing
    fun _prospectsAdded(): JsonField<Int> = prospectsAdded

    /**
     * Returns the raw JSON value of [prospectScrappedCount].
     *
     * Unlike [prospectScrappedCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prospectScrappedCount")
    @ExcludeMissing
    fun _prospectScrappedCount(): JsonField<Int> = prospectScrappedCount

    /**
     * Returns the raw JSON value of [prospectsSkippedDueToConnectionLevel].
     *
     * Unlike [prospectsSkippedDueToConnectionLevel], this method doesn't throw if the JSON field
     * has an unexpected type.
     */
    @JsonProperty("prospectsSkippedDueToConnectionLevel")
    @ExcludeMissing
    fun _prospectsSkippedDueToConnectionLevel(): JsonField<Int> =
        prospectsSkippedDueToConnectionLevel

    /**
     * Returns the raw JSON value of [prospectsSkippedDueToPremiumFilter].
     *
     * Unlike [prospectsSkippedDueToPremiumFilter], this method doesn't throw if the JSON field has
     * an unexpected type.
     */
    @JsonProperty("prospectsSkippedDueToPremiumFilter")
    @ExcludeMissing
    fun _prospectsSkippedDueToPremiumFilter(): JsonField<Int> = prospectsSkippedDueToPremiumFilter

    /**
     * Returns the raw JSON value of [repliedCount].
     *
     * Unlike [repliedCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("repliedCount") @ExcludeMissing fun _repliedCount(): JsonField<Int> = repliedCount

    /**
     * Returns the raw JSON value of [scheduledPauseDate].
     *
     * Unlike [scheduledPauseDate], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("scheduledPauseDate")
    @ExcludeMissing
    fun _scheduledPauseDate(): JsonField<OffsetDateTime> = scheduledPauseDate

    /**
     * Returns the raw JSON value of [source].
     *
     * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<Source> = source

    /**
     * Returns the raw JSON value of [startedTime].
     *
     * Unlike [startedTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("startedTime")
    @ExcludeMissing
    fun _startedTime(): JsonField<OffsetDateTime> = startedTime

    /**
     * Returns the raw JSON value of [stopWhenUnsure].
     *
     * Unlike [stopWhenUnsure], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stopWhenUnsure")
    @ExcludeMissing
    fun _stopWhenUnsure(): JsonField<Boolean> = stopWhenUnsure

    /**
     * Returns the raw JSON value of [totalProspectCount].
     *
     * Unlike [totalProspectCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("totalProspectCount")
    @ExcludeMissing
    fun _totalProspectCount(): JsonField<Int> = totalProspectCount

    /**
     * Returns the raw JSON value of [uuid].
     *
     * Unlike [uuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("uuid") @ExcludeMissing fun _uuid(): JsonField<String> = uuid

    /**
     * Returns the raw JSON value of [videoMessageSentCount].
     *
     * Unlike [videoMessageSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("videoMessageSentCount")
    @ExcludeMissing
    fun _videoMessageSentCount(): JsonField<Int> = videoMessageSentCount

    /**
     * Returns the raw JSON value of [viewedCount].
     *
     * Unlike [viewedCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("viewedCount") @ExcludeMissing fun _viewedCount(): JsonField<Int> = viewedCount

    /**
     * Returns the raw JSON value of [voiceMessageSentCount].
     *
     * Unlike [voiceMessageSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("voiceMessageSentCount")
    @ExcludeMissing
    fun _voiceMessageSentCount(): JsonField<Int> = voiceMessageSentCount

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [CampaignDto]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignDto]. */
    class Builder internal constructor() {

        private var acceptedConnectionLevels: JsonField<String> = JsonMissing.of()
        private var aiFilterEnabled: JsonField<Boolean> = JsonMissing.of()
        private var aiFilterId: JsonField<Long> = JsonMissing.of()
        private var aiFilterName: JsonField<String> = JsonMissing.of()
        private var aiInboxManagerSopMode: JsonField<AiInboxManagerSopMode> = JsonMissing.of()
        private var aiReplySopUuid: JsonField<String> = JsonMissing.of()
        private var aiUnsureNotificationEmail: JsonField<String> = JsonMissing.of()
        private var blackListedCount: JsonField<Int> = JsonMissing.of()
        private var calendlyMeetingBookingEnabled: JsonField<Boolean> = JsonMissing.of()
        private var calendlyMeetingsBookedCount: JsonField<Int> = JsonMissing.of()
        private var calendlyProposalsSentCount: JsonField<Int> = JsonMissing.of()
        private var campaignFamily: JsonField<CampaignFamily> = JsonMissing.of()
        private var campaignProgress: JsonField<Int> = JsonMissing.of()
        private var campaignStatus: JsonField<CampaignStatus> = JsonMissing.of()
        private var campaignType: JsonField<CampaignType> = JsonMissing.of()
        private var canBeStarted: JsonField<Boolean> = JsonMissing.of()
        private var collectContactInfo: JsonField<Boolean> = JsonMissing.of()
        private var connectionFailedCount: JsonField<Int> = JsonMissing.of()
        private var connectionRequestAcceptedCount: JsonField<Int> = JsonMissing.of()
        private var connectionRequestSentCount: JsonField<Int> = JsonMissing.of()
        private var continueStartedCampaign: JsonField<Boolean> = JsonMissing.of()
        private var dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> =
            JsonMissing.of()
        private var duplicateProspectsSkipped: JsonField<Int> = JsonMissing.of()
        private var emailFollowUpsCount: JsonField<Int> = JsonMissing.of()
        private var emailRepliedCount: JsonField<Int> = JsonMissing.of()
        private var endorseCount: JsonField<Int> = JsonMissing.of()
        private var enrichData: JsonField<Boolean> = JsonMissing.of()
        private var eventMessageSentCount: JsonField<Int> = JsonMissing.of()
        private var eventMessagingEnabled: JsonField<Boolean> = JsonMissing.of()
        private var failureCount: JsonField<Int> = JsonMissing.of()
        private var fetchAllAtOnce: JsonField<Boolean> = JsonMissing.of()
        private var fetchFinished: JsonField<Boolean> = JsonMissing.of()
        private var firstEmailSentCount: JsonField<Int> = JsonMissing.of()
        private var followCount: JsonField<Int> = JsonMissing.of()
        private var followUpSentCount: JsonField<Int> = JsonMissing.of()
        private var followUpsFailedCount: JsonField<Int> = JsonMissing.of()
        private var groupMessageAcceptedCount: JsonField<Int> = JsonMissing.of()
        private var groupMessageSentCount: JsonField<Int> = JsonMissing.of()
        private var groupMessagingEnabled: JsonField<Boolean> = JsonMissing.of()
        private var importFailed: JsonField<Boolean> = JsonMissing.of()
        private var importFailureReason: JsonField<String> = JsonMissing.of()
        private var inMailCampaign: JsonField<Boolean> = JsonMissing.of()
        private var inMailMessageCount: JsonField<Int> = JsonMissing.of()
        private var inviteToEventCount: JsonField<Int> = JsonMissing.of()
        private var isArchived: JsonField<Boolean> = JsonMissing.of()
        private var likeCommentCount: JsonField<Int> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var openInmailDiscover: JsonField<Boolean> = JsonMissing.of()
        private var originalUrl: JsonField<String> = JsonMissing.of()
        private var pauseReason: JsonField<String> = JsonMissing.of()
        private var premiumOnly: JsonField<Boolean> = JsonMissing.of()
        private var prospectExecuted: JsonField<Int> = JsonMissing.of()
        private var prospectsAdded: JsonField<Int> = JsonMissing.of()
        private var prospectScrappedCount: JsonField<Int> = JsonMissing.of()
        private var prospectsSkippedDueToConnectionLevel: JsonField<Int> = JsonMissing.of()
        private var prospectsSkippedDueToPremiumFilter: JsonField<Int> = JsonMissing.of()
        private var repliedCount: JsonField<Int> = JsonMissing.of()
        private var scheduledPauseDate: JsonField<OffsetDateTime> = JsonMissing.of()
        private var source: JsonField<Source> = JsonMissing.of()
        private var startedTime: JsonField<OffsetDateTime> = JsonMissing.of()
        private var stopWhenUnsure: JsonField<Boolean> = JsonMissing.of()
        private var totalProspectCount: JsonField<Int> = JsonMissing.of()
        private var uuid: JsonField<String> = JsonMissing.of()
        private var videoMessageSentCount: JsonField<Int> = JsonMissing.of()
        private var viewedCount: JsonField<Int> = JsonMissing.of()
        private var voiceMessageSentCount: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(campaignDto: CampaignDto) = apply {
            acceptedConnectionLevels = campaignDto.acceptedConnectionLevels
            aiFilterEnabled = campaignDto.aiFilterEnabled
            aiFilterId = campaignDto.aiFilterId
            aiFilterName = campaignDto.aiFilterName
            aiInboxManagerSopMode = campaignDto.aiInboxManagerSopMode
            aiReplySopUuid = campaignDto.aiReplySopUuid
            aiUnsureNotificationEmail = campaignDto.aiUnsureNotificationEmail
            blackListedCount = campaignDto.blackListedCount
            calendlyMeetingBookingEnabled = campaignDto.calendlyMeetingBookingEnabled
            calendlyMeetingsBookedCount = campaignDto.calendlyMeetingsBookedCount
            calendlyProposalsSentCount = campaignDto.calendlyProposalsSentCount
            campaignFamily = campaignDto.campaignFamily
            campaignProgress = campaignDto.campaignProgress
            campaignStatus = campaignDto.campaignStatus
            campaignType = campaignDto.campaignType
            canBeStarted = campaignDto.canBeStarted
            collectContactInfo = campaignDto.collectContactInfo
            connectionFailedCount = campaignDto.connectionFailedCount
            connectionRequestAcceptedCount = campaignDto.connectionRequestAcceptedCount
            connectionRequestSentCount = campaignDto.connectionRequestSentCount
            continueStartedCampaign = campaignDto.continueStartedCampaign
            dontAddIfInAnotherLinkedinAccountForMyUser =
                campaignDto.dontAddIfInAnotherLinkedinAccountForMyUser
            duplicateProspectsSkipped = campaignDto.duplicateProspectsSkipped
            emailFollowUpsCount = campaignDto.emailFollowUpsCount
            emailRepliedCount = campaignDto.emailRepliedCount
            endorseCount = campaignDto.endorseCount
            enrichData = campaignDto.enrichData
            eventMessageSentCount = campaignDto.eventMessageSentCount
            eventMessagingEnabled = campaignDto.eventMessagingEnabled
            failureCount = campaignDto.failureCount
            fetchAllAtOnce = campaignDto.fetchAllAtOnce
            fetchFinished = campaignDto.fetchFinished
            firstEmailSentCount = campaignDto.firstEmailSentCount
            followCount = campaignDto.followCount
            followUpSentCount = campaignDto.followUpSentCount
            followUpsFailedCount = campaignDto.followUpsFailedCount
            groupMessageAcceptedCount = campaignDto.groupMessageAcceptedCount
            groupMessageSentCount = campaignDto.groupMessageSentCount
            groupMessagingEnabled = campaignDto.groupMessagingEnabled
            importFailed = campaignDto.importFailed
            importFailureReason = campaignDto.importFailureReason
            inMailCampaign = campaignDto.inMailCampaign
            inMailMessageCount = campaignDto.inMailMessageCount
            inviteToEventCount = campaignDto.inviteToEventCount
            isArchived = campaignDto.isArchived
            likeCommentCount = campaignDto.likeCommentCount
            name = campaignDto.name
            openInmailDiscover = campaignDto.openInmailDiscover
            originalUrl = campaignDto.originalUrl
            pauseReason = campaignDto.pauseReason
            premiumOnly = campaignDto.premiumOnly
            prospectExecuted = campaignDto.prospectExecuted
            prospectsAdded = campaignDto.prospectsAdded
            prospectScrappedCount = campaignDto.prospectScrappedCount
            prospectsSkippedDueToConnectionLevel = campaignDto.prospectsSkippedDueToConnectionLevel
            prospectsSkippedDueToPremiumFilter = campaignDto.prospectsSkippedDueToPremiumFilter
            repliedCount = campaignDto.repliedCount
            scheduledPauseDate = campaignDto.scheduledPauseDate
            source = campaignDto.source
            startedTime = campaignDto.startedTime
            stopWhenUnsure = campaignDto.stopWhenUnsure
            totalProspectCount = campaignDto.totalProspectCount
            uuid = campaignDto.uuid
            videoMessageSentCount = campaignDto.videoMessageSentCount
            viewedCount = campaignDto.viewedCount
            voiceMessageSentCount = campaignDto.voiceMessageSentCount
            additionalProperties = campaignDto.additionalProperties.toMutableMap()
        }

        fun acceptedConnectionLevels(acceptedConnectionLevels: String) =
            acceptedConnectionLevels(JsonField.of(acceptedConnectionLevels))

        /**
         * Sets [Builder.acceptedConnectionLevels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.acceptedConnectionLevels] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun acceptedConnectionLevels(acceptedConnectionLevels: JsonField<String>) = apply {
            this.acceptedConnectionLevels = acceptedConnectionLevels
        }

        fun aiFilterEnabled(aiFilterEnabled: Boolean) =
            aiFilterEnabled(JsonField.of(aiFilterEnabled))

        /**
         * Sets [Builder.aiFilterEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiFilterEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun aiFilterEnabled(aiFilterEnabled: JsonField<Boolean>) = apply {
            this.aiFilterEnabled = aiFilterEnabled
        }

        fun aiFilterId(aiFilterId: Long) = aiFilterId(JsonField.of(aiFilterId))

        /**
         * Sets [Builder.aiFilterId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiFilterId] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun aiFilterId(aiFilterId: JsonField<Long>) = apply { this.aiFilterId = aiFilterId }

        fun aiFilterName(aiFilterName: String) = aiFilterName(JsonField.of(aiFilterName))

        /**
         * Sets [Builder.aiFilterName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiFilterName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun aiFilterName(aiFilterName: JsonField<String>) = apply {
            this.aiFilterName = aiFilterName
        }

        fun aiInboxManagerSopMode(aiInboxManagerSopMode: AiInboxManagerSopMode) =
            aiInboxManagerSopMode(JsonField.of(aiInboxManagerSopMode))

        /**
         * Sets [Builder.aiInboxManagerSopMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiInboxManagerSopMode] with a well-typed
         * [AiInboxManagerSopMode] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun aiInboxManagerSopMode(aiInboxManagerSopMode: JsonField<AiInboxManagerSopMode>) = apply {
            this.aiInboxManagerSopMode = aiInboxManagerSopMode
        }

        fun aiReplySopUuid(aiReplySopUuid: String) = aiReplySopUuid(JsonField.of(aiReplySopUuid))

        /**
         * Sets [Builder.aiReplySopUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiReplySopUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun aiReplySopUuid(aiReplySopUuid: JsonField<String>) = apply {
            this.aiReplySopUuid = aiReplySopUuid
        }

        fun aiUnsureNotificationEmail(aiUnsureNotificationEmail: String) =
            aiUnsureNotificationEmail(JsonField.of(aiUnsureNotificationEmail))

        /**
         * Sets [Builder.aiUnsureNotificationEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiUnsureNotificationEmail] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun aiUnsureNotificationEmail(aiUnsureNotificationEmail: JsonField<String>) = apply {
            this.aiUnsureNotificationEmail = aiUnsureNotificationEmail
        }

        fun blackListedCount(blackListedCount: Int) =
            blackListedCount(JsonField.of(blackListedCount))

        /**
         * Sets [Builder.blackListedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.blackListedCount] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun blackListedCount(blackListedCount: JsonField<Int>) = apply {
            this.blackListedCount = blackListedCount
        }

        fun calendlyMeetingBookingEnabled(calendlyMeetingBookingEnabled: Boolean) =
            calendlyMeetingBookingEnabled(JsonField.of(calendlyMeetingBookingEnabled))

        /**
         * Sets [Builder.calendlyMeetingBookingEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.calendlyMeetingBookingEnabled] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun calendlyMeetingBookingEnabled(calendlyMeetingBookingEnabled: JsonField<Boolean>) =
            apply {
                this.calendlyMeetingBookingEnabled = calendlyMeetingBookingEnabled
            }

        fun calendlyMeetingsBookedCount(calendlyMeetingsBookedCount: Int) =
            calendlyMeetingsBookedCount(JsonField.of(calendlyMeetingsBookedCount))

        /**
         * Sets [Builder.calendlyMeetingsBookedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.calendlyMeetingsBookedCount] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun calendlyMeetingsBookedCount(calendlyMeetingsBookedCount: JsonField<Int>) = apply {
            this.calendlyMeetingsBookedCount = calendlyMeetingsBookedCount
        }

        fun calendlyProposalsSentCount(calendlyProposalsSentCount: Int) =
            calendlyProposalsSentCount(JsonField.of(calendlyProposalsSentCount))

        /**
         * Sets [Builder.calendlyProposalsSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.calendlyProposalsSentCount] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun calendlyProposalsSentCount(calendlyProposalsSentCount: JsonField<Int>) = apply {
            this.calendlyProposalsSentCount = calendlyProposalsSentCount
        }

        fun campaignFamily(campaignFamily: CampaignFamily) =
            campaignFamily(JsonField.of(campaignFamily))

        /**
         * Sets [Builder.campaignFamily] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignFamily] with a well-typed [CampaignFamily] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignFamily(campaignFamily: JsonField<CampaignFamily>) = apply {
            this.campaignFamily = campaignFamily
        }

        fun campaignProgress(campaignProgress: Int) =
            campaignProgress(JsonField.of(campaignProgress))

        /**
         * Sets [Builder.campaignProgress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignProgress] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun campaignProgress(campaignProgress: JsonField<Int>) = apply {
            this.campaignProgress = campaignProgress
        }

        fun campaignStatus(campaignStatus: CampaignStatus) =
            campaignStatus(JsonField.of(campaignStatus))

        /**
         * Sets [Builder.campaignStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignStatus] with a well-typed [CampaignStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignStatus(campaignStatus: JsonField<CampaignStatus>) = apply {
            this.campaignStatus = campaignStatus
        }

        fun campaignType(campaignType: CampaignType) = campaignType(JsonField.of(campaignType))

        /**
         * Sets [Builder.campaignType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignType] with a well-typed [CampaignType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignType(campaignType: JsonField<CampaignType>) = apply {
            this.campaignType = campaignType
        }

        fun canBeStarted(canBeStarted: Boolean) = canBeStarted(JsonField.of(canBeStarted))

        /**
         * Sets [Builder.canBeStarted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.canBeStarted] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun canBeStarted(canBeStarted: JsonField<Boolean>) = apply {
            this.canBeStarted = canBeStarted
        }

        fun collectContactInfo(collectContactInfo: Boolean) =
            collectContactInfo(JsonField.of(collectContactInfo))

        /**
         * Sets [Builder.collectContactInfo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.collectContactInfo] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun collectContactInfo(collectContactInfo: JsonField<Boolean>) = apply {
            this.collectContactInfo = collectContactInfo
        }

        fun connectionFailedCount(connectionFailedCount: Int) =
            connectionFailedCount(JsonField.of(connectionFailedCount))

        /**
         * Sets [Builder.connectionFailedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionFailedCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectionFailedCount(connectionFailedCount: JsonField<Int>) = apply {
            this.connectionFailedCount = connectionFailedCount
        }

        fun connectionRequestAcceptedCount(connectionRequestAcceptedCount: Int) =
            connectionRequestAcceptedCount(JsonField.of(connectionRequestAcceptedCount))

        /**
         * Sets [Builder.connectionRequestAcceptedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionRequestAcceptedCount] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun connectionRequestAcceptedCount(connectionRequestAcceptedCount: JsonField<Int>) = apply {
            this.connectionRequestAcceptedCount = connectionRequestAcceptedCount
        }

        fun connectionRequestSentCount(connectionRequestSentCount: Int) =
            connectionRequestSentCount(JsonField.of(connectionRequestSentCount))

        /**
         * Sets [Builder.connectionRequestSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionRequestSentCount] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun connectionRequestSentCount(connectionRequestSentCount: JsonField<Int>) = apply {
            this.connectionRequestSentCount = connectionRequestSentCount
        }

        fun continueStartedCampaign(continueStartedCampaign: Boolean) =
            continueStartedCampaign(JsonField.of(continueStartedCampaign))

        /**
         * Sets [Builder.continueStartedCampaign] to an arbitrary JSON value.
         *
         * You should usually call [Builder.continueStartedCampaign] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun continueStartedCampaign(continueStartedCampaign: JsonField<Boolean>) = apply {
            this.continueStartedCampaign = continueStartedCampaign
        }

        fun dontAddIfInAnotherLinkedinAccountForMyUser(
            dontAddIfInAnotherLinkedinAccountForMyUser: Boolean
        ) =
            dontAddIfInAnotherLinkedinAccountForMyUser(
                JsonField.of(dontAddIfInAnotherLinkedinAccountForMyUser)
            )

        /**
         * Sets [Builder.dontAddIfInAnotherLinkedinAccountForMyUser] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dontAddIfInAnotherLinkedinAccountForMyUser] with a
         * well-typed [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun dontAddIfInAnotherLinkedinAccountForMyUser(
            dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>
        ) = apply {
            this.dontAddIfInAnotherLinkedinAccountForMyUser =
                dontAddIfInAnotherLinkedinAccountForMyUser
        }

        fun duplicateProspectsSkipped(duplicateProspectsSkipped: Int) =
            duplicateProspectsSkipped(JsonField.of(duplicateProspectsSkipped))

        /**
         * Sets [Builder.duplicateProspectsSkipped] to an arbitrary JSON value.
         *
         * You should usually call [Builder.duplicateProspectsSkipped] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun duplicateProspectsSkipped(duplicateProspectsSkipped: JsonField<Int>) = apply {
            this.duplicateProspectsSkipped = duplicateProspectsSkipped
        }

        fun emailFollowUpsCount(emailFollowUpsCount: Int) =
            emailFollowUpsCount(JsonField.of(emailFollowUpsCount))

        /**
         * Sets [Builder.emailFollowUpsCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailFollowUpsCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emailFollowUpsCount(emailFollowUpsCount: JsonField<Int>) = apply {
            this.emailFollowUpsCount = emailFollowUpsCount
        }

        fun emailRepliedCount(emailRepliedCount: Int) =
            emailRepliedCount(JsonField.of(emailRepliedCount))

        /**
         * Sets [Builder.emailRepliedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailRepliedCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emailRepliedCount(emailRepliedCount: JsonField<Int>) = apply {
            this.emailRepliedCount = emailRepliedCount
        }

        fun endorseCount(endorseCount: Int) = endorseCount(JsonField.of(endorseCount))

        /**
         * Sets [Builder.endorseCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endorseCount] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun endorseCount(endorseCount: JsonField<Int>) = apply { this.endorseCount = endorseCount }

        fun enrichData(enrichData: Boolean) = enrichData(JsonField.of(enrichData))

        /**
         * Sets [Builder.enrichData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enrichData] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun enrichData(enrichData: JsonField<Boolean>) = apply { this.enrichData = enrichData }

        fun eventMessageSentCount(eventMessageSentCount: Int) =
            eventMessageSentCount(JsonField.of(eventMessageSentCount))

        /**
         * Sets [Builder.eventMessageSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventMessageSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventMessageSentCount(eventMessageSentCount: JsonField<Int>) = apply {
            this.eventMessageSentCount = eventMessageSentCount
        }

        fun eventMessagingEnabled(eventMessagingEnabled: Boolean) =
            eventMessagingEnabled(JsonField.of(eventMessagingEnabled))

        /**
         * Sets [Builder.eventMessagingEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventMessagingEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventMessagingEnabled(eventMessagingEnabled: JsonField<Boolean>) = apply {
            this.eventMessagingEnabled = eventMessagingEnabled
        }

        fun failureCount(failureCount: Int) = failureCount(JsonField.of(failureCount))

        /**
         * Sets [Builder.failureCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.failureCount] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun failureCount(failureCount: JsonField<Int>) = apply { this.failureCount = failureCount }

        fun fetchAllAtOnce(fetchAllAtOnce: Boolean) = fetchAllAtOnce(JsonField.of(fetchAllAtOnce))

        /**
         * Sets [Builder.fetchAllAtOnce] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fetchAllAtOnce] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fetchAllAtOnce(fetchAllAtOnce: JsonField<Boolean>) = apply {
            this.fetchAllAtOnce = fetchAllAtOnce
        }

        fun fetchFinished(fetchFinished: Boolean) = fetchFinished(JsonField.of(fetchFinished))

        /**
         * Sets [Builder.fetchFinished] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fetchFinished] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fetchFinished(fetchFinished: JsonField<Boolean>) = apply {
            this.fetchFinished = fetchFinished
        }

        fun firstEmailSentCount(firstEmailSentCount: Int) =
            firstEmailSentCount(JsonField.of(firstEmailSentCount))

        /**
         * Sets [Builder.firstEmailSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstEmailSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun firstEmailSentCount(firstEmailSentCount: JsonField<Int>) = apply {
            this.firstEmailSentCount = firstEmailSentCount
        }

        fun followCount(followCount: Int) = followCount(JsonField.of(followCount))

        /**
         * Sets [Builder.followCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.followCount] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun followCount(followCount: JsonField<Int>) = apply { this.followCount = followCount }

        fun followUpSentCount(followUpSentCount: Int) =
            followUpSentCount(JsonField.of(followUpSentCount))

        /**
         * Sets [Builder.followUpSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.followUpSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun followUpSentCount(followUpSentCount: JsonField<Int>) = apply {
            this.followUpSentCount = followUpSentCount
        }

        fun followUpsFailedCount(followUpsFailedCount: Int) =
            followUpsFailedCount(JsonField.of(followUpsFailedCount))

        /**
         * Sets [Builder.followUpsFailedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.followUpsFailedCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun followUpsFailedCount(followUpsFailedCount: JsonField<Int>) = apply {
            this.followUpsFailedCount = followUpsFailedCount
        }

        fun groupMessageAcceptedCount(groupMessageAcceptedCount: Int) =
            groupMessageAcceptedCount(JsonField.of(groupMessageAcceptedCount))

        /**
         * Sets [Builder.groupMessageAcceptedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupMessageAcceptedCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupMessageAcceptedCount(groupMessageAcceptedCount: JsonField<Int>) = apply {
            this.groupMessageAcceptedCount = groupMessageAcceptedCount
        }

        fun groupMessageSentCount(groupMessageSentCount: Int) =
            groupMessageSentCount(JsonField.of(groupMessageSentCount))

        /**
         * Sets [Builder.groupMessageSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupMessageSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupMessageSentCount(groupMessageSentCount: JsonField<Int>) = apply {
            this.groupMessageSentCount = groupMessageSentCount
        }

        fun groupMessagingEnabled(groupMessagingEnabled: Boolean) =
            groupMessagingEnabled(JsonField.of(groupMessagingEnabled))

        /**
         * Sets [Builder.groupMessagingEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupMessagingEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupMessagingEnabled(groupMessagingEnabled: JsonField<Boolean>) = apply {
            this.groupMessagingEnabled = groupMessagingEnabled
        }

        fun importFailed(importFailed: Boolean) = importFailed(JsonField.of(importFailed))

        /**
         * Sets [Builder.importFailed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.importFailed] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun importFailed(importFailed: JsonField<Boolean>) = apply {
            this.importFailed = importFailed
        }

        fun importFailureReason(importFailureReason: String) =
            importFailureReason(JsonField.of(importFailureReason))

        /**
         * Sets [Builder.importFailureReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.importFailureReason] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun importFailureReason(importFailureReason: JsonField<String>) = apply {
            this.importFailureReason = importFailureReason
        }

        fun inMailCampaign(inMailCampaign: Boolean) = inMailCampaign(JsonField.of(inMailCampaign))

        /**
         * Sets [Builder.inMailCampaign] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inMailCampaign] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inMailCampaign(inMailCampaign: JsonField<Boolean>) = apply {
            this.inMailCampaign = inMailCampaign
        }

        fun inMailMessageCount(inMailMessageCount: Int) =
            inMailMessageCount(JsonField.of(inMailMessageCount))

        /**
         * Sets [Builder.inMailMessageCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inMailMessageCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inMailMessageCount(inMailMessageCount: JsonField<Int>) = apply {
            this.inMailMessageCount = inMailMessageCount
        }

        fun inviteToEventCount(inviteToEventCount: Int) =
            inviteToEventCount(JsonField.of(inviteToEventCount))

        /**
         * Sets [Builder.inviteToEventCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inviteToEventCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inviteToEventCount(inviteToEventCount: JsonField<Int>) = apply {
            this.inviteToEventCount = inviteToEventCount
        }

        fun isArchived(isArchived: Boolean) = isArchived(JsonField.of(isArchived))

        /**
         * Sets [Builder.isArchived] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isArchived] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isArchived(isArchived: JsonField<Boolean>) = apply { this.isArchived = isArchived }

        fun likeCommentCount(likeCommentCount: Int) =
            likeCommentCount(JsonField.of(likeCommentCount))

        /**
         * Sets [Builder.likeCommentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.likeCommentCount] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun likeCommentCount(likeCommentCount: JsonField<Int>) = apply {
            this.likeCommentCount = likeCommentCount
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun openInmailDiscover(openInmailDiscover: Boolean) =
            openInmailDiscover(JsonField.of(openInmailDiscover))

        /**
         * Sets [Builder.openInmailDiscover] to an arbitrary JSON value.
         *
         * You should usually call [Builder.openInmailDiscover] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun openInmailDiscover(openInmailDiscover: JsonField<Boolean>) = apply {
            this.openInmailDiscover = openInmailDiscover
        }

        fun originalUrl(originalUrl: String) = originalUrl(JsonField.of(originalUrl))

        /**
         * Sets [Builder.originalUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.originalUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun originalUrl(originalUrl: JsonField<String>) = apply { this.originalUrl = originalUrl }

        fun pauseReason(pauseReason: String) = pauseReason(JsonField.of(pauseReason))

        /**
         * Sets [Builder.pauseReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pauseReason] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun pauseReason(pauseReason: JsonField<String>) = apply { this.pauseReason = pauseReason }

        fun premiumOnly(premiumOnly: Boolean) = premiumOnly(JsonField.of(premiumOnly))

        /**
         * Sets [Builder.premiumOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.premiumOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun premiumOnly(premiumOnly: JsonField<Boolean>) = apply { this.premiumOnly = premiumOnly }

        fun prospectExecuted(prospectExecuted: Int) =
            prospectExecuted(JsonField.of(prospectExecuted))

        /**
         * Sets [Builder.prospectExecuted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectExecuted] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun prospectExecuted(prospectExecuted: JsonField<Int>) = apply {
            this.prospectExecuted = prospectExecuted
        }

        fun prospectsAdded(prospectsAdded: Int) = prospectsAdded(JsonField.of(prospectsAdded))

        /**
         * Sets [Builder.prospectsAdded] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectsAdded] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun prospectsAdded(prospectsAdded: JsonField<Int>) = apply {
            this.prospectsAdded = prospectsAdded
        }

        fun prospectScrappedCount(prospectScrappedCount: Int) =
            prospectScrappedCount(JsonField.of(prospectScrappedCount))

        /**
         * Sets [Builder.prospectScrappedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectScrappedCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun prospectScrappedCount(prospectScrappedCount: JsonField<Int>) = apply {
            this.prospectScrappedCount = prospectScrappedCount
        }

        fun prospectsSkippedDueToConnectionLevel(prospectsSkippedDueToConnectionLevel: Int) =
            prospectsSkippedDueToConnectionLevel(JsonField.of(prospectsSkippedDueToConnectionLevel))

        /**
         * Sets [Builder.prospectsSkippedDueToConnectionLevel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectsSkippedDueToConnectionLevel] with a well-typed
         * [Int] value instead. This method is primarily for setting the field to an undocumented or
         * not yet supported value.
         */
        fun prospectsSkippedDueToConnectionLevel(
            prospectsSkippedDueToConnectionLevel: JsonField<Int>
        ) = apply {
            this.prospectsSkippedDueToConnectionLevel = prospectsSkippedDueToConnectionLevel
        }

        fun prospectsSkippedDueToPremiumFilter(prospectsSkippedDueToPremiumFilter: Int) =
            prospectsSkippedDueToPremiumFilter(JsonField.of(prospectsSkippedDueToPremiumFilter))

        /**
         * Sets [Builder.prospectsSkippedDueToPremiumFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectsSkippedDueToPremiumFilter] with a well-typed
         * [Int] value instead. This method is primarily for setting the field to an undocumented or
         * not yet supported value.
         */
        fun prospectsSkippedDueToPremiumFilter(prospectsSkippedDueToPremiumFilter: JsonField<Int>) =
            apply {
                this.prospectsSkippedDueToPremiumFilter = prospectsSkippedDueToPremiumFilter
            }

        fun repliedCount(repliedCount: Int) = repliedCount(JsonField.of(repliedCount))

        /**
         * Sets [Builder.repliedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.repliedCount] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun repliedCount(repliedCount: JsonField<Int>) = apply { this.repliedCount = repliedCount }

        fun scheduledPauseDate(scheduledPauseDate: OffsetDateTime) =
            scheduledPauseDate(JsonField.of(scheduledPauseDate))

        /**
         * Sets [Builder.scheduledPauseDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scheduledPauseDate] with a well-typed [OffsetDateTime]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun scheduledPauseDate(scheduledPauseDate: JsonField<OffsetDateTime>) = apply {
            this.scheduledPauseDate = scheduledPauseDate
        }

        fun source(source: Source) = source(JsonField.of(source))

        /**
         * Sets [Builder.source] to an arbitrary JSON value.
         *
         * You should usually call [Builder.source] with a well-typed [Source] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun source(source: JsonField<Source>) = apply { this.source = source }

        fun startedTime(startedTime: OffsetDateTime) = startedTime(JsonField.of(startedTime))

        /**
         * Sets [Builder.startedTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startedTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startedTime(startedTime: JsonField<OffsetDateTime>) = apply {
            this.startedTime = startedTime
        }

        fun stopWhenUnsure(stopWhenUnsure: Boolean) = stopWhenUnsure(JsonField.of(stopWhenUnsure))

        /**
         * Sets [Builder.stopWhenUnsure] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stopWhenUnsure] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stopWhenUnsure(stopWhenUnsure: JsonField<Boolean>) = apply {
            this.stopWhenUnsure = stopWhenUnsure
        }

        fun totalProspectCount(totalProspectCount: Int) =
            totalProspectCount(JsonField.of(totalProspectCount))

        /**
         * Sets [Builder.totalProspectCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.totalProspectCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun totalProspectCount(totalProspectCount: JsonField<Int>) = apply {
            this.totalProspectCount = totalProspectCount
        }

        fun uuid(uuid: String) = uuid(JsonField.of(uuid))

        /**
         * Sets [Builder.uuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.uuid] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun uuid(uuid: JsonField<String>) = apply { this.uuid = uuid }

        fun videoMessageSentCount(videoMessageSentCount: Int) =
            videoMessageSentCount(JsonField.of(videoMessageSentCount))

        /**
         * Sets [Builder.videoMessageSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.videoMessageSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun videoMessageSentCount(videoMessageSentCount: JsonField<Int>) = apply {
            this.videoMessageSentCount = videoMessageSentCount
        }

        fun viewedCount(viewedCount: Int) = viewedCount(JsonField.of(viewedCount))

        /**
         * Sets [Builder.viewedCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.viewedCount] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun viewedCount(viewedCount: JsonField<Int>) = apply { this.viewedCount = viewedCount }

        fun voiceMessageSentCount(voiceMessageSentCount: Int) =
            voiceMessageSentCount(JsonField.of(voiceMessageSentCount))

        /**
         * Sets [Builder.voiceMessageSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceMessageSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun voiceMessageSentCount(voiceMessageSentCount: JsonField<Int>) = apply {
            this.voiceMessageSentCount = voiceMessageSentCount
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [CampaignDto].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CampaignDto =
            CampaignDto(
                acceptedConnectionLevels,
                aiFilterEnabled,
                aiFilterId,
                aiFilterName,
                aiInboxManagerSopMode,
                aiReplySopUuid,
                aiUnsureNotificationEmail,
                blackListedCount,
                calendlyMeetingBookingEnabled,
                calendlyMeetingsBookedCount,
                calendlyProposalsSentCount,
                campaignFamily,
                campaignProgress,
                campaignStatus,
                campaignType,
                canBeStarted,
                collectContactInfo,
                connectionFailedCount,
                connectionRequestAcceptedCount,
                connectionRequestSentCount,
                continueStartedCampaign,
                dontAddIfInAnotherLinkedinAccountForMyUser,
                duplicateProspectsSkipped,
                emailFollowUpsCount,
                emailRepliedCount,
                endorseCount,
                enrichData,
                eventMessageSentCount,
                eventMessagingEnabled,
                failureCount,
                fetchAllAtOnce,
                fetchFinished,
                firstEmailSentCount,
                followCount,
                followUpSentCount,
                followUpsFailedCount,
                groupMessageAcceptedCount,
                groupMessageSentCount,
                groupMessagingEnabled,
                importFailed,
                importFailureReason,
                inMailCampaign,
                inMailMessageCount,
                inviteToEventCount,
                isArchived,
                likeCommentCount,
                name,
                openInmailDiscover,
                originalUrl,
                pauseReason,
                premiumOnly,
                prospectExecuted,
                prospectsAdded,
                prospectScrappedCount,
                prospectsSkippedDueToConnectionLevel,
                prospectsSkippedDueToPremiumFilter,
                repliedCount,
                scheduledPauseDate,
                source,
                startedTime,
                stopWhenUnsure,
                totalProspectCount,
                uuid,
                videoMessageSentCount,
                viewedCount,
                voiceMessageSentCount,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): CampaignDto = apply {
        if (validated) {
            return@apply
        }

        acceptedConnectionLevels()
        aiFilterEnabled()
        aiFilterId()
        aiFilterName()
        aiInboxManagerSopMode().ifPresent { it.validate() }
        aiReplySopUuid()
        aiUnsureNotificationEmail()
        blackListedCount()
        calendlyMeetingBookingEnabled()
        calendlyMeetingsBookedCount()
        calendlyProposalsSentCount()
        campaignFamily().ifPresent { it.validate() }
        campaignProgress()
        campaignStatus().ifPresent { it.validate() }
        campaignType().ifPresent { it.validate() }
        canBeStarted()
        collectContactInfo()
        connectionFailedCount()
        connectionRequestAcceptedCount()
        connectionRequestSentCount()
        continueStartedCampaign()
        dontAddIfInAnotherLinkedinAccountForMyUser()
        duplicateProspectsSkipped()
        emailFollowUpsCount()
        emailRepliedCount()
        endorseCount()
        enrichData()
        eventMessageSentCount()
        eventMessagingEnabled()
        failureCount()
        fetchAllAtOnce()
        fetchFinished()
        firstEmailSentCount()
        followCount()
        followUpSentCount()
        followUpsFailedCount()
        groupMessageAcceptedCount()
        groupMessageSentCount()
        groupMessagingEnabled()
        importFailed()
        importFailureReason()
        inMailCampaign()
        inMailMessageCount()
        inviteToEventCount()
        isArchived()
        likeCommentCount()
        name()
        openInmailDiscover()
        originalUrl()
        pauseReason()
        premiumOnly()
        prospectExecuted()
        prospectsAdded()
        prospectScrappedCount()
        prospectsSkippedDueToConnectionLevel()
        prospectsSkippedDueToPremiumFilter()
        repliedCount()
        scheduledPauseDate()
        source().ifPresent { it.validate() }
        startedTime()
        stopWhenUnsure()
        totalProspectCount()
        uuid()
        videoMessageSentCount()
        viewedCount()
        voiceMessageSentCount()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: SalesrobotDocsInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (acceptedConnectionLevels.asKnown().isPresent) 1 else 0) +
            (if (aiFilterEnabled.asKnown().isPresent) 1 else 0) +
            (if (aiFilterId.asKnown().isPresent) 1 else 0) +
            (if (aiFilterName.asKnown().isPresent) 1 else 0) +
            (aiInboxManagerSopMode.asKnown().getOrNull()?.validity() ?: 0) +
            (if (aiReplySopUuid.asKnown().isPresent) 1 else 0) +
            (if (aiUnsureNotificationEmail.asKnown().isPresent) 1 else 0) +
            (if (blackListedCount.asKnown().isPresent) 1 else 0) +
            (if (calendlyMeetingBookingEnabled.asKnown().isPresent) 1 else 0) +
            (if (calendlyMeetingsBookedCount.asKnown().isPresent) 1 else 0) +
            (if (calendlyProposalsSentCount.asKnown().isPresent) 1 else 0) +
            (campaignFamily.asKnown().getOrNull()?.validity() ?: 0) +
            (if (campaignProgress.asKnown().isPresent) 1 else 0) +
            (campaignStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (campaignType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (canBeStarted.asKnown().isPresent) 1 else 0) +
            (if (collectContactInfo.asKnown().isPresent) 1 else 0) +
            (if (connectionFailedCount.asKnown().isPresent) 1 else 0) +
            (if (connectionRequestAcceptedCount.asKnown().isPresent) 1 else 0) +
            (if (connectionRequestSentCount.asKnown().isPresent) 1 else 0) +
            (if (continueStartedCampaign.asKnown().isPresent) 1 else 0) +
            (if (dontAddIfInAnotherLinkedinAccountForMyUser.asKnown().isPresent) 1 else 0) +
            (if (duplicateProspectsSkipped.asKnown().isPresent) 1 else 0) +
            (if (emailFollowUpsCount.asKnown().isPresent) 1 else 0) +
            (if (emailRepliedCount.asKnown().isPresent) 1 else 0) +
            (if (endorseCount.asKnown().isPresent) 1 else 0) +
            (if (enrichData.asKnown().isPresent) 1 else 0) +
            (if (eventMessageSentCount.asKnown().isPresent) 1 else 0) +
            (if (eventMessagingEnabled.asKnown().isPresent) 1 else 0) +
            (if (failureCount.asKnown().isPresent) 1 else 0) +
            (if (fetchAllAtOnce.asKnown().isPresent) 1 else 0) +
            (if (fetchFinished.asKnown().isPresent) 1 else 0) +
            (if (firstEmailSentCount.asKnown().isPresent) 1 else 0) +
            (if (followCount.asKnown().isPresent) 1 else 0) +
            (if (followUpSentCount.asKnown().isPresent) 1 else 0) +
            (if (followUpsFailedCount.asKnown().isPresent) 1 else 0) +
            (if (groupMessageAcceptedCount.asKnown().isPresent) 1 else 0) +
            (if (groupMessageSentCount.asKnown().isPresent) 1 else 0) +
            (if (groupMessagingEnabled.asKnown().isPresent) 1 else 0) +
            (if (importFailed.asKnown().isPresent) 1 else 0) +
            (if (importFailureReason.asKnown().isPresent) 1 else 0) +
            (if (inMailCampaign.asKnown().isPresent) 1 else 0) +
            (if (inMailMessageCount.asKnown().isPresent) 1 else 0) +
            (if (inviteToEventCount.asKnown().isPresent) 1 else 0) +
            (if (isArchived.asKnown().isPresent) 1 else 0) +
            (if (likeCommentCount.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (openInmailDiscover.asKnown().isPresent) 1 else 0) +
            (if (originalUrl.asKnown().isPresent) 1 else 0) +
            (if (pauseReason.asKnown().isPresent) 1 else 0) +
            (if (premiumOnly.asKnown().isPresent) 1 else 0) +
            (if (prospectExecuted.asKnown().isPresent) 1 else 0) +
            (if (prospectsAdded.asKnown().isPresent) 1 else 0) +
            (if (prospectScrappedCount.asKnown().isPresent) 1 else 0) +
            (if (prospectsSkippedDueToConnectionLevel.asKnown().isPresent) 1 else 0) +
            (if (prospectsSkippedDueToPremiumFilter.asKnown().isPresent) 1 else 0) +
            (if (repliedCount.asKnown().isPresent) 1 else 0) +
            (if (scheduledPauseDate.asKnown().isPresent) 1 else 0) +
            (source.asKnown().getOrNull()?.validity() ?: 0) +
            (if (startedTime.asKnown().isPresent) 1 else 0) +
            (if (stopWhenUnsure.asKnown().isPresent) 1 else 0) +
            (if (totalProspectCount.asKnown().isPresent) 1 else 0) +
            (if (uuid.asKnown().isPresent) 1 else 0) +
            (if (videoMessageSentCount.asKnown().isPresent) 1 else 0) +
            (if (viewedCount.asKnown().isPresent) 1 else 0) +
            (if (voiceMessageSentCount.asKnown().isPresent) 1 else 0)

    class AiInboxManagerSopMode
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val DISABLED = of("DISABLED")

            @JvmField val AUTOPILOT = of("AUTOPILOT")

            @JvmField val COPILOT = of("COPILOT")

            @JvmStatic fun of(value: String) = AiInboxManagerSopMode(JsonField.of(value))
        }

        /** An enum containing [AiInboxManagerSopMode]'s known values. */
        enum class Known {
            DISABLED,
            AUTOPILOT,
            COPILOT,
        }

        /**
         * An enum containing [AiInboxManagerSopMode]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [AiInboxManagerSopMode] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DISABLED,
            AUTOPILOT,
            COPILOT,
            /**
             * An enum member indicating that [AiInboxManagerSopMode] was instantiated with an
             * unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                DISABLED -> Value.DISABLED
                AUTOPILOT -> Value.AUTOPILOT
                COPILOT -> Value.COPILOT
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
         *   known member.
         */
        fun known(): Known =
            when (this) {
                DISABLED -> Known.DISABLED
                AUTOPILOT -> Known.AUTOPILOT
                COPILOT -> Known.COPILOT
                else ->
                    throw SalesrobotDocsInvalidDataException(
                        "Unknown AiInboxManagerSopMode: $value"
                    )
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                SalesrobotDocsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): AiInboxManagerSopMode = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AiInboxManagerSopMode && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class CampaignFamily @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val HYBRID = of("HYBRID")

            @JvmField val NYLAS = of("NYLAS")

            @JvmField val LINKEDIN = of("LINKEDIN")

            @JvmStatic fun of(value: String) = CampaignFamily(JsonField.of(value))
        }

        /** An enum containing [CampaignFamily]'s known values. */
        enum class Known {
            HYBRID,
            NYLAS,
            LINKEDIN,
        }

        /**
         * An enum containing [CampaignFamily]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [CampaignFamily] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HYBRID,
            NYLAS,
            LINKEDIN,
            /**
             * An enum member indicating that [CampaignFamily] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                HYBRID -> Value.HYBRID
                NYLAS -> Value.NYLAS
                LINKEDIN -> Value.LINKEDIN
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
         *   known member.
         */
        fun known(): Known =
            when (this) {
                HYBRID -> Known.HYBRID
                NYLAS -> Known.NYLAS
                LINKEDIN -> Known.LINKEDIN
                else -> throw SalesrobotDocsInvalidDataException("Unknown CampaignFamily: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                SalesrobotDocsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): CampaignFamily = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CampaignFamily && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class CampaignStatus @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val CREATED = of("CREATED")

            @JvmField val STARTED = of("STARTED")

            @JvmField val PAUSED = of("PAUSED")

            @JvmField val COMPLETED = of("COMPLETED")

            @JvmField val MODIFYING = of("MODIFYING")

            @JvmStatic fun of(value: String) = CampaignStatus(JsonField.of(value))
        }

        /** An enum containing [CampaignStatus]'s known values. */
        enum class Known {
            CREATED,
            STARTED,
            PAUSED,
            COMPLETED,
            MODIFYING,
        }

        /**
         * An enum containing [CampaignStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [CampaignStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CREATED,
            STARTED,
            PAUSED,
            COMPLETED,
            MODIFYING,
            /**
             * An enum member indicating that [CampaignStatus] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CREATED -> Value.CREATED
                STARTED -> Value.STARTED
                PAUSED -> Value.PAUSED
                COMPLETED -> Value.COMPLETED
                MODIFYING -> Value.MODIFYING
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
         *   known member.
         */
        fun known(): Known =
            when (this) {
                CREATED -> Known.CREATED
                STARTED -> Known.STARTED
                PAUSED -> Known.PAUSED
                COMPLETED -> Known.COMPLETED
                MODIFYING -> Known.MODIFYING
                else -> throw SalesrobotDocsInvalidDataException("Unknown CampaignStatus: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                SalesrobotDocsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): CampaignStatus = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CampaignStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class CampaignType @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val SALES_GPT_SCRATCH = of("SALES_GPT_SCRATCH")

            @JvmField val SALES_GPT_MESSAGE_TEMPLATE = of("SALES_GPT_MESSAGE_TEMPLATE")

            @JvmField val SALES_GPT_AI = of("SALES_GPT_AI")

            @JvmField val ADVANCED = of("ADVANCED")

            @JvmField val ADVANCED_SEQUENCE = of("ADVANCED_SEQUENCE")

            @JvmStatic fun of(value: String) = CampaignType(JsonField.of(value))
        }

        /** An enum containing [CampaignType]'s known values. */
        enum class Known {
            SALES_GPT_SCRATCH,
            SALES_GPT_MESSAGE_TEMPLATE,
            SALES_GPT_AI,
            ADVANCED,
            ADVANCED_SEQUENCE,
        }

        /**
         * An enum containing [CampaignType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [CampaignType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SALES_GPT_SCRATCH,
            SALES_GPT_MESSAGE_TEMPLATE,
            SALES_GPT_AI,
            ADVANCED,
            ADVANCED_SEQUENCE,
            /**
             * An enum member indicating that [CampaignType] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                SALES_GPT_SCRATCH -> Value.SALES_GPT_SCRATCH
                SALES_GPT_MESSAGE_TEMPLATE -> Value.SALES_GPT_MESSAGE_TEMPLATE
                SALES_GPT_AI -> Value.SALES_GPT_AI
                ADVANCED -> Value.ADVANCED
                ADVANCED_SEQUENCE -> Value.ADVANCED_SEQUENCE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
         *   known member.
         */
        fun known(): Known =
            when (this) {
                SALES_GPT_SCRATCH -> Known.SALES_GPT_SCRATCH
                SALES_GPT_MESSAGE_TEMPLATE -> Known.SALES_GPT_MESSAGE_TEMPLATE
                SALES_GPT_AI -> Known.SALES_GPT_AI
                ADVANCED -> Known.ADVANCED
                ADVANCED_SEQUENCE -> Known.ADVANCED_SEQUENCE
                else -> throw SalesrobotDocsInvalidDataException("Unknown CampaignType: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                SalesrobotDocsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): CampaignType = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CampaignType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Source @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val IMPORTED_FROM_LINKEDIN_SEARCH = of("IMPORTED_FROM_LINKEDIN_SEARCH")

            @JvmField val IMPORTED_FROM_SALESNAV_SEARCH = of("IMPORTED_FROM_SALESNAV_SEARCH")

            @JvmField val IMPORTED_FROM_CSV = of("IMPORTED_FROM_CSV")

            @JvmField val IMPORTED_FROM_HASHTAG_SEARCH = of("IMPORTED_FROM_HASHTAG_SEARCH")

            @JvmField val IMPORTED_FROM_PROSPECT_POOL = of("IMPORTED_FROM_PROSPECT_POOL")

            @JvmField val IMPORTED_FROM_POST_COMMENTS = of("IMPORTED_FROM_POST_COMMENTS")

            @JvmField val IMPORTED_FROM_POST_REACTIONS = of("IMPORTED_FROM_POST_REACTIONS")

            @JvmField val IMPORTED_FROM_GROUP_SEARCH = of("IMPORTED_FROM_GROUP_SEARCH")

            @JvmField val IMPORTED_FROM_RECRUITER_LITE = of("IMPORTED_FROM_RECRUITER_LITE")

            @JvmField val IMPORTED_FROM_LINKEDIN_EVENT = of("IMPORTED_FROM_LINKEDIN_EVENT")

            @JvmField val IMPORTED_FROM_SAVED_CONTACT = of("IMPORTED_FROM_SAVED_CONTACT")

            @JvmField val IMPORTED_FROM_LOOKALIKE_SEARCH = of("IMPORTED_FROM_LOOKALIKE_SEARCH")

            @JvmField val IMPORTED_FROM_RECRUITER_SEARCH = of("IMPORTED_FROM_RECRUITER_SEARCH")

            @JvmField val IMPORTED_FROM_LEADLIST = of("IMPORTED_FROM_LEADLIST")

            @JvmStatic fun of(value: String) = Source(JsonField.of(value))
        }

        /** An enum containing [Source]'s known values. */
        enum class Known {
            IMPORTED_FROM_LINKEDIN_SEARCH,
            IMPORTED_FROM_SALESNAV_SEARCH,
            IMPORTED_FROM_CSV,
            IMPORTED_FROM_HASHTAG_SEARCH,
            IMPORTED_FROM_PROSPECT_POOL,
            IMPORTED_FROM_POST_COMMENTS,
            IMPORTED_FROM_POST_REACTIONS,
            IMPORTED_FROM_GROUP_SEARCH,
            IMPORTED_FROM_RECRUITER_LITE,
            IMPORTED_FROM_LINKEDIN_EVENT,
            IMPORTED_FROM_SAVED_CONTACT,
            IMPORTED_FROM_LOOKALIKE_SEARCH,
            IMPORTED_FROM_RECRUITER_SEARCH,
            IMPORTED_FROM_LEADLIST,
        }

        /**
         * An enum containing [Source]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Source] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            IMPORTED_FROM_LINKEDIN_SEARCH,
            IMPORTED_FROM_SALESNAV_SEARCH,
            IMPORTED_FROM_CSV,
            IMPORTED_FROM_HASHTAG_SEARCH,
            IMPORTED_FROM_PROSPECT_POOL,
            IMPORTED_FROM_POST_COMMENTS,
            IMPORTED_FROM_POST_REACTIONS,
            IMPORTED_FROM_GROUP_SEARCH,
            IMPORTED_FROM_RECRUITER_LITE,
            IMPORTED_FROM_LINKEDIN_EVENT,
            IMPORTED_FROM_SAVED_CONTACT,
            IMPORTED_FROM_LOOKALIKE_SEARCH,
            IMPORTED_FROM_RECRUITER_SEARCH,
            IMPORTED_FROM_LEADLIST,
            /** An enum member indicating that [Source] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                IMPORTED_FROM_LINKEDIN_SEARCH -> Value.IMPORTED_FROM_LINKEDIN_SEARCH
                IMPORTED_FROM_SALESNAV_SEARCH -> Value.IMPORTED_FROM_SALESNAV_SEARCH
                IMPORTED_FROM_CSV -> Value.IMPORTED_FROM_CSV
                IMPORTED_FROM_HASHTAG_SEARCH -> Value.IMPORTED_FROM_HASHTAG_SEARCH
                IMPORTED_FROM_PROSPECT_POOL -> Value.IMPORTED_FROM_PROSPECT_POOL
                IMPORTED_FROM_POST_COMMENTS -> Value.IMPORTED_FROM_POST_COMMENTS
                IMPORTED_FROM_POST_REACTIONS -> Value.IMPORTED_FROM_POST_REACTIONS
                IMPORTED_FROM_GROUP_SEARCH -> Value.IMPORTED_FROM_GROUP_SEARCH
                IMPORTED_FROM_RECRUITER_LITE -> Value.IMPORTED_FROM_RECRUITER_LITE
                IMPORTED_FROM_LINKEDIN_EVENT -> Value.IMPORTED_FROM_LINKEDIN_EVENT
                IMPORTED_FROM_SAVED_CONTACT -> Value.IMPORTED_FROM_SAVED_CONTACT
                IMPORTED_FROM_LOOKALIKE_SEARCH -> Value.IMPORTED_FROM_LOOKALIKE_SEARCH
                IMPORTED_FROM_RECRUITER_SEARCH -> Value.IMPORTED_FROM_RECRUITER_SEARCH
                IMPORTED_FROM_LEADLIST -> Value.IMPORTED_FROM_LEADLIST
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
         *   known member.
         */
        fun known(): Known =
            when (this) {
                IMPORTED_FROM_LINKEDIN_SEARCH -> Known.IMPORTED_FROM_LINKEDIN_SEARCH
                IMPORTED_FROM_SALESNAV_SEARCH -> Known.IMPORTED_FROM_SALESNAV_SEARCH
                IMPORTED_FROM_CSV -> Known.IMPORTED_FROM_CSV
                IMPORTED_FROM_HASHTAG_SEARCH -> Known.IMPORTED_FROM_HASHTAG_SEARCH
                IMPORTED_FROM_PROSPECT_POOL -> Known.IMPORTED_FROM_PROSPECT_POOL
                IMPORTED_FROM_POST_COMMENTS -> Known.IMPORTED_FROM_POST_COMMENTS
                IMPORTED_FROM_POST_REACTIONS -> Known.IMPORTED_FROM_POST_REACTIONS
                IMPORTED_FROM_GROUP_SEARCH -> Known.IMPORTED_FROM_GROUP_SEARCH
                IMPORTED_FROM_RECRUITER_LITE -> Known.IMPORTED_FROM_RECRUITER_LITE
                IMPORTED_FROM_LINKEDIN_EVENT -> Known.IMPORTED_FROM_LINKEDIN_EVENT
                IMPORTED_FROM_SAVED_CONTACT -> Known.IMPORTED_FROM_SAVED_CONTACT
                IMPORTED_FROM_LOOKALIKE_SEARCH -> Known.IMPORTED_FROM_LOOKALIKE_SEARCH
                IMPORTED_FROM_RECRUITER_SEARCH -> Known.IMPORTED_FROM_RECRUITER_SEARCH
                IMPORTED_FROM_LEADLIST -> Known.IMPORTED_FROM_LEADLIST
                else -> throw SalesrobotDocsInvalidDataException("Unknown Source: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                SalesrobotDocsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Source = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Source && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignDto &&
            acceptedConnectionLevels == other.acceptedConnectionLevels &&
            aiFilterEnabled == other.aiFilterEnabled &&
            aiFilterId == other.aiFilterId &&
            aiFilterName == other.aiFilterName &&
            aiInboxManagerSopMode == other.aiInboxManagerSopMode &&
            aiReplySopUuid == other.aiReplySopUuid &&
            aiUnsureNotificationEmail == other.aiUnsureNotificationEmail &&
            blackListedCount == other.blackListedCount &&
            calendlyMeetingBookingEnabled == other.calendlyMeetingBookingEnabled &&
            calendlyMeetingsBookedCount == other.calendlyMeetingsBookedCount &&
            calendlyProposalsSentCount == other.calendlyProposalsSentCount &&
            campaignFamily == other.campaignFamily &&
            campaignProgress == other.campaignProgress &&
            campaignStatus == other.campaignStatus &&
            campaignType == other.campaignType &&
            canBeStarted == other.canBeStarted &&
            collectContactInfo == other.collectContactInfo &&
            connectionFailedCount == other.connectionFailedCount &&
            connectionRequestAcceptedCount == other.connectionRequestAcceptedCount &&
            connectionRequestSentCount == other.connectionRequestSentCount &&
            continueStartedCampaign == other.continueStartedCampaign &&
            dontAddIfInAnotherLinkedinAccountForMyUser ==
                other.dontAddIfInAnotherLinkedinAccountForMyUser &&
            duplicateProspectsSkipped == other.duplicateProspectsSkipped &&
            emailFollowUpsCount == other.emailFollowUpsCount &&
            emailRepliedCount == other.emailRepliedCount &&
            endorseCount == other.endorseCount &&
            enrichData == other.enrichData &&
            eventMessageSentCount == other.eventMessageSentCount &&
            eventMessagingEnabled == other.eventMessagingEnabled &&
            failureCount == other.failureCount &&
            fetchAllAtOnce == other.fetchAllAtOnce &&
            fetchFinished == other.fetchFinished &&
            firstEmailSentCount == other.firstEmailSentCount &&
            followCount == other.followCount &&
            followUpSentCount == other.followUpSentCount &&
            followUpsFailedCount == other.followUpsFailedCount &&
            groupMessageAcceptedCount == other.groupMessageAcceptedCount &&
            groupMessageSentCount == other.groupMessageSentCount &&
            groupMessagingEnabled == other.groupMessagingEnabled &&
            importFailed == other.importFailed &&
            importFailureReason == other.importFailureReason &&
            inMailCampaign == other.inMailCampaign &&
            inMailMessageCount == other.inMailMessageCount &&
            inviteToEventCount == other.inviteToEventCount &&
            isArchived == other.isArchived &&
            likeCommentCount == other.likeCommentCount &&
            name == other.name &&
            openInmailDiscover == other.openInmailDiscover &&
            originalUrl == other.originalUrl &&
            pauseReason == other.pauseReason &&
            premiumOnly == other.premiumOnly &&
            prospectExecuted == other.prospectExecuted &&
            prospectsAdded == other.prospectsAdded &&
            prospectScrappedCount == other.prospectScrappedCount &&
            prospectsSkippedDueToConnectionLevel == other.prospectsSkippedDueToConnectionLevel &&
            prospectsSkippedDueToPremiumFilter == other.prospectsSkippedDueToPremiumFilter &&
            repliedCount == other.repliedCount &&
            scheduledPauseDate == other.scheduledPauseDate &&
            source == other.source &&
            startedTime == other.startedTime &&
            stopWhenUnsure == other.stopWhenUnsure &&
            totalProspectCount == other.totalProspectCount &&
            uuid == other.uuid &&
            videoMessageSentCount == other.videoMessageSentCount &&
            viewedCount == other.viewedCount &&
            voiceMessageSentCount == other.voiceMessageSentCount &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            acceptedConnectionLevels,
            aiFilterEnabled,
            aiFilterId,
            aiFilterName,
            aiInboxManagerSopMode,
            aiReplySopUuid,
            aiUnsureNotificationEmail,
            blackListedCount,
            calendlyMeetingBookingEnabled,
            calendlyMeetingsBookedCount,
            calendlyProposalsSentCount,
            campaignFamily,
            campaignProgress,
            campaignStatus,
            campaignType,
            canBeStarted,
            collectContactInfo,
            connectionFailedCount,
            connectionRequestAcceptedCount,
            connectionRequestSentCount,
            continueStartedCampaign,
            dontAddIfInAnotherLinkedinAccountForMyUser,
            duplicateProspectsSkipped,
            emailFollowUpsCount,
            emailRepliedCount,
            endorseCount,
            enrichData,
            eventMessageSentCount,
            eventMessagingEnabled,
            failureCount,
            fetchAllAtOnce,
            fetchFinished,
            firstEmailSentCount,
            followCount,
            followUpSentCount,
            followUpsFailedCount,
            groupMessageAcceptedCount,
            groupMessageSentCount,
            groupMessagingEnabled,
            importFailed,
            importFailureReason,
            inMailCampaign,
            inMailMessageCount,
            inviteToEventCount,
            isArchived,
            likeCommentCount,
            name,
            openInmailDiscover,
            originalUrl,
            pauseReason,
            premiumOnly,
            prospectExecuted,
            prospectsAdded,
            prospectScrappedCount,
            prospectsSkippedDueToConnectionLevel,
            prospectsSkippedDueToPremiumFilter,
            repliedCount,
            scheduledPauseDate,
            source,
            startedTime,
            stopWhenUnsure,
            totalProspectCount,
            uuid,
            videoMessageSentCount,
            viewedCount,
            voiceMessageSentCount,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CampaignDto{acceptedConnectionLevels=$acceptedConnectionLevels, aiFilterEnabled=$aiFilterEnabled, aiFilterId=$aiFilterId, aiFilterName=$aiFilterName, aiInboxManagerSopMode=$aiInboxManagerSopMode, aiReplySopUuid=$aiReplySopUuid, aiUnsureNotificationEmail=$aiUnsureNotificationEmail, blackListedCount=$blackListedCount, calendlyMeetingBookingEnabled=$calendlyMeetingBookingEnabled, calendlyMeetingsBookedCount=$calendlyMeetingsBookedCount, calendlyProposalsSentCount=$calendlyProposalsSentCount, campaignFamily=$campaignFamily, campaignProgress=$campaignProgress, campaignStatus=$campaignStatus, campaignType=$campaignType, canBeStarted=$canBeStarted, collectContactInfo=$collectContactInfo, connectionFailedCount=$connectionFailedCount, connectionRequestAcceptedCount=$connectionRequestAcceptedCount, connectionRequestSentCount=$connectionRequestSentCount, continueStartedCampaign=$continueStartedCampaign, dontAddIfInAnotherLinkedinAccountForMyUser=$dontAddIfInAnotherLinkedinAccountForMyUser, duplicateProspectsSkipped=$duplicateProspectsSkipped, emailFollowUpsCount=$emailFollowUpsCount, emailRepliedCount=$emailRepliedCount, endorseCount=$endorseCount, enrichData=$enrichData, eventMessageSentCount=$eventMessageSentCount, eventMessagingEnabled=$eventMessagingEnabled, failureCount=$failureCount, fetchAllAtOnce=$fetchAllAtOnce, fetchFinished=$fetchFinished, firstEmailSentCount=$firstEmailSentCount, followCount=$followCount, followUpSentCount=$followUpSentCount, followUpsFailedCount=$followUpsFailedCount, groupMessageAcceptedCount=$groupMessageAcceptedCount, groupMessageSentCount=$groupMessageSentCount, groupMessagingEnabled=$groupMessagingEnabled, importFailed=$importFailed, importFailureReason=$importFailureReason, inMailCampaign=$inMailCampaign, inMailMessageCount=$inMailMessageCount, inviteToEventCount=$inviteToEventCount, isArchived=$isArchived, likeCommentCount=$likeCommentCount, name=$name, openInmailDiscover=$openInmailDiscover, originalUrl=$originalUrl, pauseReason=$pauseReason, premiumOnly=$premiumOnly, prospectExecuted=$prospectExecuted, prospectsAdded=$prospectsAdded, prospectScrappedCount=$prospectScrappedCount, prospectsSkippedDueToConnectionLevel=$prospectsSkippedDueToConnectionLevel, prospectsSkippedDueToPremiumFilter=$prospectsSkippedDueToPremiumFilter, repliedCount=$repliedCount, scheduledPauseDate=$scheduledPauseDate, source=$source, startedTime=$startedTime, stopWhenUnsure=$stopWhenUnsure, totalProspectCount=$totalProspectCount, uuid=$uuid, videoMessageSentCount=$videoMessageSentCount, viewedCount=$viewedCount, voiceMessageSentCount=$voiceMessageSentCount, additionalProperties=$additionalProperties}"
}
