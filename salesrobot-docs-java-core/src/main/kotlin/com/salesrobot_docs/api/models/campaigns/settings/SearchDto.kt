// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.settings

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SearchDto
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val aiFilterEnabled: JsonField<Boolean>,
    private val aiFilterId: JsonField<Long>,
    private val campaignFamily: JsonField<CampaignFamily>,
    private val collectContactInfo: JsonField<Boolean>,
    private val connectionLevels: JsonField<List<String>>,
    private val createSopOnCampaignStart: JsonField<Boolean>,
    private val dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>,
    private val enrichData: JsonField<Boolean>,
    private val eventMessageUrl: JsonField<String>,
    private val fetchAllAtOnce: JsonField<Boolean>,
    private val groupMessageUrl: JsonField<String>,
    private val name: JsonField<String>,
    private val newTags: JsonField<String>,
    private val openInmailDiscover: JsonField<Boolean>,
    private val premiumOnly: JsonField<Boolean>,
    private val scraperLinkedinAccountUuid: JsonField<String>,
    private val searchType: JsonField<String>,
    private val searchUrl: JsonField<String>,
    private val sendMessageUsingEvent: JsonField<Boolean>,
    private val sendMessageUsingGroup: JsonField<Boolean>,
    private val sopGoal: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("aiFilterEnabled")
        @ExcludeMissing
        aiFilterEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("aiFilterId") @ExcludeMissing aiFilterId: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("campaignFamily")
        @ExcludeMissing
        campaignFamily: JsonField<CampaignFamily> = JsonMissing.of(),
        @JsonProperty("collectContactInfo")
        @ExcludeMissing
        collectContactInfo: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("connectionLevels")
        @ExcludeMissing
        connectionLevels: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("createSopOnCampaignStart")
        @ExcludeMissing
        createSopOnCampaignStart: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
        @ExcludeMissing
        dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("enrichData")
        @ExcludeMissing
        enrichData: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("eventMessageUrl")
        @ExcludeMissing
        eventMessageUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("fetchAllAtOnce")
        @ExcludeMissing
        fetchAllAtOnce: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("groupMessageUrl")
        @ExcludeMissing
        groupMessageUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("newTags") @ExcludeMissing newTags: JsonField<String> = JsonMissing.of(),
        @JsonProperty("openInmailDiscover")
        @ExcludeMissing
        openInmailDiscover: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("premiumOnly")
        @ExcludeMissing
        premiumOnly: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("scraperLinkedinAccountUuid")
        @ExcludeMissing
        scraperLinkedinAccountUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("searchType")
        @ExcludeMissing
        searchType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("searchUrl") @ExcludeMissing searchUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sendMessageUsingEvent")
        @ExcludeMissing
        sendMessageUsingEvent: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sendMessageUsingGroup")
        @ExcludeMissing
        sendMessageUsingGroup: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sopGoal") @ExcludeMissing sopGoal: JsonField<String> = JsonMissing.of(),
    ) : this(
        aiFilterEnabled,
        aiFilterId,
        campaignFamily,
        collectContactInfo,
        connectionLevels,
        createSopOnCampaignStart,
        dontAddIfInAnotherLinkedinAccountForMyUser,
        enrichData,
        eventMessageUrl,
        fetchAllAtOnce,
        groupMessageUrl,
        name,
        newTags,
        openInmailDiscover,
        premiumOnly,
        scraperLinkedinAccountUuid,
        searchType,
        searchUrl,
        sendMessageUsingEvent,
        sendMessageUsingGroup,
        sopGoal,
        mutableMapOf(),
    )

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
    fun campaignFamily(): Optional<CampaignFamily> = campaignFamily.getOptional("campaignFamily")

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
    fun connectionLevels(): Optional<List<String>> =
        connectionLevels.getOptional("connectionLevels")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun createSopOnCampaignStart(): Optional<Boolean> =
        createSopOnCampaignStart.getOptional("createSopOnCampaignStart")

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
    fun enrichData(): Optional<Boolean> = enrichData.getOptional("enrichData")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun eventMessageUrl(): Optional<String> = eventMessageUrl.getOptional("eventMessageUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fetchAllAtOnce(): Optional<Boolean> = fetchAllAtOnce.getOptional("fetchAllAtOnce")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun groupMessageUrl(): Optional<String> = groupMessageUrl.getOptional("groupMessageUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun newTags(): Optional<String> = newTags.getOptional("newTags")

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
    fun premiumOnly(): Optional<Boolean> = premiumOnly.getOptional("premiumOnly")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun scraperLinkedinAccountUuid(): Optional<String> =
        scraperLinkedinAccountUuid.getOptional("scraperLinkedinAccountUuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchType(): Optional<String> = searchType.getOptional("searchType")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchUrl(): Optional<String> = searchUrl.getOptional("searchUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendMessageUsingEvent(): Optional<Boolean> =
        sendMessageUsingEvent.getOptional("sendMessageUsingEvent")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendMessageUsingGroup(): Optional<Boolean> =
        sendMessageUsingGroup.getOptional("sendMessageUsingGroup")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sopGoal(): Optional<String> = sopGoal.getOptional("sopGoal")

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
     * Returns the raw JSON value of [campaignFamily].
     *
     * Unlike [campaignFamily], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("campaignFamily")
    @ExcludeMissing
    fun _campaignFamily(): JsonField<CampaignFamily> = campaignFamily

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
     * Returns the raw JSON value of [connectionLevels].
     *
     * Unlike [connectionLevels], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("connectionLevels")
    @ExcludeMissing
    fun _connectionLevels(): JsonField<List<String>> = connectionLevels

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
     * Unlike [dontAddIfInAnotherLinkedinAccountForMyUser], this method doesn't throw if the JSON
     * field has an unexpected type.
     */
    @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
    @ExcludeMissing
    fun _dontAddIfInAnotherLinkedinAccountForMyUser(): JsonField<Boolean> =
        dontAddIfInAnotherLinkedinAccountForMyUser

    /**
     * Returns the raw JSON value of [enrichData].
     *
     * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enrichData") @ExcludeMissing fun _enrichData(): JsonField<Boolean> = enrichData

    /**
     * Returns the raw JSON value of [eventMessageUrl].
     *
     * Unlike [eventMessageUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("eventMessageUrl")
    @ExcludeMissing
    fun _eventMessageUrl(): JsonField<String> = eventMessageUrl

    /**
     * Returns the raw JSON value of [fetchAllAtOnce].
     *
     * Unlike [fetchAllAtOnce], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fetchAllAtOnce")
    @ExcludeMissing
    fun _fetchAllAtOnce(): JsonField<Boolean> = fetchAllAtOnce

    /**
     * Returns the raw JSON value of [groupMessageUrl].
     *
     * Unlike [groupMessageUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("groupMessageUrl")
    @ExcludeMissing
    fun _groupMessageUrl(): JsonField<String> = groupMessageUrl

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [newTags].
     *
     * Unlike [newTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("newTags") @ExcludeMissing fun _newTags(): JsonField<String> = newTags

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
     * Returns the raw JSON value of [premiumOnly].
     *
     * Unlike [premiumOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("premiumOnly")
    @ExcludeMissing
    fun _premiumOnly(): JsonField<Boolean> = premiumOnly

    /**
     * Returns the raw JSON value of [scraperLinkedinAccountUuid].
     *
     * Unlike [scraperLinkedinAccountUuid], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("scraperLinkedinAccountUuid")
    @ExcludeMissing
    fun _scraperLinkedinAccountUuid(): JsonField<String> = scraperLinkedinAccountUuid

    /**
     * Returns the raw JSON value of [searchType].
     *
     * Unlike [searchType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("searchType") @ExcludeMissing fun _searchType(): JsonField<String> = searchType

    /**
     * Returns the raw JSON value of [searchUrl].
     *
     * Unlike [searchUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("searchUrl") @ExcludeMissing fun _searchUrl(): JsonField<String> = searchUrl

    /**
     * Returns the raw JSON value of [sendMessageUsingEvent].
     *
     * Unlike [sendMessageUsingEvent], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("sendMessageUsingEvent")
    @ExcludeMissing
    fun _sendMessageUsingEvent(): JsonField<Boolean> = sendMessageUsingEvent

    /**
     * Returns the raw JSON value of [sendMessageUsingGroup].
     *
     * Unlike [sendMessageUsingGroup], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("sendMessageUsingGroup")
    @ExcludeMissing
    fun _sendMessageUsingGroup(): JsonField<Boolean> = sendMessageUsingGroup

    /**
     * Returns the raw JSON value of [sopGoal].
     *
     * Unlike [sopGoal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sopGoal") @ExcludeMissing fun _sopGoal(): JsonField<String> = sopGoal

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

        /** Returns a mutable builder for constructing an instance of [SearchDto]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SearchDto]. */
    class Builder internal constructor() {

        private var aiFilterEnabled: JsonField<Boolean> = JsonMissing.of()
        private var aiFilterId: JsonField<Long> = JsonMissing.of()
        private var campaignFamily: JsonField<CampaignFamily> = JsonMissing.of()
        private var collectContactInfo: JsonField<Boolean> = JsonMissing.of()
        private var connectionLevels: JsonField<MutableList<String>>? = null
        private var createSopOnCampaignStart: JsonField<Boolean> = JsonMissing.of()
        private var dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> =
            JsonMissing.of()
        private var enrichData: JsonField<Boolean> = JsonMissing.of()
        private var eventMessageUrl: JsonField<String> = JsonMissing.of()
        private var fetchAllAtOnce: JsonField<Boolean> = JsonMissing.of()
        private var groupMessageUrl: JsonField<String> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var newTags: JsonField<String> = JsonMissing.of()
        private var openInmailDiscover: JsonField<Boolean> = JsonMissing.of()
        private var premiumOnly: JsonField<Boolean> = JsonMissing.of()
        private var scraperLinkedinAccountUuid: JsonField<String> = JsonMissing.of()
        private var searchType: JsonField<String> = JsonMissing.of()
        private var searchUrl: JsonField<String> = JsonMissing.of()
        private var sendMessageUsingEvent: JsonField<Boolean> = JsonMissing.of()
        private var sendMessageUsingGroup: JsonField<Boolean> = JsonMissing.of()
        private var sopGoal: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(searchDto: SearchDto) = apply {
            aiFilterEnabled = searchDto.aiFilterEnabled
            aiFilterId = searchDto.aiFilterId
            campaignFamily = searchDto.campaignFamily
            collectContactInfo = searchDto.collectContactInfo
            connectionLevels = searchDto.connectionLevels.map { it.toMutableList() }
            createSopOnCampaignStart = searchDto.createSopOnCampaignStart
            dontAddIfInAnotherLinkedinAccountForMyUser =
                searchDto.dontAddIfInAnotherLinkedinAccountForMyUser
            enrichData = searchDto.enrichData
            eventMessageUrl = searchDto.eventMessageUrl
            fetchAllAtOnce = searchDto.fetchAllAtOnce
            groupMessageUrl = searchDto.groupMessageUrl
            name = searchDto.name
            newTags = searchDto.newTags
            openInmailDiscover = searchDto.openInmailDiscover
            premiumOnly = searchDto.premiumOnly
            scraperLinkedinAccountUuid = searchDto.scraperLinkedinAccountUuid
            searchType = searchDto.searchType
            searchUrl = searchDto.searchUrl
            sendMessageUsingEvent = searchDto.sendMessageUsingEvent
            sendMessageUsingGroup = searchDto.sendMessageUsingGroup
            sopGoal = searchDto.sopGoal
            additionalProperties = searchDto.additionalProperties.toMutableMap()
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

        fun connectionLevels(connectionLevels: List<String>) =
            connectionLevels(JsonField.of(connectionLevels))

        /**
         * Sets [Builder.connectionLevels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionLevels] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectionLevels(connectionLevels: JsonField<List<String>>) = apply {
            this.connectionLevels = connectionLevels.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [connectionLevels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addConnectionLevel(connectionLevel: String) = apply {
            connectionLevels =
                (connectionLevels ?: JsonField.of(mutableListOf())).also {
                    checkKnown("connectionLevels", it).add(connectionLevel)
                }
        }

        fun createSopOnCampaignStart(createSopOnCampaignStart: Boolean) =
            createSopOnCampaignStart(JsonField.of(createSopOnCampaignStart))

        /**
         * Sets [Builder.createSopOnCampaignStart] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createSopOnCampaignStart] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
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
         * well-typed [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun dontAddIfInAnotherLinkedinAccountForMyUser(
            dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>
        ) = apply {
            this.dontAddIfInAnotherLinkedinAccountForMyUser =
                dontAddIfInAnotherLinkedinAccountForMyUser
        }

        fun enrichData(enrichData: Boolean) = enrichData(JsonField.of(enrichData))

        /**
         * Sets [Builder.enrichData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enrichData] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun enrichData(enrichData: JsonField<Boolean>) = apply { this.enrichData = enrichData }

        fun eventMessageUrl(eventMessageUrl: String) =
            eventMessageUrl(JsonField.of(eventMessageUrl))

        /**
         * Sets [Builder.eventMessageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventMessageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventMessageUrl(eventMessageUrl: JsonField<String>) = apply {
            this.eventMessageUrl = eventMessageUrl
        }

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

        fun groupMessageUrl(groupMessageUrl: String) =
            groupMessageUrl(JsonField.of(groupMessageUrl))

        /**
         * Sets [Builder.groupMessageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupMessageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupMessageUrl(groupMessageUrl: JsonField<String>) = apply {
            this.groupMessageUrl = groupMessageUrl
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun newTags(newTags: String) = newTags(JsonField.of(newTags))

        /**
         * Sets [Builder.newTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.newTags] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun newTags(newTags: JsonField<String>) = apply { this.newTags = newTags }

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

        fun premiumOnly(premiumOnly: Boolean) = premiumOnly(JsonField.of(premiumOnly))

        /**
         * Sets [Builder.premiumOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.premiumOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun premiumOnly(premiumOnly: JsonField<Boolean>) = apply { this.premiumOnly = premiumOnly }

        fun scraperLinkedinAccountUuid(scraperLinkedinAccountUuid: String) =
            scraperLinkedinAccountUuid(JsonField.of(scraperLinkedinAccountUuid))

        /**
         * Sets [Builder.scraperLinkedinAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scraperLinkedinAccountUuid] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun scraperLinkedinAccountUuid(scraperLinkedinAccountUuid: JsonField<String>) = apply {
            this.scraperLinkedinAccountUuid = scraperLinkedinAccountUuid
        }

        fun searchType(searchType: String) = searchType(JsonField.of(searchType))

        /**
         * Sets [Builder.searchType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun searchType(searchType: JsonField<String>) = apply { this.searchType = searchType }

        fun searchUrl(searchUrl: String) = searchUrl(JsonField.of(searchUrl))

        /**
         * Sets [Builder.searchUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun searchUrl(searchUrl: JsonField<String>) = apply { this.searchUrl = searchUrl }

        fun sendMessageUsingEvent(sendMessageUsingEvent: Boolean) =
            sendMessageUsingEvent(JsonField.of(sendMessageUsingEvent))

        /**
         * Sets [Builder.sendMessageUsingEvent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendMessageUsingEvent] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sendMessageUsingEvent(sendMessageUsingEvent: JsonField<Boolean>) = apply {
            this.sendMessageUsingEvent = sendMessageUsingEvent
        }

        fun sendMessageUsingGroup(sendMessageUsingGroup: Boolean) =
            sendMessageUsingGroup(JsonField.of(sendMessageUsingGroup))

        /**
         * Sets [Builder.sendMessageUsingGroup] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendMessageUsingGroup] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sendMessageUsingGroup(sendMessageUsingGroup: JsonField<Boolean>) = apply {
            this.sendMessageUsingGroup = sendMessageUsingGroup
        }

        fun sopGoal(sopGoal: String) = sopGoal(JsonField.of(sopGoal))

        /**
         * Sets [Builder.sopGoal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sopGoal] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun sopGoal(sopGoal: JsonField<String>) = apply { this.sopGoal = sopGoal }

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
         * Returns an immutable instance of [SearchDto].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SearchDto =
            SearchDto(
                aiFilterEnabled,
                aiFilterId,
                campaignFamily,
                collectContactInfo,
                (connectionLevels ?: JsonMissing.of()).map { it.toImmutable() },
                createSopOnCampaignStart,
                dontAddIfInAnotherLinkedinAccountForMyUser,
                enrichData,
                eventMessageUrl,
                fetchAllAtOnce,
                groupMessageUrl,
                name,
                newTags,
                openInmailDiscover,
                premiumOnly,
                scraperLinkedinAccountUuid,
                searchType,
                searchUrl,
                sendMessageUsingEvent,
                sendMessageUsingGroup,
                sopGoal,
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
    fun validate(): SearchDto = apply {
        if (validated) {
            return@apply
        }

        aiFilterEnabled()
        aiFilterId()
        campaignFamily().ifPresent { it.validate() }
        collectContactInfo()
        connectionLevels()
        createSopOnCampaignStart()
        dontAddIfInAnotherLinkedinAccountForMyUser()
        enrichData()
        eventMessageUrl()
        fetchAllAtOnce()
        groupMessageUrl()
        name()
        newTags()
        openInmailDiscover()
        premiumOnly()
        scraperLinkedinAccountUuid()
        searchType()
        searchUrl()
        sendMessageUsingEvent()
        sendMessageUsingGroup()
        sopGoal()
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
        (if (aiFilterEnabled.asKnown().isPresent) 1 else 0) +
            (if (aiFilterId.asKnown().isPresent) 1 else 0) +
            (campaignFamily.asKnown().getOrNull()?.validity() ?: 0) +
            (if (collectContactInfo.asKnown().isPresent) 1 else 0) +
            (connectionLevels.asKnown().getOrNull()?.size ?: 0) +
            (if (createSopOnCampaignStart.asKnown().isPresent) 1 else 0) +
            (if (dontAddIfInAnotherLinkedinAccountForMyUser.asKnown().isPresent) 1 else 0) +
            (if (enrichData.asKnown().isPresent) 1 else 0) +
            (if (eventMessageUrl.asKnown().isPresent) 1 else 0) +
            (if (fetchAllAtOnce.asKnown().isPresent) 1 else 0) +
            (if (groupMessageUrl.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (newTags.asKnown().isPresent) 1 else 0) +
            (if (openInmailDiscover.asKnown().isPresent) 1 else 0) +
            (if (premiumOnly.asKnown().isPresent) 1 else 0) +
            (if (scraperLinkedinAccountUuid.asKnown().isPresent) 1 else 0) +
            (if (searchType.asKnown().isPresent) 1 else 0) +
            (if (searchUrl.asKnown().isPresent) 1 else 0) +
            (if (sendMessageUsingEvent.asKnown().isPresent) 1 else 0) +
            (if (sendMessageUsingGroup.asKnown().isPresent) 1 else 0) +
            (if (sopGoal.asKnown().isPresent) 1 else 0)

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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SearchDto &&
            aiFilterEnabled == other.aiFilterEnabled &&
            aiFilterId == other.aiFilterId &&
            campaignFamily == other.campaignFamily &&
            collectContactInfo == other.collectContactInfo &&
            connectionLevels == other.connectionLevels &&
            createSopOnCampaignStart == other.createSopOnCampaignStart &&
            dontAddIfInAnotherLinkedinAccountForMyUser ==
                other.dontAddIfInAnotherLinkedinAccountForMyUser &&
            enrichData == other.enrichData &&
            eventMessageUrl == other.eventMessageUrl &&
            fetchAllAtOnce == other.fetchAllAtOnce &&
            groupMessageUrl == other.groupMessageUrl &&
            name == other.name &&
            newTags == other.newTags &&
            openInmailDiscover == other.openInmailDiscover &&
            premiumOnly == other.premiumOnly &&
            scraperLinkedinAccountUuid == other.scraperLinkedinAccountUuid &&
            searchType == other.searchType &&
            searchUrl == other.searchUrl &&
            sendMessageUsingEvent == other.sendMessageUsingEvent &&
            sendMessageUsingGroup == other.sendMessageUsingGroup &&
            sopGoal == other.sopGoal &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            aiFilterEnabled,
            aiFilterId,
            campaignFamily,
            collectContactInfo,
            connectionLevels,
            createSopOnCampaignStart,
            dontAddIfInAnotherLinkedinAccountForMyUser,
            enrichData,
            eventMessageUrl,
            fetchAllAtOnce,
            groupMessageUrl,
            name,
            newTags,
            openInmailDiscover,
            premiumOnly,
            scraperLinkedinAccountUuid,
            searchType,
            searchUrl,
            sendMessageUsingEvent,
            sendMessageUsingGroup,
            sopGoal,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SearchDto{aiFilterEnabled=$aiFilterEnabled, aiFilterId=$aiFilterId, campaignFamily=$campaignFamily, collectContactInfo=$collectContactInfo, connectionLevels=$connectionLevels, createSopOnCampaignStart=$createSopOnCampaignStart, dontAddIfInAnotherLinkedinAccountForMyUser=$dontAddIfInAnotherLinkedinAccountForMyUser, enrichData=$enrichData, eventMessageUrl=$eventMessageUrl, fetchAllAtOnce=$fetchAllAtOnce, groupMessageUrl=$groupMessageUrl, name=$name, newTags=$newTags, openInmailDiscover=$openInmailDiscover, premiumOnly=$premiumOnly, scraperLinkedinAccountUuid=$scraperLinkedinAccountUuid, searchType=$searchType, searchUrl=$searchUrl, sendMessageUsingEvent=$sendMessageUsingEvent, sendMessageUsingGroup=$sendMessageUsingGroup, sopGoal=$sopGoal, additionalProperties=$additionalProperties}"
}
