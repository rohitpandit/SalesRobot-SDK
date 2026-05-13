// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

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
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Edit Job */
class JobUpdateParams
private constructor(
    private val jobId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun jobId(): Optional<String> = Optional.ofNullable(jobId)

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun autoRejectionTemplate(): Optional<String> = body.autoRejectionTemplate()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyId(): Optional<String> = body.companyId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyText(): Optional<String> = body.companyText()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun employmentStatus(): Optional<EmploymentStatus> = body.employmentStatus()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun endDate(): Optional<OffsetDateTime> = body.endDate()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun jobTitleId(): Optional<String> = body.jobTitleId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinAccountUuid(): Optional<String> = body.linkedinAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun locationId(): Optional<String> = body.locationId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun recruiter(): Optional<RecruiterSettings> = body.recruiter()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun screeningQuestions(): Optional<List<ScreeningQuestion>> = body.screeningQuestions()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun title(): Optional<String> = body.title()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun workplace(): Optional<Workplace> = body.workplace()

    /**
     * Returns the raw JSON value of [autoRejectionTemplate].
     *
     * Unlike [autoRejectionTemplate], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _autoRejectionTemplate(): JsonField<String> = body._autoRejectionTemplate()

    /**
     * Returns the raw JSON value of [companyId].
     *
     * Unlike [companyId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _companyId(): JsonField<String> = body._companyId()

    /**
     * Returns the raw JSON value of [companyText].
     *
     * Unlike [companyText], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _companyText(): JsonField<String> = body._companyText()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [employmentStatus].
     *
     * Unlike [employmentStatus], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _employmentStatus(): JsonField<EmploymentStatus> = body._employmentStatus()

    /**
     * Returns the raw JSON value of [endDate].
     *
     * Unlike [endDate], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _endDate(): JsonField<OffsetDateTime> = body._endDate()

    /**
     * Returns the raw JSON value of [jobTitleId].
     *
     * Unlike [jobTitleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _jobTitleId(): JsonField<String> = body._jobTitleId()

    /**
     * Returns the raw JSON value of [linkedinAccountUuid].
     *
     * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _linkedinAccountUuid(): JsonField<String> = body._linkedinAccountUuid()

    /**
     * Returns the raw JSON value of [locationId].
     *
     * Unlike [locationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _locationId(): JsonField<String> = body._locationId()

    /**
     * Returns the raw JSON value of [recruiter].
     *
     * Unlike [recruiter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _recruiter(): JsonField<RecruiterSettings> = body._recruiter()

    /**
     * Returns the raw JSON value of [screeningQuestions].
     *
     * Unlike [screeningQuestions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _screeningQuestions(): JsonField<List<ScreeningQuestion>> = body._screeningQuestions()

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _title(): JsonField<String> = body._title()

    /**
     * Returns the raw JSON value of [workplace].
     *
     * Unlike [workplace], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _workplace(): JsonField<Workplace> = body._workplace()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): JobUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [JobUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [JobUpdateParams]. */
    class Builder internal constructor() {

        private var jobId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(jobUpdateParams: JobUpdateParams) = apply {
            jobId = jobUpdateParams.jobId
            body = jobUpdateParams.body.toBuilder()
            additionalHeaders = jobUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = jobUpdateParams.additionalQueryParams.toBuilder()
        }

        fun jobId(jobId: String?) = apply { this.jobId = jobId }

        /** Alias for calling [Builder.jobId] with `jobId.orElse(null)`. */
        fun jobId(jobId: Optional<String>) = jobId(jobId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [autoRejectionTemplate]
         * - [companyId]
         * - [companyText]
         * - [description]
         * - [employmentStatus]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun autoRejectionTemplate(autoRejectionTemplate: String) = apply {
            body.autoRejectionTemplate(autoRejectionTemplate)
        }

        /**
         * Sets [Builder.autoRejectionTemplate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoRejectionTemplate] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoRejectionTemplate(autoRejectionTemplate: JsonField<String>) = apply {
            body.autoRejectionTemplate(autoRejectionTemplate)
        }

        fun companyId(companyId: String) = apply { body.companyId(companyId) }

        /**
         * Sets [Builder.companyId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyId(companyId: JsonField<String>) = apply { body.companyId(companyId) }

        fun companyText(companyText: String) = apply { body.companyText(companyText) }

        /**
         * Sets [Builder.companyText] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyText] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyText(companyText: JsonField<String>) = apply { body.companyText(companyText) }

        fun description(description: String) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        fun employmentStatus(employmentStatus: EmploymentStatus) = apply {
            body.employmentStatus(employmentStatus)
        }

        /**
         * Sets [Builder.employmentStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.employmentStatus] with a well-typed [EmploymentStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun employmentStatus(employmentStatus: JsonField<EmploymentStatus>) = apply {
            body.employmentStatus(employmentStatus)
        }

        fun endDate(endDate: OffsetDateTime) = apply { body.endDate(endDate) }

        /**
         * Sets [Builder.endDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endDate] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun endDate(endDate: JsonField<OffsetDateTime>) = apply { body.endDate(endDate) }

        fun jobTitleId(jobTitleId: String) = apply { body.jobTitleId(jobTitleId) }

        /**
         * Sets [Builder.jobTitleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.jobTitleId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun jobTitleId(jobTitleId: JsonField<String>) = apply { body.jobTitleId(jobTitleId) }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            body.linkedinAccountUuid(linkedinAccountUuid)
        }

        /**
         * Sets [Builder.linkedinAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.linkedinAccountUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun linkedinAccountUuid(linkedinAccountUuid: JsonField<String>) = apply {
            body.linkedinAccountUuid(linkedinAccountUuid)
        }

        fun locationId(locationId: String) = apply { body.locationId(locationId) }

        /**
         * Sets [Builder.locationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.locationId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun locationId(locationId: JsonField<String>) = apply { body.locationId(locationId) }

        fun recruiter(recruiter: RecruiterSettings) = apply { body.recruiter(recruiter) }

        /**
         * Sets [Builder.recruiter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recruiter] with a well-typed [RecruiterSettings] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun recruiter(recruiter: JsonField<RecruiterSettings>) = apply { body.recruiter(recruiter) }

        fun screeningQuestions(screeningQuestions: List<ScreeningQuestion>) = apply {
            body.screeningQuestions(screeningQuestions)
        }

        /**
         * Sets [Builder.screeningQuestions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.screeningQuestions] with a well-typed
         * `List<ScreeningQuestion>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun screeningQuestions(screeningQuestions: JsonField<List<ScreeningQuestion>>) = apply {
            body.screeningQuestions(screeningQuestions)
        }

        /**
         * Adds a single [ScreeningQuestion] to [screeningQuestions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addScreeningQuestion(screeningQuestion: ScreeningQuestion) = apply {
            body.addScreeningQuestion(screeningQuestion)
        }

        fun title(title: String) = apply { body.title(title) }

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { body.title(title) }

        fun workplace(workplace: Workplace) = apply { body.workplace(workplace) }

        /**
         * Sets [Builder.workplace] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workplace] with a well-typed [Workplace] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun workplace(workplace: JsonField<Workplace>) = apply { body.workplace(workplace) }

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
         * Returns an immutable instance of [JobUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): JobUpdateParams =
            JobUpdateParams(
                jobId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> jobId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val autoRejectionTemplate: JsonField<String>,
        private val companyId: JsonField<String>,
        private val companyText: JsonField<String>,
        private val description: JsonField<String>,
        private val employmentStatus: JsonField<EmploymentStatus>,
        private val endDate: JsonField<OffsetDateTime>,
        private val jobTitleId: JsonField<String>,
        private val linkedinAccountUuid: JsonField<String>,
        private val locationId: JsonField<String>,
        private val recruiter: JsonField<RecruiterSettings>,
        private val screeningQuestions: JsonField<List<ScreeningQuestion>>,
        private val title: JsonField<String>,
        private val workplace: JsonField<Workplace>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("autoRejectionTemplate")
            @ExcludeMissing
            autoRejectionTemplate: JsonField<String> = JsonMissing.of(),
            @JsonProperty("companyId")
            @ExcludeMissing
            companyId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("companyText")
            @ExcludeMissing
            companyText: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("employmentStatus")
            @ExcludeMissing
            employmentStatus: JsonField<EmploymentStatus> = JsonMissing.of(),
            @JsonProperty("endDate")
            @ExcludeMissing
            endDate: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("jobTitleId")
            @ExcludeMissing
            jobTitleId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinAccountUuid")
            @ExcludeMissing
            linkedinAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("locationId")
            @ExcludeMissing
            locationId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("recruiter")
            @ExcludeMissing
            recruiter: JsonField<RecruiterSettings> = JsonMissing.of(),
            @JsonProperty("screeningQuestions")
            @ExcludeMissing
            screeningQuestions: JsonField<List<ScreeningQuestion>> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
            @JsonProperty("workplace")
            @ExcludeMissing
            workplace: JsonField<Workplace> = JsonMissing.of(),
        ) : this(
            autoRejectionTemplate,
            companyId,
            companyText,
            description,
            employmentStatus,
            endDate,
            jobTitleId,
            linkedinAccountUuid,
            locationId,
            recruiter,
            screeningQuestions,
            title,
            workplace,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun autoRejectionTemplate(): Optional<String> =
            autoRejectionTemplate.getOptional("autoRejectionTemplate")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun companyId(): Optional<String> = companyId.getOptional("companyId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun companyText(): Optional<String> = companyText.getOptional("companyText")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun employmentStatus(): Optional<EmploymentStatus> =
            employmentStatus.getOptional("employmentStatus")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun endDate(): Optional<OffsetDateTime> = endDate.getOptional("endDate")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun jobTitleId(): Optional<String> = jobTitleId.getOptional("jobTitleId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun linkedinAccountUuid(): Optional<String> =
            linkedinAccountUuid.getOptional("linkedinAccountUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun locationId(): Optional<String> = locationId.getOptional("locationId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun recruiter(): Optional<RecruiterSettings> = recruiter.getOptional("recruiter")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun screeningQuestions(): Optional<List<ScreeningQuestion>> =
            screeningQuestions.getOptional("screeningQuestions")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun workplace(): Optional<Workplace> = workplace.getOptional("workplace")

        /**
         * Returns the raw JSON value of [autoRejectionTemplate].
         *
         * Unlike [autoRejectionTemplate], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("autoRejectionTemplate")
        @ExcludeMissing
        fun _autoRejectionTemplate(): JsonField<String> = autoRejectionTemplate

        /**
         * Returns the raw JSON value of [companyId].
         *
         * Unlike [companyId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("companyId") @ExcludeMissing fun _companyId(): JsonField<String> = companyId

        /**
         * Returns the raw JSON value of [companyText].
         *
         * Unlike [companyText], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("companyText")
        @ExcludeMissing
        fun _companyText(): JsonField<String> = companyText

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [employmentStatus].
         *
         * Unlike [employmentStatus], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("employmentStatus")
        @ExcludeMissing
        fun _employmentStatus(): JsonField<EmploymentStatus> = employmentStatus

        /**
         * Returns the raw JSON value of [endDate].
         *
         * Unlike [endDate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("endDate") @ExcludeMissing fun _endDate(): JsonField<OffsetDateTime> = endDate

        /**
         * Returns the raw JSON value of [jobTitleId].
         *
         * Unlike [jobTitleId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("jobTitleId")
        @ExcludeMissing
        fun _jobTitleId(): JsonField<String> = jobTitleId

        /**
         * Returns the raw JSON value of [linkedinAccountUuid].
         *
         * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("linkedinAccountUuid")
        @ExcludeMissing
        fun _linkedinAccountUuid(): JsonField<String> = linkedinAccountUuid

        /**
         * Returns the raw JSON value of [locationId].
         *
         * Unlike [locationId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("locationId")
        @ExcludeMissing
        fun _locationId(): JsonField<String> = locationId

        /**
         * Returns the raw JSON value of [recruiter].
         *
         * Unlike [recruiter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("recruiter")
        @ExcludeMissing
        fun _recruiter(): JsonField<RecruiterSettings> = recruiter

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
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

        /**
         * Returns the raw JSON value of [workplace].
         *
         * Unlike [workplace], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("workplace")
        @ExcludeMissing
        fun _workplace(): JsonField<Workplace> = workplace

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

            private var autoRejectionTemplate: JsonField<String> = JsonMissing.of()
            private var companyId: JsonField<String> = JsonMissing.of()
            private var companyText: JsonField<String> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var employmentStatus: JsonField<EmploymentStatus> = JsonMissing.of()
            private var endDate: JsonField<OffsetDateTime> = JsonMissing.of()
            private var jobTitleId: JsonField<String> = JsonMissing.of()
            private var linkedinAccountUuid: JsonField<String> = JsonMissing.of()
            private var locationId: JsonField<String> = JsonMissing.of()
            private var recruiter: JsonField<RecruiterSettings> = JsonMissing.of()
            private var screeningQuestions: JsonField<MutableList<ScreeningQuestion>>? = null
            private var title: JsonField<String> = JsonMissing.of()
            private var workplace: JsonField<Workplace> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                autoRejectionTemplate = body.autoRejectionTemplate
                companyId = body.companyId
                companyText = body.companyText
                description = body.description
                employmentStatus = body.employmentStatus
                endDate = body.endDate
                jobTitleId = body.jobTitleId
                linkedinAccountUuid = body.linkedinAccountUuid
                locationId = body.locationId
                recruiter = body.recruiter
                screeningQuestions = body.screeningQuestions.map { it.toMutableList() }
                title = body.title
                workplace = body.workplace
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun autoRejectionTemplate(autoRejectionTemplate: String) =
                autoRejectionTemplate(JsonField.of(autoRejectionTemplate))

            /**
             * Sets [Builder.autoRejectionTemplate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoRejectionTemplate] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun autoRejectionTemplate(autoRejectionTemplate: JsonField<String>) = apply {
                this.autoRejectionTemplate = autoRejectionTemplate
            }

            fun companyId(companyId: String) = companyId(JsonField.of(companyId))

            /**
             * Sets [Builder.companyId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyId(companyId: JsonField<String>) = apply { this.companyId = companyId }

            fun companyText(companyText: String) = companyText(JsonField.of(companyText))

            /**
             * Sets [Builder.companyText] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyText] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyText(companyText: JsonField<String>) = apply {
                this.companyText = companyText
            }

            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            fun employmentStatus(employmentStatus: EmploymentStatus) =
                employmentStatus(JsonField.of(employmentStatus))

            /**
             * Sets [Builder.employmentStatus] to an arbitrary JSON value.
             *
             * You should usually call [Builder.employmentStatus] with a well-typed
             * [EmploymentStatus] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun employmentStatus(employmentStatus: JsonField<EmploymentStatus>) = apply {
                this.employmentStatus = employmentStatus
            }

            fun endDate(endDate: OffsetDateTime) = endDate(JsonField.of(endDate))

            /**
             * Sets [Builder.endDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endDate] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endDate(endDate: JsonField<OffsetDateTime>) = apply { this.endDate = endDate }

            fun jobTitleId(jobTitleId: String) = jobTitleId(JsonField.of(jobTitleId))

            /**
             * Sets [Builder.jobTitleId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.jobTitleId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun jobTitleId(jobTitleId: JsonField<String>) = apply { this.jobTitleId = jobTitleId }

            fun linkedinAccountUuid(linkedinAccountUuid: String) =
                linkedinAccountUuid(JsonField.of(linkedinAccountUuid))

            /**
             * Sets [Builder.linkedinAccountUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.linkedinAccountUuid] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun linkedinAccountUuid(linkedinAccountUuid: JsonField<String>) = apply {
                this.linkedinAccountUuid = linkedinAccountUuid
            }

            fun locationId(locationId: String) = locationId(JsonField.of(locationId))

            /**
             * Sets [Builder.locationId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.locationId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun locationId(locationId: JsonField<String>) = apply { this.locationId = locationId }

            fun recruiter(recruiter: RecruiterSettings) = recruiter(JsonField.of(recruiter))

            /**
             * Sets [Builder.recruiter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recruiter] with a well-typed [RecruiterSettings]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun recruiter(recruiter: JsonField<RecruiterSettings>) = apply {
                this.recruiter = recruiter
            }

            fun screeningQuestions(screeningQuestions: List<ScreeningQuestion>) =
                screeningQuestions(JsonField.of(screeningQuestions))

            /**
             * Sets [Builder.screeningQuestions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.screeningQuestions] with a well-typed
             * `List<ScreeningQuestion>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun screeningQuestions(screeningQuestions: JsonField<List<ScreeningQuestion>>) = apply {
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

            fun title(title: String) = title(JsonField.of(title))

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

            fun workplace(workplace: Workplace) = workplace(JsonField.of(workplace))

            /**
             * Sets [Builder.workplace] to an arbitrary JSON value.
             *
             * You should usually call [Builder.workplace] with a well-typed [Workplace] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun workplace(workplace: JsonField<Workplace>) = apply { this.workplace = workplace }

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
                    autoRejectionTemplate,
                    companyId,
                    companyText,
                    description,
                    employmentStatus,
                    endDate,
                    jobTitleId,
                    linkedinAccountUuid,
                    locationId,
                    recruiter,
                    (screeningQuestions ?: JsonMissing.of()).map { it.toImmutable() },
                    title,
                    workplace,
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

            autoRejectionTemplate()
            companyId()
            companyText()
            description()
            employmentStatus().ifPresent { it.validate() }
            endDate()
            jobTitleId()
            linkedinAccountUuid()
            locationId()
            recruiter().ifPresent { it.validate() }
            screeningQuestions().ifPresent { it.forEach { it.validate() } }
            title()
            workplace().ifPresent { it.validate() }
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
            (if (autoRejectionTemplate.asKnown().isPresent) 1 else 0) +
                (if (companyId.asKnown().isPresent) 1 else 0) +
                (if (companyText.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (employmentStatus.asKnown().getOrNull()?.validity() ?: 0) +
                (if (endDate.asKnown().isPresent) 1 else 0) +
                (if (jobTitleId.asKnown().isPresent) 1 else 0) +
                (if (linkedinAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (locationId.asKnown().isPresent) 1 else 0) +
                (recruiter.asKnown().getOrNull()?.validity() ?: 0) +
                (screeningQuestions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (title.asKnown().isPresent) 1 else 0) +
                (workplace.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                autoRejectionTemplate == other.autoRejectionTemplate &&
                companyId == other.companyId &&
                companyText == other.companyText &&
                description == other.description &&
                employmentStatus == other.employmentStatus &&
                endDate == other.endDate &&
                jobTitleId == other.jobTitleId &&
                linkedinAccountUuid == other.linkedinAccountUuid &&
                locationId == other.locationId &&
                recruiter == other.recruiter &&
                screeningQuestions == other.screeningQuestions &&
                title == other.title &&
                workplace == other.workplace &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                autoRejectionTemplate,
                companyId,
                companyText,
                description,
                employmentStatus,
                endDate,
                jobTitleId,
                linkedinAccountUuid,
                locationId,
                recruiter,
                screeningQuestions,
                title,
                workplace,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{autoRejectionTemplate=$autoRejectionTemplate, companyId=$companyId, companyText=$companyText, description=$description, employmentStatus=$employmentStatus, endDate=$endDate, jobTitleId=$jobTitleId, linkedinAccountUuid=$linkedinAccountUuid, locationId=$locationId, recruiter=$recruiter, screeningQuestions=$screeningQuestions, title=$title, workplace=$workplace, additionalProperties=$additionalProperties}"
    }

    class EmploymentStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val FULL_TIME = of("FULL_TIME")

            @JvmField val PART_TIME = of("PART_TIME")

            @JvmField val CONTRACT = of("CONTRACT")

            @JvmField val TEMPORARY = of("TEMPORARY")

            @JvmField val OTHER = of("OTHER")

            @JvmField val VOLUNTEER = of("VOLUNTEER")

            @JvmField val INTERNSHIP = of("INTERNSHIP")

            @JvmStatic fun of(value: String) = EmploymentStatus(JsonField.of(value))
        }

        /** An enum containing [EmploymentStatus]'s known values. */
        enum class Known {
            FULL_TIME,
            PART_TIME,
            CONTRACT,
            TEMPORARY,
            OTHER,
            VOLUNTEER,
            INTERNSHIP,
        }

        /**
         * An enum containing [EmploymentStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EmploymentStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            FULL_TIME,
            PART_TIME,
            CONTRACT,
            TEMPORARY,
            OTHER,
            VOLUNTEER,
            INTERNSHIP,
            /**
             * An enum member indicating that [EmploymentStatus] was instantiated with an unknown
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
                FULL_TIME -> Value.FULL_TIME
                PART_TIME -> Value.PART_TIME
                CONTRACT -> Value.CONTRACT
                TEMPORARY -> Value.TEMPORARY
                OTHER -> Value.OTHER
                VOLUNTEER -> Value.VOLUNTEER
                INTERNSHIP -> Value.INTERNSHIP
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
                FULL_TIME -> Known.FULL_TIME
                PART_TIME -> Known.PART_TIME
                CONTRACT -> Known.CONTRACT
                TEMPORARY -> Known.TEMPORARY
                OTHER -> Known.OTHER
                VOLUNTEER -> Known.VOLUNTEER
                INTERNSHIP -> Known.INTERNSHIP
                else -> throw SalesrobotDocsInvalidDataException("Unknown EmploymentStatus: $value")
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
        fun validate(): EmploymentStatus = apply {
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

            return other is EmploymentStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Workplace @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ON_SITE = of("ON_SITE")

            @JvmField val REMOTE = of("REMOTE")

            @JvmField val HYBRID = of("HYBRID")

            @JvmStatic fun of(value: String) = Workplace(JsonField.of(value))
        }

        /** An enum containing [Workplace]'s known values. */
        enum class Known {
            ON_SITE,
            REMOTE,
            HYBRID,
        }

        /**
         * An enum containing [Workplace]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Workplace] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ON_SITE,
            REMOTE,
            HYBRID,
            /**
             * An enum member indicating that [Workplace] was instantiated with an unknown value.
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
                ON_SITE -> Value.ON_SITE
                REMOTE -> Value.REMOTE
                HYBRID -> Value.HYBRID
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
                ON_SITE -> Known.ON_SITE
                REMOTE -> Known.REMOTE
                HYBRID -> Known.HYBRID
                else -> throw SalesrobotDocsInvalidDataException("Unknown Workplace: $value")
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
        fun validate(): Workplace = apply {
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

            return other is Workplace && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is JobUpdateParams &&
            jobId == other.jobId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(jobId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "JobUpdateParams{jobId=$jobId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
