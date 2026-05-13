// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.fasterxml.jackson.annotation.JsonCreator
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Campaign List */
class CampaignListParams
private constructor(
    private val linkedinAccountUuid: String,
    private val p: Pageable,
    private val params: Params,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun p(): Pageable = p

    fun params(): Params = params

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CampaignListParams].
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

    /** A builder for [CampaignListParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var p: Pageable? = null
        private var params: Params? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(campaignListParams: CampaignListParams) = apply {
            linkedinAccountUuid = campaignListParams.linkedinAccountUuid
            p = campaignListParams.p
            params = campaignListParams.params
            additionalHeaders = campaignListParams.additionalHeaders.toBuilder()
            additionalQueryParams = campaignListParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun p(p: Pageable) = apply { this.p = p }

        fun params(params: Params) = apply { this.params = params }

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
         * Returns an immutable instance of [CampaignListParams].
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
        fun build(): CampaignListParams =
            CampaignListParams(
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                checkRequired("p", p),
                checkRequired("params", params),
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
                params.campaignStatus().ifPresent {
                    put("params[campaignStatus]", it.joinToString(",") { it.toString() })
                }
                params.customerUuid().ifPresent { put("params[customerUuid]", it) }
                params.isAlive().ifPresent { put("params[isAlive]", it.toString()) }
                params.isArchived().ifPresent { put("params[isArchived]", it.toString()) }
                params.isBulk().ifPresent { put("params[isBulk]", it.toString()) }
                params.searchTerm().ifPresent { put("params[searchTerm]", it) }
                params.source().ifPresent {
                    put("params[source]", it.joinToString(",") { it.toString() })
                }
                params._additionalProperties().keys().forEach { key ->
                    params._additionalProperties().values(key).forEach { value ->
                        put("params[$key]", value)
                    }
                }
                putAll(additionalQueryParams)
            }
            .build()

    class Params
    private constructor(
        private val campaignStatus: List<CampaignStatus>?,
        private val customerUuid: String?,
        private val isAlive: Boolean?,
        private val isArchived: Boolean?,
        private val isBulk: Boolean?,
        private val searchTerm: String?,
        private val source: List<Source>?,
        private val additionalProperties: QueryParams,
    ) {

        fun campaignStatus(): Optional<List<CampaignStatus>> = Optional.ofNullable(campaignStatus)

        fun customerUuid(): Optional<String> = Optional.ofNullable(customerUuid)

        fun isAlive(): Optional<Boolean> = Optional.ofNullable(isAlive)

        fun isArchived(): Optional<Boolean> = Optional.ofNullable(isArchived)

        fun isBulk(): Optional<Boolean> = Optional.ofNullable(isBulk)

        fun searchTerm(): Optional<String> = Optional.ofNullable(searchTerm)

        fun source(): Optional<List<Source>> = Optional.ofNullable(source)

        /** Query params to send with the request. */
        fun _additionalProperties(): QueryParams = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Params]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Params]. */
        class Builder internal constructor() {

            private var campaignStatus: MutableList<CampaignStatus>? = null
            private var customerUuid: String? = null
            private var isAlive: Boolean? = null
            private var isArchived: Boolean? = null
            private var isBulk: Boolean? = null
            private var searchTerm: String? = null
            private var source: MutableList<Source>? = null
            private var additionalProperties: QueryParams.Builder = QueryParams.builder()

            @JvmSynthetic
            internal fun from(params: Params) = apply {
                campaignStatus = params.campaignStatus?.toMutableList()
                customerUuid = params.customerUuid
                isAlive = params.isAlive
                isArchived = params.isArchived
                isBulk = params.isBulk
                searchTerm = params.searchTerm
                source = params.source?.toMutableList()
                additionalProperties = params.additionalProperties.toBuilder()
            }

            fun campaignStatus(campaignStatus: List<CampaignStatus>?) = apply {
                this.campaignStatus = campaignStatus?.toMutableList()
            }

            /** Alias for calling [Builder.campaignStatus] with `campaignStatus.orElse(null)`. */
            fun campaignStatus(campaignStatus: Optional<List<CampaignStatus>>) =
                campaignStatus(campaignStatus.getOrNull())

            /**
             * Adds a single [CampaignStatus] to [Builder.campaignStatus].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCampaignStatus(campaignStatus: CampaignStatus) = apply {
                this.campaignStatus =
                    (this.campaignStatus ?: mutableListOf()).apply { add(campaignStatus) }
            }

            fun customerUuid(customerUuid: String?) = apply { this.customerUuid = customerUuid }

            /** Alias for calling [Builder.customerUuid] with `customerUuid.orElse(null)`. */
            fun customerUuid(customerUuid: Optional<String>) =
                customerUuid(customerUuid.getOrNull())

            fun isAlive(isAlive: Boolean?) = apply { this.isAlive = isAlive }

            /**
             * Alias for [Builder.isAlive].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isAlive(isAlive: Boolean) = isAlive(isAlive as Boolean?)

            /** Alias for calling [Builder.isAlive] with `isAlive.orElse(null)`. */
            fun isAlive(isAlive: Optional<Boolean>) = isAlive(isAlive.getOrNull())

            fun isArchived(isArchived: Boolean?) = apply { this.isArchived = isArchived }

            /**
             * Alias for [Builder.isArchived].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isArchived(isArchived: Boolean) = isArchived(isArchived as Boolean?)

            /** Alias for calling [Builder.isArchived] with `isArchived.orElse(null)`. */
            fun isArchived(isArchived: Optional<Boolean>) = isArchived(isArchived.getOrNull())

            fun isBulk(isBulk: Boolean?) = apply { this.isBulk = isBulk }

            /**
             * Alias for [Builder.isBulk].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isBulk(isBulk: Boolean) = isBulk(isBulk as Boolean?)

            /** Alias for calling [Builder.isBulk] with `isBulk.orElse(null)`. */
            fun isBulk(isBulk: Optional<Boolean>) = isBulk(isBulk.getOrNull())

            fun searchTerm(searchTerm: String?) = apply { this.searchTerm = searchTerm }

            /** Alias for calling [Builder.searchTerm] with `searchTerm.orElse(null)`. */
            fun searchTerm(searchTerm: Optional<String>) = searchTerm(searchTerm.getOrNull())

            fun source(source: List<Source>?) = apply { this.source = source?.toMutableList() }

            /** Alias for calling [Builder.source] with `source.orElse(null)`. */
            fun source(source: Optional<List<Source>>) = source(source.getOrNull())

            /**
             * Adds a single [Source] to [Builder.source].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSource(source: Source) = apply {
                this.source = (this.source ?: mutableListOf()).apply { add(source) }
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
                    campaignStatus?.toImmutable(),
                    customerUuid,
                    isAlive,
                    isArchived,
                    isBulk,
                    searchTerm,
                    source?.toImmutable(),
                    additionalProperties.build(),
                )
        }

        class CampaignStatus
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
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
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
                    else ->
                        throw SalesrobotDocsInvalidDataException("Unknown CampaignStatus: $value")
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

        class Source @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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
                 * An enum member indicating that [Source] was instantiated with an unknown value.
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
                    else -> throw SalesrobotDocsInvalidDataException("Unknown Source: $value")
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

            return other is Params &&
                campaignStatus == other.campaignStatus &&
                customerUuid == other.customerUuid &&
                isAlive == other.isAlive &&
                isArchived == other.isArchived &&
                isBulk == other.isBulk &&
                searchTerm == other.searchTerm &&
                source == other.source &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                campaignStatus,
                customerUuid,
                isAlive,
                isArchived,
                isBulk,
                searchTerm,
                source,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Params{campaignStatus=$campaignStatus, customerUuid=$customerUuid, isAlive=$isAlive, isArchived=$isArchived, isBulk=$isBulk, searchTerm=$searchTerm, source=$source, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignListParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            p == other.p &&
            params == other.params &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(linkedinAccountUuid, p, params, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CampaignListParams{linkedinAccountUuid=$linkedinAccountUuid, p=$p, params=$params, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
