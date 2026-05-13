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
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Create Campaign */
class CampaignCreateParams
private constructor(
    private val queryLinkedinAccountUuid: String,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun queryLinkedinAccountUuid(): String = queryLinkedinAccountUuid

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun allSelected(): Optional<Boolean> = body.allSelected()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignFamily(): Optional<CampaignFamily> = body.campaignFamily()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignName(): Optional<String> = body.campaignName()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignType(): Optional<CampaignType> = body.campaignType()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun collectContactInfo(): Optional<Boolean> = body.collectContactInfo()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyNames(): Optional<List<String>> = body.companyNames()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun connectionLevels(): Optional<List<String>> = body.connectionLevels()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun enrichData(): Optional<Boolean> = body.enrichData()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fetchFinished(): Optional<Boolean> = body.fetchFinished()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun groupUrl(): Optional<String> = body.groupUrl()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isBulkCampaign(): Optional<Boolean> = body.isBulkCampaign()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun jobTitles(): Optional<List<String>> = body.jobTitles()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun bodyLinkedinAccountUuid(): Optional<String> = body.bodyLinkedinAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun nylasAccountUuid(): Optional<String> = body.nylasAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun poolProspectUuidList(): Optional<List<String>> = body.poolProspectUuidList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun premiumOnly(): Optional<Boolean> = body.premiumOnly()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectParams(): Optional<CampaignUpdateProspectParams> = body.prospectParams()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun runnerAccountUuidList(): Optional<List<String>> = body.runnerAccountUuidList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun runnerLinkedinAccountUuidList(): Optional<List<String>> =
        body.runnerLinkedinAccountUuidList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun runnerNylasAccountUuidList(): Optional<List<String>> = body.runnerNylasAccountUuidList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchStr(): Optional<String> = body.searchStr()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun skipDuplicate(): Optional<Boolean> = body.skipDuplicate()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun source(): Optional<String> = body.source()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun startCampaignNow(): Optional<Boolean> = body.startCampaignNow()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun tags(): Optional<String> = body.tags()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun templateUuid(): Optional<String> = body.templateUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun unwantedTags(): Optional<String> = body.unwantedTags()

    /**
     * Returns the raw JSON value of [allSelected].
     *
     * Unlike [allSelected], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _allSelected(): JsonField<Boolean> = body._allSelected()

    /**
     * Returns the raw JSON value of [campaignFamily].
     *
     * Unlike [campaignFamily], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignFamily(): JsonField<CampaignFamily> = body._campaignFamily()

    /**
     * Returns the raw JSON value of [campaignName].
     *
     * Unlike [campaignName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignName(): JsonField<String> = body._campaignName()

    /**
     * Returns the raw JSON value of [campaignType].
     *
     * Unlike [campaignType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignType(): JsonField<CampaignType> = body._campaignType()

    /**
     * Returns the raw JSON value of [collectContactInfo].
     *
     * Unlike [collectContactInfo], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _collectContactInfo(): JsonField<Boolean> = body._collectContactInfo()

    /**
     * Returns the raw JSON value of [companyNames].
     *
     * Unlike [companyNames], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _companyNames(): JsonField<List<String>> = body._companyNames()

    /**
     * Returns the raw JSON value of [connectionLevels].
     *
     * Unlike [connectionLevels], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _connectionLevels(): JsonField<List<String>> = body._connectionLevels()

    /**
     * Returns the raw JSON value of [enrichData].
     *
     * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enrichData(): JsonField<Boolean> = body._enrichData()

    /**
     * Returns the raw JSON value of [fetchFinished].
     *
     * Unlike [fetchFinished], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fetchFinished(): JsonField<Boolean> = body._fetchFinished()

    /**
     * Returns the raw JSON value of [groupUrl].
     *
     * Unlike [groupUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _groupUrl(): JsonField<String> = body._groupUrl()

    /**
     * Returns the raw JSON value of [isBulkCampaign].
     *
     * Unlike [isBulkCampaign], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isBulkCampaign(): JsonField<Boolean> = body._isBulkCampaign()

    /**
     * Returns the raw JSON value of [jobTitles].
     *
     * Unlike [jobTitles], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _jobTitles(): JsonField<List<String>> = body._jobTitles()

    /**
     * Returns the raw JSON value of [bodyLinkedinAccountUuid].
     *
     * Unlike [bodyLinkedinAccountUuid], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _bodyLinkedinAccountUuid(): JsonField<String> = body._bodyLinkedinAccountUuid()

    /**
     * Returns the raw JSON value of [nylasAccountUuid].
     *
     * Unlike [nylasAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _nylasAccountUuid(): JsonField<String> = body._nylasAccountUuid()

    /**
     * Returns the raw JSON value of [poolProspectUuidList].
     *
     * Unlike [poolProspectUuidList], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _poolProspectUuidList(): JsonField<List<String>> = body._poolProspectUuidList()

    /**
     * Returns the raw JSON value of [premiumOnly].
     *
     * Unlike [premiumOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _premiumOnly(): JsonField<Boolean> = body._premiumOnly()

    /**
     * Returns the raw JSON value of [prospectParams].
     *
     * Unlike [prospectParams], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _prospectParams(): JsonField<CampaignUpdateProspectParams> = body._prospectParams()

    /**
     * Returns the raw JSON value of [runnerAccountUuidList].
     *
     * Unlike [runnerAccountUuidList], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _runnerAccountUuidList(): JsonField<List<String>> = body._runnerAccountUuidList()

    /**
     * Returns the raw JSON value of [runnerLinkedinAccountUuidList].
     *
     * Unlike [runnerLinkedinAccountUuidList], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _runnerLinkedinAccountUuidList(): JsonField<List<String>> =
        body._runnerLinkedinAccountUuidList()

    /**
     * Returns the raw JSON value of [runnerNylasAccountUuidList].
     *
     * Unlike [runnerNylasAccountUuidList], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _runnerNylasAccountUuidList(): JsonField<List<String>> = body._runnerNylasAccountUuidList()

    /**
     * Returns the raw JSON value of [searchStr].
     *
     * Unlike [searchStr], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _searchStr(): JsonField<String> = body._searchStr()

    /**
     * Returns the raw JSON value of [skipDuplicate].
     *
     * Unlike [skipDuplicate], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _skipDuplicate(): JsonField<Boolean> = body._skipDuplicate()

    /**
     * Returns the raw JSON value of [source].
     *
     * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _source(): JsonField<String> = body._source()

    /**
     * Returns the raw JSON value of [startCampaignNow].
     *
     * Unlike [startCampaignNow], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _startCampaignNow(): JsonField<Boolean> = body._startCampaignNow()

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tags(): JsonField<String> = body._tags()

    /**
     * Returns the raw JSON value of [templateUuid].
     *
     * Unlike [templateUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _templateUuid(): JsonField<String> = body._templateUuid()

    /**
     * Returns the raw JSON value of [unwantedTags].
     *
     * Unlike [unwantedTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _unwantedTags(): JsonField<String> = body._unwantedTags()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CampaignCreateParams].
         *
         * The following fields are required:
         * ```java
         * .queryLinkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignCreateParams]. */
    class Builder internal constructor() {

        private var queryLinkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(campaignCreateParams: CampaignCreateParams) = apply {
            queryLinkedinAccountUuid = campaignCreateParams.queryLinkedinAccountUuid
            body = campaignCreateParams.body.toBuilder()
            additionalHeaders = campaignCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = campaignCreateParams.additionalQueryParams.toBuilder()
        }

        fun queryLinkedinAccountUuid(queryLinkedinAccountUuid: String) = apply {
            this.queryLinkedinAccountUuid = queryLinkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [allSelected]
         * - [campaignFamily]
         * - [campaignName]
         * - [campaignType]
         * - [collectContactInfo]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun allSelected(allSelected: Boolean) = apply { body.allSelected(allSelected) }

        /**
         * Sets [Builder.allSelected] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allSelected] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun allSelected(allSelected: JsonField<Boolean>) = apply { body.allSelected(allSelected) }

        fun campaignFamily(campaignFamily: CampaignFamily) = apply {
            body.campaignFamily(campaignFamily)
        }

        /**
         * Sets [Builder.campaignFamily] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignFamily] with a well-typed [CampaignFamily] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignFamily(campaignFamily: JsonField<CampaignFamily>) = apply {
            body.campaignFamily(campaignFamily)
        }

        fun campaignName(campaignName: String) = apply { body.campaignName(campaignName) }

        /**
         * Sets [Builder.campaignName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun campaignName(campaignName: JsonField<String>) = apply {
            body.campaignName(campaignName)
        }

        fun campaignType(campaignType: CampaignType) = apply { body.campaignType(campaignType) }

        /**
         * Sets [Builder.campaignType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignType] with a well-typed [CampaignType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignType(campaignType: JsonField<CampaignType>) = apply {
            body.campaignType(campaignType)
        }

        fun collectContactInfo(collectContactInfo: Boolean) = apply {
            body.collectContactInfo(collectContactInfo)
        }

        /**
         * Sets [Builder.collectContactInfo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.collectContactInfo] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun collectContactInfo(collectContactInfo: JsonField<Boolean>) = apply {
            body.collectContactInfo(collectContactInfo)
        }

        fun companyNames(companyNames: List<String>) = apply { body.companyNames(companyNames) }

        /**
         * Sets [Builder.companyNames] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyNames] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun companyNames(companyNames: JsonField<List<String>>) = apply {
            body.companyNames(companyNames)
        }

        /**
         * Adds a single [String] to [companyNames].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCompanyName(companyName: String) = apply { body.addCompanyName(companyName) }

        fun connectionLevels(connectionLevels: List<String>) = apply {
            body.connectionLevels(connectionLevels)
        }

        /**
         * Sets [Builder.connectionLevels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionLevels] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectionLevels(connectionLevels: JsonField<List<String>>) = apply {
            body.connectionLevels(connectionLevels)
        }

        /**
         * Adds a single [String] to [connectionLevels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addConnectionLevel(connectionLevel: String) = apply {
            body.addConnectionLevel(connectionLevel)
        }

        fun enrichData(enrichData: Boolean) = apply { body.enrichData(enrichData) }

        /**
         * Sets [Builder.enrichData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enrichData] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun enrichData(enrichData: JsonField<Boolean>) = apply { body.enrichData(enrichData) }

        fun fetchFinished(fetchFinished: Boolean) = apply { body.fetchFinished(fetchFinished) }

        /**
         * Sets [Builder.fetchFinished] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fetchFinished] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fetchFinished(fetchFinished: JsonField<Boolean>) = apply {
            body.fetchFinished(fetchFinished)
        }

        fun groupUrl(groupUrl: String) = apply { body.groupUrl(groupUrl) }

        /**
         * Sets [Builder.groupUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupUrl] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun groupUrl(groupUrl: JsonField<String>) = apply { body.groupUrl(groupUrl) }

        fun isBulkCampaign(isBulkCampaign: Boolean) = apply { body.isBulkCampaign(isBulkCampaign) }

        /**
         * Sets [Builder.isBulkCampaign] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isBulkCampaign] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isBulkCampaign(isBulkCampaign: JsonField<Boolean>) = apply {
            body.isBulkCampaign(isBulkCampaign)
        }

        fun jobTitles(jobTitles: List<String>) = apply { body.jobTitles(jobTitles) }

        /**
         * Sets [Builder.jobTitles] to an arbitrary JSON value.
         *
         * You should usually call [Builder.jobTitles] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun jobTitles(jobTitles: JsonField<List<String>>) = apply { body.jobTitles(jobTitles) }

        /**
         * Adds a single [String] to [jobTitles].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addJobTitle(jobTitle: String) = apply { body.addJobTitle(jobTitle) }

        fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: String) = apply {
            body.bodyLinkedinAccountUuid(bodyLinkedinAccountUuid)
        }

        /**
         * Sets [Builder.bodyLinkedinAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bodyLinkedinAccountUuid] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: JsonField<String>) = apply {
            body.bodyLinkedinAccountUuid(bodyLinkedinAccountUuid)
        }

        fun nylasAccountUuid(nylasAccountUuid: String) = apply {
            body.nylasAccountUuid(nylasAccountUuid)
        }

        /**
         * Sets [Builder.nylasAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nylasAccountUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun nylasAccountUuid(nylasAccountUuid: JsonField<String>) = apply {
            body.nylasAccountUuid(nylasAccountUuid)
        }

        fun poolProspectUuidList(poolProspectUuidList: List<String>) = apply {
            body.poolProspectUuidList(poolProspectUuidList)
        }

        /**
         * Sets [Builder.poolProspectUuidList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.poolProspectUuidList] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun poolProspectUuidList(poolProspectUuidList: JsonField<List<String>>) = apply {
            body.poolProspectUuidList(poolProspectUuidList)
        }

        /**
         * Adds a single [String] to [Builder.poolProspectUuidList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPoolProspectUuidList(poolProspectUuidList: String) = apply {
            body.addPoolProspectUuidList(poolProspectUuidList)
        }

        fun premiumOnly(premiumOnly: Boolean) = apply { body.premiumOnly(premiumOnly) }

        /**
         * Sets [Builder.premiumOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.premiumOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun premiumOnly(premiumOnly: JsonField<Boolean>) = apply { body.premiumOnly(premiumOnly) }

        fun prospectParams(prospectParams: CampaignUpdateProspectParams) = apply {
            body.prospectParams(prospectParams)
        }

        /**
         * Sets [Builder.prospectParams] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectParams] with a well-typed
         * [CampaignUpdateProspectParams] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun prospectParams(prospectParams: JsonField<CampaignUpdateProspectParams>) = apply {
            body.prospectParams(prospectParams)
        }

        fun runnerAccountUuidList(runnerAccountUuidList: List<String>) = apply {
            body.runnerAccountUuidList(runnerAccountUuidList)
        }

        /**
         * Sets [Builder.runnerAccountUuidList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runnerAccountUuidList] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun runnerAccountUuidList(runnerAccountUuidList: JsonField<List<String>>) = apply {
            body.runnerAccountUuidList(runnerAccountUuidList)
        }

        /**
         * Adds a single [String] to [Builder.runnerAccountUuidList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRunnerAccountUuidList(runnerAccountUuidList: String) = apply {
            body.addRunnerAccountUuidList(runnerAccountUuidList)
        }

        fun runnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList: List<String>) = apply {
            body.runnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList)
        }

        /**
         * Sets [Builder.runnerLinkedinAccountUuidList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runnerLinkedinAccountUuidList] with a well-typed
         * `List<String>` value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun runnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList: JsonField<List<String>>) =
            apply {
                body.runnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList)
            }

        /**
         * Adds a single [String] to [Builder.runnerLinkedinAccountUuidList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRunnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList: String) = apply {
            body.addRunnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList)
        }

        fun runnerNylasAccountUuidList(runnerNylasAccountUuidList: List<String>) = apply {
            body.runnerNylasAccountUuidList(runnerNylasAccountUuidList)
        }

        /**
         * Sets [Builder.runnerNylasAccountUuidList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runnerNylasAccountUuidList] with a well-typed
         * `List<String>` value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun runnerNylasAccountUuidList(runnerNylasAccountUuidList: JsonField<List<String>>) =
            apply {
                body.runnerNylasAccountUuidList(runnerNylasAccountUuidList)
            }

        /**
         * Adds a single [String] to [Builder.runnerNylasAccountUuidList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRunnerNylasAccountUuidList(runnerNylasAccountUuidList: String) = apply {
            body.addRunnerNylasAccountUuidList(runnerNylasAccountUuidList)
        }

        fun searchStr(searchStr: String) = apply { body.searchStr(searchStr) }

        /**
         * Sets [Builder.searchStr] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchStr] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun searchStr(searchStr: JsonField<String>) = apply { body.searchStr(searchStr) }

        fun skipDuplicate(skipDuplicate: Boolean) = apply { body.skipDuplicate(skipDuplicate) }

        /**
         * Sets [Builder.skipDuplicate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skipDuplicate] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun skipDuplicate(skipDuplicate: JsonField<Boolean>) = apply {
            body.skipDuplicate(skipDuplicate)
        }

        fun source(source: String) = apply { body.source(source) }

        /**
         * Sets [Builder.source] to an arbitrary JSON value.
         *
         * You should usually call [Builder.source] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun source(source: JsonField<String>) = apply { body.source(source) }

        fun startCampaignNow(startCampaignNow: Boolean) = apply {
            body.startCampaignNow(startCampaignNow)
        }

        /**
         * Sets [Builder.startCampaignNow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startCampaignNow] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startCampaignNow(startCampaignNow: JsonField<Boolean>) = apply {
            body.startCampaignNow(startCampaignNow)
        }

        fun tags(tags: String) = apply { body.tags(tags) }

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tags(tags: JsonField<String>) = apply { body.tags(tags) }

        fun templateUuid(templateUuid: String) = apply { body.templateUuid(templateUuid) }

        /**
         * Sets [Builder.templateUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.templateUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun templateUuid(templateUuid: JsonField<String>) = apply {
            body.templateUuid(templateUuid)
        }

        fun unwantedTags(unwantedTags: String) = apply { body.unwantedTags(unwantedTags) }

        /**
         * Sets [Builder.unwantedTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unwantedTags] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun unwantedTags(unwantedTags: JsonField<String>) = apply {
            body.unwantedTags(unwantedTags)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [CampaignCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .queryLinkedinAccountUuid()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CampaignCreateParams =
            CampaignCreateParams(
                checkRequired("queryLinkedinAccountUuid", queryLinkedinAccountUuid),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("linkedinAccountUuid", queryLinkedinAccountUuid)
                putAll(additionalQueryParams)
            }
            .build()

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allSelected: JsonField<Boolean>,
        private val campaignFamily: JsonField<CampaignFamily>,
        private val campaignName: JsonField<String>,
        private val campaignType: JsonField<CampaignType>,
        private val collectContactInfo: JsonField<Boolean>,
        private val companyNames: JsonField<List<String>>,
        private val connectionLevels: JsonField<List<String>>,
        private val enrichData: JsonField<Boolean>,
        private val fetchFinished: JsonField<Boolean>,
        private val groupUrl: JsonField<String>,
        private val isBulkCampaign: JsonField<Boolean>,
        private val jobTitles: JsonField<List<String>>,
        private val bodyLinkedinAccountUuid: JsonField<String>,
        private val nylasAccountUuid: JsonField<String>,
        private val poolProspectUuidList: JsonField<List<String>>,
        private val premiumOnly: JsonField<Boolean>,
        private val prospectParams: JsonField<CampaignUpdateProspectParams>,
        private val runnerAccountUuidList: JsonField<List<String>>,
        private val runnerLinkedinAccountUuidList: JsonField<List<String>>,
        private val runnerNylasAccountUuidList: JsonField<List<String>>,
        private val searchStr: JsonField<String>,
        private val skipDuplicate: JsonField<Boolean>,
        private val source: JsonField<String>,
        private val startCampaignNow: JsonField<Boolean>,
        private val tags: JsonField<String>,
        private val templateUuid: JsonField<String>,
        private val unwantedTags: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allSelected")
            @ExcludeMissing
            allSelected: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("campaignFamily")
            @ExcludeMissing
            campaignFamily: JsonField<CampaignFamily> = JsonMissing.of(),
            @JsonProperty("campaignName")
            @ExcludeMissing
            campaignName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("campaignType")
            @ExcludeMissing
            campaignType: JsonField<CampaignType> = JsonMissing.of(),
            @JsonProperty("collectContactInfo")
            @ExcludeMissing
            collectContactInfo: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("companyNames")
            @ExcludeMissing
            companyNames: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("connectionLevels")
            @ExcludeMissing
            connectionLevels: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("enrichData")
            @ExcludeMissing
            enrichData: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("fetchFinished")
            @ExcludeMissing
            fetchFinished: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("groupUrl")
            @ExcludeMissing
            groupUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("isBulkCampaign")
            @ExcludeMissing
            isBulkCampaign: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("jobTitles")
            @ExcludeMissing
            jobTitles: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("linkedinAccountUuid")
            @ExcludeMissing
            bodyLinkedinAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("nylasAccountUuid")
            @ExcludeMissing
            nylasAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("poolProspectUuidList")
            @ExcludeMissing
            poolProspectUuidList: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("premiumOnly")
            @ExcludeMissing
            premiumOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("prospectParams")
            @ExcludeMissing
            prospectParams: JsonField<CampaignUpdateProspectParams> = JsonMissing.of(),
            @JsonProperty("runnerAccountUuidList")
            @ExcludeMissing
            runnerAccountUuidList: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("runnerLinkedinAccountUuidList")
            @ExcludeMissing
            runnerLinkedinAccountUuidList: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("runnerNylasAccountUuidList")
            @ExcludeMissing
            runnerNylasAccountUuidList: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("searchStr")
            @ExcludeMissing
            searchStr: JsonField<String> = JsonMissing.of(),
            @JsonProperty("skipDuplicate")
            @ExcludeMissing
            skipDuplicate: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("source") @ExcludeMissing source: JsonField<String> = JsonMissing.of(),
            @JsonProperty("startCampaignNow")
            @ExcludeMissing
            startCampaignNow: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("tags") @ExcludeMissing tags: JsonField<String> = JsonMissing.of(),
            @JsonProperty("templateUuid")
            @ExcludeMissing
            templateUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("unwantedTags")
            @ExcludeMissing
            unwantedTags: JsonField<String> = JsonMissing.of(),
        ) : this(
            allSelected,
            campaignFamily,
            campaignName,
            campaignType,
            collectContactInfo,
            companyNames,
            connectionLevels,
            enrichData,
            fetchFinished,
            groupUrl,
            isBulkCampaign,
            jobTitles,
            bodyLinkedinAccountUuid,
            nylasAccountUuid,
            poolProspectUuidList,
            premiumOnly,
            prospectParams,
            runnerAccountUuidList,
            runnerLinkedinAccountUuidList,
            runnerNylasAccountUuidList,
            searchStr,
            skipDuplicate,
            source,
            startCampaignNow,
            tags,
            templateUuid,
            unwantedTags,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun allSelected(): Optional<Boolean> = allSelected.getOptional("allSelected")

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
        fun campaignName(): Optional<String> = campaignName.getOptional("campaignName")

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
        fun companyNames(): Optional<List<String>> = companyNames.getOptional("companyNames")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun connectionLevels(): Optional<List<String>> =
            connectionLevels.getOptional("connectionLevels")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun enrichData(): Optional<Boolean> = enrichData.getOptional("enrichData")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun fetchFinished(): Optional<Boolean> = fetchFinished.getOptional("fetchFinished")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun groupUrl(): Optional<String> = groupUrl.getOptional("groupUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isBulkCampaign(): Optional<Boolean> = isBulkCampaign.getOptional("isBulkCampaign")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun jobTitles(): Optional<List<String>> = jobTitles.getOptional("jobTitles")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun bodyLinkedinAccountUuid(): Optional<String> =
            bodyLinkedinAccountUuid.getOptional("linkedinAccountUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun nylasAccountUuid(): Optional<String> = nylasAccountUuid.getOptional("nylasAccountUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun poolProspectUuidList(): Optional<List<String>> =
            poolProspectUuidList.getOptional("poolProspectUuidList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun premiumOnly(): Optional<Boolean> = premiumOnly.getOptional("premiumOnly")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun prospectParams(): Optional<CampaignUpdateProspectParams> =
            prospectParams.getOptional("prospectParams")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun runnerAccountUuidList(): Optional<List<String>> =
            runnerAccountUuidList.getOptional("runnerAccountUuidList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun runnerLinkedinAccountUuidList(): Optional<List<String>> =
            runnerLinkedinAccountUuidList.getOptional("runnerLinkedinAccountUuidList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun runnerNylasAccountUuidList(): Optional<List<String>> =
            runnerNylasAccountUuidList.getOptional("runnerNylasAccountUuidList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun searchStr(): Optional<String> = searchStr.getOptional("searchStr")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun skipDuplicate(): Optional<Boolean> = skipDuplicate.getOptional("skipDuplicate")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun source(): Optional<String> = source.getOptional("source")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun startCampaignNow(): Optional<Boolean> = startCampaignNow.getOptional("startCampaignNow")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun tags(): Optional<String> = tags.getOptional("tags")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun templateUuid(): Optional<String> = templateUuid.getOptional("templateUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun unwantedTags(): Optional<String> = unwantedTags.getOptional("unwantedTags")

        /**
         * Returns the raw JSON value of [allSelected].
         *
         * Unlike [allSelected], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("allSelected")
        @ExcludeMissing
        fun _allSelected(): JsonField<Boolean> = allSelected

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
         * Returns the raw JSON value of [campaignName].
         *
         * Unlike [campaignName], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignName")
        @ExcludeMissing
        fun _campaignName(): JsonField<String> = campaignName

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
         * Returns the raw JSON value of [companyNames].
         *
         * Unlike [companyNames], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("companyNames")
        @ExcludeMissing
        fun _companyNames(): JsonField<List<String>> = companyNames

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
         * Returns the raw JSON value of [enrichData].
         *
         * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enrichData")
        @ExcludeMissing
        fun _enrichData(): JsonField<Boolean> = enrichData

        /**
         * Returns the raw JSON value of [fetchFinished].
         *
         * Unlike [fetchFinished], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("fetchFinished")
        @ExcludeMissing
        fun _fetchFinished(): JsonField<Boolean> = fetchFinished

        /**
         * Returns the raw JSON value of [groupUrl].
         *
         * Unlike [groupUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("groupUrl") @ExcludeMissing fun _groupUrl(): JsonField<String> = groupUrl

        /**
         * Returns the raw JSON value of [isBulkCampaign].
         *
         * Unlike [isBulkCampaign], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("isBulkCampaign")
        @ExcludeMissing
        fun _isBulkCampaign(): JsonField<Boolean> = isBulkCampaign

        /**
         * Returns the raw JSON value of [jobTitles].
         *
         * Unlike [jobTitles], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("jobTitles")
        @ExcludeMissing
        fun _jobTitles(): JsonField<List<String>> = jobTitles

        /**
         * Returns the raw JSON value of [bodyLinkedinAccountUuid].
         *
         * Unlike [bodyLinkedinAccountUuid], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("linkedinAccountUuid")
        @ExcludeMissing
        fun _bodyLinkedinAccountUuid(): JsonField<String> = bodyLinkedinAccountUuid

        /**
         * Returns the raw JSON value of [nylasAccountUuid].
         *
         * Unlike [nylasAccountUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("nylasAccountUuid")
        @ExcludeMissing
        fun _nylasAccountUuid(): JsonField<String> = nylasAccountUuid

        /**
         * Returns the raw JSON value of [poolProspectUuidList].
         *
         * Unlike [poolProspectUuidList], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("poolProspectUuidList")
        @ExcludeMissing
        fun _poolProspectUuidList(): JsonField<List<String>> = poolProspectUuidList

        /**
         * Returns the raw JSON value of [premiumOnly].
         *
         * Unlike [premiumOnly], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("premiumOnly")
        @ExcludeMissing
        fun _premiumOnly(): JsonField<Boolean> = premiumOnly

        /**
         * Returns the raw JSON value of [prospectParams].
         *
         * Unlike [prospectParams], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("prospectParams")
        @ExcludeMissing
        fun _prospectParams(): JsonField<CampaignUpdateProspectParams> = prospectParams

        /**
         * Returns the raw JSON value of [runnerAccountUuidList].
         *
         * Unlike [runnerAccountUuidList], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("runnerAccountUuidList")
        @ExcludeMissing
        fun _runnerAccountUuidList(): JsonField<List<String>> = runnerAccountUuidList

        /**
         * Returns the raw JSON value of [runnerLinkedinAccountUuidList].
         *
         * Unlike [runnerLinkedinAccountUuidList], this method doesn't throw if the JSON field has
         * an unexpected type.
         */
        @JsonProperty("runnerLinkedinAccountUuidList")
        @ExcludeMissing
        fun _runnerLinkedinAccountUuidList(): JsonField<List<String>> =
            runnerLinkedinAccountUuidList

        /**
         * Returns the raw JSON value of [runnerNylasAccountUuidList].
         *
         * Unlike [runnerNylasAccountUuidList], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("runnerNylasAccountUuidList")
        @ExcludeMissing
        fun _runnerNylasAccountUuidList(): JsonField<List<String>> = runnerNylasAccountUuidList

        /**
         * Returns the raw JSON value of [searchStr].
         *
         * Unlike [searchStr], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("searchStr") @ExcludeMissing fun _searchStr(): JsonField<String> = searchStr

        /**
         * Returns the raw JSON value of [skipDuplicate].
         *
         * Unlike [skipDuplicate], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("skipDuplicate")
        @ExcludeMissing
        fun _skipDuplicate(): JsonField<Boolean> = skipDuplicate

        /**
         * Returns the raw JSON value of [source].
         *
         * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<String> = source

        /**
         * Returns the raw JSON value of [startCampaignNow].
         *
         * Unlike [startCampaignNow], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("startCampaignNow")
        @ExcludeMissing
        fun _startCampaignNow(): JsonField<Boolean> = startCampaignNow

        /**
         * Returns the raw JSON value of [tags].
         *
         * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<String> = tags

        /**
         * Returns the raw JSON value of [templateUuid].
         *
         * Unlike [templateUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("templateUuid")
        @ExcludeMissing
        fun _templateUuid(): JsonField<String> = templateUuid

        /**
         * Returns the raw JSON value of [unwantedTags].
         *
         * Unlike [unwantedTags], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("unwantedTags")
        @ExcludeMissing
        fun _unwantedTags(): JsonField<String> = unwantedTags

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var allSelected: JsonField<Boolean> = JsonMissing.of()
            private var campaignFamily: JsonField<CampaignFamily> = JsonMissing.of()
            private var campaignName: JsonField<String> = JsonMissing.of()
            private var campaignType: JsonField<CampaignType> = JsonMissing.of()
            private var collectContactInfo: JsonField<Boolean> = JsonMissing.of()
            private var companyNames: JsonField<MutableList<String>>? = null
            private var connectionLevels: JsonField<MutableList<String>>? = null
            private var enrichData: JsonField<Boolean> = JsonMissing.of()
            private var fetchFinished: JsonField<Boolean> = JsonMissing.of()
            private var groupUrl: JsonField<String> = JsonMissing.of()
            private var isBulkCampaign: JsonField<Boolean> = JsonMissing.of()
            private var jobTitles: JsonField<MutableList<String>>? = null
            private var bodyLinkedinAccountUuid: JsonField<String> = JsonMissing.of()
            private var nylasAccountUuid: JsonField<String> = JsonMissing.of()
            private var poolProspectUuidList: JsonField<MutableList<String>>? = null
            private var premiumOnly: JsonField<Boolean> = JsonMissing.of()
            private var prospectParams: JsonField<CampaignUpdateProspectParams> = JsonMissing.of()
            private var runnerAccountUuidList: JsonField<MutableList<String>>? = null
            private var runnerLinkedinAccountUuidList: JsonField<MutableList<String>>? = null
            private var runnerNylasAccountUuidList: JsonField<MutableList<String>>? = null
            private var searchStr: JsonField<String> = JsonMissing.of()
            private var skipDuplicate: JsonField<Boolean> = JsonMissing.of()
            private var source: JsonField<String> = JsonMissing.of()
            private var startCampaignNow: JsonField<Boolean> = JsonMissing.of()
            private var tags: JsonField<String> = JsonMissing.of()
            private var templateUuid: JsonField<String> = JsonMissing.of()
            private var unwantedTags: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                allSelected = body.allSelected
                campaignFamily = body.campaignFamily
                campaignName = body.campaignName
                campaignType = body.campaignType
                collectContactInfo = body.collectContactInfo
                companyNames = body.companyNames.map { it.toMutableList() }
                connectionLevels = body.connectionLevels.map { it.toMutableList() }
                enrichData = body.enrichData
                fetchFinished = body.fetchFinished
                groupUrl = body.groupUrl
                isBulkCampaign = body.isBulkCampaign
                jobTitles = body.jobTitles.map { it.toMutableList() }
                bodyLinkedinAccountUuid = body.bodyLinkedinAccountUuid
                nylasAccountUuid = body.nylasAccountUuid
                poolProspectUuidList = body.poolProspectUuidList.map { it.toMutableList() }
                premiumOnly = body.premiumOnly
                prospectParams = body.prospectParams
                runnerAccountUuidList = body.runnerAccountUuidList.map { it.toMutableList() }
                runnerLinkedinAccountUuidList =
                    body.runnerLinkedinAccountUuidList.map { it.toMutableList() }
                runnerNylasAccountUuidList =
                    body.runnerNylasAccountUuidList.map { it.toMutableList() }
                searchStr = body.searchStr
                skipDuplicate = body.skipDuplicate
                source = body.source
                startCampaignNow = body.startCampaignNow
                tags = body.tags
                templateUuid = body.templateUuid
                unwantedTags = body.unwantedTags
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun allSelected(allSelected: Boolean) = allSelected(JsonField.of(allSelected))

            /**
             * Sets [Builder.allSelected] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allSelected] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun allSelected(allSelected: JsonField<Boolean>) = apply {
                this.allSelected = allSelected
            }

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

            fun campaignName(campaignName: String) = campaignName(JsonField.of(campaignName))

            /**
             * Sets [Builder.campaignName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun campaignName(campaignName: JsonField<String>) = apply {
                this.campaignName = campaignName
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

            fun companyNames(companyNames: List<String>) = companyNames(JsonField.of(companyNames))

            /**
             * Sets [Builder.companyNames] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyNames] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyNames(companyNames: JsonField<List<String>>) = apply {
                this.companyNames = companyNames.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [companyNames].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCompanyName(companyName: String) = apply {
                companyNames =
                    (companyNames ?: JsonField.of(mutableListOf())).also {
                        checkKnown("companyNames", it).add(companyName)
                    }
            }

            fun connectionLevels(connectionLevels: List<String>) =
                connectionLevels(JsonField.of(connectionLevels))

            /**
             * Sets [Builder.connectionLevels] to an arbitrary JSON value.
             *
             * You should usually call [Builder.connectionLevels] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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

            fun enrichData(enrichData: Boolean) = enrichData(JsonField.of(enrichData))

            /**
             * Sets [Builder.enrichData] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enrichData] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enrichData(enrichData: JsonField<Boolean>) = apply { this.enrichData = enrichData }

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

            fun groupUrl(groupUrl: String) = groupUrl(JsonField.of(groupUrl))

            /**
             * Sets [Builder.groupUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.groupUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun groupUrl(groupUrl: JsonField<String>) = apply { this.groupUrl = groupUrl }

            fun isBulkCampaign(isBulkCampaign: Boolean) =
                isBulkCampaign(JsonField.of(isBulkCampaign))

            /**
             * Sets [Builder.isBulkCampaign] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isBulkCampaign] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isBulkCampaign(isBulkCampaign: JsonField<Boolean>) = apply {
                this.isBulkCampaign = isBulkCampaign
            }

            fun jobTitles(jobTitles: List<String>) = jobTitles(JsonField.of(jobTitles))

            /**
             * Sets [Builder.jobTitles] to an arbitrary JSON value.
             *
             * You should usually call [Builder.jobTitles] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun jobTitles(jobTitles: JsonField<List<String>>) = apply {
                this.jobTitles = jobTitles.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [jobTitles].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addJobTitle(jobTitle: String) = apply {
                jobTitles =
                    (jobTitles ?: JsonField.of(mutableListOf())).also {
                        checkKnown("jobTitles", it).add(jobTitle)
                    }
            }

            fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: String) =
                bodyLinkedinAccountUuid(JsonField.of(bodyLinkedinAccountUuid))

            /**
             * Sets [Builder.bodyLinkedinAccountUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bodyLinkedinAccountUuid] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: JsonField<String>) = apply {
                this.bodyLinkedinAccountUuid = bodyLinkedinAccountUuid
            }

            fun nylasAccountUuid(nylasAccountUuid: String) =
                nylasAccountUuid(JsonField.of(nylasAccountUuid))

            /**
             * Sets [Builder.nylasAccountUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nylasAccountUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun nylasAccountUuid(nylasAccountUuid: JsonField<String>) = apply {
                this.nylasAccountUuid = nylasAccountUuid
            }

            fun poolProspectUuidList(poolProspectUuidList: List<String>) =
                poolProspectUuidList(JsonField.of(poolProspectUuidList))

            /**
             * Sets [Builder.poolProspectUuidList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.poolProspectUuidList] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun poolProspectUuidList(poolProspectUuidList: JsonField<List<String>>) = apply {
                this.poolProspectUuidList = poolProspectUuidList.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.poolProspectUuidList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPoolProspectUuidList(poolProspectUuidList: String) = apply {
                this.poolProspectUuidList =
                    (this.poolProspectUuidList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("poolProspectUuidList", it).add(poolProspectUuidList)
                    }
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

            fun prospectParams(prospectParams: CampaignUpdateProspectParams) =
                prospectParams(JsonField.of(prospectParams))

            /**
             * Sets [Builder.prospectParams] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prospectParams] with a well-typed
             * [CampaignUpdateProspectParams] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun prospectParams(prospectParams: JsonField<CampaignUpdateProspectParams>) = apply {
                this.prospectParams = prospectParams
            }

            fun runnerAccountUuidList(runnerAccountUuidList: List<String>) =
                runnerAccountUuidList(JsonField.of(runnerAccountUuidList))

            /**
             * Sets [Builder.runnerAccountUuidList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runnerAccountUuidList] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun runnerAccountUuidList(runnerAccountUuidList: JsonField<List<String>>) = apply {
                this.runnerAccountUuidList = runnerAccountUuidList.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.runnerAccountUuidList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRunnerAccountUuidList(runnerAccountUuidList: String) = apply {
                this.runnerAccountUuidList =
                    (this.runnerAccountUuidList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("runnerAccountUuidList", it).add(runnerAccountUuidList)
                    }
            }

            fun runnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList: List<String>) =
                runnerLinkedinAccountUuidList(JsonField.of(runnerLinkedinAccountUuidList))

            /**
             * Sets [Builder.runnerLinkedinAccountUuidList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runnerLinkedinAccountUuidList] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun runnerLinkedinAccountUuidList(
                runnerLinkedinAccountUuidList: JsonField<List<String>>
            ) = apply {
                this.runnerLinkedinAccountUuidList =
                    runnerLinkedinAccountUuidList.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.runnerLinkedinAccountUuidList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRunnerLinkedinAccountUuidList(runnerLinkedinAccountUuidList: String) = apply {
                this.runnerLinkedinAccountUuidList =
                    (this.runnerLinkedinAccountUuidList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("runnerLinkedinAccountUuidList", it)
                            .add(runnerLinkedinAccountUuidList)
                    }
            }

            fun runnerNylasAccountUuidList(runnerNylasAccountUuidList: List<String>) =
                runnerNylasAccountUuidList(JsonField.of(runnerNylasAccountUuidList))

            /**
             * Sets [Builder.runnerNylasAccountUuidList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runnerNylasAccountUuidList] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun runnerNylasAccountUuidList(runnerNylasAccountUuidList: JsonField<List<String>>) =
                apply {
                    this.runnerNylasAccountUuidList =
                        runnerNylasAccountUuidList.map { it.toMutableList() }
                }

            /**
             * Adds a single [String] to [Builder.runnerNylasAccountUuidList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRunnerNylasAccountUuidList(runnerNylasAccountUuidList: String) = apply {
                this.runnerNylasAccountUuidList =
                    (this.runnerNylasAccountUuidList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("runnerNylasAccountUuidList", it).add(runnerNylasAccountUuidList)
                    }
            }

            fun searchStr(searchStr: String) = searchStr(JsonField.of(searchStr))

            /**
             * Sets [Builder.searchStr] to an arbitrary JSON value.
             *
             * You should usually call [Builder.searchStr] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun searchStr(searchStr: JsonField<String>) = apply { this.searchStr = searchStr }

            fun skipDuplicate(skipDuplicate: Boolean) = skipDuplicate(JsonField.of(skipDuplicate))

            /**
             * Sets [Builder.skipDuplicate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.skipDuplicate] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun skipDuplicate(skipDuplicate: JsonField<Boolean>) = apply {
                this.skipDuplicate = skipDuplicate
            }

            fun source(source: String) = source(JsonField.of(source))

            /**
             * Sets [Builder.source] to an arbitrary JSON value.
             *
             * You should usually call [Builder.source] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun source(source: JsonField<String>) = apply { this.source = source }

            fun startCampaignNow(startCampaignNow: Boolean) =
                startCampaignNow(JsonField.of(startCampaignNow))

            /**
             * Sets [Builder.startCampaignNow] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startCampaignNow] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startCampaignNow(startCampaignNow: JsonField<Boolean>) = apply {
                this.startCampaignNow = startCampaignNow
            }

            fun tags(tags: String) = tags(JsonField.of(tags))

            /**
             * Sets [Builder.tags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tags] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tags(tags: JsonField<String>) = apply { this.tags = tags }

            fun templateUuid(templateUuid: String) = templateUuid(JsonField.of(templateUuid))

            /**
             * Sets [Builder.templateUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.templateUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun templateUuid(templateUuid: JsonField<String>) = apply {
                this.templateUuid = templateUuid
            }

            fun unwantedTags(unwantedTags: String) = unwantedTags(JsonField.of(unwantedTags))

            /**
             * Sets [Builder.unwantedTags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.unwantedTags] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun unwantedTags(unwantedTags: JsonField<String>) = apply {
                this.unwantedTags = unwantedTags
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    allSelected,
                    campaignFamily,
                    campaignName,
                    campaignType,
                    collectContactInfo,
                    (companyNames ?: JsonMissing.of()).map { it.toImmutable() },
                    (connectionLevels ?: JsonMissing.of()).map { it.toImmutable() },
                    enrichData,
                    fetchFinished,
                    groupUrl,
                    isBulkCampaign,
                    (jobTitles ?: JsonMissing.of()).map { it.toImmutable() },
                    bodyLinkedinAccountUuid,
                    nylasAccountUuid,
                    (poolProspectUuidList ?: JsonMissing.of()).map { it.toImmutable() },
                    premiumOnly,
                    prospectParams,
                    (runnerAccountUuidList ?: JsonMissing.of()).map { it.toImmutable() },
                    (runnerLinkedinAccountUuidList ?: JsonMissing.of()).map { it.toImmutable() },
                    (runnerNylasAccountUuidList ?: JsonMissing.of()).map { it.toImmutable() },
                    searchStr,
                    skipDuplicate,
                    source,
                    startCampaignNow,
                    tags,
                    templateUuid,
                    unwantedTags,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            allSelected()
            campaignFamily().ifPresent { it.validate() }
            campaignName()
            campaignType().ifPresent { it.validate() }
            collectContactInfo()
            companyNames()
            connectionLevels()
            enrichData()
            fetchFinished()
            groupUrl()
            isBulkCampaign()
            jobTitles()
            bodyLinkedinAccountUuid()
            nylasAccountUuid()
            poolProspectUuidList()
            premiumOnly()
            prospectParams().ifPresent { it.validate() }
            runnerAccountUuidList()
            runnerLinkedinAccountUuidList()
            runnerNylasAccountUuidList()
            searchStr()
            skipDuplicate()
            source()
            startCampaignNow()
            tags()
            templateUuid()
            unwantedTags()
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
            (if (allSelected.asKnown().isPresent) 1 else 0) +
                (campaignFamily.asKnown().getOrNull()?.validity() ?: 0) +
                (if (campaignName.asKnown().isPresent) 1 else 0) +
                (campaignType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (collectContactInfo.asKnown().isPresent) 1 else 0) +
                (companyNames.asKnown().getOrNull()?.size ?: 0) +
                (connectionLevels.asKnown().getOrNull()?.size ?: 0) +
                (if (enrichData.asKnown().isPresent) 1 else 0) +
                (if (fetchFinished.asKnown().isPresent) 1 else 0) +
                (if (groupUrl.asKnown().isPresent) 1 else 0) +
                (if (isBulkCampaign.asKnown().isPresent) 1 else 0) +
                (jobTitles.asKnown().getOrNull()?.size ?: 0) +
                (if (bodyLinkedinAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (nylasAccountUuid.asKnown().isPresent) 1 else 0) +
                (poolProspectUuidList.asKnown().getOrNull()?.size ?: 0) +
                (if (premiumOnly.asKnown().isPresent) 1 else 0) +
                (prospectParams.asKnown().getOrNull()?.validity() ?: 0) +
                (runnerAccountUuidList.asKnown().getOrNull()?.size ?: 0) +
                (runnerLinkedinAccountUuidList.asKnown().getOrNull()?.size ?: 0) +
                (runnerNylasAccountUuidList.asKnown().getOrNull()?.size ?: 0) +
                (if (searchStr.asKnown().isPresent) 1 else 0) +
                (if (skipDuplicate.asKnown().isPresent) 1 else 0) +
                (if (source.asKnown().isPresent) 1 else 0) +
                (if (startCampaignNow.asKnown().isPresent) 1 else 0) +
                (if (tags.asKnown().isPresent) 1 else 0) +
                (if (templateUuid.asKnown().isPresent) 1 else 0) +
                (if (unwantedTags.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                allSelected == other.allSelected &&
                campaignFamily == other.campaignFamily &&
                campaignName == other.campaignName &&
                campaignType == other.campaignType &&
                collectContactInfo == other.collectContactInfo &&
                companyNames == other.companyNames &&
                connectionLevels == other.connectionLevels &&
                enrichData == other.enrichData &&
                fetchFinished == other.fetchFinished &&
                groupUrl == other.groupUrl &&
                isBulkCampaign == other.isBulkCampaign &&
                jobTitles == other.jobTitles &&
                bodyLinkedinAccountUuid == other.bodyLinkedinAccountUuid &&
                nylasAccountUuid == other.nylasAccountUuid &&
                poolProspectUuidList == other.poolProspectUuidList &&
                premiumOnly == other.premiumOnly &&
                prospectParams == other.prospectParams &&
                runnerAccountUuidList == other.runnerAccountUuidList &&
                runnerLinkedinAccountUuidList == other.runnerLinkedinAccountUuidList &&
                runnerNylasAccountUuidList == other.runnerNylasAccountUuidList &&
                searchStr == other.searchStr &&
                skipDuplicate == other.skipDuplicate &&
                source == other.source &&
                startCampaignNow == other.startCampaignNow &&
                tags == other.tags &&
                templateUuid == other.templateUuid &&
                unwantedTags == other.unwantedTags &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                allSelected,
                campaignFamily,
                campaignName,
                campaignType,
                collectContactInfo,
                companyNames,
                connectionLevels,
                enrichData,
                fetchFinished,
                groupUrl,
                isBulkCampaign,
                jobTitles,
                bodyLinkedinAccountUuid,
                nylasAccountUuid,
                poolProspectUuidList,
                premiumOnly,
                prospectParams,
                runnerAccountUuidList,
                runnerLinkedinAccountUuidList,
                runnerNylasAccountUuidList,
                searchStr,
                skipDuplicate,
                source,
                startCampaignNow,
                tags,
                templateUuid,
                unwantedTags,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{allSelected=$allSelected, campaignFamily=$campaignFamily, campaignName=$campaignName, campaignType=$campaignType, collectContactInfo=$collectContactInfo, companyNames=$companyNames, connectionLevels=$connectionLevels, enrichData=$enrichData, fetchFinished=$fetchFinished, groupUrl=$groupUrl, isBulkCampaign=$isBulkCampaign, jobTitles=$jobTitles, bodyLinkedinAccountUuid=$bodyLinkedinAccountUuid, nylasAccountUuid=$nylasAccountUuid, poolProspectUuidList=$poolProspectUuidList, premiumOnly=$premiumOnly, prospectParams=$prospectParams, runnerAccountUuidList=$runnerAccountUuidList, runnerLinkedinAccountUuidList=$runnerLinkedinAccountUuidList, runnerNylasAccountUuidList=$runnerNylasAccountUuidList, searchStr=$searchStr, skipDuplicate=$skipDuplicate, source=$source, startCampaignNow=$startCampaignNow, tags=$tags, templateUuid=$templateUuid, unwantedTags=$unwantedTags, additionalProperties=$additionalProperties}"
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignCreateParams &&
            queryLinkedinAccountUuid == other.queryLinkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(queryLinkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CampaignCreateParams{queryLinkedinAccountUuid=$queryLinkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
