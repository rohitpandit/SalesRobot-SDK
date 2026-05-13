// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.prospects

import com.fasterxml.jackson.annotation.JsonCreator
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import com.salesrobot_docs.api.models.campaigns.LinkedinProspect
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Prospect List */
class ProspectListParams
private constructor(
    private val linkedinAccountUuid: String,
    private val p: Pageable,
    private val params: Params,
    private val campaignUuid: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun p(): Pageable = p

    fun params(): Params = params

    fun campaignUuid(): Optional<String> = Optional.ofNullable(campaignUuid)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ProspectListParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .p()
         * .params()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ProspectListParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var p: Pageable? = null
        private var params: Params? = null
        private var campaignUuid: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(prospectListParams: ProspectListParams) = apply {
            linkedinAccountUuid = prospectListParams.linkedinAccountUuid
            p = prospectListParams.p
            params = prospectListParams.params
            campaignUuid = prospectListParams.campaignUuid
            additionalHeaders = prospectListParams.additionalHeaders.toBuilder()
            additionalQueryParams = prospectListParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun p(p: Pageable) = apply { this.p = p }

        fun params(params: Params) = apply { this.params = params }

        fun campaignUuid(campaignUuid: String?) = apply { this.campaignUuid = campaignUuid }

        /** Alias for calling [Builder.campaignUuid] with `campaignUuid.orElse(null)`. */
        fun campaignUuid(campaignUuid: Optional<String>) = campaignUuid(campaignUuid.getOrNull())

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
         * Returns an immutable instance of [ProspectListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .p()
         * .params()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ProspectListParams =
            ProspectListParams(
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                checkRequired("p", p),
                checkRequired("params", params),
                campaignUuid,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("linkedinAccountUuid", linkedinAccountUuid)
                p.page().ifPresent { put("p[page]", it.toString()) }
                p.size().ifPresent { put("p[size]", it.toString()) }
                p.sort().ifPresent { put("p[sort]", it.joinToString(",")) }
                p._additionalProperties().forEach { (key, value) -> put(key, value) }
                params.blacklisted().ifPresent { put("params[blacklisted]", it.toString()) }
                params.bulkCampaignProspect().ifPresent {
                    put("params[bulkCampaignProspect]", it.toString())
                }
                params.campaignUuids().ifPresent {
                    put("params[campaignUuids]", it.joinToString(","))
                }
                params.companyNames().ifPresent {
                    put("params[companyNames]", it.joinToString(","))
                }
                params.emailAvailable().ifPresent { put("params[emailAvailable]", it.toString()) }
                params.executableStatusList().ifPresent {
                    put("params[executableStatusList]", it.joinToString(","))
                }
                params.jobTitles().ifPresent { put("params[jobTitles]", it.joinToString(",")) }
                params.lastActivityList().ifPresent {
                    put("params[lastActivityList]", it.joinToString(",") { it.toString() })
                }
                params.lastActivityListOrg().ifPresent {
                    put("params[lastActivityListOrg]", it.joinToString(","))
                }
                params.noReplyYet().ifPresent { put("params[noReplyYet]", it.toString()) }
                params.premiumOnly().ifPresent { put("params[premiumOnly]", it.toString()) }
                params.prospectIdList().ifPresent {
                    put("params[prospectIdList]", it.joinToString(",") { it.toString() })
                }
                params.prospectList().ifPresent {
                    put("params[prospectList]", it.joinToString(","))
                }
                params.prospectUuids().ifPresent {
                    put("params[prospectUuids]", it.joinToString(","))
                }
                params.searchAcrossCampaigns().ifPresent {
                    put("params[searchAcrossCampaigns]", it.toString())
                }
                params.searchedTags().ifPresent {
                    put("params[searchedTags]", it.joinToString(","))
                }
                params.searchTerm().ifPresent { put("params[searchTerm]", it) }
                params.sequenceSteps().ifPresent {
                    put("params[sequenceSteps]", it.joinToString(",") { it.toString() })
                }
                params.unwantedTags().ifPresent {
                    put("params[unwantedTags]", it.joinToString(","))
                }
                params._additionalProperties().keys().forEach { key ->
                    params._additionalProperties().values(key).forEach { value ->
                        put("params[$key]", value)
                    }
                }
                campaignUuid?.let { put("campaignUuid", it) }
                putAll(additionalQueryParams)
            }
            .build()

    class Params
    private constructor(
        private val blacklisted: Boolean?,
        private val bulkCampaignProspect: Boolean?,
        private val campaignUuids: List<String>?,
        private val companyNames: List<String>?,
        private val emailAvailable: Boolean?,
        private val executableStatusList: List<String>?,
        private val jobTitles: List<String>?,
        private val lastActivityList: List<LastActivityList>?,
        private val lastActivityListOrg: List<String>?,
        private val noReplyYet: Boolean?,
        private val premiumOnly: Boolean?,
        private val prospectIdList: List<Long>?,
        private val prospectList: List<LinkedinProspect>?,
        private val prospectUuids: List<String>?,
        private val searchAcrossCampaigns: Boolean?,
        private val searchedTags: List<String>?,
        private val searchTerm: String?,
        private val sequenceSteps: List<Int>?,
        private val unwantedTags: List<String>?,
        private val additionalProperties: QueryParams,
    ) {

        fun blacklisted(): Optional<Boolean> = Optional.ofNullable(blacklisted)

        fun bulkCampaignProspect(): Optional<Boolean> = Optional.ofNullable(bulkCampaignProspect)

        fun campaignUuids(): Optional<List<String>> = Optional.ofNullable(campaignUuids)

        fun companyNames(): Optional<List<String>> = Optional.ofNullable(companyNames)

        fun emailAvailable(): Optional<Boolean> = Optional.ofNullable(emailAvailable)

        fun executableStatusList(): Optional<List<String>> =
            Optional.ofNullable(executableStatusList)

        fun jobTitles(): Optional<List<String>> = Optional.ofNullable(jobTitles)

        fun lastActivityList(): Optional<List<LastActivityList>> =
            Optional.ofNullable(lastActivityList)

        fun lastActivityListOrg(): Optional<List<String>> = Optional.ofNullable(lastActivityListOrg)

        fun noReplyYet(): Optional<Boolean> = Optional.ofNullable(noReplyYet)

        fun premiumOnly(): Optional<Boolean> = Optional.ofNullable(premiumOnly)

        fun prospectIdList(): Optional<List<Long>> = Optional.ofNullable(prospectIdList)

        fun prospectList(): Optional<List<LinkedinProspect>> = Optional.ofNullable(prospectList)

        fun prospectUuids(): Optional<List<String>> = Optional.ofNullable(prospectUuids)

        fun searchAcrossCampaigns(): Optional<Boolean> = Optional.ofNullable(searchAcrossCampaigns)

        fun searchedTags(): Optional<List<String>> = Optional.ofNullable(searchedTags)

        fun searchTerm(): Optional<String> = Optional.ofNullable(searchTerm)

        fun sequenceSteps(): Optional<List<Int>> = Optional.ofNullable(sequenceSteps)

        fun unwantedTags(): Optional<List<String>> = Optional.ofNullable(unwantedTags)

        /** Query params to send with the request. */
        fun _additionalProperties(): QueryParams = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Params]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Params]. */
        class Builder internal constructor() {

            private var blacklisted: Boolean? = null
            private var bulkCampaignProspect: Boolean? = null
            private var campaignUuids: MutableList<String>? = null
            private var companyNames: MutableList<String>? = null
            private var emailAvailable: Boolean? = null
            private var executableStatusList: MutableList<String>? = null
            private var jobTitles: MutableList<String>? = null
            private var lastActivityList: MutableList<LastActivityList>? = null
            private var lastActivityListOrg: MutableList<String>? = null
            private var noReplyYet: Boolean? = null
            private var premiumOnly: Boolean? = null
            private var prospectIdList: MutableList<Long>? = null
            private var prospectList: MutableList<LinkedinProspect>? = null
            private var prospectUuids: MutableList<String>? = null
            private var searchAcrossCampaigns: Boolean? = null
            private var searchedTags: MutableList<String>? = null
            private var searchTerm: String? = null
            private var sequenceSteps: MutableList<Int>? = null
            private var unwantedTags: MutableList<String>? = null
            private var additionalProperties: QueryParams.Builder = QueryParams.builder()

            @JvmSynthetic
            internal fun from(params: Params) = apply {
                blacklisted = params.blacklisted
                bulkCampaignProspect = params.bulkCampaignProspect
                campaignUuids = params.campaignUuids?.toMutableList()
                companyNames = params.companyNames?.toMutableList()
                emailAvailable = params.emailAvailable
                executableStatusList = params.executableStatusList?.toMutableList()
                jobTitles = params.jobTitles?.toMutableList()
                lastActivityList = params.lastActivityList?.toMutableList()
                lastActivityListOrg = params.lastActivityListOrg?.toMutableList()
                noReplyYet = params.noReplyYet
                premiumOnly = params.premiumOnly
                prospectIdList = params.prospectIdList?.toMutableList()
                prospectList = params.prospectList?.toMutableList()
                prospectUuids = params.prospectUuids?.toMutableList()
                searchAcrossCampaigns = params.searchAcrossCampaigns
                searchedTags = params.searchedTags?.toMutableList()
                searchTerm = params.searchTerm
                sequenceSteps = params.sequenceSteps?.toMutableList()
                unwantedTags = params.unwantedTags?.toMutableList()
                additionalProperties = params.additionalProperties.toBuilder()
            }

            fun blacklisted(blacklisted: Boolean?) = apply { this.blacklisted = blacklisted }

            /**
             * Alias for [Builder.blacklisted].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun blacklisted(blacklisted: Boolean) = blacklisted(blacklisted as Boolean?)

            /** Alias for calling [Builder.blacklisted] with `blacklisted.orElse(null)`. */
            fun blacklisted(blacklisted: Optional<Boolean>) = blacklisted(blacklisted.getOrNull())

            fun bulkCampaignProspect(bulkCampaignProspect: Boolean?) = apply {
                this.bulkCampaignProspect = bulkCampaignProspect
            }

            /**
             * Alias for [Builder.bulkCampaignProspect].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun bulkCampaignProspect(bulkCampaignProspect: Boolean) =
                bulkCampaignProspect(bulkCampaignProspect as Boolean?)

            /**
             * Alias for calling [Builder.bulkCampaignProspect] with
             * `bulkCampaignProspect.orElse(null)`.
             */
            fun bulkCampaignProspect(bulkCampaignProspect: Optional<Boolean>) =
                bulkCampaignProspect(bulkCampaignProspect.getOrNull())

            fun campaignUuids(campaignUuids: List<String>?) = apply {
                this.campaignUuids = campaignUuids?.toMutableList()
            }

            /** Alias for calling [Builder.campaignUuids] with `campaignUuids.orElse(null)`. */
            fun campaignUuids(campaignUuids: Optional<List<String>>) =
                campaignUuids(campaignUuids.getOrNull())

            /**
             * Adds a single [String] to [campaignUuids].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCampaignUuid(campaignUuid: String) = apply {
                campaignUuids = (campaignUuids ?: mutableListOf()).apply { add(campaignUuid) }
            }

            fun companyNames(companyNames: List<String>?) = apply {
                this.companyNames = companyNames?.toMutableList()
            }

            /** Alias for calling [Builder.companyNames] with `companyNames.orElse(null)`. */
            fun companyNames(companyNames: Optional<List<String>>) =
                companyNames(companyNames.getOrNull())

            /**
             * Adds a single [String] to [companyNames].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCompanyName(companyName: String) = apply {
                companyNames = (companyNames ?: mutableListOf()).apply { add(companyName) }
            }

            fun emailAvailable(emailAvailable: Boolean?) = apply {
                this.emailAvailable = emailAvailable
            }

            /**
             * Alias for [Builder.emailAvailable].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun emailAvailable(emailAvailable: Boolean) = emailAvailable(emailAvailable as Boolean?)

            /** Alias for calling [Builder.emailAvailable] with `emailAvailable.orElse(null)`. */
            fun emailAvailable(emailAvailable: Optional<Boolean>) =
                emailAvailable(emailAvailable.getOrNull())

            fun executableStatusList(executableStatusList: List<String>?) = apply {
                this.executableStatusList = executableStatusList?.toMutableList()
            }

            /**
             * Alias for calling [Builder.executableStatusList] with
             * `executableStatusList.orElse(null)`.
             */
            fun executableStatusList(executableStatusList: Optional<List<String>>) =
                executableStatusList(executableStatusList.getOrNull())

            /**
             * Adds a single [String] to [Builder.executableStatusList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExecutableStatusList(executableStatusList: String) = apply {
                this.executableStatusList =
                    (this.executableStatusList ?: mutableListOf()).apply {
                        add(executableStatusList)
                    }
            }

            fun jobTitles(jobTitles: List<String>?) = apply {
                this.jobTitles = jobTitles?.toMutableList()
            }

            /** Alias for calling [Builder.jobTitles] with `jobTitles.orElse(null)`. */
            fun jobTitles(jobTitles: Optional<List<String>>) = jobTitles(jobTitles.getOrNull())

            /**
             * Adds a single [String] to [jobTitles].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addJobTitle(jobTitle: String) = apply {
                jobTitles = (jobTitles ?: mutableListOf()).apply { add(jobTitle) }
            }

            fun lastActivityList(lastActivityList: List<LastActivityList>?) = apply {
                this.lastActivityList = lastActivityList?.toMutableList()
            }

            /**
             * Alias for calling [Builder.lastActivityList] with `lastActivityList.orElse(null)`.
             */
            fun lastActivityList(lastActivityList: Optional<List<LastActivityList>>) =
                lastActivityList(lastActivityList.getOrNull())

            /**
             * Adds a single [LastActivityList] to [Builder.lastActivityList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLastActivityList(lastActivityList: LastActivityList) = apply {
                this.lastActivityList =
                    (this.lastActivityList ?: mutableListOf()).apply { add(lastActivityList) }
            }

            fun lastActivityListOrg(lastActivityListOrg: List<String>?) = apply {
                this.lastActivityListOrg = lastActivityListOrg?.toMutableList()
            }

            /**
             * Alias for calling [Builder.lastActivityListOrg] with
             * `lastActivityListOrg.orElse(null)`.
             */
            fun lastActivityListOrg(lastActivityListOrg: Optional<List<String>>) =
                lastActivityListOrg(lastActivityListOrg.getOrNull())

            /**
             * Adds a single [String] to [Builder.lastActivityListOrg].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLastActivityListOrg(lastActivityListOrg: String) = apply {
                this.lastActivityListOrg =
                    (this.lastActivityListOrg ?: mutableListOf()).apply { add(lastActivityListOrg) }
            }

            fun noReplyYet(noReplyYet: Boolean?) = apply { this.noReplyYet = noReplyYet }

            /**
             * Alias for [Builder.noReplyYet].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun noReplyYet(noReplyYet: Boolean) = noReplyYet(noReplyYet as Boolean?)

            /** Alias for calling [Builder.noReplyYet] with `noReplyYet.orElse(null)`. */
            fun noReplyYet(noReplyYet: Optional<Boolean>) = noReplyYet(noReplyYet.getOrNull())

            fun premiumOnly(premiumOnly: Boolean?) = apply { this.premiumOnly = premiumOnly }

            /**
             * Alias for [Builder.premiumOnly].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun premiumOnly(premiumOnly: Boolean) = premiumOnly(premiumOnly as Boolean?)

            /** Alias for calling [Builder.premiumOnly] with `premiumOnly.orElse(null)`. */
            fun premiumOnly(premiumOnly: Optional<Boolean>) = premiumOnly(premiumOnly.getOrNull())

            fun prospectIdList(prospectIdList: List<Long>?) = apply {
                this.prospectIdList = prospectIdList?.toMutableList()
            }

            /** Alias for calling [Builder.prospectIdList] with `prospectIdList.orElse(null)`. */
            fun prospectIdList(prospectIdList: Optional<List<Long>>) =
                prospectIdList(prospectIdList.getOrNull())

            /**
             * Adds a single [Long] to [Builder.prospectIdList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProspectIdList(prospectIdList: Long) = apply {
                this.prospectIdList =
                    (this.prospectIdList ?: mutableListOf()).apply { add(prospectIdList) }
            }

            fun prospectList(prospectList: List<LinkedinProspect>?) = apply {
                this.prospectList = prospectList?.toMutableList()
            }

            /** Alias for calling [Builder.prospectList] with `prospectList.orElse(null)`. */
            fun prospectList(prospectList: Optional<List<LinkedinProspect>>) =
                prospectList(prospectList.getOrNull())

            /**
             * Adds a single [LinkedinProspect] to [Builder.prospectList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProspectList(prospectList: LinkedinProspect) = apply {
                this.prospectList =
                    (this.prospectList ?: mutableListOf()).apply { add(prospectList) }
            }

            fun prospectUuids(prospectUuids: List<String>?) = apply {
                this.prospectUuids = prospectUuids?.toMutableList()
            }

            /** Alias for calling [Builder.prospectUuids] with `prospectUuids.orElse(null)`. */
            fun prospectUuids(prospectUuids: Optional<List<String>>) =
                prospectUuids(prospectUuids.getOrNull())

            /**
             * Adds a single [String] to [prospectUuids].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProspectUuid(prospectUuid: String) = apply {
                prospectUuids = (prospectUuids ?: mutableListOf()).apply { add(prospectUuid) }
            }

            fun searchAcrossCampaigns(searchAcrossCampaigns: Boolean?) = apply {
                this.searchAcrossCampaigns = searchAcrossCampaigns
            }

            /**
             * Alias for [Builder.searchAcrossCampaigns].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun searchAcrossCampaigns(searchAcrossCampaigns: Boolean) =
                searchAcrossCampaigns(searchAcrossCampaigns as Boolean?)

            /**
             * Alias for calling [Builder.searchAcrossCampaigns] with
             * `searchAcrossCampaigns.orElse(null)`.
             */
            fun searchAcrossCampaigns(searchAcrossCampaigns: Optional<Boolean>) =
                searchAcrossCampaigns(searchAcrossCampaigns.getOrNull())

            fun searchedTags(searchedTags: List<String>?) = apply {
                this.searchedTags = searchedTags?.toMutableList()
            }

            /** Alias for calling [Builder.searchedTags] with `searchedTags.orElse(null)`. */
            fun searchedTags(searchedTags: Optional<List<String>>) =
                searchedTags(searchedTags.getOrNull())

            /**
             * Adds a single [String] to [searchedTags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSearchedTag(searchedTag: String) = apply {
                searchedTags = (searchedTags ?: mutableListOf()).apply { add(searchedTag) }
            }

            fun searchTerm(searchTerm: String?) = apply { this.searchTerm = searchTerm }

            /** Alias for calling [Builder.searchTerm] with `searchTerm.orElse(null)`. */
            fun searchTerm(searchTerm: Optional<String>) = searchTerm(searchTerm.getOrNull())

            fun sequenceSteps(sequenceSteps: List<Int>?) = apply {
                this.sequenceSteps = sequenceSteps?.toMutableList()
            }

            /** Alias for calling [Builder.sequenceSteps] with `sequenceSteps.orElse(null)`. */
            fun sequenceSteps(sequenceSteps: Optional<List<Int>>) =
                sequenceSteps(sequenceSteps.getOrNull())

            /**
             * Adds a single [Int] to [sequenceSteps].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSequenceStep(sequenceStep: Int) = apply {
                sequenceSteps = (sequenceSteps ?: mutableListOf()).apply { add(sequenceStep) }
            }

            fun unwantedTags(unwantedTags: List<String>?) = apply {
                this.unwantedTags = unwantedTags?.toMutableList()
            }

            /** Alias for calling [Builder.unwantedTags] with `unwantedTags.orElse(null)`. */
            fun unwantedTags(unwantedTags: Optional<List<String>>) =
                unwantedTags(unwantedTags.getOrNull())

            /**
             * Adds a single [String] to [unwantedTags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addUnwantedTag(unwantedTag: String) = apply {
                unwantedTags = (unwantedTags ?: mutableListOf()).apply { add(unwantedTag) }
            }

            fun additionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun additionalProperties(additionalProperties: Map<String, Iterable<String>>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: String) = apply {
                additionalProperties.put(key, value)
            }

            fun putAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.put(key, values)
            }

            fun putAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, Iterable<String>>) =
                apply {
                    this.additionalProperties.putAll(additionalProperties)
                }

            fun replaceAdditionalProperties(key: String, value: String) = apply {
                additionalProperties.replace(key, value)
            }

            fun replaceAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.replace(key, values)
            }

            fun replaceAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.replaceAll(additionalProperties)
            }

            fun replaceAllAdditionalProperties(
                additionalProperties: Map<String, Iterable<String>>
            ) = apply { this.additionalProperties.replaceAll(additionalProperties) }

            fun removeAdditionalProperties(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                additionalProperties.removeAll(keys)
            }

            /**
             * Returns an immutable instance of [Params].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Params =
                Params(
                    blacklisted,
                    bulkCampaignProspect,
                    campaignUuids?.toImmutable(),
                    companyNames?.toImmutable(),
                    emailAvailable,
                    executableStatusList?.toImmutable(),
                    jobTitles?.toImmutable(),
                    lastActivityList?.toImmutable(),
                    lastActivityListOrg?.toImmutable(),
                    noReplyYet,
                    premiumOnly,
                    prospectIdList?.toImmutable(),
                    prospectList?.toImmutable(),
                    prospectUuids?.toImmutable(),
                    searchAcrossCampaigns,
                    searchedTags?.toImmutable(),
                    searchTerm,
                    sequenceSteps?.toImmutable(),
                    unwantedTags?.toImmutable(),
                    additionalProperties.build(),
                )
        }

        class LastActivityList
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

                @JvmField val CONNECTED = of("CONNECTED")

                @JvmField val OPENED = of("OPENED")

                @JvmField val REPLIED = of("REPLIED")

                @JvmField val REPLIED_AFTER_UNPAUSING = of("REPLIED_AFTER_UNPAUSING")

                @JvmField val GROUP_MESSAGE_ACCEPTED = of("GROUP_MESSAGE_ACCEPTED")

                @JvmField val INMAIL_REJECTED = of("INMAIL_REJECTED")

                @JvmField val REPLIED_TO_EMAIL = of("REPLIED_TO_EMAIL")

                @JvmField
                val REPLIED_TO_EMAIL_AFTER_UNPAUSING = of("REPLIED_TO_EMAIL_AFTER_UNPAUSING")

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
             * An enum containing [LastActivityList]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [LastActivityList] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
                 * An enum member indicating that [LastActivityList] was instantiated with an
                 * unknown value.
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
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
                    else ->
                        throw SalesrobotDocsInvalidDataException("Unknown LastActivityList: $value")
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

            return other is Params &&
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
                premiumOnly == other.premiumOnly &&
                prospectIdList == other.prospectIdList &&
                prospectList == other.prospectList &&
                prospectUuids == other.prospectUuids &&
                searchAcrossCampaigns == other.searchAcrossCampaigns &&
                searchedTags == other.searchedTags &&
                searchTerm == other.searchTerm &&
                sequenceSteps == other.sequenceSteps &&
                unwantedTags == other.unwantedTags &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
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
                premiumOnly,
                prospectIdList,
                prospectList,
                prospectUuids,
                searchAcrossCampaigns,
                searchedTags,
                searchTerm,
                sequenceSteps,
                unwantedTags,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Params{blacklisted=$blacklisted, bulkCampaignProspect=$bulkCampaignProspect, campaignUuids=$campaignUuids, companyNames=$companyNames, emailAvailable=$emailAvailable, executableStatusList=$executableStatusList, jobTitles=$jobTitles, lastActivityList=$lastActivityList, lastActivityListOrg=$lastActivityListOrg, noReplyYet=$noReplyYet, premiumOnly=$premiumOnly, prospectIdList=$prospectIdList, prospectList=$prospectList, prospectUuids=$prospectUuids, searchAcrossCampaigns=$searchAcrossCampaigns, searchedTags=$searchedTags, searchTerm=$searchTerm, sequenceSteps=$sequenceSteps, unwantedTags=$unwantedTags, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ProspectListParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            p == other.p &&
            params == other.params &&
            campaignUuid == other.campaignUuid &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            linkedinAccountUuid,
            p,
            params,
            campaignUuid,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "ProspectListParams{linkedinAccountUuid=$linkedinAccountUuid, p=$p, params=$params, campaignUuid=$campaignUuid, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
