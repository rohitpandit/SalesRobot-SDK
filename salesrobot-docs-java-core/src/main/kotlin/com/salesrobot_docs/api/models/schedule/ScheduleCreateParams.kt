// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.schedule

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Schedule Setting */
class ScheduleCreateParams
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
    fun dayOfWeeks(): Optional<List<DayOfWeek>> = body.dayOfWeeks()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun endTime(): Optional<String> = body.endTime()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxProspectsToReach(): Optional<Int> = body.maxProspectsToReach()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun safeModeEnabled(): Optional<Boolean> = body.safeModeEnabled()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun shouldSkipOneDayInWeek(): Optional<Boolean> = body.shouldSkipOneDayInWeek()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun skipDates(): Optional<List<OffsetDateTime>> = body.skipDates()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun startTime(): Optional<String> = body.startTime()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun timeDelayInBetween(): Optional<String> = body.timeDelayInBetween()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun timeZoneString(): Optional<String> = body.timeZoneString()

    /**
     * Returns the raw JSON value of [dayOfWeeks].
     *
     * Unlike [dayOfWeeks], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _dayOfWeeks(): JsonField<List<DayOfWeek>> = body._dayOfWeeks()

    /**
     * Returns the raw JSON value of [endTime].
     *
     * Unlike [endTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _endTime(): JsonField<String> = body._endTime()

    /**
     * Returns the raw JSON value of [maxProspectsToReach].
     *
     * Unlike [maxProspectsToReach], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _maxProspectsToReach(): JsonField<Int> = body._maxProspectsToReach()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [safeModeEnabled].
     *
     * Unlike [safeModeEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _safeModeEnabled(): JsonField<Boolean> = body._safeModeEnabled()

    /**
     * Returns the raw JSON value of [shouldSkipOneDayInWeek].
     *
     * Unlike [shouldSkipOneDayInWeek], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _shouldSkipOneDayInWeek(): JsonField<Boolean> = body._shouldSkipOneDayInWeek()

    /**
     * Returns the raw JSON value of [skipDates].
     *
     * Unlike [skipDates], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _skipDates(): JsonField<List<OffsetDateTime>> = body._skipDates()

    /**
     * Returns the raw JSON value of [startTime].
     *
     * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _startTime(): JsonField<String> = body._startTime()

    /**
     * Returns the raw JSON value of [timeDelayInBetween].
     *
     * Unlike [timeDelayInBetween], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _timeDelayInBetween(): JsonField<String> = body._timeDelayInBetween()

    /**
     * Returns the raw JSON value of [timeZoneString].
     *
     * Unlike [timeZoneString], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _timeZoneString(): JsonField<String> = body._timeZoneString()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ScheduleCreateParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ScheduleCreateParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(scheduleCreateParams: ScheduleCreateParams) = apply {
            linkedinAccountUuid = scheduleCreateParams.linkedinAccountUuid
            body = scheduleCreateParams.body.toBuilder()
            additionalHeaders = scheduleCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = scheduleCreateParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [dayOfWeeks]
         * - [endTime]
         * - [maxProspectsToReach]
         * - [name]
         * - [safeModeEnabled]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun dayOfWeeks(dayOfWeeks: List<DayOfWeek>) = apply { body.dayOfWeeks(dayOfWeeks) }

        /**
         * Sets [Builder.dayOfWeeks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dayOfWeeks] with a well-typed `List<DayOfWeek>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dayOfWeeks(dayOfWeeks: JsonField<List<DayOfWeek>>) = apply {
            body.dayOfWeeks(dayOfWeeks)
        }

        /**
         * Adds a single [DayOfWeek] to [dayOfWeeks].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDayOfWeek(dayOfWeek: DayOfWeek) = apply { body.addDayOfWeek(dayOfWeek) }

        fun endTime(endTime: String) = apply { body.endTime(endTime) }

        /**
         * Sets [Builder.endTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endTime] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun endTime(endTime: JsonField<String>) = apply { body.endTime(endTime) }

        fun maxProspectsToReach(maxProspectsToReach: Int) = apply {
            body.maxProspectsToReach(maxProspectsToReach)
        }

        /**
         * Sets [Builder.maxProspectsToReach] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxProspectsToReach] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxProspectsToReach(maxProspectsToReach: JsonField<Int>) = apply {
            body.maxProspectsToReach(maxProspectsToReach)
        }

        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        fun safeModeEnabled(safeModeEnabled: Boolean) = apply {
            body.safeModeEnabled(safeModeEnabled)
        }

        /**
         * Sets [Builder.safeModeEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.safeModeEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun safeModeEnabled(safeModeEnabled: JsonField<Boolean>) = apply {
            body.safeModeEnabled(safeModeEnabled)
        }

        fun shouldSkipOneDayInWeek(shouldSkipOneDayInWeek: Boolean) = apply {
            body.shouldSkipOneDayInWeek(shouldSkipOneDayInWeek)
        }

        /**
         * Sets [Builder.shouldSkipOneDayInWeek] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shouldSkipOneDayInWeek] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun shouldSkipOneDayInWeek(shouldSkipOneDayInWeek: JsonField<Boolean>) = apply {
            body.shouldSkipOneDayInWeek(shouldSkipOneDayInWeek)
        }

        fun skipDates(skipDates: List<OffsetDateTime>) = apply { body.skipDates(skipDates) }

        /**
         * Sets [Builder.skipDates] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skipDates] with a well-typed `List<OffsetDateTime>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun skipDates(skipDates: JsonField<List<OffsetDateTime>>) = apply {
            body.skipDates(skipDates)
        }

        /**
         * Adds a single [OffsetDateTime] to [skipDates].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSkipDate(skipDate: OffsetDateTime) = apply { body.addSkipDate(skipDate) }

        fun startTime(startTime: String) = apply { body.startTime(startTime) }

        /**
         * Sets [Builder.startTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startTime] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun startTime(startTime: JsonField<String>) = apply { body.startTime(startTime) }

        fun timeDelayInBetween(timeDelayInBetween: String) = apply {
            body.timeDelayInBetween(timeDelayInBetween)
        }

        /**
         * Sets [Builder.timeDelayInBetween] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeDelayInBetween] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun timeDelayInBetween(timeDelayInBetween: JsonField<String>) = apply {
            body.timeDelayInBetween(timeDelayInBetween)
        }

        fun timeZoneString(timeZoneString: String) = apply { body.timeZoneString(timeZoneString) }

        /**
         * Sets [Builder.timeZoneString] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeZoneString] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun timeZoneString(timeZoneString: JsonField<String>) = apply {
            body.timeZoneString(timeZoneString)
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
         * Returns an immutable instance of [ScheduleCreateParams].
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
        fun build(): ScheduleCreateParams =
            ScheduleCreateParams(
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
        private val dayOfWeeks: JsonField<List<DayOfWeek>>,
        private val endTime: JsonField<String>,
        private val maxProspectsToReach: JsonField<Int>,
        private val name: JsonField<String>,
        private val safeModeEnabled: JsonField<Boolean>,
        private val shouldSkipOneDayInWeek: JsonField<Boolean>,
        private val skipDates: JsonField<List<OffsetDateTime>>,
        private val startTime: JsonField<String>,
        private val timeDelayInBetween: JsonField<String>,
        private val timeZoneString: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("dayOfWeeks")
            @ExcludeMissing
            dayOfWeeks: JsonField<List<DayOfWeek>> = JsonMissing.of(),
            @JsonProperty("endTime") @ExcludeMissing endTime: JsonField<String> = JsonMissing.of(),
            @JsonProperty("maxProspectsToReach")
            @ExcludeMissing
            maxProspectsToReach: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("safeModeEnabled")
            @ExcludeMissing
            safeModeEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("shouldSkipOneDayInWeek")
            @ExcludeMissing
            shouldSkipOneDayInWeek: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("skipDates")
            @ExcludeMissing
            skipDates: JsonField<List<OffsetDateTime>> = JsonMissing.of(),
            @JsonProperty("startTime")
            @ExcludeMissing
            startTime: JsonField<String> = JsonMissing.of(),
            @JsonProperty("timeDelayInBetween")
            @ExcludeMissing
            timeDelayInBetween: JsonField<String> = JsonMissing.of(),
            @JsonProperty("timeZoneString")
            @ExcludeMissing
            timeZoneString: JsonField<String> = JsonMissing.of(),
        ) : this(
            dayOfWeeks,
            endTime,
            maxProspectsToReach,
            name,
            safeModeEnabled,
            shouldSkipOneDayInWeek,
            skipDates,
            startTime,
            timeDelayInBetween,
            timeZoneString,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun dayOfWeeks(): Optional<List<DayOfWeek>> = dayOfWeeks.getOptional("dayOfWeeks")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun endTime(): Optional<String> = endTime.getOptional("endTime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun maxProspectsToReach(): Optional<Int> =
            maxProspectsToReach.getOptional("maxProspectsToReach")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun safeModeEnabled(): Optional<Boolean> = safeModeEnabled.getOptional("safeModeEnabled")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun shouldSkipOneDayInWeek(): Optional<Boolean> =
            shouldSkipOneDayInWeek.getOptional("shouldSkipOneDayInWeek")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun skipDates(): Optional<List<OffsetDateTime>> = skipDates.getOptional("skipDates")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun startTime(): Optional<String> = startTime.getOptional("startTime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun timeDelayInBetween(): Optional<String> =
            timeDelayInBetween.getOptional("timeDelayInBetween")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun timeZoneString(): Optional<String> = timeZoneString.getOptional("timeZoneString")

        /**
         * Returns the raw JSON value of [dayOfWeeks].
         *
         * Unlike [dayOfWeeks], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("dayOfWeeks")
        @ExcludeMissing
        fun _dayOfWeeks(): JsonField<List<DayOfWeek>> = dayOfWeeks

        /**
         * Returns the raw JSON value of [endTime].
         *
         * Unlike [endTime], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("endTime") @ExcludeMissing fun _endTime(): JsonField<String> = endTime

        /**
         * Returns the raw JSON value of [maxProspectsToReach].
         *
         * Unlike [maxProspectsToReach], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("maxProspectsToReach")
        @ExcludeMissing
        fun _maxProspectsToReach(): JsonField<Int> = maxProspectsToReach

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [safeModeEnabled].
         *
         * Unlike [safeModeEnabled], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("safeModeEnabled")
        @ExcludeMissing
        fun _safeModeEnabled(): JsonField<Boolean> = safeModeEnabled

        /**
         * Returns the raw JSON value of [shouldSkipOneDayInWeek].
         *
         * Unlike [shouldSkipOneDayInWeek], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("shouldSkipOneDayInWeek")
        @ExcludeMissing
        fun _shouldSkipOneDayInWeek(): JsonField<Boolean> = shouldSkipOneDayInWeek

        /**
         * Returns the raw JSON value of [skipDates].
         *
         * Unlike [skipDates], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("skipDates")
        @ExcludeMissing
        fun _skipDates(): JsonField<List<OffsetDateTime>> = skipDates

        /**
         * Returns the raw JSON value of [startTime].
         *
         * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("startTime") @ExcludeMissing fun _startTime(): JsonField<String> = startTime

        /**
         * Returns the raw JSON value of [timeDelayInBetween].
         *
         * Unlike [timeDelayInBetween], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("timeDelayInBetween")
        @ExcludeMissing
        fun _timeDelayInBetween(): JsonField<String> = timeDelayInBetween

        /**
         * Returns the raw JSON value of [timeZoneString].
         *
         * Unlike [timeZoneString], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("timeZoneString")
        @ExcludeMissing
        fun _timeZoneString(): JsonField<String> = timeZoneString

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

            private var dayOfWeeks: JsonField<MutableList<DayOfWeek>>? = null
            private var endTime: JsonField<String> = JsonMissing.of()
            private var maxProspectsToReach: JsonField<Int> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var safeModeEnabled: JsonField<Boolean> = JsonMissing.of()
            private var shouldSkipOneDayInWeek: JsonField<Boolean> = JsonMissing.of()
            private var skipDates: JsonField<MutableList<OffsetDateTime>>? = null
            private var startTime: JsonField<String> = JsonMissing.of()
            private var timeDelayInBetween: JsonField<String> = JsonMissing.of()
            private var timeZoneString: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                dayOfWeeks = body.dayOfWeeks.map { it.toMutableList() }
                endTime = body.endTime
                maxProspectsToReach = body.maxProspectsToReach
                name = body.name
                safeModeEnabled = body.safeModeEnabled
                shouldSkipOneDayInWeek = body.shouldSkipOneDayInWeek
                skipDates = body.skipDates.map { it.toMutableList() }
                startTime = body.startTime
                timeDelayInBetween = body.timeDelayInBetween
                timeZoneString = body.timeZoneString
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun dayOfWeeks(dayOfWeeks: List<DayOfWeek>) = dayOfWeeks(JsonField.of(dayOfWeeks))

            /**
             * Sets [Builder.dayOfWeeks] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dayOfWeeks] with a well-typed `List<DayOfWeek>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dayOfWeeks(dayOfWeeks: JsonField<List<DayOfWeek>>) = apply {
                this.dayOfWeeks = dayOfWeeks.map { it.toMutableList() }
            }

            /**
             * Adds a single [DayOfWeek] to [dayOfWeeks].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDayOfWeek(dayOfWeek: DayOfWeek) = apply {
                dayOfWeeks =
                    (dayOfWeeks ?: JsonField.of(mutableListOf())).also {
                        checkKnown("dayOfWeeks", it).add(dayOfWeek)
                    }
            }

            fun endTime(endTime: String) = endTime(JsonField.of(endTime))

            /**
             * Sets [Builder.endTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endTime] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endTime(endTime: JsonField<String>) = apply { this.endTime = endTime }

            fun maxProspectsToReach(maxProspectsToReach: Int) =
                maxProspectsToReach(JsonField.of(maxProspectsToReach))

            /**
             * Sets [Builder.maxProspectsToReach] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxProspectsToReach] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxProspectsToReach(maxProspectsToReach: JsonField<Int>) = apply {
                this.maxProspectsToReach = maxProspectsToReach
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

            fun shouldSkipOneDayInWeek(shouldSkipOneDayInWeek: Boolean) =
                shouldSkipOneDayInWeek(JsonField.of(shouldSkipOneDayInWeek))

            /**
             * Sets [Builder.shouldSkipOneDayInWeek] to an arbitrary JSON value.
             *
             * You should usually call [Builder.shouldSkipOneDayInWeek] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun shouldSkipOneDayInWeek(shouldSkipOneDayInWeek: JsonField<Boolean>) = apply {
                this.shouldSkipOneDayInWeek = shouldSkipOneDayInWeek
            }

            fun skipDates(skipDates: List<OffsetDateTime>) = skipDates(JsonField.of(skipDates))

            /**
             * Sets [Builder.skipDates] to an arbitrary JSON value.
             *
             * You should usually call [Builder.skipDates] with a well-typed `List<OffsetDateTime>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun skipDates(skipDates: JsonField<List<OffsetDateTime>>) = apply {
                this.skipDates = skipDates.map { it.toMutableList() }
            }

            /**
             * Adds a single [OffsetDateTime] to [skipDates].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSkipDate(skipDate: OffsetDateTime) = apply {
                skipDates =
                    (skipDates ?: JsonField.of(mutableListOf())).also {
                        checkKnown("skipDates", it).add(skipDate)
                    }
            }

            fun startTime(startTime: String) = startTime(JsonField.of(startTime))

            /**
             * Sets [Builder.startTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startTime] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startTime(startTime: JsonField<String>) = apply { this.startTime = startTime }

            fun timeDelayInBetween(timeDelayInBetween: String) =
                timeDelayInBetween(JsonField.of(timeDelayInBetween))

            /**
             * Sets [Builder.timeDelayInBetween] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeDelayInBetween] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeDelayInBetween(timeDelayInBetween: JsonField<String>) = apply {
                this.timeDelayInBetween = timeDelayInBetween
            }

            fun timeZoneString(timeZoneString: String) =
                timeZoneString(JsonField.of(timeZoneString))

            /**
             * Sets [Builder.timeZoneString] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeZoneString] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeZoneString(timeZoneString: JsonField<String>) = apply {
                this.timeZoneString = timeZoneString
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
                    (dayOfWeeks ?: JsonMissing.of()).map { it.toImmutable() },
                    endTime,
                    maxProspectsToReach,
                    name,
                    safeModeEnabled,
                    shouldSkipOneDayInWeek,
                    (skipDates ?: JsonMissing.of()).map { it.toImmutable() },
                    startTime,
                    timeDelayInBetween,
                    timeZoneString,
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

            dayOfWeeks().ifPresent { it.forEach { it.validate() } }
            endTime()
            maxProspectsToReach()
            name()
            safeModeEnabled()
            shouldSkipOneDayInWeek()
            skipDates()
            startTime()
            timeDelayInBetween()
            timeZoneString()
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
            (dayOfWeeks.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (endTime.asKnown().isPresent) 1 else 0) +
                (if (maxProspectsToReach.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (safeModeEnabled.asKnown().isPresent) 1 else 0) +
                (if (shouldSkipOneDayInWeek.asKnown().isPresent) 1 else 0) +
                (skipDates.asKnown().getOrNull()?.size ?: 0) +
                (if (startTime.asKnown().isPresent) 1 else 0) +
                (if (timeDelayInBetween.asKnown().isPresent) 1 else 0) +
                (if (timeZoneString.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                dayOfWeeks == other.dayOfWeeks &&
                endTime == other.endTime &&
                maxProspectsToReach == other.maxProspectsToReach &&
                name == other.name &&
                safeModeEnabled == other.safeModeEnabled &&
                shouldSkipOneDayInWeek == other.shouldSkipOneDayInWeek &&
                skipDates == other.skipDates &&
                startTime == other.startTime &&
                timeDelayInBetween == other.timeDelayInBetween &&
                timeZoneString == other.timeZoneString &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                dayOfWeeks,
                endTime,
                maxProspectsToReach,
                name,
                safeModeEnabled,
                shouldSkipOneDayInWeek,
                skipDates,
                startTime,
                timeDelayInBetween,
                timeZoneString,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{dayOfWeeks=$dayOfWeeks, endTime=$endTime, maxProspectsToReach=$maxProspectsToReach, name=$name, safeModeEnabled=$safeModeEnabled, shouldSkipOneDayInWeek=$shouldSkipOneDayInWeek, skipDates=$skipDates, startTime=$startTime, timeDelayInBetween=$timeDelayInBetween, timeZoneString=$timeZoneString, additionalProperties=$additionalProperties}"
    }

    class DayOfWeek @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val MONDAY = of("MONDAY")

            @JvmField val TUESDAY = of("TUESDAY")

            @JvmField val WEDNESDAY = of("WEDNESDAY")

            @JvmField val THURSDAY = of("THURSDAY")

            @JvmField val FRIDAY = of("FRIDAY")

            @JvmField val SATURDAY = of("SATURDAY")

            @JvmField val SUNDAY = of("SUNDAY")

            @JvmStatic fun of(value: String) = DayOfWeek(JsonField.of(value))
        }

        /** An enum containing [DayOfWeek]'s known values. */
        enum class Known {
            MONDAY,
            TUESDAY,
            WEDNESDAY,
            THURSDAY,
            FRIDAY,
            SATURDAY,
            SUNDAY,
        }

        /**
         * An enum containing [DayOfWeek]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [DayOfWeek] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MONDAY,
            TUESDAY,
            WEDNESDAY,
            THURSDAY,
            FRIDAY,
            SATURDAY,
            SUNDAY,
            /**
             * An enum member indicating that [DayOfWeek] was instantiated with an unknown value.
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
                MONDAY -> Value.MONDAY
                TUESDAY -> Value.TUESDAY
                WEDNESDAY -> Value.WEDNESDAY
                THURSDAY -> Value.THURSDAY
                FRIDAY -> Value.FRIDAY
                SATURDAY -> Value.SATURDAY
                SUNDAY -> Value.SUNDAY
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
                MONDAY -> Known.MONDAY
                TUESDAY -> Known.TUESDAY
                WEDNESDAY -> Known.WEDNESDAY
                THURSDAY -> Known.THURSDAY
                FRIDAY -> Known.FRIDAY
                SATURDAY -> Known.SATURDAY
                SUNDAY -> Known.SUNDAY
                else -> throw SalesrobotDocsInvalidDataException("Unknown DayOfWeek: $value")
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
        fun validate(): DayOfWeek = apply {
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

            return other is DayOfWeek && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ScheduleCreateParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(linkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ScheduleCreateParams{linkedinAccountUuid=$linkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
