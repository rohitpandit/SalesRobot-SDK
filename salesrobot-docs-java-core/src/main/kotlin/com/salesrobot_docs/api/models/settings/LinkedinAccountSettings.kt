// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.settings

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

class LinkedinAccountSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val automatedAcceptConnections: JsonField<Boolean>,
    private val automatedConnectSuggested: JsonField<Boolean>,
    private val automatedWarmUp: JsonField<Boolean>,
    private val automatedWarmUpEndValue: JsonField<Int>,
    private val automatedWarmUpEndValueInMail: JsonField<Int>,
    private val automatedWarmUpFrequency: JsonField<Int>,
    private val automatedWarmUpFrequencyInMail: JsonField<Int>,
    private val automatedWarmUpInMail: JsonField<Boolean>,
    private val automatedWarmUpStepValue: JsonField<Int>,
    private val automatedWarmUpStepValueInMail: JsonField<Int>,
    private val customerSuccessReportSendAll: JsonField<Boolean>,
    private val dailyConnectQuota: JsonField<Int>,
    private val dailyEmailMessageQuota: JsonField<Int>,
    private val dailyEndorsementQuota: JsonField<Int>,
    private val dailyFollowQuota: JsonField<Int>,
    private val dailyInMailMessageQuota: JsonField<Int>,
    private val dailyInviteToEventQuota: JsonField<Int>,
    private val dailyLikeCommentQuota: JsonField<Int>,
    private val dailyMailQuota: JsonField<Int>,
    private val dailyMessageFromEventsQuota: JsonField<Int>,
    private val dailyMessageFromGroupsQuota: JsonField<Int>,
    private val dailyMessageQuota: JsonField<Int>,
    private val dailyVideoMessageQuota: JsonField<Int>,
    private val dailyViewQuota: JsonField<Int>,
    private val dailyVoiceMessageQuota: JsonField<Int>,
    private val dailyWithdrawConnectionQuota: JsonField<Int>,
    private val deleteLastValue: JsonField<Int>,
    private val deleteOldPending: JsonField<Boolean>,
    private val disableDataEnrichment: JsonField<Boolean>,
    private val dontAddIfInSameCustomer: JsonField<Boolean>,
    private val dontAddIfInSameLinkedinTag: JsonField<Boolean>,
    private val maxNoOfActions: JsonField<Int>,
    private val maxNoOfDays: JsonField<Int>,
    private val maxNoOfHours: JsonField<Int>,
    private val reportEmail: JsonField<String>,
    private val safeLimits: JsonField<String>,
    private val safeModeEnabled: JsonField<Boolean>,
    private val sendConnectionRequestWithoutMessage: JsonField<Boolean>,
    private val sendCustomerSuccessReport: JsonField<Boolean>,
    private val sendIntegryEmailNotification: JsonField<Boolean>,
    private val sendUsingSalesNav: JsonField<Boolean>,
    private val skipProfilesWithoutProfilePhotos: JsonField<Boolean>,
    private val superSafeMode: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("automatedAcceptConnections")
        @ExcludeMissing
        automatedAcceptConnections: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("automatedConnectSuggested")
        @ExcludeMissing
        automatedConnectSuggested: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("automatedWarmUp")
        @ExcludeMissing
        automatedWarmUp: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpEndValue")
        @ExcludeMissing
        automatedWarmUpEndValue: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpEndValueInMail")
        @ExcludeMissing
        automatedWarmUpEndValueInMail: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpFrequency")
        @ExcludeMissing
        automatedWarmUpFrequency: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpFrequencyInMail")
        @ExcludeMissing
        automatedWarmUpFrequencyInMail: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpInMail")
        @ExcludeMissing
        automatedWarmUpInMail: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpStepValue")
        @ExcludeMissing
        automatedWarmUpStepValue: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("automatedWarmUpStepValueInMail")
        @ExcludeMissing
        automatedWarmUpStepValueInMail: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("customerSuccessReportSendAll")
        @ExcludeMissing
        customerSuccessReportSendAll: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("dailyConnectQuota")
        @ExcludeMissing
        dailyConnectQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyEmailMessageQuota")
        @ExcludeMissing
        dailyEmailMessageQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyEndorsementQuota")
        @ExcludeMissing
        dailyEndorsementQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyFollowQuota")
        @ExcludeMissing
        dailyFollowQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyInMailMessageQuota")
        @ExcludeMissing
        dailyInMailMessageQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyInviteToEventQuota")
        @ExcludeMissing
        dailyInviteToEventQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyLikeCommentQuota")
        @ExcludeMissing
        dailyLikeCommentQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyMailQuota")
        @ExcludeMissing
        dailyMailQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyMessageFromEventsQuota")
        @ExcludeMissing
        dailyMessageFromEventsQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyMessageFromGroupsQuota")
        @ExcludeMissing
        dailyMessageFromGroupsQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyMessageQuota")
        @ExcludeMissing
        dailyMessageQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyVideoMessageQuota")
        @ExcludeMissing
        dailyVideoMessageQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyViewQuota")
        @ExcludeMissing
        dailyViewQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyVoiceMessageQuota")
        @ExcludeMissing
        dailyVoiceMessageQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("dailyWithdrawConnectionQuota")
        @ExcludeMissing
        dailyWithdrawConnectionQuota: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("deleteLastValue")
        @ExcludeMissing
        deleteLastValue: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("deleteOldPending")
        @ExcludeMissing
        deleteOldPending: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("disableDataEnrichment")
        @ExcludeMissing
        disableDataEnrichment: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("dontAddIfInSameCustomer")
        @ExcludeMissing
        dontAddIfInSameCustomer: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("dontAddIfInSameLinkedinTag")
        @ExcludeMissing
        dontAddIfInSameLinkedinTag: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("maxNoOfActions")
        @ExcludeMissing
        maxNoOfActions: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("maxNoOfDays") @ExcludeMissing maxNoOfDays: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("maxNoOfHours")
        @ExcludeMissing
        maxNoOfHours: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("reportEmail")
        @ExcludeMissing
        reportEmail: JsonField<String> = JsonMissing.of(),
        @JsonProperty("safeLimits")
        @ExcludeMissing
        safeLimits: JsonField<String> = JsonMissing.of(),
        @JsonProperty("safeModeEnabled")
        @ExcludeMissing
        safeModeEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sendConnectionRequestWithoutMessage")
        @ExcludeMissing
        sendConnectionRequestWithoutMessage: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sendCustomerSuccessReport")
        @ExcludeMissing
        sendCustomerSuccessReport: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sendIntegryEmailNotification")
        @ExcludeMissing
        sendIntegryEmailNotification: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sendUsingSalesNav")
        @ExcludeMissing
        sendUsingSalesNav: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("skipProfilesWithoutProfilePhotos")
        @ExcludeMissing
        skipProfilesWithoutProfilePhotos: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("superSafeMode")
        @ExcludeMissing
        superSafeMode: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        automatedAcceptConnections,
        automatedConnectSuggested,
        automatedWarmUp,
        automatedWarmUpEndValue,
        automatedWarmUpEndValueInMail,
        automatedWarmUpFrequency,
        automatedWarmUpFrequencyInMail,
        automatedWarmUpInMail,
        automatedWarmUpStepValue,
        automatedWarmUpStepValueInMail,
        customerSuccessReportSendAll,
        dailyConnectQuota,
        dailyEmailMessageQuota,
        dailyEndorsementQuota,
        dailyFollowQuota,
        dailyInMailMessageQuota,
        dailyInviteToEventQuota,
        dailyLikeCommentQuota,
        dailyMailQuota,
        dailyMessageFromEventsQuota,
        dailyMessageFromGroupsQuota,
        dailyMessageQuota,
        dailyVideoMessageQuota,
        dailyViewQuota,
        dailyVoiceMessageQuota,
        dailyWithdrawConnectionQuota,
        deleteLastValue,
        deleteOldPending,
        disableDataEnrichment,
        dontAddIfInSameCustomer,
        dontAddIfInSameLinkedinTag,
        maxNoOfActions,
        maxNoOfDays,
        maxNoOfHours,
        reportEmail,
        safeLimits,
        safeModeEnabled,
        sendConnectionRequestWithoutMessage,
        sendCustomerSuccessReport,
        sendIntegryEmailNotification,
        sendUsingSalesNav,
        skipProfilesWithoutProfilePhotos,
        superSafeMode,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedAcceptConnections(): Optional<Boolean> =
        automatedAcceptConnections.getOptional("automatedAcceptConnections")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedConnectSuggested(): Optional<Boolean> =
        automatedConnectSuggested.getOptional("automatedConnectSuggested")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUp(): Optional<Boolean> = automatedWarmUp.getOptional("automatedWarmUp")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpEndValue(): Optional<Int> =
        automatedWarmUpEndValue.getOptional("automatedWarmUpEndValue")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpEndValueInMail(): Optional<Int> =
        automatedWarmUpEndValueInMail.getOptional("automatedWarmUpEndValueInMail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpFrequency(): Optional<Int> =
        automatedWarmUpFrequency.getOptional("automatedWarmUpFrequency")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpFrequencyInMail(): Optional<Int> =
        automatedWarmUpFrequencyInMail.getOptional("automatedWarmUpFrequencyInMail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpInMail(): Optional<Boolean> =
        automatedWarmUpInMail.getOptional("automatedWarmUpInMail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpStepValue(): Optional<Int> =
        automatedWarmUpStepValue.getOptional("automatedWarmUpStepValue")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun automatedWarmUpStepValueInMail(): Optional<Int> =
        automatedWarmUpStepValueInMail.getOptional("automatedWarmUpStepValueInMail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customerSuccessReportSendAll(): Optional<Boolean> =
        customerSuccessReportSendAll.getOptional("customerSuccessReportSendAll")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyConnectQuota(): Optional<Int> = dailyConnectQuota.getOptional("dailyConnectQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyEmailMessageQuota(): Optional<Int> =
        dailyEmailMessageQuota.getOptional("dailyEmailMessageQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyEndorsementQuota(): Optional<Int> =
        dailyEndorsementQuota.getOptional("dailyEndorsementQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyFollowQuota(): Optional<Int> = dailyFollowQuota.getOptional("dailyFollowQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyInMailMessageQuota(): Optional<Int> =
        dailyInMailMessageQuota.getOptional("dailyInMailMessageQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyInviteToEventQuota(): Optional<Int> =
        dailyInviteToEventQuota.getOptional("dailyInviteToEventQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyLikeCommentQuota(): Optional<Int> =
        dailyLikeCommentQuota.getOptional("dailyLikeCommentQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyMailQuota(): Optional<Int> = dailyMailQuota.getOptional("dailyMailQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyMessageFromEventsQuota(): Optional<Int> =
        dailyMessageFromEventsQuota.getOptional("dailyMessageFromEventsQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyMessageFromGroupsQuota(): Optional<Int> =
        dailyMessageFromGroupsQuota.getOptional("dailyMessageFromGroupsQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyMessageQuota(): Optional<Int> = dailyMessageQuota.getOptional("dailyMessageQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyVideoMessageQuota(): Optional<Int> =
        dailyVideoMessageQuota.getOptional("dailyVideoMessageQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyViewQuota(): Optional<Int> = dailyViewQuota.getOptional("dailyViewQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyVoiceMessageQuota(): Optional<Int> =
        dailyVoiceMessageQuota.getOptional("dailyVoiceMessageQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dailyWithdrawConnectionQuota(): Optional<Int> =
        dailyWithdrawConnectionQuota.getOptional("dailyWithdrawConnectionQuota")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun deleteLastValue(): Optional<Int> = deleteLastValue.getOptional("deleteLastValue")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun deleteOldPending(): Optional<Boolean> = deleteOldPending.getOptional("deleteOldPending")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun disableDataEnrichment(): Optional<Boolean> =
        disableDataEnrichment.getOptional("disableDataEnrichment")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dontAddIfInSameCustomer(): Optional<Boolean> =
        dontAddIfInSameCustomer.getOptional("dontAddIfInSameCustomer")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dontAddIfInSameLinkedinTag(): Optional<Boolean> =
        dontAddIfInSameLinkedinTag.getOptional("dontAddIfInSameLinkedinTag")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxNoOfActions(): Optional<Int> = maxNoOfActions.getOptional("maxNoOfActions")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxNoOfDays(): Optional<Int> = maxNoOfDays.getOptional("maxNoOfDays")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxNoOfHours(): Optional<Int> = maxNoOfHours.getOptional("maxNoOfHours")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun reportEmail(): Optional<String> = reportEmail.getOptional("reportEmail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun safeLimits(): Optional<String> = safeLimits.getOptional("safeLimits")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun safeModeEnabled(): Optional<Boolean> = safeModeEnabled.getOptional("safeModeEnabled")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendConnectionRequestWithoutMessage(): Optional<Boolean> =
        sendConnectionRequestWithoutMessage.getOptional("sendConnectionRequestWithoutMessage")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendCustomerSuccessReport(): Optional<Boolean> =
        sendCustomerSuccessReport.getOptional("sendCustomerSuccessReport")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendIntegryEmailNotification(): Optional<Boolean> =
        sendIntegryEmailNotification.getOptional("sendIntegryEmailNotification")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendUsingSalesNav(): Optional<Boolean> = sendUsingSalesNav.getOptional("sendUsingSalesNav")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun skipProfilesWithoutProfilePhotos(): Optional<Boolean> =
        skipProfilesWithoutProfilePhotos.getOptional("skipProfilesWithoutProfilePhotos")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun superSafeMode(): Optional<Boolean> = superSafeMode.getOptional("superSafeMode")

    /**
     * Returns the raw JSON value of [automatedAcceptConnections].
     *
     * Unlike [automatedAcceptConnections], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedAcceptConnections")
    @ExcludeMissing
    fun _automatedAcceptConnections(): JsonField<Boolean> = automatedAcceptConnections

    /**
     * Returns the raw JSON value of [automatedConnectSuggested].
     *
     * Unlike [automatedConnectSuggested], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedConnectSuggested")
    @ExcludeMissing
    fun _automatedConnectSuggested(): JsonField<Boolean> = automatedConnectSuggested

    /**
     * Returns the raw JSON value of [automatedWarmUp].
     *
     * Unlike [automatedWarmUp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("automatedWarmUp")
    @ExcludeMissing
    fun _automatedWarmUp(): JsonField<Boolean> = automatedWarmUp

    /**
     * Returns the raw JSON value of [automatedWarmUpEndValue].
     *
     * Unlike [automatedWarmUpEndValue], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedWarmUpEndValue")
    @ExcludeMissing
    fun _automatedWarmUpEndValue(): JsonField<Int> = automatedWarmUpEndValue

    /**
     * Returns the raw JSON value of [automatedWarmUpEndValueInMail].
     *
     * Unlike [automatedWarmUpEndValueInMail], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedWarmUpEndValueInMail")
    @ExcludeMissing
    fun _automatedWarmUpEndValueInMail(): JsonField<Int> = automatedWarmUpEndValueInMail

    /**
     * Returns the raw JSON value of [automatedWarmUpFrequency].
     *
     * Unlike [automatedWarmUpFrequency], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedWarmUpFrequency")
    @ExcludeMissing
    fun _automatedWarmUpFrequency(): JsonField<Int> = automatedWarmUpFrequency

    /**
     * Returns the raw JSON value of [automatedWarmUpFrequencyInMail].
     *
     * Unlike [automatedWarmUpFrequencyInMail], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedWarmUpFrequencyInMail")
    @ExcludeMissing
    fun _automatedWarmUpFrequencyInMail(): JsonField<Int> = automatedWarmUpFrequencyInMail

    /**
     * Returns the raw JSON value of [automatedWarmUpInMail].
     *
     * Unlike [automatedWarmUpInMail], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("automatedWarmUpInMail")
    @ExcludeMissing
    fun _automatedWarmUpInMail(): JsonField<Boolean> = automatedWarmUpInMail

    /**
     * Returns the raw JSON value of [automatedWarmUpStepValue].
     *
     * Unlike [automatedWarmUpStepValue], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedWarmUpStepValue")
    @ExcludeMissing
    fun _automatedWarmUpStepValue(): JsonField<Int> = automatedWarmUpStepValue

    /**
     * Returns the raw JSON value of [automatedWarmUpStepValueInMail].
     *
     * Unlike [automatedWarmUpStepValueInMail], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("automatedWarmUpStepValueInMail")
    @ExcludeMissing
    fun _automatedWarmUpStepValueInMail(): JsonField<Int> = automatedWarmUpStepValueInMail

    /**
     * Returns the raw JSON value of [customerSuccessReportSendAll].
     *
     * Unlike [customerSuccessReportSendAll], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("customerSuccessReportSendAll")
    @ExcludeMissing
    fun _customerSuccessReportSendAll(): JsonField<Boolean> = customerSuccessReportSendAll

    /**
     * Returns the raw JSON value of [dailyConnectQuota].
     *
     * Unlike [dailyConnectQuota], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("dailyConnectQuota")
    @ExcludeMissing
    fun _dailyConnectQuota(): JsonField<Int> = dailyConnectQuota

    /**
     * Returns the raw JSON value of [dailyEmailMessageQuota].
     *
     * Unlike [dailyEmailMessageQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyEmailMessageQuota")
    @ExcludeMissing
    fun _dailyEmailMessageQuota(): JsonField<Int> = dailyEmailMessageQuota

    /**
     * Returns the raw JSON value of [dailyEndorsementQuota].
     *
     * Unlike [dailyEndorsementQuota], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("dailyEndorsementQuota")
    @ExcludeMissing
    fun _dailyEndorsementQuota(): JsonField<Int> = dailyEndorsementQuota

    /**
     * Returns the raw JSON value of [dailyFollowQuota].
     *
     * Unlike [dailyFollowQuota], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("dailyFollowQuota")
    @ExcludeMissing
    fun _dailyFollowQuota(): JsonField<Int> = dailyFollowQuota

    /**
     * Returns the raw JSON value of [dailyInMailMessageQuota].
     *
     * Unlike [dailyInMailMessageQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyInMailMessageQuota")
    @ExcludeMissing
    fun _dailyInMailMessageQuota(): JsonField<Int> = dailyInMailMessageQuota

    /**
     * Returns the raw JSON value of [dailyInviteToEventQuota].
     *
     * Unlike [dailyInviteToEventQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyInviteToEventQuota")
    @ExcludeMissing
    fun _dailyInviteToEventQuota(): JsonField<Int> = dailyInviteToEventQuota

    /**
     * Returns the raw JSON value of [dailyLikeCommentQuota].
     *
     * Unlike [dailyLikeCommentQuota], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("dailyLikeCommentQuota")
    @ExcludeMissing
    fun _dailyLikeCommentQuota(): JsonField<Int> = dailyLikeCommentQuota

    /**
     * Returns the raw JSON value of [dailyMailQuota].
     *
     * Unlike [dailyMailQuota], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dailyMailQuota")
    @ExcludeMissing
    fun _dailyMailQuota(): JsonField<Int> = dailyMailQuota

    /**
     * Returns the raw JSON value of [dailyMessageFromEventsQuota].
     *
     * Unlike [dailyMessageFromEventsQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyMessageFromEventsQuota")
    @ExcludeMissing
    fun _dailyMessageFromEventsQuota(): JsonField<Int> = dailyMessageFromEventsQuota

    /**
     * Returns the raw JSON value of [dailyMessageFromGroupsQuota].
     *
     * Unlike [dailyMessageFromGroupsQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyMessageFromGroupsQuota")
    @ExcludeMissing
    fun _dailyMessageFromGroupsQuota(): JsonField<Int> = dailyMessageFromGroupsQuota

    /**
     * Returns the raw JSON value of [dailyMessageQuota].
     *
     * Unlike [dailyMessageQuota], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("dailyMessageQuota")
    @ExcludeMissing
    fun _dailyMessageQuota(): JsonField<Int> = dailyMessageQuota

    /**
     * Returns the raw JSON value of [dailyVideoMessageQuota].
     *
     * Unlike [dailyVideoMessageQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyVideoMessageQuota")
    @ExcludeMissing
    fun _dailyVideoMessageQuota(): JsonField<Int> = dailyVideoMessageQuota

    /**
     * Returns the raw JSON value of [dailyViewQuota].
     *
     * Unlike [dailyViewQuota], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dailyViewQuota")
    @ExcludeMissing
    fun _dailyViewQuota(): JsonField<Int> = dailyViewQuota

    /**
     * Returns the raw JSON value of [dailyVoiceMessageQuota].
     *
     * Unlike [dailyVoiceMessageQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyVoiceMessageQuota")
    @ExcludeMissing
    fun _dailyVoiceMessageQuota(): JsonField<Int> = dailyVoiceMessageQuota

    /**
     * Returns the raw JSON value of [dailyWithdrawConnectionQuota].
     *
     * Unlike [dailyWithdrawConnectionQuota], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dailyWithdrawConnectionQuota")
    @ExcludeMissing
    fun _dailyWithdrawConnectionQuota(): JsonField<Int> = dailyWithdrawConnectionQuota

    /**
     * Returns the raw JSON value of [deleteLastValue].
     *
     * Unlike [deleteLastValue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("deleteLastValue")
    @ExcludeMissing
    fun _deleteLastValue(): JsonField<Int> = deleteLastValue

    /**
     * Returns the raw JSON value of [deleteOldPending].
     *
     * Unlike [deleteOldPending], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("deleteOldPending")
    @ExcludeMissing
    fun _deleteOldPending(): JsonField<Boolean> = deleteOldPending

    /**
     * Returns the raw JSON value of [disableDataEnrichment].
     *
     * Unlike [disableDataEnrichment], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("disableDataEnrichment")
    @ExcludeMissing
    fun _disableDataEnrichment(): JsonField<Boolean> = disableDataEnrichment

    /**
     * Returns the raw JSON value of [dontAddIfInSameCustomer].
     *
     * Unlike [dontAddIfInSameCustomer], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dontAddIfInSameCustomer")
    @ExcludeMissing
    fun _dontAddIfInSameCustomer(): JsonField<Boolean> = dontAddIfInSameCustomer

    /**
     * Returns the raw JSON value of [dontAddIfInSameLinkedinTag].
     *
     * Unlike [dontAddIfInSameLinkedinTag], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("dontAddIfInSameLinkedinTag")
    @ExcludeMissing
    fun _dontAddIfInSameLinkedinTag(): JsonField<Boolean> = dontAddIfInSameLinkedinTag

    /**
     * Returns the raw JSON value of [maxNoOfActions].
     *
     * Unlike [maxNoOfActions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("maxNoOfActions")
    @ExcludeMissing
    fun _maxNoOfActions(): JsonField<Int> = maxNoOfActions

    /**
     * Returns the raw JSON value of [maxNoOfDays].
     *
     * Unlike [maxNoOfDays], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("maxNoOfDays") @ExcludeMissing fun _maxNoOfDays(): JsonField<Int> = maxNoOfDays

    /**
     * Returns the raw JSON value of [maxNoOfHours].
     *
     * Unlike [maxNoOfHours], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("maxNoOfHours") @ExcludeMissing fun _maxNoOfHours(): JsonField<Int> = maxNoOfHours

    /**
     * Returns the raw JSON value of [reportEmail].
     *
     * Unlike [reportEmail], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reportEmail") @ExcludeMissing fun _reportEmail(): JsonField<String> = reportEmail

    /**
     * Returns the raw JSON value of [safeLimits].
     *
     * Unlike [safeLimits], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("safeLimits") @ExcludeMissing fun _safeLimits(): JsonField<String> = safeLimits

    /**
     * Returns the raw JSON value of [safeModeEnabled].
     *
     * Unlike [safeModeEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("safeModeEnabled")
    @ExcludeMissing
    fun _safeModeEnabled(): JsonField<Boolean> = safeModeEnabled

    /**
     * Returns the raw JSON value of [sendConnectionRequestWithoutMessage].
     *
     * Unlike [sendConnectionRequestWithoutMessage], this method doesn't throw if the JSON field has
     * an unexpected type.
     */
    @JsonProperty("sendConnectionRequestWithoutMessage")
    @ExcludeMissing
    fun _sendConnectionRequestWithoutMessage(): JsonField<Boolean> =
        sendConnectionRequestWithoutMessage

    /**
     * Returns the raw JSON value of [sendCustomerSuccessReport].
     *
     * Unlike [sendCustomerSuccessReport], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("sendCustomerSuccessReport")
    @ExcludeMissing
    fun _sendCustomerSuccessReport(): JsonField<Boolean> = sendCustomerSuccessReport

    /**
     * Returns the raw JSON value of [sendIntegryEmailNotification].
     *
     * Unlike [sendIntegryEmailNotification], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("sendIntegryEmailNotification")
    @ExcludeMissing
    fun _sendIntegryEmailNotification(): JsonField<Boolean> = sendIntegryEmailNotification

    /**
     * Returns the raw JSON value of [sendUsingSalesNav].
     *
     * Unlike [sendUsingSalesNav], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("sendUsingSalesNav")
    @ExcludeMissing
    fun _sendUsingSalesNav(): JsonField<Boolean> = sendUsingSalesNav

    /**
     * Returns the raw JSON value of [skipProfilesWithoutProfilePhotos].
     *
     * Unlike [skipProfilesWithoutProfilePhotos], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("skipProfilesWithoutProfilePhotos")
    @ExcludeMissing
    fun _skipProfilesWithoutProfilePhotos(): JsonField<Boolean> = skipProfilesWithoutProfilePhotos

    /**
     * Returns the raw JSON value of [superSafeMode].
     *
     * Unlike [superSafeMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("superSafeMode")
    @ExcludeMissing
    fun _superSafeMode(): JsonField<Boolean> = superSafeMode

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

        /** Returns a mutable builder for constructing an instance of [LinkedinAccountSettings]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinAccountSettings]. */
    class Builder internal constructor() {

        private var automatedAcceptConnections: JsonField<Boolean> = JsonMissing.of()
        private var automatedConnectSuggested: JsonField<Boolean> = JsonMissing.of()
        private var automatedWarmUp: JsonField<Boolean> = JsonMissing.of()
        private var automatedWarmUpEndValue: JsonField<Int> = JsonMissing.of()
        private var automatedWarmUpEndValueInMail: JsonField<Int> = JsonMissing.of()
        private var automatedWarmUpFrequency: JsonField<Int> = JsonMissing.of()
        private var automatedWarmUpFrequencyInMail: JsonField<Int> = JsonMissing.of()
        private var automatedWarmUpInMail: JsonField<Boolean> = JsonMissing.of()
        private var automatedWarmUpStepValue: JsonField<Int> = JsonMissing.of()
        private var automatedWarmUpStepValueInMail: JsonField<Int> = JsonMissing.of()
        private var customerSuccessReportSendAll: JsonField<Boolean> = JsonMissing.of()
        private var dailyConnectQuota: JsonField<Int> = JsonMissing.of()
        private var dailyEmailMessageQuota: JsonField<Int> = JsonMissing.of()
        private var dailyEndorsementQuota: JsonField<Int> = JsonMissing.of()
        private var dailyFollowQuota: JsonField<Int> = JsonMissing.of()
        private var dailyInMailMessageQuota: JsonField<Int> = JsonMissing.of()
        private var dailyInviteToEventQuota: JsonField<Int> = JsonMissing.of()
        private var dailyLikeCommentQuota: JsonField<Int> = JsonMissing.of()
        private var dailyMailQuota: JsonField<Int> = JsonMissing.of()
        private var dailyMessageFromEventsQuota: JsonField<Int> = JsonMissing.of()
        private var dailyMessageFromGroupsQuota: JsonField<Int> = JsonMissing.of()
        private var dailyMessageQuota: JsonField<Int> = JsonMissing.of()
        private var dailyVideoMessageQuota: JsonField<Int> = JsonMissing.of()
        private var dailyViewQuota: JsonField<Int> = JsonMissing.of()
        private var dailyVoiceMessageQuota: JsonField<Int> = JsonMissing.of()
        private var dailyWithdrawConnectionQuota: JsonField<Int> = JsonMissing.of()
        private var deleteLastValue: JsonField<Int> = JsonMissing.of()
        private var deleteOldPending: JsonField<Boolean> = JsonMissing.of()
        private var disableDataEnrichment: JsonField<Boolean> = JsonMissing.of()
        private var dontAddIfInSameCustomer: JsonField<Boolean> = JsonMissing.of()
        private var dontAddIfInSameLinkedinTag: JsonField<Boolean> = JsonMissing.of()
        private var maxNoOfActions: JsonField<Int> = JsonMissing.of()
        private var maxNoOfDays: JsonField<Int> = JsonMissing.of()
        private var maxNoOfHours: JsonField<Int> = JsonMissing.of()
        private var reportEmail: JsonField<String> = JsonMissing.of()
        private var safeLimits: JsonField<String> = JsonMissing.of()
        private var safeModeEnabled: JsonField<Boolean> = JsonMissing.of()
        private var sendConnectionRequestWithoutMessage: JsonField<Boolean> = JsonMissing.of()
        private var sendCustomerSuccessReport: JsonField<Boolean> = JsonMissing.of()
        private var sendIntegryEmailNotification: JsonField<Boolean> = JsonMissing.of()
        private var sendUsingSalesNav: JsonField<Boolean> = JsonMissing.of()
        private var skipProfilesWithoutProfilePhotos: JsonField<Boolean> = JsonMissing.of()
        private var superSafeMode: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(linkedinAccountSettings: LinkedinAccountSettings) = apply {
            automatedAcceptConnections = linkedinAccountSettings.automatedAcceptConnections
            automatedConnectSuggested = linkedinAccountSettings.automatedConnectSuggested
            automatedWarmUp = linkedinAccountSettings.automatedWarmUp
            automatedWarmUpEndValue = linkedinAccountSettings.automatedWarmUpEndValue
            automatedWarmUpEndValueInMail = linkedinAccountSettings.automatedWarmUpEndValueInMail
            automatedWarmUpFrequency = linkedinAccountSettings.automatedWarmUpFrequency
            automatedWarmUpFrequencyInMail = linkedinAccountSettings.automatedWarmUpFrequencyInMail
            automatedWarmUpInMail = linkedinAccountSettings.automatedWarmUpInMail
            automatedWarmUpStepValue = linkedinAccountSettings.automatedWarmUpStepValue
            automatedWarmUpStepValueInMail = linkedinAccountSettings.automatedWarmUpStepValueInMail
            customerSuccessReportSendAll = linkedinAccountSettings.customerSuccessReportSendAll
            dailyConnectQuota = linkedinAccountSettings.dailyConnectQuota
            dailyEmailMessageQuota = linkedinAccountSettings.dailyEmailMessageQuota
            dailyEndorsementQuota = linkedinAccountSettings.dailyEndorsementQuota
            dailyFollowQuota = linkedinAccountSettings.dailyFollowQuota
            dailyInMailMessageQuota = linkedinAccountSettings.dailyInMailMessageQuota
            dailyInviteToEventQuota = linkedinAccountSettings.dailyInviteToEventQuota
            dailyLikeCommentQuota = linkedinAccountSettings.dailyLikeCommentQuota
            dailyMailQuota = linkedinAccountSettings.dailyMailQuota
            dailyMessageFromEventsQuota = linkedinAccountSettings.dailyMessageFromEventsQuota
            dailyMessageFromGroupsQuota = linkedinAccountSettings.dailyMessageFromGroupsQuota
            dailyMessageQuota = linkedinAccountSettings.dailyMessageQuota
            dailyVideoMessageQuota = linkedinAccountSettings.dailyVideoMessageQuota
            dailyViewQuota = linkedinAccountSettings.dailyViewQuota
            dailyVoiceMessageQuota = linkedinAccountSettings.dailyVoiceMessageQuota
            dailyWithdrawConnectionQuota = linkedinAccountSettings.dailyWithdrawConnectionQuota
            deleteLastValue = linkedinAccountSettings.deleteLastValue
            deleteOldPending = linkedinAccountSettings.deleteOldPending
            disableDataEnrichment = linkedinAccountSettings.disableDataEnrichment
            dontAddIfInSameCustomer = linkedinAccountSettings.dontAddIfInSameCustomer
            dontAddIfInSameLinkedinTag = linkedinAccountSettings.dontAddIfInSameLinkedinTag
            maxNoOfActions = linkedinAccountSettings.maxNoOfActions
            maxNoOfDays = linkedinAccountSettings.maxNoOfDays
            maxNoOfHours = linkedinAccountSettings.maxNoOfHours
            reportEmail = linkedinAccountSettings.reportEmail
            safeLimits = linkedinAccountSettings.safeLimits
            safeModeEnabled = linkedinAccountSettings.safeModeEnabled
            sendConnectionRequestWithoutMessage =
                linkedinAccountSettings.sendConnectionRequestWithoutMessage
            sendCustomerSuccessReport = linkedinAccountSettings.sendCustomerSuccessReport
            sendIntegryEmailNotification = linkedinAccountSettings.sendIntegryEmailNotification
            sendUsingSalesNav = linkedinAccountSettings.sendUsingSalesNav
            skipProfilesWithoutProfilePhotos =
                linkedinAccountSettings.skipProfilesWithoutProfilePhotos
            superSafeMode = linkedinAccountSettings.superSafeMode
            additionalProperties = linkedinAccountSettings.additionalProperties.toMutableMap()
        }

        fun automatedAcceptConnections(automatedAcceptConnections: Boolean) =
            automatedAcceptConnections(JsonField.of(automatedAcceptConnections))

        /**
         * Sets [Builder.automatedAcceptConnections] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedAcceptConnections] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun automatedAcceptConnections(automatedAcceptConnections: JsonField<Boolean>) = apply {
            this.automatedAcceptConnections = automatedAcceptConnections
        }

        fun automatedConnectSuggested(automatedConnectSuggested: Boolean) =
            automatedConnectSuggested(JsonField.of(automatedConnectSuggested))

        /**
         * Sets [Builder.automatedConnectSuggested] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedConnectSuggested] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun automatedConnectSuggested(automatedConnectSuggested: JsonField<Boolean>) = apply {
            this.automatedConnectSuggested = automatedConnectSuggested
        }

        fun automatedWarmUp(automatedWarmUp: Boolean) =
            automatedWarmUp(JsonField.of(automatedWarmUp))

        /**
         * Sets [Builder.automatedWarmUp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUp] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun automatedWarmUp(automatedWarmUp: JsonField<Boolean>) = apply {
            this.automatedWarmUp = automatedWarmUp
        }

        fun automatedWarmUpEndValue(automatedWarmUpEndValue: Int) =
            automatedWarmUpEndValue(JsonField.of(automatedWarmUpEndValue))

        /**
         * Sets [Builder.automatedWarmUpEndValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpEndValue] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun automatedWarmUpEndValue(automatedWarmUpEndValue: JsonField<Int>) = apply {
            this.automatedWarmUpEndValue = automatedWarmUpEndValue
        }

        fun automatedWarmUpEndValueInMail(automatedWarmUpEndValueInMail: Int) =
            automatedWarmUpEndValueInMail(JsonField.of(automatedWarmUpEndValueInMail))

        /**
         * Sets [Builder.automatedWarmUpEndValueInMail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpEndValueInMail] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun automatedWarmUpEndValueInMail(automatedWarmUpEndValueInMail: JsonField<Int>) = apply {
            this.automatedWarmUpEndValueInMail = automatedWarmUpEndValueInMail
        }

        fun automatedWarmUpFrequency(automatedWarmUpFrequency: Int) =
            automatedWarmUpFrequency(JsonField.of(automatedWarmUpFrequency))

        /**
         * Sets [Builder.automatedWarmUpFrequency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpFrequency] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun automatedWarmUpFrequency(automatedWarmUpFrequency: JsonField<Int>) = apply {
            this.automatedWarmUpFrequency = automatedWarmUpFrequency
        }

        fun automatedWarmUpFrequencyInMail(automatedWarmUpFrequencyInMail: Int) =
            automatedWarmUpFrequencyInMail(JsonField.of(automatedWarmUpFrequencyInMail))

        /**
         * Sets [Builder.automatedWarmUpFrequencyInMail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpFrequencyInMail] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun automatedWarmUpFrequencyInMail(automatedWarmUpFrequencyInMail: JsonField<Int>) = apply {
            this.automatedWarmUpFrequencyInMail = automatedWarmUpFrequencyInMail
        }

        fun automatedWarmUpInMail(automatedWarmUpInMail: Boolean) =
            automatedWarmUpInMail(JsonField.of(automatedWarmUpInMail))

        /**
         * Sets [Builder.automatedWarmUpInMail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpInMail] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun automatedWarmUpInMail(automatedWarmUpInMail: JsonField<Boolean>) = apply {
            this.automatedWarmUpInMail = automatedWarmUpInMail
        }

        fun automatedWarmUpStepValue(automatedWarmUpStepValue: Int) =
            automatedWarmUpStepValue(JsonField.of(automatedWarmUpStepValue))

        /**
         * Sets [Builder.automatedWarmUpStepValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpStepValue] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun automatedWarmUpStepValue(automatedWarmUpStepValue: JsonField<Int>) = apply {
            this.automatedWarmUpStepValue = automatedWarmUpStepValue
        }

        fun automatedWarmUpStepValueInMail(automatedWarmUpStepValueInMail: Int) =
            automatedWarmUpStepValueInMail(JsonField.of(automatedWarmUpStepValueInMail))

        /**
         * Sets [Builder.automatedWarmUpStepValueInMail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.automatedWarmUpStepValueInMail] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun automatedWarmUpStepValueInMail(automatedWarmUpStepValueInMail: JsonField<Int>) = apply {
            this.automatedWarmUpStepValueInMail = automatedWarmUpStepValueInMail
        }

        fun customerSuccessReportSendAll(customerSuccessReportSendAll: Boolean) =
            customerSuccessReportSendAll(JsonField.of(customerSuccessReportSendAll))

        /**
         * Sets [Builder.customerSuccessReportSendAll] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerSuccessReportSendAll] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun customerSuccessReportSendAll(customerSuccessReportSendAll: JsonField<Boolean>) = apply {
            this.customerSuccessReportSendAll = customerSuccessReportSendAll
        }

        fun dailyConnectQuota(dailyConnectQuota: Int) =
            dailyConnectQuota(JsonField.of(dailyConnectQuota))

        /**
         * Sets [Builder.dailyConnectQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyConnectQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyConnectQuota(dailyConnectQuota: JsonField<Int>) = apply {
            this.dailyConnectQuota = dailyConnectQuota
        }

        fun dailyEmailMessageQuota(dailyEmailMessageQuota: Int) =
            dailyEmailMessageQuota(JsonField.of(dailyEmailMessageQuota))

        /**
         * Sets [Builder.dailyEmailMessageQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyEmailMessageQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyEmailMessageQuota(dailyEmailMessageQuota: JsonField<Int>) = apply {
            this.dailyEmailMessageQuota = dailyEmailMessageQuota
        }

        fun dailyEndorsementQuota(dailyEndorsementQuota: Int) =
            dailyEndorsementQuota(JsonField.of(dailyEndorsementQuota))

        /**
         * Sets [Builder.dailyEndorsementQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyEndorsementQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyEndorsementQuota(dailyEndorsementQuota: JsonField<Int>) = apply {
            this.dailyEndorsementQuota = dailyEndorsementQuota
        }

        fun dailyFollowQuota(dailyFollowQuota: Int) =
            dailyFollowQuota(JsonField.of(dailyFollowQuota))

        /**
         * Sets [Builder.dailyFollowQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyFollowQuota] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dailyFollowQuota(dailyFollowQuota: JsonField<Int>) = apply {
            this.dailyFollowQuota = dailyFollowQuota
        }

        fun dailyInMailMessageQuota(dailyInMailMessageQuota: Int) =
            dailyInMailMessageQuota(JsonField.of(dailyInMailMessageQuota))

        /**
         * Sets [Builder.dailyInMailMessageQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyInMailMessageQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyInMailMessageQuota(dailyInMailMessageQuota: JsonField<Int>) = apply {
            this.dailyInMailMessageQuota = dailyInMailMessageQuota
        }

        fun dailyInviteToEventQuota(dailyInviteToEventQuota: Int) =
            dailyInviteToEventQuota(JsonField.of(dailyInviteToEventQuota))

        /**
         * Sets [Builder.dailyInviteToEventQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyInviteToEventQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyInviteToEventQuota(dailyInviteToEventQuota: JsonField<Int>) = apply {
            this.dailyInviteToEventQuota = dailyInviteToEventQuota
        }

        fun dailyLikeCommentQuota(dailyLikeCommentQuota: Int) =
            dailyLikeCommentQuota(JsonField.of(dailyLikeCommentQuota))

        /**
         * Sets [Builder.dailyLikeCommentQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyLikeCommentQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyLikeCommentQuota(dailyLikeCommentQuota: JsonField<Int>) = apply {
            this.dailyLikeCommentQuota = dailyLikeCommentQuota
        }

        fun dailyMailQuota(dailyMailQuota: Int) = dailyMailQuota(JsonField.of(dailyMailQuota))

        /**
         * Sets [Builder.dailyMailQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyMailQuota] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dailyMailQuota(dailyMailQuota: JsonField<Int>) = apply {
            this.dailyMailQuota = dailyMailQuota
        }

        fun dailyMessageFromEventsQuota(dailyMessageFromEventsQuota: Int) =
            dailyMessageFromEventsQuota(JsonField.of(dailyMessageFromEventsQuota))

        /**
         * Sets [Builder.dailyMessageFromEventsQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyMessageFromEventsQuota] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dailyMessageFromEventsQuota(dailyMessageFromEventsQuota: JsonField<Int>) = apply {
            this.dailyMessageFromEventsQuota = dailyMessageFromEventsQuota
        }

        fun dailyMessageFromGroupsQuota(dailyMessageFromGroupsQuota: Int) =
            dailyMessageFromGroupsQuota(JsonField.of(dailyMessageFromGroupsQuota))

        /**
         * Sets [Builder.dailyMessageFromGroupsQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyMessageFromGroupsQuota] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dailyMessageFromGroupsQuota(dailyMessageFromGroupsQuota: JsonField<Int>) = apply {
            this.dailyMessageFromGroupsQuota = dailyMessageFromGroupsQuota
        }

        fun dailyMessageQuota(dailyMessageQuota: Int) =
            dailyMessageQuota(JsonField.of(dailyMessageQuota))

        /**
         * Sets [Builder.dailyMessageQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyMessageQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyMessageQuota(dailyMessageQuota: JsonField<Int>) = apply {
            this.dailyMessageQuota = dailyMessageQuota
        }

        fun dailyVideoMessageQuota(dailyVideoMessageQuota: Int) =
            dailyVideoMessageQuota(JsonField.of(dailyVideoMessageQuota))

        /**
         * Sets [Builder.dailyVideoMessageQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyVideoMessageQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyVideoMessageQuota(dailyVideoMessageQuota: JsonField<Int>) = apply {
            this.dailyVideoMessageQuota = dailyVideoMessageQuota
        }

        fun dailyViewQuota(dailyViewQuota: Int) = dailyViewQuota(JsonField.of(dailyViewQuota))

        /**
         * Sets [Builder.dailyViewQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyViewQuota] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dailyViewQuota(dailyViewQuota: JsonField<Int>) = apply {
            this.dailyViewQuota = dailyViewQuota
        }

        fun dailyVoiceMessageQuota(dailyVoiceMessageQuota: Int) =
            dailyVoiceMessageQuota(JsonField.of(dailyVoiceMessageQuota))

        /**
         * Sets [Builder.dailyVoiceMessageQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyVoiceMessageQuota] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailyVoiceMessageQuota(dailyVoiceMessageQuota: JsonField<Int>) = apply {
            this.dailyVoiceMessageQuota = dailyVoiceMessageQuota
        }

        fun dailyWithdrawConnectionQuota(dailyWithdrawConnectionQuota: Int) =
            dailyWithdrawConnectionQuota(JsonField.of(dailyWithdrawConnectionQuota))

        /**
         * Sets [Builder.dailyWithdrawConnectionQuota] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailyWithdrawConnectionQuota] with a well-typed [Int]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dailyWithdrawConnectionQuota(dailyWithdrawConnectionQuota: JsonField<Int>) = apply {
            this.dailyWithdrawConnectionQuota = dailyWithdrawConnectionQuota
        }

        fun deleteLastValue(deleteLastValue: Int) = deleteLastValue(JsonField.of(deleteLastValue))

        /**
         * Sets [Builder.deleteLastValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deleteLastValue] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun deleteLastValue(deleteLastValue: JsonField<Int>) = apply {
            this.deleteLastValue = deleteLastValue
        }

        fun deleteOldPending(deleteOldPending: Boolean) =
            deleteOldPending(JsonField.of(deleteOldPending))

        /**
         * Sets [Builder.deleteOldPending] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deleteOldPending] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun deleteOldPending(deleteOldPending: JsonField<Boolean>) = apply {
            this.deleteOldPending = deleteOldPending
        }

        fun disableDataEnrichment(disableDataEnrichment: Boolean) =
            disableDataEnrichment(JsonField.of(disableDataEnrichment))

        /**
         * Sets [Builder.disableDataEnrichment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disableDataEnrichment] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun disableDataEnrichment(disableDataEnrichment: JsonField<Boolean>) = apply {
            this.disableDataEnrichment = disableDataEnrichment
        }

        fun dontAddIfInSameCustomer(dontAddIfInSameCustomer: Boolean) =
            dontAddIfInSameCustomer(JsonField.of(dontAddIfInSameCustomer))

        /**
         * Sets [Builder.dontAddIfInSameCustomer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dontAddIfInSameCustomer] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dontAddIfInSameCustomer(dontAddIfInSameCustomer: JsonField<Boolean>) = apply {
            this.dontAddIfInSameCustomer = dontAddIfInSameCustomer
        }

        fun dontAddIfInSameLinkedinTag(dontAddIfInSameLinkedinTag: Boolean) =
            dontAddIfInSameLinkedinTag(JsonField.of(dontAddIfInSameLinkedinTag))

        /**
         * Sets [Builder.dontAddIfInSameLinkedinTag] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dontAddIfInSameLinkedinTag] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dontAddIfInSameLinkedinTag(dontAddIfInSameLinkedinTag: JsonField<Boolean>) = apply {
            this.dontAddIfInSameLinkedinTag = dontAddIfInSameLinkedinTag
        }

        fun maxNoOfActions(maxNoOfActions: Int) = maxNoOfActions(JsonField.of(maxNoOfActions))

        /**
         * Sets [Builder.maxNoOfActions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxNoOfActions] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxNoOfActions(maxNoOfActions: JsonField<Int>) = apply {
            this.maxNoOfActions = maxNoOfActions
        }

        fun maxNoOfDays(maxNoOfDays: Int) = maxNoOfDays(JsonField.of(maxNoOfDays))

        /**
         * Sets [Builder.maxNoOfDays] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxNoOfDays] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxNoOfDays(maxNoOfDays: JsonField<Int>) = apply { this.maxNoOfDays = maxNoOfDays }

        fun maxNoOfHours(maxNoOfHours: Int) = maxNoOfHours(JsonField.of(maxNoOfHours))

        /**
         * Sets [Builder.maxNoOfHours] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxNoOfHours] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxNoOfHours(maxNoOfHours: JsonField<Int>) = apply { this.maxNoOfHours = maxNoOfHours }

        fun reportEmail(reportEmail: String) = reportEmail(JsonField.of(reportEmail))

        /**
         * Sets [Builder.reportEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reportEmail] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reportEmail(reportEmail: JsonField<String>) = apply { this.reportEmail = reportEmail }

        fun safeLimits(safeLimits: String) = safeLimits(JsonField.of(safeLimits))

        /**
         * Sets [Builder.safeLimits] to an arbitrary JSON value.
         *
         * You should usually call [Builder.safeLimits] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun safeLimits(safeLimits: JsonField<String>) = apply { this.safeLimits = safeLimits }

        fun safeModeEnabled(safeModeEnabled: Boolean) =
            safeModeEnabled(JsonField.of(safeModeEnabled))

        /**
         * Sets [Builder.safeModeEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.safeModeEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun safeModeEnabled(safeModeEnabled: JsonField<Boolean>) = apply {
            this.safeModeEnabled = safeModeEnabled
        }

        fun sendConnectionRequestWithoutMessage(sendConnectionRequestWithoutMessage: Boolean) =
            sendConnectionRequestWithoutMessage(JsonField.of(sendConnectionRequestWithoutMessage))

        /**
         * Sets [Builder.sendConnectionRequestWithoutMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendConnectionRequestWithoutMessage] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun sendConnectionRequestWithoutMessage(
            sendConnectionRequestWithoutMessage: JsonField<Boolean>
        ) = apply { this.sendConnectionRequestWithoutMessage = sendConnectionRequestWithoutMessage }

        fun sendCustomerSuccessReport(sendCustomerSuccessReport: Boolean) =
            sendCustomerSuccessReport(JsonField.of(sendCustomerSuccessReport))

        /**
         * Sets [Builder.sendCustomerSuccessReport] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendCustomerSuccessReport] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun sendCustomerSuccessReport(sendCustomerSuccessReport: JsonField<Boolean>) = apply {
            this.sendCustomerSuccessReport = sendCustomerSuccessReport
        }

        fun sendIntegryEmailNotification(sendIntegryEmailNotification: Boolean) =
            sendIntegryEmailNotification(JsonField.of(sendIntegryEmailNotification))

        /**
         * Sets [Builder.sendIntegryEmailNotification] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendIntegryEmailNotification] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun sendIntegryEmailNotification(sendIntegryEmailNotification: JsonField<Boolean>) = apply {
            this.sendIntegryEmailNotification = sendIntegryEmailNotification
        }

        fun sendUsingSalesNav(sendUsingSalesNav: Boolean) =
            sendUsingSalesNav(JsonField.of(sendUsingSalesNav))

        /**
         * Sets [Builder.sendUsingSalesNav] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendUsingSalesNav] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sendUsingSalesNav(sendUsingSalesNav: JsonField<Boolean>) = apply {
            this.sendUsingSalesNav = sendUsingSalesNav
        }

        fun skipProfilesWithoutProfilePhotos(skipProfilesWithoutProfilePhotos: Boolean) =
            skipProfilesWithoutProfilePhotos(JsonField.of(skipProfilesWithoutProfilePhotos))

        /**
         * Sets [Builder.skipProfilesWithoutProfilePhotos] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skipProfilesWithoutProfilePhotos] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun skipProfilesWithoutProfilePhotos(skipProfilesWithoutProfilePhotos: JsonField<Boolean>) =
            apply {
                this.skipProfilesWithoutProfilePhotos = skipProfilesWithoutProfilePhotos
            }

        fun superSafeMode(superSafeMode: Boolean) = superSafeMode(JsonField.of(superSafeMode))

        /**
         * Sets [Builder.superSafeMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.superSafeMode] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun superSafeMode(superSafeMode: JsonField<Boolean>) = apply {
            this.superSafeMode = superSafeMode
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
         * Returns an immutable instance of [LinkedinAccountSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinAccountSettings =
            LinkedinAccountSettings(
                automatedAcceptConnections,
                automatedConnectSuggested,
                automatedWarmUp,
                automatedWarmUpEndValue,
                automatedWarmUpEndValueInMail,
                automatedWarmUpFrequency,
                automatedWarmUpFrequencyInMail,
                automatedWarmUpInMail,
                automatedWarmUpStepValue,
                automatedWarmUpStepValueInMail,
                customerSuccessReportSendAll,
                dailyConnectQuota,
                dailyEmailMessageQuota,
                dailyEndorsementQuota,
                dailyFollowQuota,
                dailyInMailMessageQuota,
                dailyInviteToEventQuota,
                dailyLikeCommentQuota,
                dailyMailQuota,
                dailyMessageFromEventsQuota,
                dailyMessageFromGroupsQuota,
                dailyMessageQuota,
                dailyVideoMessageQuota,
                dailyViewQuota,
                dailyVoiceMessageQuota,
                dailyWithdrawConnectionQuota,
                deleteLastValue,
                deleteOldPending,
                disableDataEnrichment,
                dontAddIfInSameCustomer,
                dontAddIfInSameLinkedinTag,
                maxNoOfActions,
                maxNoOfDays,
                maxNoOfHours,
                reportEmail,
                safeLimits,
                safeModeEnabled,
                sendConnectionRequestWithoutMessage,
                sendCustomerSuccessReport,
                sendIntegryEmailNotification,
                sendUsingSalesNav,
                skipProfilesWithoutProfilePhotos,
                superSafeMode,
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
    fun validate(): LinkedinAccountSettings = apply {
        if (validated) {
            return@apply
        }

        automatedAcceptConnections()
        automatedConnectSuggested()
        automatedWarmUp()
        automatedWarmUpEndValue()
        automatedWarmUpEndValueInMail()
        automatedWarmUpFrequency()
        automatedWarmUpFrequencyInMail()
        automatedWarmUpInMail()
        automatedWarmUpStepValue()
        automatedWarmUpStepValueInMail()
        customerSuccessReportSendAll()
        dailyConnectQuota()
        dailyEmailMessageQuota()
        dailyEndorsementQuota()
        dailyFollowQuota()
        dailyInMailMessageQuota()
        dailyInviteToEventQuota()
        dailyLikeCommentQuota()
        dailyMailQuota()
        dailyMessageFromEventsQuota()
        dailyMessageFromGroupsQuota()
        dailyMessageQuota()
        dailyVideoMessageQuota()
        dailyViewQuota()
        dailyVoiceMessageQuota()
        dailyWithdrawConnectionQuota()
        deleteLastValue()
        deleteOldPending()
        disableDataEnrichment()
        dontAddIfInSameCustomer()
        dontAddIfInSameLinkedinTag()
        maxNoOfActions()
        maxNoOfDays()
        maxNoOfHours()
        reportEmail()
        safeLimits()
        safeModeEnabled()
        sendConnectionRequestWithoutMessage()
        sendCustomerSuccessReport()
        sendIntegryEmailNotification()
        sendUsingSalesNav()
        skipProfilesWithoutProfilePhotos()
        superSafeMode()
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
        (if (automatedAcceptConnections.asKnown().isPresent) 1 else 0) +
            (if (automatedConnectSuggested.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUp.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpEndValue.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpEndValueInMail.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpFrequency.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpFrequencyInMail.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpInMail.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpStepValue.asKnown().isPresent) 1 else 0) +
            (if (automatedWarmUpStepValueInMail.asKnown().isPresent) 1 else 0) +
            (if (customerSuccessReportSendAll.asKnown().isPresent) 1 else 0) +
            (if (dailyConnectQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyEmailMessageQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyEndorsementQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyFollowQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyInMailMessageQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyInviteToEventQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyLikeCommentQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyMailQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyMessageFromEventsQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyMessageFromGroupsQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyMessageQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyVideoMessageQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyViewQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyVoiceMessageQuota.asKnown().isPresent) 1 else 0) +
            (if (dailyWithdrawConnectionQuota.asKnown().isPresent) 1 else 0) +
            (if (deleteLastValue.asKnown().isPresent) 1 else 0) +
            (if (deleteOldPending.asKnown().isPresent) 1 else 0) +
            (if (disableDataEnrichment.asKnown().isPresent) 1 else 0) +
            (if (dontAddIfInSameCustomer.asKnown().isPresent) 1 else 0) +
            (if (dontAddIfInSameLinkedinTag.asKnown().isPresent) 1 else 0) +
            (if (maxNoOfActions.asKnown().isPresent) 1 else 0) +
            (if (maxNoOfDays.asKnown().isPresent) 1 else 0) +
            (if (maxNoOfHours.asKnown().isPresent) 1 else 0) +
            (if (reportEmail.asKnown().isPresent) 1 else 0) +
            (if (safeLimits.asKnown().isPresent) 1 else 0) +
            (if (safeModeEnabled.asKnown().isPresent) 1 else 0) +
            (if (sendConnectionRequestWithoutMessage.asKnown().isPresent) 1 else 0) +
            (if (sendCustomerSuccessReport.asKnown().isPresent) 1 else 0) +
            (if (sendIntegryEmailNotification.asKnown().isPresent) 1 else 0) +
            (if (sendUsingSalesNav.asKnown().isPresent) 1 else 0) +
            (if (skipProfilesWithoutProfilePhotos.asKnown().isPresent) 1 else 0) +
            (if (superSafeMode.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinAccountSettings &&
            automatedAcceptConnections == other.automatedAcceptConnections &&
            automatedConnectSuggested == other.automatedConnectSuggested &&
            automatedWarmUp == other.automatedWarmUp &&
            automatedWarmUpEndValue == other.automatedWarmUpEndValue &&
            automatedWarmUpEndValueInMail == other.automatedWarmUpEndValueInMail &&
            automatedWarmUpFrequency == other.automatedWarmUpFrequency &&
            automatedWarmUpFrequencyInMail == other.automatedWarmUpFrequencyInMail &&
            automatedWarmUpInMail == other.automatedWarmUpInMail &&
            automatedWarmUpStepValue == other.automatedWarmUpStepValue &&
            automatedWarmUpStepValueInMail == other.automatedWarmUpStepValueInMail &&
            customerSuccessReportSendAll == other.customerSuccessReportSendAll &&
            dailyConnectQuota == other.dailyConnectQuota &&
            dailyEmailMessageQuota == other.dailyEmailMessageQuota &&
            dailyEndorsementQuota == other.dailyEndorsementQuota &&
            dailyFollowQuota == other.dailyFollowQuota &&
            dailyInMailMessageQuota == other.dailyInMailMessageQuota &&
            dailyInviteToEventQuota == other.dailyInviteToEventQuota &&
            dailyLikeCommentQuota == other.dailyLikeCommentQuota &&
            dailyMailQuota == other.dailyMailQuota &&
            dailyMessageFromEventsQuota == other.dailyMessageFromEventsQuota &&
            dailyMessageFromGroupsQuota == other.dailyMessageFromGroupsQuota &&
            dailyMessageQuota == other.dailyMessageQuota &&
            dailyVideoMessageQuota == other.dailyVideoMessageQuota &&
            dailyViewQuota == other.dailyViewQuota &&
            dailyVoiceMessageQuota == other.dailyVoiceMessageQuota &&
            dailyWithdrawConnectionQuota == other.dailyWithdrawConnectionQuota &&
            deleteLastValue == other.deleteLastValue &&
            deleteOldPending == other.deleteOldPending &&
            disableDataEnrichment == other.disableDataEnrichment &&
            dontAddIfInSameCustomer == other.dontAddIfInSameCustomer &&
            dontAddIfInSameLinkedinTag == other.dontAddIfInSameLinkedinTag &&
            maxNoOfActions == other.maxNoOfActions &&
            maxNoOfDays == other.maxNoOfDays &&
            maxNoOfHours == other.maxNoOfHours &&
            reportEmail == other.reportEmail &&
            safeLimits == other.safeLimits &&
            safeModeEnabled == other.safeModeEnabled &&
            sendConnectionRequestWithoutMessage == other.sendConnectionRequestWithoutMessage &&
            sendCustomerSuccessReport == other.sendCustomerSuccessReport &&
            sendIntegryEmailNotification == other.sendIntegryEmailNotification &&
            sendUsingSalesNav == other.sendUsingSalesNav &&
            skipProfilesWithoutProfilePhotos == other.skipProfilesWithoutProfilePhotos &&
            superSafeMode == other.superSafeMode &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            automatedAcceptConnections,
            automatedConnectSuggested,
            automatedWarmUp,
            automatedWarmUpEndValue,
            automatedWarmUpEndValueInMail,
            automatedWarmUpFrequency,
            automatedWarmUpFrequencyInMail,
            automatedWarmUpInMail,
            automatedWarmUpStepValue,
            automatedWarmUpStepValueInMail,
            customerSuccessReportSendAll,
            dailyConnectQuota,
            dailyEmailMessageQuota,
            dailyEndorsementQuota,
            dailyFollowQuota,
            dailyInMailMessageQuota,
            dailyInviteToEventQuota,
            dailyLikeCommentQuota,
            dailyMailQuota,
            dailyMessageFromEventsQuota,
            dailyMessageFromGroupsQuota,
            dailyMessageQuota,
            dailyVideoMessageQuota,
            dailyViewQuota,
            dailyVoiceMessageQuota,
            dailyWithdrawConnectionQuota,
            deleteLastValue,
            deleteOldPending,
            disableDataEnrichment,
            dontAddIfInSameCustomer,
            dontAddIfInSameLinkedinTag,
            maxNoOfActions,
            maxNoOfDays,
            maxNoOfHours,
            reportEmail,
            safeLimits,
            safeModeEnabled,
            sendConnectionRequestWithoutMessage,
            sendCustomerSuccessReport,
            sendIntegryEmailNotification,
            sendUsingSalesNav,
            skipProfilesWithoutProfilePhotos,
            superSafeMode,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LinkedinAccountSettings{automatedAcceptConnections=$automatedAcceptConnections, automatedConnectSuggested=$automatedConnectSuggested, automatedWarmUp=$automatedWarmUp, automatedWarmUpEndValue=$automatedWarmUpEndValue, automatedWarmUpEndValueInMail=$automatedWarmUpEndValueInMail, automatedWarmUpFrequency=$automatedWarmUpFrequency, automatedWarmUpFrequencyInMail=$automatedWarmUpFrequencyInMail, automatedWarmUpInMail=$automatedWarmUpInMail, automatedWarmUpStepValue=$automatedWarmUpStepValue, automatedWarmUpStepValueInMail=$automatedWarmUpStepValueInMail, customerSuccessReportSendAll=$customerSuccessReportSendAll, dailyConnectQuota=$dailyConnectQuota, dailyEmailMessageQuota=$dailyEmailMessageQuota, dailyEndorsementQuota=$dailyEndorsementQuota, dailyFollowQuota=$dailyFollowQuota, dailyInMailMessageQuota=$dailyInMailMessageQuota, dailyInviteToEventQuota=$dailyInviteToEventQuota, dailyLikeCommentQuota=$dailyLikeCommentQuota, dailyMailQuota=$dailyMailQuota, dailyMessageFromEventsQuota=$dailyMessageFromEventsQuota, dailyMessageFromGroupsQuota=$dailyMessageFromGroupsQuota, dailyMessageQuota=$dailyMessageQuota, dailyVideoMessageQuota=$dailyVideoMessageQuota, dailyViewQuota=$dailyViewQuota, dailyVoiceMessageQuota=$dailyVoiceMessageQuota, dailyWithdrawConnectionQuota=$dailyWithdrawConnectionQuota, deleteLastValue=$deleteLastValue, deleteOldPending=$deleteOldPending, disableDataEnrichment=$disableDataEnrichment, dontAddIfInSameCustomer=$dontAddIfInSameCustomer, dontAddIfInSameLinkedinTag=$dontAddIfInSameLinkedinTag, maxNoOfActions=$maxNoOfActions, maxNoOfDays=$maxNoOfDays, maxNoOfHours=$maxNoOfHours, reportEmail=$reportEmail, safeLimits=$safeLimits, safeModeEnabled=$safeModeEnabled, sendConnectionRequestWithoutMessage=$sendConnectionRequestWithoutMessage, sendCustomerSuccessReport=$sendCustomerSuccessReport, sendIntegryEmailNotification=$sendIntegryEmailNotification, sendUsingSalesNav=$sendUsingSalesNav, skipProfilesWithoutProfilePhotos=$skipProfilesWithoutProfilePhotos, superSafeMode=$superSafeMode, additionalProperties=$additionalProperties}"
}
