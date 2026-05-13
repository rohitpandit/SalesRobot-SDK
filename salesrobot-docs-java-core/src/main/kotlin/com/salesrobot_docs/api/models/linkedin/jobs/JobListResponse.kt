// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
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

class JobListResponse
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

        /** Returns a mutable builder for constructing an instance of [JobListResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [JobListResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(jobListResponse: JobListResponse) = apply {
            data = jobListResponse.data
            message = jobListResponse.message
            success = jobListResponse.success
            additionalProperties = jobListResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [JobListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): JobListResponse =
            JobListResponse(data, message, success, additionalProperties.toMutableMap())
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
    fun validate(): JobListResponse = apply {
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
        private val cursor: JsonField<String>,
        private val items: JsonField<List<Item>>,
        private val paging: JsonField<Paging>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("cursor") @ExcludeMissing cursor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("items") @ExcludeMissing items: JsonField<List<Item>> = JsonMissing.of(),
            @JsonProperty("paging") @ExcludeMissing paging: JsonField<Paging> = JsonMissing.of(),
        ) : this(cursor, items, paging, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun cursor(): Optional<String> = cursor.getOptional("cursor")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun items(): Optional<List<Item>> = items.getOptional("items")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun paging(): Optional<Paging> = paging.getOptional("paging")

        /**
         * Returns the raw JSON value of [cursor].
         *
         * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cursor") @ExcludeMissing fun _cursor(): JsonField<String> = cursor

        /**
         * Returns the raw JSON value of [items].
         *
         * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<Item>> = items

        /**
         * Returns the raw JSON value of [paging].
         *
         * Unlike [paging], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("paging") @ExcludeMissing fun _paging(): JsonField<Paging> = paging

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

            private var cursor: JsonField<String> = JsonMissing.of()
            private var items: JsonField<MutableList<Item>>? = null
            private var paging: JsonField<Paging> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                cursor = data.cursor
                items = data.items.map { it.toMutableList() }
                paging = data.paging
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun cursor(cursor: String) = cursor(JsonField.of(cursor))

            /**
             * Sets [Builder.cursor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cursor] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cursor(cursor: JsonField<String>) = apply { this.cursor = cursor }

            fun items(items: List<Item>) = items(JsonField.of(items))

            /**
             * Sets [Builder.items] to an arbitrary JSON value.
             *
             * You should usually call [Builder.items] with a well-typed `List<Item>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun items(items: JsonField<List<Item>>) = apply {
                this.items = items.map { it.toMutableList() }
            }

            /**
             * Adds a single [Item] to [items].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addItem(item: Item) = apply {
                items =
                    (items ?: JsonField.of(mutableListOf())).also {
                        checkKnown("items", it).add(item)
                    }
            }

            fun paging(paging: Paging) = paging(JsonField.of(paging))

            /**
             * Sets [Builder.paging] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paging] with a well-typed [Paging] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun paging(paging: JsonField<Paging>) = apply { this.paging = paging }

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
                    cursor,
                    (items ?: JsonMissing.of()).map { it.toImmutable() },
                    paging,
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

            cursor()
            items().ifPresent { it.forEach { it.validate() } }
            paging().ifPresent { it.validate() }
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
            (if (cursor.asKnown().isPresent) 1 else 0) +
                (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (paging.asKnown().getOrNull()?.validity() ?: 0)

        class Item
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val applicantsCounter: JsonField<Int>,
            private val applyUrl: JsonField<String>,
            private val closedAt: JsonField<Long>,
            private val company: JsonField<String>,
            private val companyId: JsonField<String>,
            private val cost: JsonField<Double>,
            private val createdAt: JsonField<Long>,
            private val description: JsonField<String>,
            private val functions: JsonField<List<String>>,
            private val hiringTeam: JsonField<List<HiringTeam>>,
            private val industries: JsonField<List<String>>,
            private val location: JsonField<String>,
            private val publishedAt: JsonField<Long>,
            private val salary: JsonField<String>,
            private val screeningQuestions: JsonField<List<ScreeningQuestion>>,
            private val seniority: JsonField<String>,
            private val skills: JsonField<List<String>>,
            private val state: JsonField<String>,
            private val title: JsonField<String>,
            private val viewsCounter: JsonField<Int>,
            private val workplace: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("applicantsCounter")
                @ExcludeMissing
                applicantsCounter: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("applyUrl")
                @ExcludeMissing
                applyUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("closedAt")
                @ExcludeMissing
                closedAt: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("company")
                @ExcludeMissing
                company: JsonField<String> = JsonMissing.of(),
                @JsonProperty("companyId")
                @ExcludeMissing
                companyId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("cost") @ExcludeMissing cost: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("createdAt")
                @ExcludeMissing
                createdAt: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("functions")
                @ExcludeMissing
                functions: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("hiringTeam")
                @ExcludeMissing
                hiringTeam: JsonField<List<HiringTeam>> = JsonMissing.of(),
                @JsonProperty("industries")
                @ExcludeMissing
                industries: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("location")
                @ExcludeMissing
                location: JsonField<String> = JsonMissing.of(),
                @JsonProperty("publishedAt")
                @ExcludeMissing
                publishedAt: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("salary")
                @ExcludeMissing
                salary: JsonField<String> = JsonMissing.of(),
                @JsonProperty("screeningQuestions")
                @ExcludeMissing
                screeningQuestions: JsonField<List<ScreeningQuestion>> = JsonMissing.of(),
                @JsonProperty("seniority")
                @ExcludeMissing
                seniority: JsonField<String> = JsonMissing.of(),
                @JsonProperty("skills")
                @ExcludeMissing
                skills: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("state") @ExcludeMissing state: JsonField<String> = JsonMissing.of(),
                @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
                @JsonProperty("viewsCounter")
                @ExcludeMissing
                viewsCounter: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("workplace")
                @ExcludeMissing
                workplace: JsonField<String> = JsonMissing.of(),
            ) : this(
                id,
                applicantsCounter,
                applyUrl,
                closedAt,
                company,
                companyId,
                cost,
                createdAt,
                description,
                functions,
                hiringTeam,
                industries,
                location,
                publishedAt,
                salary,
                screeningQuestions,
                seniority,
                skills,
                state,
                title,
                viewsCounter,
                workplace,
                mutableMapOf(),
            )

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun applicantsCounter(): Optional<Int> =
                applicantsCounter.getOptional("applicantsCounter")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun applyUrl(): Optional<String> = applyUrl.getOptional("applyUrl")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun closedAt(): Optional<Long> = closedAt.getOptional("closedAt")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun company(): Optional<String> = company.getOptional("company")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun companyId(): Optional<String> = companyId.getOptional("companyId")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cost(): Optional<Double> = cost.getOptional("cost")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun createdAt(): Optional<Long> = createdAt.getOptional("createdAt")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun description(): Optional<String> = description.getOptional("description")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun functions(): Optional<List<String>> = functions.getOptional("functions")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun hiringTeam(): Optional<List<HiringTeam>> = hiringTeam.getOptional("hiringTeam")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun industries(): Optional<List<String>> = industries.getOptional("industries")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun location(): Optional<String> = location.getOptional("location")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun publishedAt(): Optional<Long> = publishedAt.getOptional("publishedAt")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun salary(): Optional<String> = salary.getOptional("salary")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun screeningQuestions(): Optional<List<ScreeningQuestion>> =
                screeningQuestions.getOptional("screeningQuestions")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun seniority(): Optional<String> = seniority.getOptional("seniority")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun skills(): Optional<List<String>> = skills.getOptional("skills")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun state(): Optional<String> = state.getOptional("state")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun title(): Optional<String> = title.getOptional("title")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun viewsCounter(): Optional<Int> = viewsCounter.getOptional("viewsCounter")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun workplace(): Optional<String> = workplace.getOptional("workplace")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [applicantsCounter].
             *
             * Unlike [applicantsCounter], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("applicantsCounter")
            @ExcludeMissing
            fun _applicantsCounter(): JsonField<Int> = applicantsCounter

            /**
             * Returns the raw JSON value of [applyUrl].
             *
             * Unlike [applyUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("applyUrl") @ExcludeMissing fun _applyUrl(): JsonField<String> = applyUrl

            /**
             * Returns the raw JSON value of [closedAt].
             *
             * Unlike [closedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("closedAt") @ExcludeMissing fun _closedAt(): JsonField<Long> = closedAt

            /**
             * Returns the raw JSON value of [company].
             *
             * Unlike [company], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("company") @ExcludeMissing fun _company(): JsonField<String> = company

            /**
             * Returns the raw JSON value of [companyId].
             *
             * Unlike [companyId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("companyId")
            @ExcludeMissing
            fun _companyId(): JsonField<String> = companyId

            /**
             * Returns the raw JSON value of [cost].
             *
             * Unlike [cost], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("cost") @ExcludeMissing fun _cost(): JsonField<Double> = cost

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("createdAt") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [functions].
             *
             * Unlike [functions], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("functions")
            @ExcludeMissing
            fun _functions(): JsonField<List<String>> = functions

            /**
             * Returns the raw JSON value of [hiringTeam].
             *
             * Unlike [hiringTeam], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("hiringTeam")
            @ExcludeMissing
            fun _hiringTeam(): JsonField<List<HiringTeam>> = hiringTeam

            /**
             * Returns the raw JSON value of [industries].
             *
             * Unlike [industries], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("industries")
            @ExcludeMissing
            fun _industries(): JsonField<List<String>> = industries

            /**
             * Returns the raw JSON value of [location].
             *
             * Unlike [location], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("location") @ExcludeMissing fun _location(): JsonField<String> = location

            /**
             * Returns the raw JSON value of [publishedAt].
             *
             * Unlike [publishedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("publishedAt")
            @ExcludeMissing
            fun _publishedAt(): JsonField<Long> = publishedAt

            /**
             * Returns the raw JSON value of [salary].
             *
             * Unlike [salary], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("salary") @ExcludeMissing fun _salary(): JsonField<String> = salary

            /**
             * Returns the raw JSON value of [screeningQuestions].
             *
             * Unlike [screeningQuestions], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("screeningQuestions")
            @ExcludeMissing
            fun _screeningQuestions(): JsonField<List<ScreeningQuestion>> = screeningQuestions

            /**
             * Returns the raw JSON value of [seniority].
             *
             * Unlike [seniority], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("seniority")
            @ExcludeMissing
            fun _seniority(): JsonField<String> = seniority

            /**
             * Returns the raw JSON value of [skills].
             *
             * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("skills") @ExcludeMissing fun _skills(): JsonField<List<String>> = skills

            /**
             * Returns the raw JSON value of [state].
             *
             * Unlike [state], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("state") @ExcludeMissing fun _state(): JsonField<String> = state

            /**
             * Returns the raw JSON value of [title].
             *
             * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

            /**
             * Returns the raw JSON value of [viewsCounter].
             *
             * Unlike [viewsCounter], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("viewsCounter")
            @ExcludeMissing
            fun _viewsCounter(): JsonField<Int> = viewsCounter

            /**
             * Returns the raw JSON value of [workplace].
             *
             * Unlike [workplace], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("workplace")
            @ExcludeMissing
            fun _workplace(): JsonField<String> = workplace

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

                /** Returns a mutable builder for constructing an instance of [Item]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Item]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var applicantsCounter: JsonField<Int> = JsonMissing.of()
                private var applyUrl: JsonField<String> = JsonMissing.of()
                private var closedAt: JsonField<Long> = JsonMissing.of()
                private var company: JsonField<String> = JsonMissing.of()
                private var companyId: JsonField<String> = JsonMissing.of()
                private var cost: JsonField<Double> = JsonMissing.of()
                private var createdAt: JsonField<Long> = JsonMissing.of()
                private var description: JsonField<String> = JsonMissing.of()
                private var functions: JsonField<MutableList<String>>? = null
                private var hiringTeam: JsonField<MutableList<HiringTeam>>? = null
                private var industries: JsonField<MutableList<String>>? = null
                private var location: JsonField<String> = JsonMissing.of()
                private var publishedAt: JsonField<Long> = JsonMissing.of()
                private var salary: JsonField<String> = JsonMissing.of()
                private var screeningQuestions: JsonField<MutableList<ScreeningQuestion>>? = null
                private var seniority: JsonField<String> = JsonMissing.of()
                private var skills: JsonField<MutableList<String>>? = null
                private var state: JsonField<String> = JsonMissing.of()
                private var title: JsonField<String> = JsonMissing.of()
                private var viewsCounter: JsonField<Int> = JsonMissing.of()
                private var workplace: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(item: Item) = apply {
                    id = item.id
                    applicantsCounter = item.applicantsCounter
                    applyUrl = item.applyUrl
                    closedAt = item.closedAt
                    company = item.company
                    companyId = item.companyId
                    cost = item.cost
                    createdAt = item.createdAt
                    description = item.description
                    functions = item.functions.map { it.toMutableList() }
                    hiringTeam = item.hiringTeam.map { it.toMutableList() }
                    industries = item.industries.map { it.toMutableList() }
                    location = item.location
                    publishedAt = item.publishedAt
                    salary = item.salary
                    screeningQuestions = item.screeningQuestions.map { it.toMutableList() }
                    seniority = item.seniority
                    skills = item.skills.map { it.toMutableList() }
                    state = item.state
                    title = item.title
                    viewsCounter = item.viewsCounter
                    workplace = item.workplace
                    additionalProperties = item.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun applicantsCounter(applicantsCounter: Int) =
                    applicantsCounter(JsonField.of(applicantsCounter))

                /**
                 * Sets [Builder.applicantsCounter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.applicantsCounter] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun applicantsCounter(applicantsCounter: JsonField<Int>) = apply {
                    this.applicantsCounter = applicantsCounter
                }

                fun applyUrl(applyUrl: String) = applyUrl(JsonField.of(applyUrl))

                /**
                 * Sets [Builder.applyUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.applyUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun applyUrl(applyUrl: JsonField<String>) = apply { this.applyUrl = applyUrl }

                fun closedAt(closedAt: Long) = closedAt(JsonField.of(closedAt))

                /**
                 * Sets [Builder.closedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.closedAt] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun closedAt(closedAt: JsonField<Long>) = apply { this.closedAt = closedAt }

                fun company(company: String) = company(JsonField.of(company))

                /**
                 * Sets [Builder.company] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.company] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun company(company: JsonField<String>) = apply { this.company = company }

                fun companyId(companyId: String) = companyId(JsonField.of(companyId))

                /**
                 * Sets [Builder.companyId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.companyId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun companyId(companyId: JsonField<String>) = apply { this.companyId = companyId }

                fun cost(cost: Double) = cost(JsonField.of(cost))

                /**
                 * Sets [Builder.cost] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cost] with a well-typed [Double] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun cost(cost: JsonField<Double>) = apply { this.cost = cost }

                fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

                fun description(description: String) = description(JsonField.of(description))

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                fun functions(functions: List<String>) = functions(JsonField.of(functions))

                /**
                 * Sets [Builder.functions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.functions] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun functions(functions: JsonField<List<String>>) = apply {
                    this.functions = functions.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [functions].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addFunction(function: String) = apply {
                    functions =
                        (functions ?: JsonField.of(mutableListOf())).also {
                            checkKnown("functions", it).add(function)
                        }
                }

                fun hiringTeam(hiringTeam: List<HiringTeam>) = hiringTeam(JsonField.of(hiringTeam))

                /**
                 * Sets [Builder.hiringTeam] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.hiringTeam] with a well-typed `List<HiringTeam>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun hiringTeam(hiringTeam: JsonField<List<HiringTeam>>) = apply {
                    this.hiringTeam = hiringTeam.map { it.toMutableList() }
                }

                /**
                 * Adds a single [HiringTeam] to [Builder.hiringTeam].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addHiringTeam(hiringTeam: HiringTeam) = apply {
                    this.hiringTeam =
                        (this.hiringTeam ?: JsonField.of(mutableListOf())).also {
                            checkKnown("hiringTeam", it).add(hiringTeam)
                        }
                }

                fun industries(industries: List<String>) = industries(JsonField.of(industries))

                /**
                 * Sets [Builder.industries] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.industries] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun industries(industries: JsonField<List<String>>) = apply {
                    this.industries = industries.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [industries].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addIndustry(industry: String) = apply {
                    industries =
                        (industries ?: JsonField.of(mutableListOf())).also {
                            checkKnown("industries", it).add(industry)
                        }
                }

                fun location(location: String) = location(JsonField.of(location))

                /**
                 * Sets [Builder.location] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.location] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun location(location: JsonField<String>) = apply { this.location = location }

                fun publishedAt(publishedAt: Long) = publishedAt(JsonField.of(publishedAt))

                /**
                 * Sets [Builder.publishedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.publishedAt] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun publishedAt(publishedAt: JsonField<Long>) = apply {
                    this.publishedAt = publishedAt
                }

                fun salary(salary: String) = salary(JsonField.of(salary))

                /**
                 * Sets [Builder.salary] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.salary] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun salary(salary: JsonField<String>) = apply { this.salary = salary }

                fun screeningQuestions(screeningQuestions: List<ScreeningQuestion>) =
                    screeningQuestions(JsonField.of(screeningQuestions))

                /**
                 * Sets [Builder.screeningQuestions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.screeningQuestions] with a well-typed
                 * `List<ScreeningQuestion>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun screeningQuestions(screeningQuestions: JsonField<List<ScreeningQuestion>>) =
                    apply {
                        this.screeningQuestions = screeningQuestions.map { it.toMutableList() }
                    }

                /**
                 * Adds a single [ScreeningQuestion] to [screeningQuestions].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addScreeningQuestion(screeningQuestion: ScreeningQuestion) = apply {
                    screeningQuestions =
                        (screeningQuestions ?: JsonField.of(mutableListOf())).also {
                            checkKnown("screeningQuestions", it).add(screeningQuestion)
                        }
                }

                fun seniority(seniority: String) = seniority(JsonField.of(seniority))

                /**
                 * Sets [Builder.seniority] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.seniority] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun seniority(seniority: JsonField<String>) = apply { this.seniority = seniority }

                fun skills(skills: List<String>) = skills(JsonField.of(skills))

                /**
                 * Sets [Builder.skills] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.skills] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun skills(skills: JsonField<List<String>>) = apply {
                    this.skills = skills.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [skills].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSkill(skill: String) = apply {
                    skills =
                        (skills ?: JsonField.of(mutableListOf())).also {
                            checkKnown("skills", it).add(skill)
                        }
                }

                fun state(state: String) = state(JsonField.of(state))

                /**
                 * Sets [Builder.state] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.state] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun state(state: JsonField<String>) = apply { this.state = state }

                fun title(title: String) = title(JsonField.of(title))

                /**
                 * Sets [Builder.title] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.title] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun title(title: JsonField<String>) = apply { this.title = title }

                fun viewsCounter(viewsCounter: Int) = viewsCounter(JsonField.of(viewsCounter))

                /**
                 * Sets [Builder.viewsCounter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.viewsCounter] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun viewsCounter(viewsCounter: JsonField<Int>) = apply {
                    this.viewsCounter = viewsCounter
                }

                fun workplace(workplace: String) = workplace(JsonField.of(workplace))

                /**
                 * Sets [Builder.workplace] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.workplace] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun workplace(workplace: JsonField<String>) = apply { this.workplace = workplace }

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
                 * Returns an immutable instance of [Item].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Item =
                    Item(
                        id,
                        applicantsCounter,
                        applyUrl,
                        closedAt,
                        company,
                        companyId,
                        cost,
                        createdAt,
                        description,
                        (functions ?: JsonMissing.of()).map { it.toImmutable() },
                        (hiringTeam ?: JsonMissing.of()).map { it.toImmutable() },
                        (industries ?: JsonMissing.of()).map { it.toImmutable() },
                        location,
                        publishedAt,
                        salary,
                        (screeningQuestions ?: JsonMissing.of()).map { it.toImmutable() },
                        seniority,
                        (skills ?: JsonMissing.of()).map { it.toImmutable() },
                        state,
                        title,
                        viewsCounter,
                        workplace,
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
            fun validate(): Item = apply {
                if (validated) {
                    return@apply
                }

                id()
                applicantsCounter()
                applyUrl()
                closedAt()
                company()
                companyId()
                cost()
                createdAt()
                description()
                functions()
                hiringTeam().ifPresent { it.forEach { it.validate() } }
                industries()
                location()
                publishedAt()
                salary()
                screeningQuestions().ifPresent { it.forEach { it.validate() } }
                seniority()
                skills()
                state()
                title()
                viewsCounter()
                workplace()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (applicantsCounter.asKnown().isPresent) 1 else 0) +
                    (if (applyUrl.asKnown().isPresent) 1 else 0) +
                    (if (closedAt.asKnown().isPresent) 1 else 0) +
                    (if (company.asKnown().isPresent) 1 else 0) +
                    (if (companyId.asKnown().isPresent) 1 else 0) +
                    (if (cost.asKnown().isPresent) 1 else 0) +
                    (if (createdAt.asKnown().isPresent) 1 else 0) +
                    (if (description.asKnown().isPresent) 1 else 0) +
                    (functions.asKnown().getOrNull()?.size ?: 0) +
                    (hiringTeam.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (industries.asKnown().getOrNull()?.size ?: 0) +
                    (if (location.asKnown().isPresent) 1 else 0) +
                    (if (publishedAt.asKnown().isPresent) 1 else 0) +
                    (if (salary.asKnown().isPresent) 1 else 0) +
                    (screeningQuestions.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                        ?: 0) +
                    (if (seniority.asKnown().isPresent) 1 else 0) +
                    (skills.asKnown().getOrNull()?.size ?: 0) +
                    (if (state.asKnown().isPresent) 1 else 0) +
                    (if (title.asKnown().isPresent) 1 else 0) +
                    (if (viewsCounter.asKnown().isPresent) 1 else 0) +
                    (if (workplace.asKnown().isPresent) 1 else 0)

            class HiringTeam
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [HiringTeam]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [HiringTeam]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(hiringTeam: HiringTeam) = apply {
                        additionalProperties = hiringTeam.additionalProperties.toMutableMap()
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
                     * Returns an immutable instance of [HiringTeam].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): HiringTeam = HiringTeam(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SalesrobotDocsInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): HiringTeam = apply {
                    if (validated) {
                        return@apply
                    }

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
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is HiringTeam && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "HiringTeam{additionalProperties=$additionalProperties}"
            }

            class ScreeningQuestion
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [ScreeningQuestion].
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ScreeningQuestion]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(screeningQuestion: ScreeningQuestion) = apply {
                        additionalProperties = screeningQuestion.additionalProperties.toMutableMap()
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
                     * Returns an immutable instance of [ScreeningQuestion].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): ScreeningQuestion =
                        ScreeningQuestion(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SalesrobotDocsInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): ScreeningQuestion = apply {
                    if (validated) {
                        return@apply
                    }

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
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ScreeningQuestion &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ScreeningQuestion{additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Item &&
                    id == other.id &&
                    applicantsCounter == other.applicantsCounter &&
                    applyUrl == other.applyUrl &&
                    closedAt == other.closedAt &&
                    company == other.company &&
                    companyId == other.companyId &&
                    cost == other.cost &&
                    createdAt == other.createdAt &&
                    description == other.description &&
                    functions == other.functions &&
                    hiringTeam == other.hiringTeam &&
                    industries == other.industries &&
                    location == other.location &&
                    publishedAt == other.publishedAt &&
                    salary == other.salary &&
                    screeningQuestions == other.screeningQuestions &&
                    seniority == other.seniority &&
                    skills == other.skills &&
                    state == other.state &&
                    title == other.title &&
                    viewsCounter == other.viewsCounter &&
                    workplace == other.workplace &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    applicantsCounter,
                    applyUrl,
                    closedAt,
                    company,
                    companyId,
                    cost,
                    createdAt,
                    description,
                    functions,
                    hiringTeam,
                    industries,
                    location,
                    publishedAt,
                    salary,
                    screeningQuestions,
                    seniority,
                    skills,
                    state,
                    title,
                    viewsCounter,
                    workplace,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Item{id=$id, applicantsCounter=$applicantsCounter, applyUrl=$applyUrl, closedAt=$closedAt, company=$company, companyId=$companyId, cost=$cost, createdAt=$createdAt, description=$description, functions=$functions, hiringTeam=$hiringTeam, industries=$industries, location=$location, publishedAt=$publishedAt, salary=$salary, screeningQuestions=$screeningQuestions, seniority=$seniority, skills=$skills, state=$state, title=$title, viewsCounter=$viewsCounter, workplace=$workplace, additionalProperties=$additionalProperties}"
        }

        class Paging
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val pageCount: JsonField<Int>,
            private val totalCount: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("pageCount")
                @ExcludeMissing
                pageCount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("totalCount")
                @ExcludeMissing
                totalCount: JsonField<Int> = JsonMissing.of(),
            ) : this(pageCount, totalCount, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pageCount(): Optional<Int> = pageCount.getOptional("pageCount")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun totalCount(): Optional<Int> = totalCount.getOptional("totalCount")

            /**
             * Returns the raw JSON value of [pageCount].
             *
             * Unlike [pageCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("pageCount") @ExcludeMissing fun _pageCount(): JsonField<Int> = pageCount

            /**
             * Returns the raw JSON value of [totalCount].
             *
             * Unlike [totalCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("totalCount")
            @ExcludeMissing
            fun _totalCount(): JsonField<Int> = totalCount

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

                /** Returns a mutable builder for constructing an instance of [Paging]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Paging]. */
            class Builder internal constructor() {

                private var pageCount: JsonField<Int> = JsonMissing.of()
                private var totalCount: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(paging: Paging) = apply {
                    pageCount = paging.pageCount
                    totalCount = paging.totalCount
                    additionalProperties = paging.additionalProperties.toMutableMap()
                }

                fun pageCount(pageCount: Int) = pageCount(JsonField.of(pageCount))

                /**
                 * Sets [Builder.pageCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pageCount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pageCount(pageCount: JsonField<Int>) = apply { this.pageCount = pageCount }

                fun totalCount(totalCount: Int) = totalCount(JsonField.of(totalCount))

                /**
                 * Sets [Builder.totalCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.totalCount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun totalCount(totalCount: JsonField<Int>) = apply { this.totalCount = totalCount }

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
                 * Returns an immutable instance of [Paging].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Paging =
                    Paging(pageCount, totalCount, additionalProperties.toMutableMap())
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
            fun validate(): Paging = apply {
                if (validated) {
                    return@apply
                }

                pageCount()
                totalCount()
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
                (if (pageCount.asKnown().isPresent) 1 else 0) +
                    (if (totalCount.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Paging &&
                    pageCount == other.pageCount &&
                    totalCount == other.totalCount &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(pageCount, totalCount, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Paging{pageCount=$pageCount, totalCount=$totalCount, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                cursor == other.cursor &&
                items == other.items &&
                paging == other.paging &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(cursor, items, paging, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{cursor=$cursor, items=$items, paging=$paging, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is JobListResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "JobListResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
