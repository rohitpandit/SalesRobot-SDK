// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigntimewisestats

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import com.salesrobot_docs.api.models.campaigns.CampaignDto
import com.salesrobot_docs.api.models.sequence.save.Sequence
import com.salesrobot_docs.api.models.sequence.save.SequenceCondition
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CampaignTimeWiseStatListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<Data>,
    private val message: JsonField<String>,
    private val success: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("success") @ExcludeMissing success: JsonField<Boolean> = JsonMissing.of(),
    ) : this(data, message, success, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun data(): Optional<Data> = data.getOptional("data")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun message(): Optional<String> = message.getOptional("message")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun success(): Optional<Boolean> = success.getOptional("success")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

    /**
     * Returns the raw JSON value of [success].
     *
     * Unlike [success], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("success") @ExcludeMissing fun _success(): JsonField<Boolean> = success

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

        /**
         * Returns a mutable builder for constructing an instance of
         * [CampaignTimeWiseStatListResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignTimeWiseStatListResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(campaignTimeWiseStatListResponse: CampaignTimeWiseStatListResponse) =
            apply {
                data = campaignTimeWiseStatListResponse.data
                message = campaignTimeWiseStatListResponse.message
                success = campaignTimeWiseStatListResponse.success
                additionalProperties =
                    campaignTimeWiseStatListResponse.additionalProperties.toMutableMap()
            }

        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

        fun message(message: String) = message(JsonField.of(message))

        /**
         * Sets [Builder.message] to an arbitrary JSON value.
         *
         * You should usually call [Builder.message] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun message(message: JsonField<String>) = apply { this.message = message }

        fun success(success: Boolean) = success(JsonField.of(success))

        /**
         * Sets [Builder.success] to an arbitrary JSON value.
         *
         * You should usually call [Builder.success] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun success(success: JsonField<Boolean>) = apply { this.success = success }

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
         * Returns an immutable instance of [CampaignTimeWiseStatListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CampaignTimeWiseStatListResponse =
            CampaignTimeWiseStatListResponse(
                data,
                message,
                success,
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
    fun validate(): CampaignTimeWiseStatListResponse = apply {
        if (validated) {
            return@apply
        }

        data().ifPresent { it.validate() }
        message()
        success()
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
        (data.asKnown().getOrNull()?.validity() ?: 0) +
            (if (message.asKnown().isPresent) 1 else 0) +
            (if (success.asKnown().isPresent) 1 else 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val acceptedConnectionLevels: JsonField<String>,
        private val aiFilterEnabled: JsonField<Boolean>,
        private val aiFilterId: JsonField<Long>,
        private val campaignFamily: JsonField<CampaignFamily>,
        private val campaignStats: JsonField<List<CampaignStat>>,
        private val campaignType: JsonField<CampaignType>,
        private val collectContactInfo: JsonField<Boolean>,
        private val createSopOnCampaignStart: JsonField<Boolean>,
        private val dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>,
        private val duplicateProspectsSkipped: JsonField<Int>,
        private val enrichData: JsonField<Boolean>,
        private val eventMessagingUrl: JsonField<String>,
        private val fastFetchEnabled: JsonField<Boolean>,
        private val fetchAllAtOnce: JsonField<Boolean>,
        private val groupMessagingUrl: JsonField<String>,
        private val linkedinProspectList: JsonField<List<LinkedinProspectList>>,
        private val name: JsonField<String>,
        private val openInmailDiscover: JsonField<Boolean>,
        private val originalUrl: JsonField<String>,
        private val premiumOnly: JsonField<Boolean>,
        private val prospectScrappedCount: JsonField<Int>,
        private val searchType: JsonField<SearchType>,
        private val sequence: JsonField<Sequence>,
        private val sequenceConditionals: JsonField<List<SequenceCondition>>,
        private val sopGoal: JsonField<String>,
        private val startedTime: JsonField<OffsetDateTime>,
        private val status: JsonField<String>,
        private val urlForSearch: JsonField<String>,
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
            @JsonProperty("aiFilterId")
            @ExcludeMissing
            aiFilterId: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("campaignFamily")
            @ExcludeMissing
            campaignFamily: JsonField<CampaignFamily> = JsonMissing.of(),
            @JsonProperty("campaignStats")
            @ExcludeMissing
            campaignStats: JsonField<List<CampaignStat>> = JsonMissing.of(),
            @JsonProperty("campaignType")
            @ExcludeMissing
            campaignType: JsonField<CampaignType> = JsonMissing.of(),
            @JsonProperty("collectContactInfo")
            @ExcludeMissing
            collectContactInfo: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("createSopOnCampaignStart")
            @ExcludeMissing
            createSopOnCampaignStart: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
            @ExcludeMissing
            dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("duplicateProspectsSkipped")
            @ExcludeMissing
            duplicateProspectsSkipped: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("enrichData")
            @ExcludeMissing
            enrichData: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("eventMessagingUrl")
            @ExcludeMissing
            eventMessagingUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("fastFetchEnabled")
            @ExcludeMissing
            fastFetchEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("fetchAllAtOnce")
            @ExcludeMissing
            fetchAllAtOnce: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("groupMessagingUrl")
            @ExcludeMissing
            groupMessagingUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinProspectList")
            @ExcludeMissing
            linkedinProspectList: JsonField<List<LinkedinProspectList>> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("openInmailDiscover")
            @ExcludeMissing
            openInmailDiscover: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("originalUrl")
            @ExcludeMissing
            originalUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("premiumOnly")
            @ExcludeMissing
            premiumOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("prospectScrappedCount")
            @ExcludeMissing
            prospectScrappedCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("searchType")
            @ExcludeMissing
            searchType: JsonField<SearchType> = JsonMissing.of(),
            @JsonProperty("sequence")
            @ExcludeMissing
            sequence: JsonField<Sequence> = JsonMissing.of(),
            @JsonProperty("sequenceConditionals")
            @ExcludeMissing
            sequenceConditionals: JsonField<List<SequenceCondition>> = JsonMissing.of(),
            @JsonProperty("sopGoal") @ExcludeMissing sopGoal: JsonField<String> = JsonMissing.of(),
            @JsonProperty("startedTime")
            @ExcludeMissing
            startedTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
            @JsonProperty("urlForSearch")
            @ExcludeMissing
            urlForSearch: JsonField<String> = JsonMissing.of(),
        ) : this(
            acceptedConnectionLevels,
            aiFilterEnabled,
            aiFilterId,
            campaignFamily,
            campaignStats,
            campaignType,
            collectContactInfo,
            createSopOnCampaignStart,
            dontAddIfInAnotherLinkedinAccountForMyUser,
            duplicateProspectsSkipped,
            enrichData,
            eventMessagingUrl,
            fastFetchEnabled,
            fetchAllAtOnce,
            groupMessagingUrl,
            linkedinProspectList,
            name,
            openInmailDiscover,
            originalUrl,
            premiumOnly,
            prospectScrappedCount,
            searchType,
            sequence,
            sequenceConditionals,
            sopGoal,
            startedTime,
            status,
            urlForSearch,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun acceptedConnectionLevels(): Optional<String> =
            acceptedConnectionLevels.getOptional("acceptedConnectionLevels")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun aiFilterEnabled(): Optional<Boolean> = aiFilterEnabled.getOptional("aiFilterEnabled")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun aiFilterId(): Optional<Long> = aiFilterId.getOptional("aiFilterId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignFamily(): Optional<CampaignFamily> =
            campaignFamily.getOptional("campaignFamily")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignStats(): Optional<List<CampaignStat>> =
            campaignStats.getOptional("campaignStats")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignType(): Optional<CampaignType> = campaignType.getOptional("campaignType")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun collectContactInfo(): Optional<Boolean> =
            collectContactInfo.getOptional("collectContactInfo")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun createSopOnCampaignStart(): Optional<Boolean> =
            createSopOnCampaignStart.getOptional("createSopOnCampaignStart")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun dontAddIfInAnotherLinkedinAccountForMyUser(): Optional<Boolean> =
            dontAddIfInAnotherLinkedinAccountForMyUser.getOptional(
                "dontAddIfInAnotherLinkedinAccountForMyUser"
            )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun duplicateProspectsSkipped(): Optional<Int> =
            duplicateProspectsSkipped.getOptional("duplicateProspectsSkipped")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun enrichData(): Optional<Boolean> = enrichData.getOptional("enrichData")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun eventMessagingUrl(): Optional<String> =
            eventMessagingUrl.getOptional("eventMessagingUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun fastFetchEnabled(): Optional<Boolean> = fastFetchEnabled.getOptional("fastFetchEnabled")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun fetchAllAtOnce(): Optional<Boolean> = fetchAllAtOnce.getOptional("fetchAllAtOnce")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun groupMessagingUrl(): Optional<String> =
            groupMessagingUrl.getOptional("groupMessagingUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun linkedinProspectList(): Optional<List<LinkedinProspectList>> =
            linkedinProspectList.getOptional("linkedinProspectList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun openInmailDiscover(): Optional<Boolean> =
            openInmailDiscover.getOptional("openInmailDiscover")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun originalUrl(): Optional<String> = originalUrl.getOptional("originalUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun premiumOnly(): Optional<Boolean> = premiumOnly.getOptional("premiumOnly")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun prospectScrappedCount(): Optional<Int> =
            prospectScrappedCount.getOptional("prospectScrappedCount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun searchType(): Optional<SearchType> = searchType.getOptional("searchType")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sequence(): Optional<Sequence> = sequence.getOptional("sequence")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sequenceConditionals(): Optional<List<SequenceCondition>> =
            sequenceConditionals.getOptional("sequenceConditionals")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sopGoal(): Optional<String> = sopGoal.getOptional("sopGoal")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun startedTime(): Optional<OffsetDateTime> = startedTime.getOptional("startedTime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun status(): Optional<String> = status.getOptional("status")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun urlForSearch(): Optional<String> = urlForSearch.getOptional("urlForSearch")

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
         * Unlike [aiFilterEnabled], this method doesn't throw if the JSON field has an unexpected
         * type.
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
         * Returns the raw JSON value of [campaignFamily].
         *
         * Unlike [campaignFamily], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignFamily")
        @ExcludeMissing
        fun _campaignFamily(): JsonField<CampaignFamily> = campaignFamily

        /**
         * Returns the raw JSON value of [campaignStats].
         *
         * Unlike [campaignStats], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignStats")
        @ExcludeMissing
        fun _campaignStats(): JsonField<List<CampaignStat>> = campaignStats

        /**
         * Returns the raw JSON value of [campaignType].
         *
         * Unlike [campaignType], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignType")
        @ExcludeMissing
        fun _campaignType(): JsonField<CampaignType> = campaignType

        /**
         * Returns the raw JSON value of [collectContactInfo].
         *
         * Unlike [collectContactInfo], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("collectContactInfo")
        @ExcludeMissing
        fun _collectContactInfo(): JsonField<Boolean> = collectContactInfo

        /**
         * Returns the raw JSON value of [createSopOnCampaignStart].
         *
         * Unlike [createSopOnCampaignStart], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("createSopOnCampaignStart")
        @ExcludeMissing
        fun _createSopOnCampaignStart(): JsonField<Boolean> = createSopOnCampaignStart

        /**
         * Returns the raw JSON value of [dontAddIfInAnotherLinkedinAccountForMyUser].
         *
         * Unlike [dontAddIfInAnotherLinkedinAccountForMyUser], this method doesn't throw if the
         * JSON field has an unexpected type.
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
         * Returns the raw JSON value of [enrichData].
         *
         * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enrichData")
        @ExcludeMissing
        fun _enrichData(): JsonField<Boolean> = enrichData

        /**
         * Returns the raw JSON value of [eventMessagingUrl].
         *
         * Unlike [eventMessagingUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("eventMessagingUrl")
        @ExcludeMissing
        fun _eventMessagingUrl(): JsonField<String> = eventMessagingUrl

        /**
         * Returns the raw JSON value of [fastFetchEnabled].
         *
         * Unlike [fastFetchEnabled], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("fastFetchEnabled")
        @ExcludeMissing
        fun _fastFetchEnabled(): JsonField<Boolean> = fastFetchEnabled

        /**
         * Returns the raw JSON value of [fetchAllAtOnce].
         *
         * Unlike [fetchAllAtOnce], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("fetchAllAtOnce")
        @ExcludeMissing
        fun _fetchAllAtOnce(): JsonField<Boolean> = fetchAllAtOnce

        /**
         * Returns the raw JSON value of [groupMessagingUrl].
         *
         * Unlike [groupMessagingUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("groupMessagingUrl")
        @ExcludeMissing
        fun _groupMessagingUrl(): JsonField<String> = groupMessagingUrl

        /**
         * Returns the raw JSON value of [linkedinProspectList].
         *
         * Unlike [linkedinProspectList], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("linkedinProspectList")
        @ExcludeMissing
        fun _linkedinProspectList(): JsonField<List<LinkedinProspectList>> = linkedinProspectList

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [openInmailDiscover].
         *
         * Unlike [openInmailDiscover], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("openInmailDiscover")
        @ExcludeMissing
        fun _openInmailDiscover(): JsonField<Boolean> = openInmailDiscover

        /**
         * Returns the raw JSON value of [originalUrl].
         *
         * Unlike [originalUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("originalUrl")
        @ExcludeMissing
        fun _originalUrl(): JsonField<String> = originalUrl

        /**
         * Returns the raw JSON value of [premiumOnly].
         *
         * Unlike [premiumOnly], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("premiumOnly")
        @ExcludeMissing
        fun _premiumOnly(): JsonField<Boolean> = premiumOnly

        /**
         * Returns the raw JSON value of [prospectScrappedCount].
         *
         * Unlike [prospectScrappedCount], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("prospectScrappedCount")
        @ExcludeMissing
        fun _prospectScrappedCount(): JsonField<Int> = prospectScrappedCount

        /**
         * Returns the raw JSON value of [searchType].
         *
         * Unlike [searchType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("searchType")
        @ExcludeMissing
        fun _searchType(): JsonField<SearchType> = searchType

        /**
         * Returns the raw JSON value of [sequence].
         *
         * Unlike [sequence], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sequence") @ExcludeMissing fun _sequence(): JsonField<Sequence> = sequence

        /**
         * Returns the raw JSON value of [sequenceConditionals].
         *
         * Unlike [sequenceConditionals], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("sequenceConditionals")
        @ExcludeMissing
        fun _sequenceConditionals(): JsonField<List<SequenceCondition>> = sequenceConditionals

        /**
         * Returns the raw JSON value of [sopGoal].
         *
         * Unlike [sopGoal], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sopGoal") @ExcludeMissing fun _sopGoal(): JsonField<String> = sopGoal

        /**
         * Returns the raw JSON value of [startedTime].
         *
         * Unlike [startedTime], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("startedTime")
        @ExcludeMissing
        fun _startedTime(): JsonField<OffsetDateTime> = startedTime

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

        /**
         * Returns the raw JSON value of [urlForSearch].
         *
         * Unlike [urlForSearch], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("urlForSearch")
        @ExcludeMissing
        fun _urlForSearch(): JsonField<String> = urlForSearch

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

            /** Returns a mutable builder for constructing an instance of [Data]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var acceptedConnectionLevels: JsonField<String> = JsonMissing.of()
            private var aiFilterEnabled: JsonField<Boolean> = JsonMissing.of()
            private var aiFilterId: JsonField<Long> = JsonMissing.of()
            private var campaignFamily: JsonField<CampaignFamily> = JsonMissing.of()
            private var campaignStats: JsonField<MutableList<CampaignStat>>? = null
            private var campaignType: JsonField<CampaignType> = JsonMissing.of()
            private var collectContactInfo: JsonField<Boolean> = JsonMissing.of()
            private var createSopOnCampaignStart: JsonField<Boolean> = JsonMissing.of()
            private var dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> =
                JsonMissing.of()
            private var duplicateProspectsSkipped: JsonField<Int> = JsonMissing.of()
            private var enrichData: JsonField<Boolean> = JsonMissing.of()
            private var eventMessagingUrl: JsonField<String> = JsonMissing.of()
            private var fastFetchEnabled: JsonField<Boolean> = JsonMissing.of()
            private var fetchAllAtOnce: JsonField<Boolean> = JsonMissing.of()
            private var groupMessagingUrl: JsonField<String> = JsonMissing.of()
            private var linkedinProspectList: JsonField<MutableList<LinkedinProspectList>>? = null
            private var name: JsonField<String> = JsonMissing.of()
            private var openInmailDiscover: JsonField<Boolean> = JsonMissing.of()
            private var originalUrl: JsonField<String> = JsonMissing.of()
            private var premiumOnly: JsonField<Boolean> = JsonMissing.of()
            private var prospectScrappedCount: JsonField<Int> = JsonMissing.of()
            private var searchType: JsonField<SearchType> = JsonMissing.of()
            private var sequence: JsonField<Sequence> = JsonMissing.of()
            private var sequenceConditionals: JsonField<MutableList<SequenceCondition>>? = null
            private var sopGoal: JsonField<String> = JsonMissing.of()
            private var startedTime: JsonField<OffsetDateTime> = JsonMissing.of()
            private var status: JsonField<String> = JsonMissing.of()
            private var urlForSearch: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                acceptedConnectionLevels = data.acceptedConnectionLevels
                aiFilterEnabled = data.aiFilterEnabled
                aiFilterId = data.aiFilterId
                campaignFamily = data.campaignFamily
                campaignStats = data.campaignStats.map { it.toMutableList() }
                campaignType = data.campaignType
                collectContactInfo = data.collectContactInfo
                createSopOnCampaignStart = data.createSopOnCampaignStart
                dontAddIfInAnotherLinkedinAccountForMyUser =
                    data.dontAddIfInAnotherLinkedinAccountForMyUser
                duplicateProspectsSkipped = data.duplicateProspectsSkipped
                enrichData = data.enrichData
                eventMessagingUrl = data.eventMessagingUrl
                fastFetchEnabled = data.fastFetchEnabled
                fetchAllAtOnce = data.fetchAllAtOnce
                groupMessagingUrl = data.groupMessagingUrl
                linkedinProspectList = data.linkedinProspectList.map { it.toMutableList() }
                name = data.name
                openInmailDiscover = data.openInmailDiscover
                originalUrl = data.originalUrl
                premiumOnly = data.premiumOnly
                prospectScrappedCount = data.prospectScrappedCount
                searchType = data.searchType
                sequence = data.sequence
                sequenceConditionals = data.sequenceConditionals.map { it.toMutableList() }
                sopGoal = data.sopGoal
                startedTime = data.startedTime
                status = data.status
                urlForSearch = data.urlForSearch
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun acceptedConnectionLevels(acceptedConnectionLevels: String) =
                acceptedConnectionLevels(JsonField.of(acceptedConnectionLevels))

            /**
             * Sets [Builder.acceptedConnectionLevels] to an arbitrary JSON value.
             *
             * You should usually call [Builder.acceptedConnectionLevels] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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
             * You should usually call [Builder.aiFilterId] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun aiFilterId(aiFilterId: JsonField<Long>) = apply { this.aiFilterId = aiFilterId }

            fun campaignFamily(campaignFamily: CampaignFamily) =
                campaignFamily(JsonField.of(campaignFamily))

            /**
             * Sets [Builder.campaignFamily] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignFamily] with a well-typed [CampaignFamily]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun campaignFamily(campaignFamily: JsonField<CampaignFamily>) = apply {
                this.campaignFamily = campaignFamily
            }

            fun campaignStats(campaignStats: List<CampaignStat>) =
                campaignStats(JsonField.of(campaignStats))

            /**
             * Sets [Builder.campaignStats] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignStats] with a well-typed
             * `List<CampaignStat>` value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun campaignStats(campaignStats: JsonField<List<CampaignStat>>) = apply {
                this.campaignStats = campaignStats.map { it.toMutableList() }
            }

            /**
             * Adds a single [CampaignStat] to [campaignStats].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCampaignStat(campaignStat: CampaignStat) = apply {
                campaignStats =
                    (campaignStats ?: JsonField.of(mutableListOf())).also {
                        checkKnown("campaignStats", it).add(campaignStat)
                    }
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

            fun collectContactInfo(collectContactInfo: Boolean) =
                collectContactInfo(JsonField.of(collectContactInfo))

            /**
             * Sets [Builder.collectContactInfo] to an arbitrary JSON value.
             *
             * You should usually call [Builder.collectContactInfo] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun collectContactInfo(collectContactInfo: JsonField<Boolean>) = apply {
                this.collectContactInfo = collectContactInfo
            }

            fun createSopOnCampaignStart(createSopOnCampaignStart: Boolean) =
                createSopOnCampaignStart(JsonField.of(createSopOnCampaignStart))

            /**
             * Sets [Builder.createSopOnCampaignStart] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createSopOnCampaignStart] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun createSopOnCampaignStart(createSopOnCampaignStart: JsonField<Boolean>) = apply {
                this.createSopOnCampaignStart = createSopOnCampaignStart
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
             * well-typed [Boolean] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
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
             * You should usually call [Builder.duplicateProspectsSkipped] with a well-typed [Int]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun duplicateProspectsSkipped(duplicateProspectsSkipped: JsonField<Int>) = apply {
                this.duplicateProspectsSkipped = duplicateProspectsSkipped
            }

            fun enrichData(enrichData: Boolean) = enrichData(JsonField.of(enrichData))

            /**
             * Sets [Builder.enrichData] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enrichData] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enrichData(enrichData: JsonField<Boolean>) = apply { this.enrichData = enrichData }

            fun eventMessagingUrl(eventMessagingUrl: String) =
                eventMessagingUrl(JsonField.of(eventMessagingUrl))

            /**
             * Sets [Builder.eventMessagingUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventMessagingUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventMessagingUrl(eventMessagingUrl: JsonField<String>) = apply {
                this.eventMessagingUrl = eventMessagingUrl
            }

            fun fastFetchEnabled(fastFetchEnabled: Boolean) =
                fastFetchEnabled(JsonField.of(fastFetchEnabled))

            /**
             * Sets [Builder.fastFetchEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fastFetchEnabled] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun fastFetchEnabled(fastFetchEnabled: JsonField<Boolean>) = apply {
                this.fastFetchEnabled = fastFetchEnabled
            }

            fun fetchAllAtOnce(fetchAllAtOnce: Boolean) =
                fetchAllAtOnce(JsonField.of(fetchAllAtOnce))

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

            fun groupMessagingUrl(groupMessagingUrl: String) =
                groupMessagingUrl(JsonField.of(groupMessagingUrl))

            /**
             * Sets [Builder.groupMessagingUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.groupMessagingUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun groupMessagingUrl(groupMessagingUrl: JsonField<String>) = apply {
                this.groupMessagingUrl = groupMessagingUrl
            }

            fun linkedinProspectList(linkedinProspectList: List<LinkedinProspectList>) =
                linkedinProspectList(JsonField.of(linkedinProspectList))

            /**
             * Sets [Builder.linkedinProspectList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.linkedinProspectList] with a well-typed
             * `List<LinkedinProspectList>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun linkedinProspectList(linkedinProspectList: JsonField<List<LinkedinProspectList>>) =
                apply {
                    this.linkedinProspectList = linkedinProspectList.map { it.toMutableList() }
                }

            /**
             * Adds a single [LinkedinProspectList] to [Builder.linkedinProspectList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLinkedinProspectList(linkedinProspectList: LinkedinProspectList) = apply {
                this.linkedinProspectList =
                    (this.linkedinProspectList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("linkedinProspectList", it).add(linkedinProspectList)
                    }
            }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun openInmailDiscover(openInmailDiscover: Boolean) =
                openInmailDiscover(JsonField.of(openInmailDiscover))

            /**
             * Sets [Builder.openInmailDiscover] to an arbitrary JSON value.
             *
             * You should usually call [Builder.openInmailDiscover] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun openInmailDiscover(openInmailDiscover: JsonField<Boolean>) = apply {
                this.openInmailDiscover = openInmailDiscover
            }

            fun originalUrl(originalUrl: String) = originalUrl(JsonField.of(originalUrl))

            /**
             * Sets [Builder.originalUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.originalUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun originalUrl(originalUrl: JsonField<String>) = apply {
                this.originalUrl = originalUrl
            }

            fun premiumOnly(premiumOnly: Boolean) = premiumOnly(JsonField.of(premiumOnly))

            /**
             * Sets [Builder.premiumOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.premiumOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun premiumOnly(premiumOnly: JsonField<Boolean>) = apply {
                this.premiumOnly = premiumOnly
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

            fun searchType(searchType: SearchType) = searchType(JsonField.of(searchType))

            /**
             * Sets [Builder.searchType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.searchType] with a well-typed [SearchType] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun searchType(searchType: JsonField<SearchType>) = apply {
                this.searchType = searchType
            }

            fun sequence(sequence: Sequence) = sequence(JsonField.of(sequence))

            /**
             * Sets [Builder.sequence] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequence] with a well-typed [Sequence] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sequence(sequence: JsonField<Sequence>) = apply { this.sequence = sequence }

            fun sequenceConditionals(sequenceConditionals: List<SequenceCondition>) =
                sequenceConditionals(JsonField.of(sequenceConditionals))

            /**
             * Sets [Builder.sequenceConditionals] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceConditionals] with a well-typed
             * `List<SequenceCondition>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun sequenceConditionals(sequenceConditionals: JsonField<List<SequenceCondition>>) =
                apply {
                    this.sequenceConditionals = sequenceConditionals.map { it.toMutableList() }
                }

            /**
             * Adds a single [SequenceCondition] to [sequenceConditionals].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSequenceConditional(sequenceConditional: SequenceCondition) = apply {
                sequenceConditionals =
                    (sequenceConditionals ?: JsonField.of(mutableListOf())).also {
                        checkKnown("sequenceConditionals", it).add(sequenceConditional)
                    }
            }

            fun sopGoal(sopGoal: String) = sopGoal(JsonField.of(sopGoal))

            /**
             * Sets [Builder.sopGoal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sopGoal] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sopGoal(sopGoal: JsonField<String>) = apply { this.sopGoal = sopGoal }

            fun startedTime(startedTime: OffsetDateTime) = startedTime(JsonField.of(startedTime))

            /**
             * Sets [Builder.startedTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startedTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun startedTime(startedTime: JsonField<OffsetDateTime>) = apply {
                this.startedTime = startedTime
            }

            fun status(status: String) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<String>) = apply { this.status = status }

            fun urlForSearch(urlForSearch: String) = urlForSearch(JsonField.of(urlForSearch))

            /**
             * Sets [Builder.urlForSearch] to an arbitrary JSON value.
             *
             * You should usually call [Builder.urlForSearch] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun urlForSearch(urlForSearch: JsonField<String>) = apply {
                this.urlForSearch = urlForSearch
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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Data =
                Data(
                    acceptedConnectionLevels,
                    aiFilterEnabled,
                    aiFilterId,
                    campaignFamily,
                    (campaignStats ?: JsonMissing.of()).map { it.toImmutable() },
                    campaignType,
                    collectContactInfo,
                    createSopOnCampaignStart,
                    dontAddIfInAnotherLinkedinAccountForMyUser,
                    duplicateProspectsSkipped,
                    enrichData,
                    eventMessagingUrl,
                    fastFetchEnabled,
                    fetchAllAtOnce,
                    groupMessagingUrl,
                    (linkedinProspectList ?: JsonMissing.of()).map { it.toImmutable() },
                    name,
                    openInmailDiscover,
                    originalUrl,
                    premiumOnly,
                    prospectScrappedCount,
                    searchType,
                    sequence,
                    (sequenceConditionals ?: JsonMissing.of()).map { it.toImmutable() },
                    sopGoal,
                    startedTime,
                    status,
                    urlForSearch,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            acceptedConnectionLevels()
            aiFilterEnabled()
            aiFilterId()
            campaignFamily().ifPresent { it.validate() }
            campaignStats().ifPresent { it.forEach { it.validate() } }
            campaignType().ifPresent { it.validate() }
            collectContactInfo()
            createSopOnCampaignStart()
            dontAddIfInAnotherLinkedinAccountForMyUser()
            duplicateProspectsSkipped()
            enrichData()
            eventMessagingUrl()
            fastFetchEnabled()
            fetchAllAtOnce()
            groupMessagingUrl()
            linkedinProspectList().ifPresent { it.forEach { it.validate() } }
            name()
            openInmailDiscover()
            originalUrl()
            premiumOnly()
            prospectScrappedCount()
            searchType().ifPresent { it.validate() }
            sequence().ifPresent { it.validate() }
            sequenceConditionals().ifPresent { it.forEach { it.validate() } }
            sopGoal()
            startedTime()
            status()
            urlForSearch()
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
        @JvmSynthetic
        internal fun validity(): Int =
            (if (acceptedConnectionLevels.asKnown().isPresent) 1 else 0) +
                (if (aiFilterEnabled.asKnown().isPresent) 1 else 0) +
                (if (aiFilterId.asKnown().isPresent) 1 else 0) +
                (campaignFamily.asKnown().getOrNull()?.validity() ?: 0) +
                (campaignStats.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (campaignType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (collectContactInfo.asKnown().isPresent) 1 else 0) +
                (if (createSopOnCampaignStart.asKnown().isPresent) 1 else 0) +
                (if (dontAddIfInAnotherLinkedinAccountForMyUser.asKnown().isPresent) 1 else 0) +
                (if (duplicateProspectsSkipped.asKnown().isPresent) 1 else 0) +
                (if (enrichData.asKnown().isPresent) 1 else 0) +
                (if (eventMessagingUrl.asKnown().isPresent) 1 else 0) +
                (if (fastFetchEnabled.asKnown().isPresent) 1 else 0) +
                (if (fetchAllAtOnce.asKnown().isPresent) 1 else 0) +
                (if (groupMessagingUrl.asKnown().isPresent) 1 else 0) +
                (linkedinProspectList.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (openInmailDiscover.asKnown().isPresent) 1 else 0) +
                (if (originalUrl.asKnown().isPresent) 1 else 0) +
                (if (premiumOnly.asKnown().isPresent) 1 else 0) +
                (if (prospectScrappedCount.asKnown().isPresent) 1 else 0) +
                (searchType.asKnown().getOrNull()?.validity() ?: 0) +
                (sequence.asKnown().getOrNull()?.validity() ?: 0) +
                (sequenceConditionals.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (sopGoal.asKnown().isPresent) 1 else 0) +
                (if (startedTime.asKnown().isPresent) 1 else 0) +
                (if (status.asKnown().isPresent) 1 else 0) +
                (if (urlForSearch.asKnown().isPresent) 1 else 0)

        class CampaignFamily
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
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
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    HYBRID -> Known.HYBRID
                    NYLAS -> Known.NYLAS
                    LINKEDIN -> Known.LINKEDIN
                    else ->
                        throw SalesrobotDocsInvalidDataException("Unknown CampaignFamily: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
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

        class CampaignStat
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val campaignDto: JsonField<CampaignDto>,
            private val timeLimit: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("campaignDTO")
                @ExcludeMissing
                campaignDto: JsonField<CampaignDto> = JsonMissing.of(),
                @JsonProperty("timeLimit")
                @ExcludeMissing
                timeLimit: JsonField<Int> = JsonMissing.of(),
            ) : this(campaignDto, timeLimit, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun campaignDto(): Optional<CampaignDto> = campaignDto.getOptional("campaignDTO")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun timeLimit(): Optional<Int> = timeLimit.getOptional("timeLimit")

            /**
             * Returns the raw JSON value of [campaignDto].
             *
             * Unlike [campaignDto], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("campaignDTO")
            @ExcludeMissing
            fun _campaignDto(): JsonField<CampaignDto> = campaignDto

            /**
             * Returns the raw JSON value of [timeLimit].
             *
             * Unlike [timeLimit], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("timeLimit") @ExcludeMissing fun _timeLimit(): JsonField<Int> = timeLimit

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

                /** Returns a mutable builder for constructing an instance of [CampaignStat]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [CampaignStat]. */
            class Builder internal constructor() {

                private var campaignDto: JsonField<CampaignDto> = JsonMissing.of()
                private var timeLimit: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(campaignStat: CampaignStat) = apply {
                    campaignDto = campaignStat.campaignDto
                    timeLimit = campaignStat.timeLimit
                    additionalProperties = campaignStat.additionalProperties.toMutableMap()
                }

                fun campaignDto(campaignDto: CampaignDto) = campaignDto(JsonField.of(campaignDto))

                /**
                 * Sets [Builder.campaignDto] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.campaignDto] with a well-typed [CampaignDto]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun campaignDto(campaignDto: JsonField<CampaignDto>) = apply {
                    this.campaignDto = campaignDto
                }

                fun timeLimit(timeLimit: Int) = timeLimit(JsonField.of(timeLimit))

                /**
                 * Sets [Builder.timeLimit] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.timeLimit] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun timeLimit(timeLimit: JsonField<Int>) = apply { this.timeLimit = timeLimit }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [CampaignStat].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): CampaignStat =
                    CampaignStat(campaignDto, timeLimit, additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): CampaignStat = apply {
                if (validated) {
                    return@apply
                }

                campaignDto().ifPresent { it.validate() }
                timeLimit()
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
            @JvmSynthetic
            internal fun validity(): Int =
                (campaignDto.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (timeLimit.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CampaignStat &&
                    campaignDto == other.campaignDto &&
                    timeLimit == other.timeLimit &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(campaignDto, timeLimit, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CampaignStat{campaignDto=$campaignDto, timeLimit=$timeLimit, additionalProperties=$additionalProperties}"
        }

        class CampaignType @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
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
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SALES_GPT_SCRATCH,
                SALES_GPT_MESSAGE_TEMPLATE,
                SALES_GPT_AI,
                ADVANCED,
                ADVANCED_SEQUENCE,
                /**
                 * An enum member indicating that [CampaignType] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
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
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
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

        class LinkedinProspectList
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val aiFilterDecision: JsonField<String>,
            private val aiFilterReasoning: JsonField<String>,
            private val companyName: JsonField<String>,
            private val connectionLevel: JsonField<String>,
            private val customFields: JsonField<String>,
            private val firstName: JsonField<String>,
            private val fullName: JsonField<String>,
            private val hasBeenAddedToAnExecutableSequence: JsonField<Boolean>,
            private val isBlackListed: JsonField<Boolean>,
            private val jobTitle: JsonField<String>,
            private val lastName: JsonField<String>,
            private val linkedinEmailId: JsonField<String>,
            private val linkedinProspectUuid: JsonField<String>,
            private val profileUrl: JsonField<String>,
            private val prospectUuid: JsonField<String>,
            private val uniqueLinkedinId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("aiFilterDecision")
                @ExcludeMissing
                aiFilterDecision: JsonField<String> = JsonMissing.of(),
                @JsonProperty("aiFilterReasoning")
                @ExcludeMissing
                aiFilterReasoning: JsonField<String> = JsonMissing.of(),
                @JsonProperty("companyName")
                @ExcludeMissing
                companyName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("connectionLevel")
                @ExcludeMissing
                connectionLevel: JsonField<String> = JsonMissing.of(),
                @JsonProperty("customFields")
                @ExcludeMissing
                customFields: JsonField<String> = JsonMissing.of(),
                @JsonProperty("firstName")
                @ExcludeMissing
                firstName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fullName")
                @ExcludeMissing
                fullName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("hasBeenAddedToAnExecutableSequence")
                @ExcludeMissing
                hasBeenAddedToAnExecutableSequence: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("isBlackListed")
                @ExcludeMissing
                isBlackListed: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("jobTitle")
                @ExcludeMissing
                jobTitle: JsonField<String> = JsonMissing.of(),
                @JsonProperty("lastName")
                @ExcludeMissing
                lastName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("linkedinEmailId")
                @ExcludeMissing
                linkedinEmailId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("linkedinProspectUuid")
                @ExcludeMissing
                linkedinProspectUuid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("profileUrl")
                @ExcludeMissing
                profileUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("prospectUuid")
                @ExcludeMissing
                prospectUuid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("uniqueLinkedinId")
                @ExcludeMissing
                uniqueLinkedinId: JsonField<String> = JsonMissing.of(),
            ) : this(
                aiFilterDecision,
                aiFilterReasoning,
                companyName,
                connectionLevel,
                customFields,
                firstName,
                fullName,
                hasBeenAddedToAnExecutableSequence,
                isBlackListed,
                jobTitle,
                lastName,
                linkedinEmailId,
                linkedinProspectUuid,
                profileUrl,
                prospectUuid,
                uniqueLinkedinId,
                mutableMapOf(),
            )

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun aiFilterDecision(): Optional<String> =
                aiFilterDecision.getOptional("aiFilterDecision")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun aiFilterReasoning(): Optional<String> =
                aiFilterReasoning.getOptional("aiFilterReasoning")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun companyName(): Optional<String> = companyName.getOptional("companyName")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun connectionLevel(): Optional<String> = connectionLevel.getOptional("connectionLevel")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun customFields(): Optional<String> = customFields.getOptional("customFields")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun firstName(): Optional<String> = firstName.getOptional("firstName")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fullName(): Optional<String> = fullName.getOptional("fullName")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun hasBeenAddedToAnExecutableSequence(): Optional<Boolean> =
                hasBeenAddedToAnExecutableSequence.getOptional("hasBeenAddedToAnExecutableSequence")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isBlackListed(): Optional<Boolean> = isBlackListed.getOptional("isBlackListed")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun jobTitle(): Optional<String> = jobTitle.getOptional("jobTitle")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun lastName(): Optional<String> = lastName.getOptional("lastName")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun linkedinEmailId(): Optional<String> = linkedinEmailId.getOptional("linkedinEmailId")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun linkedinProspectUuid(): Optional<String> =
                linkedinProspectUuid.getOptional("linkedinProspectUuid")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun profileUrl(): Optional<String> = profileUrl.getOptional("profileUrl")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun prospectUuid(): Optional<String> = prospectUuid.getOptional("prospectUuid")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun uniqueLinkedinId(): Optional<String> =
                uniqueLinkedinId.getOptional("uniqueLinkedinId")

            /**
             * Returns the raw JSON value of [aiFilterDecision].
             *
             * Unlike [aiFilterDecision], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("aiFilterDecision")
            @ExcludeMissing
            fun _aiFilterDecision(): JsonField<String> = aiFilterDecision

            /**
             * Returns the raw JSON value of [aiFilterReasoning].
             *
             * Unlike [aiFilterReasoning], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("aiFilterReasoning")
            @ExcludeMissing
            fun _aiFilterReasoning(): JsonField<String> = aiFilterReasoning

            /**
             * Returns the raw JSON value of [companyName].
             *
             * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("companyName")
            @ExcludeMissing
            fun _companyName(): JsonField<String> = companyName

            /**
             * Returns the raw JSON value of [connectionLevel].
             *
             * Unlike [connectionLevel], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("connectionLevel")
            @ExcludeMissing
            fun _connectionLevel(): JsonField<String> = connectionLevel

            /**
             * Returns the raw JSON value of [customFields].
             *
             * Unlike [customFields], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customFields")
            @ExcludeMissing
            fun _customFields(): JsonField<String> = customFields

            /**
             * Returns the raw JSON value of [firstName].
             *
             * Unlike [firstName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("firstName")
            @ExcludeMissing
            fun _firstName(): JsonField<String> = firstName

            /**
             * Returns the raw JSON value of [fullName].
             *
             * Unlike [fullName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("fullName") @ExcludeMissing fun _fullName(): JsonField<String> = fullName

            /**
             * Returns the raw JSON value of [hasBeenAddedToAnExecutableSequence].
             *
             * Unlike [hasBeenAddedToAnExecutableSequence], this method doesn't throw if the JSON
             * field has an unexpected type.
             */
            @JsonProperty("hasBeenAddedToAnExecutableSequence")
            @ExcludeMissing
            fun _hasBeenAddedToAnExecutableSequence(): JsonField<Boolean> =
                hasBeenAddedToAnExecutableSequence

            /**
             * Returns the raw JSON value of [isBlackListed].
             *
             * Unlike [isBlackListed], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("isBlackListed")
            @ExcludeMissing
            fun _isBlackListed(): JsonField<Boolean> = isBlackListed

            /**
             * Returns the raw JSON value of [jobTitle].
             *
             * Unlike [jobTitle], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("jobTitle") @ExcludeMissing fun _jobTitle(): JsonField<String> = jobTitle

            /**
             * Returns the raw JSON value of [lastName].
             *
             * Unlike [lastName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("lastName") @ExcludeMissing fun _lastName(): JsonField<String> = lastName

            /**
             * Returns the raw JSON value of [linkedinEmailId].
             *
             * Unlike [linkedinEmailId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("linkedinEmailId")
            @ExcludeMissing
            fun _linkedinEmailId(): JsonField<String> = linkedinEmailId

            /**
             * Returns the raw JSON value of [linkedinProspectUuid].
             *
             * Unlike [linkedinProspectUuid], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("linkedinProspectUuid")
            @ExcludeMissing
            fun _linkedinProspectUuid(): JsonField<String> = linkedinProspectUuid

            /**
             * Returns the raw JSON value of [profileUrl].
             *
             * Unlike [profileUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("profileUrl")
            @ExcludeMissing
            fun _profileUrl(): JsonField<String> = profileUrl

            /**
             * Returns the raw JSON value of [prospectUuid].
             *
             * Unlike [prospectUuid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("prospectUuid")
            @ExcludeMissing
            fun _prospectUuid(): JsonField<String> = prospectUuid

            /**
             * Returns the raw JSON value of [uniqueLinkedinId].
             *
             * Unlike [uniqueLinkedinId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("uniqueLinkedinId")
            @ExcludeMissing
            fun _uniqueLinkedinId(): JsonField<String> = uniqueLinkedinId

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

                /**
                 * Returns a mutable builder for constructing an instance of [LinkedinProspectList].
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [LinkedinProspectList]. */
            class Builder internal constructor() {

                private var aiFilterDecision: JsonField<String> = JsonMissing.of()
                private var aiFilterReasoning: JsonField<String> = JsonMissing.of()
                private var companyName: JsonField<String> = JsonMissing.of()
                private var connectionLevel: JsonField<String> = JsonMissing.of()
                private var customFields: JsonField<String> = JsonMissing.of()
                private var firstName: JsonField<String> = JsonMissing.of()
                private var fullName: JsonField<String> = JsonMissing.of()
                private var hasBeenAddedToAnExecutableSequence: JsonField<Boolean> =
                    JsonMissing.of()
                private var isBlackListed: JsonField<Boolean> = JsonMissing.of()
                private var jobTitle: JsonField<String> = JsonMissing.of()
                private var lastName: JsonField<String> = JsonMissing.of()
                private var linkedinEmailId: JsonField<String> = JsonMissing.of()
                private var linkedinProspectUuid: JsonField<String> = JsonMissing.of()
                private var profileUrl: JsonField<String> = JsonMissing.of()
                private var prospectUuid: JsonField<String> = JsonMissing.of()
                private var uniqueLinkedinId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(linkedinProspectList: LinkedinProspectList) = apply {
                    aiFilterDecision = linkedinProspectList.aiFilterDecision
                    aiFilterReasoning = linkedinProspectList.aiFilterReasoning
                    companyName = linkedinProspectList.companyName
                    connectionLevel = linkedinProspectList.connectionLevel
                    customFields = linkedinProspectList.customFields
                    firstName = linkedinProspectList.firstName
                    fullName = linkedinProspectList.fullName
                    hasBeenAddedToAnExecutableSequence =
                        linkedinProspectList.hasBeenAddedToAnExecutableSequence
                    isBlackListed = linkedinProspectList.isBlackListed
                    jobTitle = linkedinProspectList.jobTitle
                    lastName = linkedinProspectList.lastName
                    linkedinEmailId = linkedinProspectList.linkedinEmailId
                    linkedinProspectUuid = linkedinProspectList.linkedinProspectUuid
                    profileUrl = linkedinProspectList.profileUrl
                    prospectUuid = linkedinProspectList.prospectUuid
                    uniqueLinkedinId = linkedinProspectList.uniqueLinkedinId
                    additionalProperties = linkedinProspectList.additionalProperties.toMutableMap()
                }

                fun aiFilterDecision(aiFilterDecision: String) =
                    aiFilterDecision(JsonField.of(aiFilterDecision))

                /**
                 * Sets [Builder.aiFilterDecision] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.aiFilterDecision] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun aiFilterDecision(aiFilterDecision: JsonField<String>) = apply {
                    this.aiFilterDecision = aiFilterDecision
                }

                fun aiFilterReasoning(aiFilterReasoning: String) =
                    aiFilterReasoning(JsonField.of(aiFilterReasoning))

                /**
                 * Sets [Builder.aiFilterReasoning] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.aiFilterReasoning] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun aiFilterReasoning(aiFilterReasoning: JsonField<String>) = apply {
                    this.aiFilterReasoning = aiFilterReasoning
                }

                fun companyName(companyName: String) = companyName(JsonField.of(companyName))

                /**
                 * Sets [Builder.companyName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.companyName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun companyName(companyName: JsonField<String>) = apply {
                    this.companyName = companyName
                }

                fun connectionLevel(connectionLevel: String) =
                    connectionLevel(JsonField.of(connectionLevel))

                /**
                 * Sets [Builder.connectionLevel] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.connectionLevel] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun connectionLevel(connectionLevel: JsonField<String>) = apply {
                    this.connectionLevel = connectionLevel
                }

                fun customFields(customFields: String) = customFields(JsonField.of(customFields))

                /**
                 * Sets [Builder.customFields] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customFields] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customFields(customFields: JsonField<String>) = apply {
                    this.customFields = customFields
                }

                fun firstName(firstName: String) = firstName(JsonField.of(firstName))

                /**
                 * Sets [Builder.firstName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.firstName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun firstName(firstName: JsonField<String>) = apply { this.firstName = firstName }

                fun fullName(fullName: String) = fullName(JsonField.of(fullName))

                /**
                 * Sets [Builder.fullName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fullName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fullName(fullName: JsonField<String>) = apply { this.fullName = fullName }

                fun hasBeenAddedToAnExecutableSequence(
                    hasBeenAddedToAnExecutableSequence: Boolean
                ) =
                    hasBeenAddedToAnExecutableSequence(
                        JsonField.of(hasBeenAddedToAnExecutableSequence)
                    )

                /**
                 * Sets [Builder.hasBeenAddedToAnExecutableSequence] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.hasBeenAddedToAnExecutableSequence] with a
                 * well-typed [Boolean] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun hasBeenAddedToAnExecutableSequence(
                    hasBeenAddedToAnExecutableSequence: JsonField<Boolean>
                ) = apply {
                    this.hasBeenAddedToAnExecutableSequence = hasBeenAddedToAnExecutableSequence
                }

                fun isBlackListed(isBlackListed: Boolean) =
                    isBlackListed(JsonField.of(isBlackListed))

                /**
                 * Sets [Builder.isBlackListed] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isBlackListed] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isBlackListed(isBlackListed: JsonField<Boolean>) = apply {
                    this.isBlackListed = isBlackListed
                }

                fun jobTitle(jobTitle: String) = jobTitle(JsonField.of(jobTitle))

                /**
                 * Sets [Builder.jobTitle] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.jobTitle] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun jobTitle(jobTitle: JsonField<String>) = apply { this.jobTitle = jobTitle }

                fun lastName(lastName: String) = lastName(JsonField.of(lastName))

                /**
                 * Sets [Builder.lastName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lastName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun lastName(lastName: JsonField<String>) = apply { this.lastName = lastName }

                fun linkedinEmailId(linkedinEmailId: String) =
                    linkedinEmailId(JsonField.of(linkedinEmailId))

                /**
                 * Sets [Builder.linkedinEmailId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.linkedinEmailId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun linkedinEmailId(linkedinEmailId: JsonField<String>) = apply {
                    this.linkedinEmailId = linkedinEmailId
                }

                fun linkedinProspectUuid(linkedinProspectUuid: String) =
                    linkedinProspectUuid(JsonField.of(linkedinProspectUuid))

                /**
                 * Sets [Builder.linkedinProspectUuid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.linkedinProspectUuid] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun linkedinProspectUuid(linkedinProspectUuid: JsonField<String>) = apply {
                    this.linkedinProspectUuid = linkedinProspectUuid
                }

                fun profileUrl(profileUrl: String) = profileUrl(JsonField.of(profileUrl))

                /**
                 * Sets [Builder.profileUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.profileUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun profileUrl(profileUrl: JsonField<String>) = apply {
                    this.profileUrl = profileUrl
                }

                fun prospectUuid(prospectUuid: String) = prospectUuid(JsonField.of(prospectUuid))

                /**
                 * Sets [Builder.prospectUuid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.prospectUuid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun prospectUuid(prospectUuid: JsonField<String>) = apply {
                    this.prospectUuid = prospectUuid
                }

                fun uniqueLinkedinId(uniqueLinkedinId: String) =
                    uniqueLinkedinId(JsonField.of(uniqueLinkedinId))

                /**
                 * Sets [Builder.uniqueLinkedinId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.uniqueLinkedinId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun uniqueLinkedinId(uniqueLinkedinId: JsonField<String>) = apply {
                    this.uniqueLinkedinId = uniqueLinkedinId
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [LinkedinProspectList].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): LinkedinProspectList =
                    LinkedinProspectList(
                        aiFilterDecision,
                        aiFilterReasoning,
                        companyName,
                        connectionLevel,
                        customFields,
                        firstName,
                        fullName,
                        hasBeenAddedToAnExecutableSequence,
                        isBlackListed,
                        jobTitle,
                        lastName,
                        linkedinEmailId,
                        linkedinProspectUuid,
                        profileUrl,
                        prospectUuid,
                        uniqueLinkedinId,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): LinkedinProspectList = apply {
                if (validated) {
                    return@apply
                }

                aiFilterDecision()
                aiFilterReasoning()
                companyName()
                connectionLevel()
                customFields()
                firstName()
                fullName()
                hasBeenAddedToAnExecutableSequence()
                isBlackListed()
                jobTitle()
                lastName()
                linkedinEmailId()
                linkedinProspectUuid()
                profileUrl()
                prospectUuid()
                uniqueLinkedinId()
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
            @JvmSynthetic
            internal fun validity(): Int =
                (if (aiFilterDecision.asKnown().isPresent) 1 else 0) +
                    (if (aiFilterReasoning.asKnown().isPresent) 1 else 0) +
                    (if (companyName.asKnown().isPresent) 1 else 0) +
                    (if (connectionLevel.asKnown().isPresent) 1 else 0) +
                    (if (customFields.asKnown().isPresent) 1 else 0) +
                    (if (firstName.asKnown().isPresent) 1 else 0) +
                    (if (fullName.asKnown().isPresent) 1 else 0) +
                    (if (hasBeenAddedToAnExecutableSequence.asKnown().isPresent) 1 else 0) +
                    (if (isBlackListed.asKnown().isPresent) 1 else 0) +
                    (if (jobTitle.asKnown().isPresent) 1 else 0) +
                    (if (lastName.asKnown().isPresent) 1 else 0) +
                    (if (linkedinEmailId.asKnown().isPresent) 1 else 0) +
                    (if (linkedinProspectUuid.asKnown().isPresent) 1 else 0) +
                    (if (profileUrl.asKnown().isPresent) 1 else 0) +
                    (if (prospectUuid.asKnown().isPresent) 1 else 0) +
                    (if (uniqueLinkedinId.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is LinkedinProspectList &&
                    aiFilterDecision == other.aiFilterDecision &&
                    aiFilterReasoning == other.aiFilterReasoning &&
                    companyName == other.companyName &&
                    connectionLevel == other.connectionLevel &&
                    customFields == other.customFields &&
                    firstName == other.firstName &&
                    fullName == other.fullName &&
                    hasBeenAddedToAnExecutableSequence ==
                        other.hasBeenAddedToAnExecutableSequence &&
                    isBlackListed == other.isBlackListed &&
                    jobTitle == other.jobTitle &&
                    lastName == other.lastName &&
                    linkedinEmailId == other.linkedinEmailId &&
                    linkedinProspectUuid == other.linkedinProspectUuid &&
                    profileUrl == other.profileUrl &&
                    prospectUuid == other.prospectUuid &&
                    uniqueLinkedinId == other.uniqueLinkedinId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    aiFilterDecision,
                    aiFilterReasoning,
                    companyName,
                    connectionLevel,
                    customFields,
                    firstName,
                    fullName,
                    hasBeenAddedToAnExecutableSequence,
                    isBlackListed,
                    jobTitle,
                    lastName,
                    linkedinEmailId,
                    linkedinProspectUuid,
                    profileUrl,
                    prospectUuid,
                    uniqueLinkedinId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "LinkedinProspectList{aiFilterDecision=$aiFilterDecision, aiFilterReasoning=$aiFilterReasoning, companyName=$companyName, connectionLevel=$connectionLevel, customFields=$customFields, firstName=$firstName, fullName=$fullName, hasBeenAddedToAnExecutableSequence=$hasBeenAddedToAnExecutableSequence, isBlackListed=$isBlackListed, jobTitle=$jobTitle, lastName=$lastName, linkedinEmailId=$linkedinEmailId, linkedinProspectUuid=$linkedinProspectUuid, profileUrl=$profileUrl, prospectUuid=$prospectUuid, uniqueLinkedinId=$uniqueLinkedinId, additionalProperties=$additionalProperties}"
        }

        class SearchType @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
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

                @JvmStatic fun of(value: String) = SearchType(JsonField.of(value))
            }

            /** An enum containing [SearchType]'s known values. */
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
             * An enum containing [SearchType]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [SearchType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
                /**
                 * An enum member indicating that [SearchType] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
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
                    else -> throw SalesrobotDocsInvalidDataException("Unknown SearchType: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): SearchType = apply {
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

                return other is SearchType && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                acceptedConnectionLevels == other.acceptedConnectionLevels &&
                aiFilterEnabled == other.aiFilterEnabled &&
                aiFilterId == other.aiFilterId &&
                campaignFamily == other.campaignFamily &&
                campaignStats == other.campaignStats &&
                campaignType == other.campaignType &&
                collectContactInfo == other.collectContactInfo &&
                createSopOnCampaignStart == other.createSopOnCampaignStart &&
                dontAddIfInAnotherLinkedinAccountForMyUser ==
                    other.dontAddIfInAnotherLinkedinAccountForMyUser &&
                duplicateProspectsSkipped == other.duplicateProspectsSkipped &&
                enrichData == other.enrichData &&
                eventMessagingUrl == other.eventMessagingUrl &&
                fastFetchEnabled == other.fastFetchEnabled &&
                fetchAllAtOnce == other.fetchAllAtOnce &&
                groupMessagingUrl == other.groupMessagingUrl &&
                linkedinProspectList == other.linkedinProspectList &&
                name == other.name &&
                openInmailDiscover == other.openInmailDiscover &&
                originalUrl == other.originalUrl &&
                premiumOnly == other.premiumOnly &&
                prospectScrappedCount == other.prospectScrappedCount &&
                searchType == other.searchType &&
                sequence == other.sequence &&
                sequenceConditionals == other.sequenceConditionals &&
                sopGoal == other.sopGoal &&
                startedTime == other.startedTime &&
                status == other.status &&
                urlForSearch == other.urlForSearch &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                acceptedConnectionLevels,
                aiFilterEnabled,
                aiFilterId,
                campaignFamily,
                campaignStats,
                campaignType,
                collectContactInfo,
                createSopOnCampaignStart,
                dontAddIfInAnotherLinkedinAccountForMyUser,
                duplicateProspectsSkipped,
                enrichData,
                eventMessagingUrl,
                fastFetchEnabled,
                fetchAllAtOnce,
                groupMessagingUrl,
                linkedinProspectList,
                name,
                openInmailDiscover,
                originalUrl,
                premiumOnly,
                prospectScrappedCount,
                searchType,
                sequence,
                sequenceConditionals,
                sopGoal,
                startedTime,
                status,
                urlForSearch,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{acceptedConnectionLevels=$acceptedConnectionLevels, aiFilterEnabled=$aiFilterEnabled, aiFilterId=$aiFilterId, campaignFamily=$campaignFamily, campaignStats=$campaignStats, campaignType=$campaignType, collectContactInfo=$collectContactInfo, createSopOnCampaignStart=$createSopOnCampaignStart, dontAddIfInAnotherLinkedinAccountForMyUser=$dontAddIfInAnotherLinkedinAccountForMyUser, duplicateProspectsSkipped=$duplicateProspectsSkipped, enrichData=$enrichData, eventMessagingUrl=$eventMessagingUrl, fastFetchEnabled=$fastFetchEnabled, fetchAllAtOnce=$fetchAllAtOnce, groupMessagingUrl=$groupMessagingUrl, linkedinProspectList=$linkedinProspectList, name=$name, openInmailDiscover=$openInmailDiscover, originalUrl=$originalUrl, premiumOnly=$premiumOnly, prospectScrappedCount=$prospectScrappedCount, searchType=$searchType, sequence=$sequence, sequenceConditionals=$sequenceConditionals, sopGoal=$sopGoal, startedTime=$startedTime, status=$status, urlForSearch=$urlForSearch, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignTimeWiseStatListResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CampaignTimeWiseStatListResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
