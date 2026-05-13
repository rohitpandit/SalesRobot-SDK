// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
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

/** Dashboard Stats */
class CampaignGetStatsParams
private constructor(
    private val linkedinAccountUuid: String,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignUuids(): Optional<List<String>> = body.campaignUuids()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun date(): Optional<String> = body.date()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun endDate(): Optional<String> = body.endDate()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinAccounts(): Optional<List<String>> = body.linkedinAccounts()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun startDate(): Optional<String> = body.startDate()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun weeksBack(): Optional<Int> = body.weeksBack()

    /**
     * Returns the raw JSON value of [campaignUuids].
     *
     * Unlike [campaignUuids], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignUuids(): JsonField<List<String>> = body._campaignUuids()

    /**
     * Returns the raw JSON value of [date].
     *
     * Unlike [date], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _date(): JsonField<String> = body._date()

    /**
     * Returns the raw JSON value of [endDate].
     *
     * Unlike [endDate], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _endDate(): JsonField<String> = body._endDate()

    /**
     * Returns the raw JSON value of [linkedinAccounts].
     *
     * Unlike [linkedinAccounts], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _linkedinAccounts(): JsonField<List<String>> = body._linkedinAccounts()

    /**
     * Returns the raw JSON value of [startDate].
     *
     * Unlike [startDate], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _startDate(): JsonField<String> = body._startDate()

    /**
     * Returns the raw JSON value of [weeksBack].
     *
     * Unlike [weeksBack], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _weeksBack(): JsonField<Int> = body._weeksBack()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CampaignGetStatsParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignGetStatsParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(campaignGetStatsParams: CampaignGetStatsParams) = apply {
            linkedinAccountUuid = campaignGetStatsParams.linkedinAccountUuid
            body = campaignGetStatsParams.body.toBuilder()
            additionalHeaders = campaignGetStatsParams.additionalHeaders.toBuilder()
            additionalQueryParams = campaignGetStatsParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [campaignUuids]
         * - [date]
         * - [endDate]
         * - [linkedinAccounts]
         * - [startDate]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun campaignUuids(campaignUuids: List<String>) = apply { body.campaignUuids(campaignUuids) }

        /**
         * Sets [Builder.campaignUuids] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignUuids] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignUuids(campaignUuids: JsonField<List<String>>) = apply {
            body.campaignUuids(campaignUuids)
        }

        /**
         * Adds a single [String] to [campaignUuids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCampaignUuid(campaignUuid: String) = apply { body.addCampaignUuid(campaignUuid) }

        fun date(date: String) = apply { body.date(date) }

        /**
         * Sets [Builder.date] to an arbitrary JSON value.
         *
         * You should usually call [Builder.date] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun date(date: JsonField<String>) = apply { body.date(date) }

        fun endDate(endDate: String) = apply { body.endDate(endDate) }

        /**
         * Sets [Builder.endDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endDate] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun endDate(endDate: JsonField<String>) = apply { body.endDate(endDate) }

        fun linkedinAccounts(linkedinAccounts: List<String>) = apply {
            body.linkedinAccounts(linkedinAccounts)
        }

        /**
         * Sets [Builder.linkedinAccounts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.linkedinAccounts] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun linkedinAccounts(linkedinAccounts: JsonField<List<String>>) = apply {
            body.linkedinAccounts(linkedinAccounts)
        }

        /**
         * Adds a single [String] to [linkedinAccounts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLinkedinAccount(linkedinAccount: String) = apply {
            body.addLinkedinAccount(linkedinAccount)
        }

        fun startDate(startDate: String) = apply { body.startDate(startDate) }

        /**
         * Sets [Builder.startDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startDate] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun startDate(startDate: JsonField<String>) = apply { body.startDate(startDate) }

        fun weeksBack(weeksBack: Int) = apply { body.weeksBack(weeksBack) }

        /**
         * Sets [Builder.weeksBack] to an arbitrary JSON value.
         *
         * You should usually call [Builder.weeksBack] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun weeksBack(weeksBack: JsonField<Int>) = apply { body.weeksBack(weeksBack) }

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
         * Returns an immutable instance of [CampaignGetStatsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CampaignGetStatsParams =
            CampaignGetStatsParams(
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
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
                put("linkedinAccountUuid", linkedinAccountUuid)
                putAll(additionalQueryParams)
            }
            .build()

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val campaignUuids: JsonField<List<String>>,
        private val date: JsonField<String>,
        private val endDate: JsonField<String>,
        private val linkedinAccounts: JsonField<List<String>>,
        private val startDate: JsonField<String>,
        private val weeksBack: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("campaignUuids")
            @ExcludeMissing
            campaignUuids: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("date") @ExcludeMissing date: JsonField<String> = JsonMissing.of(),
            @JsonProperty("endDate") @ExcludeMissing endDate: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinAccounts")
            @ExcludeMissing
            linkedinAccounts: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("startDate")
            @ExcludeMissing
            startDate: JsonField<String> = JsonMissing.of(),
            @JsonProperty("weeksBack") @ExcludeMissing weeksBack: JsonField<Int> = JsonMissing.of(),
        ) : this(
            campaignUuids,
            date,
            endDate,
            linkedinAccounts,
            startDate,
            weeksBack,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignUuids(): Optional<List<String>> = campaignUuids.getOptional("campaignUuids")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun date(): Optional<String> = date.getOptional("date")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun endDate(): Optional<String> = endDate.getOptional("endDate")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun linkedinAccounts(): Optional<List<String>> =
            linkedinAccounts.getOptional("linkedinAccounts")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun startDate(): Optional<String> = startDate.getOptional("startDate")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun weeksBack(): Optional<Int> = weeksBack.getOptional("weeksBack")

        /**
         * Returns the raw JSON value of [campaignUuids].
         *
         * Unlike [campaignUuids], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignUuids")
        @ExcludeMissing
        fun _campaignUuids(): JsonField<List<String>> = campaignUuids

        /**
         * Returns the raw JSON value of [date].
         *
         * Unlike [date], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("date") @ExcludeMissing fun _date(): JsonField<String> = date

        /**
         * Returns the raw JSON value of [endDate].
         *
         * Unlike [endDate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("endDate") @ExcludeMissing fun _endDate(): JsonField<String> = endDate

        /**
         * Returns the raw JSON value of [linkedinAccounts].
         *
         * Unlike [linkedinAccounts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("linkedinAccounts")
        @ExcludeMissing
        fun _linkedinAccounts(): JsonField<List<String>> = linkedinAccounts

        /**
         * Returns the raw JSON value of [startDate].
         *
         * Unlike [startDate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("startDate") @ExcludeMissing fun _startDate(): JsonField<String> = startDate

        /**
         * Returns the raw JSON value of [weeksBack].
         *
         * Unlike [weeksBack], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("weeksBack") @ExcludeMissing fun _weeksBack(): JsonField<Int> = weeksBack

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

            private var campaignUuids: JsonField<MutableList<String>>? = null
            private var date: JsonField<String> = JsonMissing.of()
            private var endDate: JsonField<String> = JsonMissing.of()
            private var linkedinAccounts: JsonField<MutableList<String>>? = null
            private var startDate: JsonField<String> = JsonMissing.of()
            private var weeksBack: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                campaignUuids = body.campaignUuids.map { it.toMutableList() }
                date = body.date
                endDate = body.endDate
                linkedinAccounts = body.linkedinAccounts.map { it.toMutableList() }
                startDate = body.startDate
                weeksBack = body.weeksBack
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun campaignUuids(campaignUuids: List<String>) =
                campaignUuids(JsonField.of(campaignUuids))

            /**
             * Sets [Builder.campaignUuids] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignUuids] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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

            fun date(date: String) = date(JsonField.of(date))

            /**
             * Sets [Builder.date] to an arbitrary JSON value.
             *
             * You should usually call [Builder.date] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun date(date: JsonField<String>) = apply { this.date = date }

            fun endDate(endDate: String) = endDate(JsonField.of(endDate))

            /**
             * Sets [Builder.endDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endDate] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endDate(endDate: JsonField<String>) = apply { this.endDate = endDate }

            fun linkedinAccounts(linkedinAccounts: List<String>) =
                linkedinAccounts(JsonField.of(linkedinAccounts))

            /**
             * Sets [Builder.linkedinAccounts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.linkedinAccounts] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun linkedinAccounts(linkedinAccounts: JsonField<List<String>>) = apply {
                this.linkedinAccounts = linkedinAccounts.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [linkedinAccounts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLinkedinAccount(linkedinAccount: String) = apply {
                linkedinAccounts =
                    (linkedinAccounts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("linkedinAccounts", it).add(linkedinAccount)
                    }
            }

            fun startDate(startDate: String) = startDate(JsonField.of(startDate))

            /**
             * Sets [Builder.startDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startDate] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startDate(startDate: JsonField<String>) = apply { this.startDate = startDate }

            fun weeksBack(weeksBack: Int) = weeksBack(JsonField.of(weeksBack))

            /**
             * Sets [Builder.weeksBack] to an arbitrary JSON value.
             *
             * You should usually call [Builder.weeksBack] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun weeksBack(weeksBack: JsonField<Int>) = apply { this.weeksBack = weeksBack }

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
                    (campaignUuids ?: JsonMissing.of()).map { it.toImmutable() },
                    date,
                    endDate,
                    (linkedinAccounts ?: JsonMissing.of()).map { it.toImmutable() },
                    startDate,
                    weeksBack,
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

            campaignUuids()
            date()
            endDate()
            linkedinAccounts()
            startDate()
            weeksBack()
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
            (campaignUuids.asKnown().getOrNull()?.size ?: 0) +
                (if (date.asKnown().isPresent) 1 else 0) +
                (if (endDate.asKnown().isPresent) 1 else 0) +
                (linkedinAccounts.asKnown().getOrNull()?.size ?: 0) +
                (if (startDate.asKnown().isPresent) 1 else 0) +
                (if (weeksBack.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                campaignUuids == other.campaignUuids &&
                date == other.date &&
                endDate == other.endDate &&
                linkedinAccounts == other.linkedinAccounts &&
                startDate == other.startDate &&
                weeksBack == other.weeksBack &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                campaignUuids,
                date,
                endDate,
                linkedinAccounts,
                startDate,
                weeksBack,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{campaignUuids=$campaignUuids, date=$date, endDate=$endDate, linkedinAccounts=$linkedinAccounts, startDate=$startDate, weeksBack=$weeksBack, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignGetStatsParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(linkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CampaignGetStatsParams{linkedinAccountUuid=$linkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
