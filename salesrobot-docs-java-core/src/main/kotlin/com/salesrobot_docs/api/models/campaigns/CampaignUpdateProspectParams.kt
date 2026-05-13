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
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CampaignUpdateProspectParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val allSelected: JsonField<Boolean>,
    private val blacklisted: JsonField<Boolean>,
    private val bulkCampaignProspect: JsonField<Boolean>,
    private val campaignUuids: JsonField<List<String>>,
    private val companyNames: JsonField<List<String>>,
    private val emailAvailable: JsonField<Boolean>,
    private val executableStatusList: JsonField<List<String>>,
    private val jobTitles: JsonField<List<String>>,
    private val lastActivityList: JsonField<List<LastActivityList>>,
    private val lastActivityListOrg: JsonField<List<String>>,
    private val noReplyYet: JsonField<Boolean>,
    private val pause: JsonField<Boolean>,
    private val premiumOnly: JsonField<Boolean>,
    private val prospectIdList: JsonField<List<Long>>,
    private val prospectList: JsonField<List<LinkedinProspect>>,
    private val searchAcrossCampaigns: JsonField<Boolean>,
    private val searchedTags: JsonField<List<String>>,
    private val searchTerm: JsonField<String>,
    private val selectedProspectUuids: JsonField<List<String>>,
    private val sequenceSteps: JsonField<List<Int>>,
    private val unwantedTags: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("allSelected")
        @ExcludeMissing
        allSelected: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("blacklisted")
        @ExcludeMissing
        blacklisted: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("bulkCampaignProspect")
        @ExcludeMissing
        bulkCampaignProspect: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("campaignUuids")
        @ExcludeMissing
        campaignUuids: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("companyNames")
        @ExcludeMissing
        companyNames: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("emailAvailable")
        @ExcludeMissing
        emailAvailable: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("executableStatusList")
        @ExcludeMissing
        executableStatusList: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("jobTitles")
        @ExcludeMissing
        jobTitles: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("lastActivityList")
        @ExcludeMissing
        lastActivityList: JsonField<List<LastActivityList>> = JsonMissing.of(),
        @JsonProperty("lastActivityListOrg")
        @ExcludeMissing
        lastActivityListOrg: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("noReplyYet")
        @ExcludeMissing
        noReplyYet: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("pause") @ExcludeMissing pause: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("premiumOnly")
        @ExcludeMissing
        premiumOnly: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("prospectIdList")
        @ExcludeMissing
        prospectIdList: JsonField<List<Long>> = JsonMissing.of(),
        @JsonProperty("prospectList")
        @ExcludeMissing
        prospectList: JsonField<List<LinkedinProspect>> = JsonMissing.of(),
        @JsonProperty("searchAcrossCampaigns")
        @ExcludeMissing
        searchAcrossCampaigns: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("searchedTags")
        @ExcludeMissing
        searchedTags: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("searchTerm")
        @ExcludeMissing
        searchTerm: JsonField<String> = JsonMissing.of(),
        @JsonProperty("selectedProspectUuids")
        @ExcludeMissing
        selectedProspectUuids: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("sequenceSteps")
        @ExcludeMissing
        sequenceSteps: JsonField<List<Int>> = JsonMissing.of(),
        @JsonProperty("unwantedTags")
        @ExcludeMissing
        unwantedTags: JsonField<List<String>> = JsonMissing.of(),
    ) : this(
        allSelected,
        blacklisted,
        bulkCampaignProspect,
        campaignUuids,
        companyNames,
        emailAvailable,
        executableStatusList,
        jobTitles,
        lastActivityList,
        lastActivityListOrg,
        noReplyYet,
        pause,
        premiumOnly,
        prospectIdList,
        prospectList,
        searchAcrossCampaigns,
        searchedTags,
        searchTerm,
        selectedProspectUuids,
        sequenceSteps,
        unwantedTags,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun allSelected(): Optional<Boolean> = allSelected.getOptional("allSelected")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun blacklisted(): Optional<Boolean> = blacklisted.getOptional("blacklisted")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun bulkCampaignProspect(): Optional<Boolean> =
        bulkCampaignProspect.getOptional("bulkCampaignProspect")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignUuids(): Optional<List<String>> = campaignUuids.getOptional("campaignUuids")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyNames(): Optional<List<String>> = companyNames.getOptional("companyNames")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailAvailable(): Optional<Boolean> = emailAvailable.getOptional("emailAvailable")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun executableStatusList(): Optional<List<String>> =
        executableStatusList.getOptional("executableStatusList")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun jobTitles(): Optional<List<String>> = jobTitles.getOptional("jobTitles")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun lastActivityList(): Optional<List<LastActivityList>> =
        lastActivityList.getOptional("lastActivityList")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun lastActivityListOrg(): Optional<List<String>> =
        lastActivityListOrg.getOptional("lastActivityListOrg")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun noReplyYet(): Optional<Boolean> = noReplyYet.getOptional("noReplyYet")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun pause(): Optional<Boolean> = pause.getOptional("pause")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun premiumOnly(): Optional<Boolean> = premiumOnly.getOptional("premiumOnly")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectIdList(): Optional<List<Long>> = prospectIdList.getOptional("prospectIdList")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectList(): Optional<List<LinkedinProspect>> = prospectList.getOptional("prospectList")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchAcrossCampaigns(): Optional<Boolean> =
        searchAcrossCampaigns.getOptional("searchAcrossCampaigns")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchedTags(): Optional<List<String>> = searchedTags.getOptional("searchedTags")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchTerm(): Optional<String> = searchTerm.getOptional("searchTerm")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun selectedProspectUuids(): Optional<List<String>> =
        selectedProspectUuids.getOptional("selectedProspectUuids")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceSteps(): Optional<List<Int>> = sequenceSteps.getOptional("sequenceSteps")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun unwantedTags(): Optional<List<String>> = unwantedTags.getOptional("unwantedTags")

    /**
     * Returns the raw JSON value of [allSelected].
     *
     * Unlike [allSelected], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allSelected")
    @ExcludeMissing
    fun _allSelected(): JsonField<Boolean> = allSelected

    /**
     * Returns the raw JSON value of [blacklisted].
     *
     * Unlike [blacklisted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("blacklisted")
    @ExcludeMissing
    fun _blacklisted(): JsonField<Boolean> = blacklisted

    /**
     * Returns the raw JSON value of [bulkCampaignProspect].
     *
     * Unlike [bulkCampaignProspect], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("bulkCampaignProspect")
    @ExcludeMissing
    fun _bulkCampaignProspect(): JsonField<Boolean> = bulkCampaignProspect

    /**
     * Returns the raw JSON value of [campaignUuids].
     *
     * Unlike [campaignUuids], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("campaignUuids")
    @ExcludeMissing
    fun _campaignUuids(): JsonField<List<String>> = campaignUuids

    /**
     * Returns the raw JSON value of [companyNames].
     *
     * Unlike [companyNames], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyNames")
    @ExcludeMissing
    fun _companyNames(): JsonField<List<String>> = companyNames

    /**
     * Returns the raw JSON value of [emailAvailable].
     *
     * Unlike [emailAvailable], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("emailAvailable")
    @ExcludeMissing
    fun _emailAvailable(): JsonField<Boolean> = emailAvailable

    /**
     * Returns the raw JSON value of [executableStatusList].
     *
     * Unlike [executableStatusList], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("executableStatusList")
    @ExcludeMissing
    fun _executableStatusList(): JsonField<List<String>> = executableStatusList

    /**
     * Returns the raw JSON value of [jobTitles].
     *
     * Unlike [jobTitles], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("jobTitles") @ExcludeMissing fun _jobTitles(): JsonField<List<String>> = jobTitles

    /**
     * Returns the raw JSON value of [lastActivityList].
     *
     * Unlike [lastActivityList], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("lastActivityList")
    @ExcludeMissing
    fun _lastActivityList(): JsonField<List<LastActivityList>> = lastActivityList

    /**
     * Returns the raw JSON value of [lastActivityListOrg].
     *
     * Unlike [lastActivityListOrg], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("lastActivityListOrg")
    @ExcludeMissing
    fun _lastActivityListOrg(): JsonField<List<String>> = lastActivityListOrg

    /**
     * Returns the raw JSON value of [noReplyYet].
     *
     * Unlike [noReplyYet], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("noReplyYet") @ExcludeMissing fun _noReplyYet(): JsonField<Boolean> = noReplyYet

    /**
     * Returns the raw JSON value of [pause].
     *
     * Unlike [pause], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("pause") @ExcludeMissing fun _pause(): JsonField<Boolean> = pause

    /**
     * Returns the raw JSON value of [premiumOnly].
     *
     * Unlike [premiumOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("premiumOnly")
    @ExcludeMissing
    fun _premiumOnly(): JsonField<Boolean> = premiumOnly

    /**
     * Returns the raw JSON value of [prospectIdList].
     *
     * Unlike [prospectIdList], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prospectIdList")
    @ExcludeMissing
    fun _prospectIdList(): JsonField<List<Long>> = prospectIdList

    /**
     * Returns the raw JSON value of [prospectList].
     *
     * Unlike [prospectList], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prospectList")
    @ExcludeMissing
    fun _prospectList(): JsonField<List<LinkedinProspect>> = prospectList

    /**
     * Returns the raw JSON value of [searchAcrossCampaigns].
     *
     * Unlike [searchAcrossCampaigns], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("searchAcrossCampaigns")
    @ExcludeMissing
    fun _searchAcrossCampaigns(): JsonField<Boolean> = searchAcrossCampaigns

    /**
     * Returns the raw JSON value of [searchedTags].
     *
     * Unlike [searchedTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("searchedTags")
    @ExcludeMissing
    fun _searchedTags(): JsonField<List<String>> = searchedTags

    /**
     * Returns the raw JSON value of [searchTerm].
     *
     * Unlike [searchTerm], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("searchTerm") @ExcludeMissing fun _searchTerm(): JsonField<String> = searchTerm

    /**
     * Returns the raw JSON value of [selectedProspectUuids].
     *
     * Unlike [selectedProspectUuids], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("selectedProspectUuids")
    @ExcludeMissing
    fun _selectedProspectUuids(): JsonField<List<String>> = selectedProspectUuids

    /**
     * Returns the raw JSON value of [sequenceSteps].
     *
     * Unlike [sequenceSteps], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sequenceSteps")
    @ExcludeMissing
    fun _sequenceSteps(): JsonField<List<Int>> = sequenceSteps

    /**
     * Returns the raw JSON value of [unwantedTags].
     *
     * Unlike [unwantedTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("unwantedTags")
    @ExcludeMissing
    fun _unwantedTags(): JsonField<List<String>> = unwantedTags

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
         * Returns a mutable builder for constructing an instance of [CampaignUpdateProspectParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignUpdateProspectParams]. */
    class Builder internal constructor() {

        private var allSelected: JsonField<Boolean> = JsonMissing.of()
        private var blacklisted: JsonField<Boolean> = JsonMissing.of()
        private var bulkCampaignProspect: JsonField<Boolean> = JsonMissing.of()
        private var campaignUuids: JsonField<MutableList<String>>? = null
        private var companyNames: JsonField<MutableList<String>>? = null
        private var emailAvailable: JsonField<Boolean> = JsonMissing.of()
        private var executableStatusList: JsonField<MutableList<String>>? = null
        private var jobTitles: JsonField<MutableList<String>>? = null
        private var lastActivityList: JsonField<MutableList<LastActivityList>>? = null
        private var lastActivityListOrg: JsonField<MutableList<String>>? = null
        private var noReplyYet: JsonField<Boolean> = JsonMissing.of()
        private var pause: JsonField<Boolean> = JsonMissing.of()
        private var premiumOnly: JsonField<Boolean> = JsonMissing.of()
        private var prospectIdList: JsonField<MutableList<Long>>? = null
        private var prospectList: JsonField<MutableList<LinkedinProspect>>? = null
        private var searchAcrossCampaigns: JsonField<Boolean> = JsonMissing.of()
        private var searchedTags: JsonField<MutableList<String>>? = null
        private var searchTerm: JsonField<String> = JsonMissing.of()
        private var selectedProspectUuids: JsonField<MutableList<String>>? = null
        private var sequenceSteps: JsonField<MutableList<Int>>? = null
        private var unwantedTags: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(campaignUpdateProspectParams: CampaignUpdateProspectParams) = apply {
            allSelected = campaignUpdateProspectParams.allSelected
            blacklisted = campaignUpdateProspectParams.blacklisted
            bulkCampaignProspect = campaignUpdateProspectParams.bulkCampaignProspect
            campaignUuids = campaignUpdateProspectParams.campaignUuids.map { it.toMutableList() }
            companyNames = campaignUpdateProspectParams.companyNames.map { it.toMutableList() }
            emailAvailable = campaignUpdateProspectParams.emailAvailable
            executableStatusList =
                campaignUpdateProspectParams.executableStatusList.map { it.toMutableList() }
            jobTitles = campaignUpdateProspectParams.jobTitles.map { it.toMutableList() }
            lastActivityList =
                campaignUpdateProspectParams.lastActivityList.map { it.toMutableList() }
            lastActivityListOrg =
                campaignUpdateProspectParams.lastActivityListOrg.map { it.toMutableList() }
            noReplyYet = campaignUpdateProspectParams.noReplyYet
            pause = campaignUpdateProspectParams.pause
            premiumOnly = campaignUpdateProspectParams.premiumOnly
            prospectIdList = campaignUpdateProspectParams.prospectIdList.map { it.toMutableList() }
            prospectList = campaignUpdateProspectParams.prospectList.map { it.toMutableList() }
            searchAcrossCampaigns = campaignUpdateProspectParams.searchAcrossCampaigns
            searchedTags = campaignUpdateProspectParams.searchedTags.map { it.toMutableList() }
            searchTerm = campaignUpdateProspectParams.searchTerm
            selectedProspectUuids =
                campaignUpdateProspectParams.selectedProspectUuids.map { it.toMutableList() }
            sequenceSteps = campaignUpdateProspectParams.sequenceSteps.map { it.toMutableList() }
            unwantedTags = campaignUpdateProspectParams.unwantedTags.map { it.toMutableList() }
            additionalProperties = campaignUpdateProspectParams.additionalProperties.toMutableMap()
        }

        fun allSelected(allSelected: Boolean) = allSelected(JsonField.of(allSelected))

        /**
         * Sets [Builder.allSelected] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allSelected] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun allSelected(allSelected: JsonField<Boolean>) = apply { this.allSelected = allSelected }

        fun blacklisted(blacklisted: Boolean) = blacklisted(JsonField.of(blacklisted))

        /**
         * Sets [Builder.blacklisted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.blacklisted] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun blacklisted(blacklisted: JsonField<Boolean>) = apply { this.blacklisted = blacklisted }

        fun bulkCampaignProspect(bulkCampaignProspect: Boolean) =
            bulkCampaignProspect(JsonField.of(bulkCampaignProspect))

        /**
         * Sets [Builder.bulkCampaignProspect] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bulkCampaignProspect] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun bulkCampaignProspect(bulkCampaignProspect: JsonField<Boolean>) = apply {
            this.bulkCampaignProspect = bulkCampaignProspect
        }

        fun campaignUuids(campaignUuids: List<String>) = campaignUuids(JsonField.of(campaignUuids))

        /**
         * Sets [Builder.campaignUuids] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignUuids] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignUuids(campaignUuids: JsonField<List<String>>) = apply {
            this.campaignUuids = campaignUuids.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [campaignUuids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCampaignUuid(campaignUuid: String) = apply {
            campaignUuids =
                (campaignUuids ?: JsonField.of(mutableListOf())).also {
                    checkKnown("campaignUuids", it).add(campaignUuid)
                }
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

        fun emailAvailable(emailAvailable: Boolean) = emailAvailable(JsonField.of(emailAvailable))

        /**
         * Sets [Builder.emailAvailable] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailAvailable] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emailAvailable(emailAvailable: JsonField<Boolean>) = apply {
            this.emailAvailable = emailAvailable
        }

        fun executableStatusList(executableStatusList: List<String>) =
            executableStatusList(JsonField.of(executableStatusList))

        /**
         * Sets [Builder.executableStatusList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.executableStatusList] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun executableStatusList(executableStatusList: JsonField<List<String>>) = apply {
            this.executableStatusList = executableStatusList.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.executableStatusList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExecutableStatusList(executableStatusList: String) = apply {
            this.executableStatusList =
                (this.executableStatusList ?: JsonField.of(mutableListOf())).also {
                    checkKnown("executableStatusList", it).add(executableStatusList)
                }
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

        fun lastActivityList(lastActivityList: List<LastActivityList>) =
            lastActivityList(JsonField.of(lastActivityList))

        /**
         * Sets [Builder.lastActivityList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastActivityList] with a well-typed
         * `List<LastActivityList>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun lastActivityList(lastActivityList: JsonField<List<LastActivityList>>) = apply {
            this.lastActivityList = lastActivityList.map { it.toMutableList() }
        }

        /**
         * Adds a single [LastActivityList] to [Builder.lastActivityList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLastActivityList(lastActivityList: LastActivityList) = apply {
            this.lastActivityList =
                (this.lastActivityList ?: JsonField.of(mutableListOf())).also {
                    checkKnown("lastActivityList", it).add(lastActivityList)
                }
        }

        fun lastActivityListOrg(lastActivityListOrg: List<String>) =
            lastActivityListOrg(JsonField.of(lastActivityListOrg))

        /**
         * Sets [Builder.lastActivityListOrg] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastActivityListOrg] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun lastActivityListOrg(lastActivityListOrg: JsonField<List<String>>) = apply {
            this.lastActivityListOrg = lastActivityListOrg.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.lastActivityListOrg].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLastActivityListOrg(lastActivityListOrg: String) = apply {
            this.lastActivityListOrg =
                (this.lastActivityListOrg ?: JsonField.of(mutableListOf())).also {
                    checkKnown("lastActivityListOrg", it).add(lastActivityListOrg)
                }
        }

        fun noReplyYet(noReplyYet: Boolean) = noReplyYet(JsonField.of(noReplyYet))

        /**
         * Sets [Builder.noReplyYet] to an arbitrary JSON value.
         *
         * You should usually call [Builder.noReplyYet] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun noReplyYet(noReplyYet: JsonField<Boolean>) = apply { this.noReplyYet = noReplyYet }

        fun pause(pause: Boolean) = pause(JsonField.of(pause))

        /**
         * Sets [Builder.pause] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pause] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun pause(pause: JsonField<Boolean>) = apply { this.pause = pause }

        fun premiumOnly(premiumOnly: Boolean) = premiumOnly(JsonField.of(premiumOnly))

        /**
         * Sets [Builder.premiumOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.premiumOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun premiumOnly(premiumOnly: JsonField<Boolean>) = apply { this.premiumOnly = premiumOnly }

        fun prospectIdList(prospectIdList: List<Long>) =
            prospectIdList(JsonField.of(prospectIdList))

        /**
         * Sets [Builder.prospectIdList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectIdList] with a well-typed `List<Long>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun prospectIdList(prospectIdList: JsonField<List<Long>>) = apply {
            this.prospectIdList = prospectIdList.map { it.toMutableList() }
        }

        /**
         * Adds a single [Long] to [Builder.prospectIdList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProspectIdList(prospectIdList: Long) = apply {
            this.prospectIdList =
                (this.prospectIdList ?: JsonField.of(mutableListOf())).also {
                    checkKnown("prospectIdList", it).add(prospectIdList)
                }
        }

        fun prospectList(prospectList: List<LinkedinProspect>) =
            prospectList(JsonField.of(prospectList))

        /**
         * Sets [Builder.prospectList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectList] with a well-typed `List<LinkedinProspect>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun prospectList(prospectList: JsonField<List<LinkedinProspect>>) = apply {
            this.prospectList = prospectList.map { it.toMutableList() }
        }

        /**
         * Adds a single [LinkedinProspect] to [Builder.prospectList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProspectList(prospectList: LinkedinProspect) = apply {
            this.prospectList =
                (this.prospectList ?: JsonField.of(mutableListOf())).also {
                    checkKnown("prospectList", it).add(prospectList)
                }
        }

        fun searchAcrossCampaigns(searchAcrossCampaigns: Boolean) =
            searchAcrossCampaigns(JsonField.of(searchAcrossCampaigns))

        /**
         * Sets [Builder.searchAcrossCampaigns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchAcrossCampaigns] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun searchAcrossCampaigns(searchAcrossCampaigns: JsonField<Boolean>) = apply {
            this.searchAcrossCampaigns = searchAcrossCampaigns
        }

        fun searchedTags(searchedTags: List<String>) = searchedTags(JsonField.of(searchedTags))

        /**
         * Sets [Builder.searchedTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchedTags] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun searchedTags(searchedTags: JsonField<List<String>>) = apply {
            this.searchedTags = searchedTags.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [searchedTags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSearchedTag(searchedTag: String) = apply {
            searchedTags =
                (searchedTags ?: JsonField.of(mutableListOf())).also {
                    checkKnown("searchedTags", it).add(searchedTag)
                }
        }

        fun searchTerm(searchTerm: String) = searchTerm(JsonField.of(searchTerm))

        /**
         * Sets [Builder.searchTerm] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchTerm] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun searchTerm(searchTerm: JsonField<String>) = apply { this.searchTerm = searchTerm }

        fun selectedProspectUuids(selectedProspectUuids: List<String>) =
            selectedProspectUuids(JsonField.of(selectedProspectUuids))

        /**
         * Sets [Builder.selectedProspectUuids] to an arbitrary JSON value.
         *
         * You should usually call [Builder.selectedProspectUuids] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun selectedProspectUuids(selectedProspectUuids: JsonField<List<String>>) = apply {
            this.selectedProspectUuids = selectedProspectUuids.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [selectedProspectUuids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSelectedProspectUuid(selectedProspectUuid: String) = apply {
            selectedProspectUuids =
                (selectedProspectUuids ?: JsonField.of(mutableListOf())).also {
                    checkKnown("selectedProspectUuids", it).add(selectedProspectUuid)
                }
        }

        fun sequenceSteps(sequenceSteps: List<Int>) = sequenceSteps(JsonField.of(sequenceSteps))

        /**
         * Sets [Builder.sequenceSteps] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceSteps] with a well-typed `List<Int>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sequenceSteps(sequenceSteps: JsonField<List<Int>>) = apply {
            this.sequenceSteps = sequenceSteps.map { it.toMutableList() }
        }

        /**
         * Adds a single [Int] to [sequenceSteps].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSequenceStep(sequenceStep: Int) = apply {
            sequenceSteps =
                (sequenceSteps ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sequenceSteps", it).add(sequenceStep)
                }
        }

        fun unwantedTags(unwantedTags: List<String>) = unwantedTags(JsonField.of(unwantedTags))

        /**
         * Sets [Builder.unwantedTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unwantedTags] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun unwantedTags(unwantedTags: JsonField<List<String>>) = apply {
            this.unwantedTags = unwantedTags.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [unwantedTags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addUnwantedTag(unwantedTag: String) = apply {
            unwantedTags =
                (unwantedTags ?: JsonField.of(mutableListOf())).also {
                    checkKnown("unwantedTags", it).add(unwantedTag)
                }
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
         * Returns an immutable instance of [CampaignUpdateProspectParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CampaignUpdateProspectParams =
            CampaignUpdateProspectParams(
                allSelected,
                blacklisted,
                bulkCampaignProspect,
                (campaignUuids ?: JsonMissing.of()).map { it.toImmutable() },
                (companyNames ?: JsonMissing.of()).map { it.toImmutable() },
                emailAvailable,
                (executableStatusList ?: JsonMissing.of()).map { it.toImmutable() },
                (jobTitles ?: JsonMissing.of()).map { it.toImmutable() },
                (lastActivityList ?: JsonMissing.of()).map { it.toImmutable() },
                (lastActivityListOrg ?: JsonMissing.of()).map { it.toImmutable() },
                noReplyYet,
                pause,
                premiumOnly,
                (prospectIdList ?: JsonMissing.of()).map { it.toImmutable() },
                (prospectList ?: JsonMissing.of()).map { it.toImmutable() },
                searchAcrossCampaigns,
                (searchedTags ?: JsonMissing.of()).map { it.toImmutable() },
                searchTerm,
                (selectedProspectUuids ?: JsonMissing.of()).map { it.toImmutable() },
                (sequenceSteps ?: JsonMissing.of()).map { it.toImmutable() },
                (unwantedTags ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): CampaignUpdateProspectParams = apply {
        if (validated) {
            return@apply
        }

        allSelected()
        blacklisted()
        bulkCampaignProspect()
        campaignUuids()
        companyNames()
        emailAvailable()
        executableStatusList()
        jobTitles()
        lastActivityList().ifPresent { it.forEach { it.validate() } }
        lastActivityListOrg()
        noReplyYet()
        pause()
        premiumOnly()
        prospectIdList()
        prospectList().ifPresent { it.forEach { it.validate() } }
        searchAcrossCampaigns()
        searchedTags()
        searchTerm()
        selectedProspectUuids()
        sequenceSteps()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (allSelected.asKnown().isPresent) 1 else 0) +
            (if (blacklisted.asKnown().isPresent) 1 else 0) +
            (if (bulkCampaignProspect.asKnown().isPresent) 1 else 0) +
            (campaignUuids.asKnown().getOrNull()?.size ?: 0) +
            (companyNames.asKnown().getOrNull()?.size ?: 0) +
            (if (emailAvailable.asKnown().isPresent) 1 else 0) +
            (executableStatusList.asKnown().getOrNull()?.size ?: 0) +
            (jobTitles.asKnown().getOrNull()?.size ?: 0) +
            (lastActivityList.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (lastActivityListOrg.asKnown().getOrNull()?.size ?: 0) +
            (if (noReplyYet.asKnown().isPresent) 1 else 0) +
            (if (pause.asKnown().isPresent) 1 else 0) +
            (if (premiumOnly.asKnown().isPresent) 1 else 0) +
            (prospectIdList.asKnown().getOrNull()?.size ?: 0) +
            (prospectList.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (searchAcrossCampaigns.asKnown().isPresent) 1 else 0) +
            (searchedTags.asKnown().getOrNull()?.size ?: 0) +
            (if (searchTerm.asKnown().isPresent) 1 else 0) +
            (selectedProspectUuids.asKnown().getOrNull()?.size ?: 0) +
            (sequenceSteps.asKnown().getOrNull()?.size ?: 0) +
            (unwantedTags.asKnown().getOrNull()?.size ?: 0)

    class LastActivityList @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val CONNECTED = of("CONNECTED")

            @JvmField val OPENED = of("OPENED")

            @JvmField val REPLIED = of("REPLIED")

            @JvmField val REPLIED_AFTER_UNPAUSING = of("REPLIED_AFTER_UNPAUSING")

            @JvmField val GROUP_MESSAGE_ACCEPTED = of("GROUP_MESSAGE_ACCEPTED")

            @JvmField val INMAIL_REJECTED = of("INMAIL_REJECTED")

            @JvmField val REPLIED_TO_EMAIL = of("REPLIED_TO_EMAIL")

            @JvmField val REPLIED_TO_EMAIL_AFTER_UNPAUSING = of("REPLIED_TO_EMAIL_AFTER_UNPAUSING")

            @JvmStatic fun of(value: String) = LastActivityList(JsonField.of(value))
        }

        /** An enum containing [LastActivityList]'s known values. */
        enum class Known {
            CONNECTED,
            OPENED,
            REPLIED,
            REPLIED_AFTER_UNPAUSING,
            GROUP_MESSAGE_ACCEPTED,
            INMAIL_REJECTED,
            REPLIED_TO_EMAIL,
            REPLIED_TO_EMAIL_AFTER_UNPAUSING,
        }

        /**
         * An enum containing [LastActivityList]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [LastActivityList] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CONNECTED,
            OPENED,
            REPLIED,
            REPLIED_AFTER_UNPAUSING,
            GROUP_MESSAGE_ACCEPTED,
            INMAIL_REJECTED,
            REPLIED_TO_EMAIL,
            REPLIED_TO_EMAIL_AFTER_UNPAUSING,
            /**
             * An enum member indicating that [LastActivityList] was instantiated with an unknown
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
                CONNECTED -> Value.CONNECTED
                OPENED -> Value.OPENED
                REPLIED -> Value.REPLIED
                REPLIED_AFTER_UNPAUSING -> Value.REPLIED_AFTER_UNPAUSING
                GROUP_MESSAGE_ACCEPTED -> Value.GROUP_MESSAGE_ACCEPTED
                INMAIL_REJECTED -> Value.INMAIL_REJECTED
                REPLIED_TO_EMAIL -> Value.REPLIED_TO_EMAIL
                REPLIED_TO_EMAIL_AFTER_UNPAUSING -> Value.REPLIED_TO_EMAIL_AFTER_UNPAUSING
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
                CONNECTED -> Known.CONNECTED
                OPENED -> Known.OPENED
                REPLIED -> Known.REPLIED
                REPLIED_AFTER_UNPAUSING -> Known.REPLIED_AFTER_UNPAUSING
                GROUP_MESSAGE_ACCEPTED -> Known.GROUP_MESSAGE_ACCEPTED
                INMAIL_REJECTED -> Known.INMAIL_REJECTED
                REPLIED_TO_EMAIL -> Known.REPLIED_TO_EMAIL
                REPLIED_TO_EMAIL_AFTER_UNPAUSING -> Known.REPLIED_TO_EMAIL_AFTER_UNPAUSING
                else -> throw SalesrobotDocsInvalidDataException("Unknown LastActivityList: $value")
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
        fun validate(): LastActivityList = apply {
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

            return other is LastActivityList && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignUpdateProspectParams &&
            allSelected == other.allSelected &&
            blacklisted == other.blacklisted &&
            bulkCampaignProspect == other.bulkCampaignProspect &&
            campaignUuids == other.campaignUuids &&
            companyNames == other.companyNames &&
            emailAvailable == other.emailAvailable &&
            executableStatusList == other.executableStatusList &&
            jobTitles == other.jobTitles &&
            lastActivityList == other.lastActivityList &&
            lastActivityListOrg == other.lastActivityListOrg &&
            noReplyYet == other.noReplyYet &&
            pause == other.pause &&
            premiumOnly == other.premiumOnly &&
            prospectIdList == other.prospectIdList &&
            prospectList == other.prospectList &&
            searchAcrossCampaigns == other.searchAcrossCampaigns &&
            searchedTags == other.searchedTags &&
            searchTerm == other.searchTerm &&
            selectedProspectUuids == other.selectedProspectUuids &&
            sequenceSteps == other.sequenceSteps &&
            unwantedTags == other.unwantedTags &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            allSelected,
            blacklisted,
            bulkCampaignProspect,
            campaignUuids,
            companyNames,
            emailAvailable,
            executableStatusList,
            jobTitles,
            lastActivityList,
            lastActivityListOrg,
            noReplyYet,
            pause,
            premiumOnly,
            prospectIdList,
            prospectList,
            searchAcrossCampaigns,
            searchedTags,
            searchTerm,
            selectedProspectUuids,
            sequenceSteps,
            unwantedTags,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CampaignUpdateProspectParams{allSelected=$allSelected, blacklisted=$blacklisted, bulkCampaignProspect=$bulkCampaignProspect, campaignUuids=$campaignUuids, companyNames=$companyNames, emailAvailable=$emailAvailable, executableStatusList=$executableStatusList, jobTitles=$jobTitles, lastActivityList=$lastActivityList, lastActivityListOrg=$lastActivityListOrg, noReplyYet=$noReplyYet, pause=$pause, premiumOnly=$premiumOnly, prospectIdList=$prospectIdList, prospectList=$prospectList, searchAcrossCampaigns=$searchAcrossCampaigns, searchedTags=$searchedTags, searchTerm=$searchTerm, selectedProspectUuids=$selectedProspectUuids, sequenceSteps=$sequenceSteps, unwantedTags=$unwantedTags, additionalProperties=$additionalProperties}"
}
