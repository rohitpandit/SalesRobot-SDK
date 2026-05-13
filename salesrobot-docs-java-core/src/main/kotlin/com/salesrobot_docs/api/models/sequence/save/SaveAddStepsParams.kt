// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sequence.save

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

/** Add Sequence Steps */
class SaveAddStepsParams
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
    fun campaignType(): Optional<CampaignType> = body.campaignType()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignUuid(): Optional<String> = body.campaignUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun deleteExistingConditionalSequence(): Optional<Boolean> =
        body.deleteExistingConditionalSequence()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceConditionals(): Optional<List<SequenceCondition>> = body.sequenceConditionals()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceStepDtoList(): Optional<List<SequenceStep>> = body.sequenceStepDtoList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceType(): Optional<String> = body.sequenceType()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceUuid(): Optional<String> = body.sequenceUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun templateUuid(): Optional<String> = body.templateUuid()

    /**
     * Returns the raw JSON value of [campaignType].
     *
     * Unlike [campaignType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignType(): JsonField<CampaignType> = body._campaignType()

    /**
     * Returns the raw JSON value of [campaignUuid].
     *
     * Unlike [campaignUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignUuid(): JsonField<String> = body._campaignUuid()

    /**
     * Returns the raw JSON value of [deleteExistingConditionalSequence].
     *
     * Unlike [deleteExistingConditionalSequence], this method doesn't throw if the JSON field has
     * an unexpected type.
     */
    fun _deleteExistingConditionalSequence(): JsonField<Boolean> =
        body._deleteExistingConditionalSequence()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [sequenceConditionals].
     *
     * Unlike [sequenceConditionals], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _sequenceConditionals(): JsonField<List<SequenceCondition>> = body._sequenceConditionals()

    /**
     * Returns the raw JSON value of [sequenceStepDtoList].
     *
     * Unlike [sequenceStepDtoList], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _sequenceStepDtoList(): JsonField<List<SequenceStep>> = body._sequenceStepDtoList()

    /**
     * Returns the raw JSON value of [sequenceType].
     *
     * Unlike [sequenceType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sequenceType(): JsonField<String> = body._sequenceType()

    /**
     * Returns the raw JSON value of [sequenceUuid].
     *
     * Unlike [sequenceUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sequenceUuid(): JsonField<String> = body._sequenceUuid()

    /**
     * Returns the raw JSON value of [templateUuid].
     *
     * Unlike [templateUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _templateUuid(): JsonField<String> = body._templateUuid()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SaveAddStepsParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SaveAddStepsParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(saveAddStepsParams: SaveAddStepsParams) = apply {
            linkedinAccountUuid = saveAddStepsParams.linkedinAccountUuid
            body = saveAddStepsParams.body.toBuilder()
            additionalHeaders = saveAddStepsParams.additionalHeaders.toBuilder()
            additionalQueryParams = saveAddStepsParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [campaignType]
         * - [campaignUuid]
         * - [deleteExistingConditionalSequence]
         * - [description]
         * - [name]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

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

        fun campaignUuid(campaignUuid: String) = apply { body.campaignUuid(campaignUuid) }

        /**
         * Sets [Builder.campaignUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun campaignUuid(campaignUuid: JsonField<String>) = apply {
            body.campaignUuid(campaignUuid)
        }

        fun deleteExistingConditionalSequence(deleteExistingConditionalSequence: Boolean) = apply {
            body.deleteExistingConditionalSequence(deleteExistingConditionalSequence)
        }

        /**
         * Sets [Builder.deleteExistingConditionalSequence] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deleteExistingConditionalSequence] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun deleteExistingConditionalSequence(
            deleteExistingConditionalSequence: JsonField<Boolean>
        ) = apply { body.deleteExistingConditionalSequence(deleteExistingConditionalSequence) }

        fun description(description: String) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        fun sequenceConditionals(sequenceConditionals: List<SequenceCondition>) = apply {
            body.sequenceConditionals(sequenceConditionals)
        }

        /**
         * Sets [Builder.sequenceConditionals] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceConditionals] with a well-typed
         * `List<SequenceCondition>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun sequenceConditionals(sequenceConditionals: JsonField<List<SequenceCondition>>) = apply {
            body.sequenceConditionals(sequenceConditionals)
        }

        /**
         * Adds a single [SequenceCondition] to [sequenceConditionals].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSequenceConditional(sequenceConditional: SequenceCondition) = apply {
            body.addSequenceConditional(sequenceConditional)
        }

        fun sequenceStepDtoList(sequenceStepDtoList: List<SequenceStep>) = apply {
            body.sequenceStepDtoList(sequenceStepDtoList)
        }

        /**
         * Sets [Builder.sequenceStepDtoList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceStepDtoList] with a well-typed
         * `List<SequenceStep>` value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun sequenceStepDtoList(sequenceStepDtoList: JsonField<List<SequenceStep>>) = apply {
            body.sequenceStepDtoList(sequenceStepDtoList)
        }

        /**
         * Adds a single [SequenceStep] to [Builder.sequenceStepDtoList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSequenceStepDtoList(sequenceStepDtoList: SequenceStep) = apply {
            body.addSequenceStepDtoList(sequenceStepDtoList)
        }

        fun sequenceType(sequenceType: String) = apply { body.sequenceType(sequenceType) }

        /**
         * Sets [Builder.sequenceType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sequenceType(sequenceType: JsonField<String>) = apply {
            body.sequenceType(sequenceType)
        }

        fun sequenceUuid(sequenceUuid: String) = apply { body.sequenceUuid(sequenceUuid) }

        /**
         * Sets [Builder.sequenceUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sequenceUuid(sequenceUuid: JsonField<String>) = apply {
            body.sequenceUuid(sequenceUuid)
        }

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
         * Returns an immutable instance of [SaveAddStepsParams].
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
        fun build(): SaveAddStepsParams =
            SaveAddStepsParams(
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
        private val campaignType: JsonField<CampaignType>,
        private val campaignUuid: JsonField<String>,
        private val deleteExistingConditionalSequence: JsonField<Boolean>,
        private val description: JsonField<String>,
        private val name: JsonField<String>,
        private val sequenceConditionals: JsonField<List<SequenceCondition>>,
        private val sequenceStepDtoList: JsonField<List<SequenceStep>>,
        private val sequenceType: JsonField<String>,
        private val sequenceUuid: JsonField<String>,
        private val templateUuid: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("campaignType")
            @ExcludeMissing
            campaignType: JsonField<CampaignType> = JsonMissing.of(),
            @JsonProperty("campaignUuid")
            @ExcludeMissing
            campaignUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("deleteExistingConditionalSequence")
            @ExcludeMissing
            deleteExistingConditionalSequence: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sequenceConditionals")
            @ExcludeMissing
            sequenceConditionals: JsonField<List<SequenceCondition>> = JsonMissing.of(),
            @JsonProperty("sequenceStepDTOList")
            @ExcludeMissing
            sequenceStepDtoList: JsonField<List<SequenceStep>> = JsonMissing.of(),
            @JsonProperty("sequenceType")
            @ExcludeMissing
            sequenceType: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sequenceUuid")
            @ExcludeMissing
            sequenceUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("templateUuid")
            @ExcludeMissing
            templateUuid: JsonField<String> = JsonMissing.of(),
        ) : this(
            campaignType,
            campaignUuid,
            deleteExistingConditionalSequence,
            description,
            name,
            sequenceConditionals,
            sequenceStepDtoList,
            sequenceType,
            sequenceUuid,
            templateUuid,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignType(): Optional<CampaignType> = campaignType.getOptional("campaignType")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignUuid(): Optional<String> = campaignUuid.getOptional("campaignUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun deleteExistingConditionalSequence(): Optional<Boolean> =
            deleteExistingConditionalSequence.getOptional("deleteExistingConditionalSequence")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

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
        fun sequenceStepDtoList(): Optional<List<SequenceStep>> =
            sequenceStepDtoList.getOptional("sequenceStepDTOList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sequenceType(): Optional<String> = sequenceType.getOptional("sequenceType")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sequenceUuid(): Optional<String> = sequenceUuid.getOptional("sequenceUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun templateUuid(): Optional<String> = templateUuid.getOptional("templateUuid")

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
         * Returns the raw JSON value of [campaignUuid].
         *
         * Unlike [campaignUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignUuid")
        @ExcludeMissing
        fun _campaignUuid(): JsonField<String> = campaignUuid

        /**
         * Returns the raw JSON value of [deleteExistingConditionalSequence].
         *
         * Unlike [deleteExistingConditionalSequence], this method doesn't throw if the JSON field
         * has an unexpected type.
         */
        @JsonProperty("deleteExistingConditionalSequence")
        @ExcludeMissing
        fun _deleteExistingConditionalSequence(): JsonField<Boolean> =
            deleteExistingConditionalSequence

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
         * Returns the raw JSON value of [sequenceStepDtoList].
         *
         * Unlike [sequenceStepDtoList], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("sequenceStepDTOList")
        @ExcludeMissing
        fun _sequenceStepDtoList(): JsonField<List<SequenceStep>> = sequenceStepDtoList

        /**
         * Returns the raw JSON value of [sequenceType].
         *
         * Unlike [sequenceType], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sequenceType")
        @ExcludeMissing
        fun _sequenceType(): JsonField<String> = sequenceType

        /**
         * Returns the raw JSON value of [sequenceUuid].
         *
         * Unlike [sequenceUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sequenceUuid")
        @ExcludeMissing
        fun _sequenceUuid(): JsonField<String> = sequenceUuid

        /**
         * Returns the raw JSON value of [templateUuid].
         *
         * Unlike [templateUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("templateUuid")
        @ExcludeMissing
        fun _templateUuid(): JsonField<String> = templateUuid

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

            private var campaignType: JsonField<CampaignType> = JsonMissing.of()
            private var campaignUuid: JsonField<String> = JsonMissing.of()
            private var deleteExistingConditionalSequence: JsonField<Boolean> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var sequenceConditionals: JsonField<MutableList<SequenceCondition>>? = null
            private var sequenceStepDtoList: JsonField<MutableList<SequenceStep>>? = null
            private var sequenceType: JsonField<String> = JsonMissing.of()
            private var sequenceUuid: JsonField<String> = JsonMissing.of()
            private var templateUuid: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                campaignType = body.campaignType
                campaignUuid = body.campaignUuid
                deleteExistingConditionalSequence = body.deleteExistingConditionalSequence
                description = body.description
                name = body.name
                sequenceConditionals = body.sequenceConditionals.map { it.toMutableList() }
                sequenceStepDtoList = body.sequenceStepDtoList.map { it.toMutableList() }
                sequenceType = body.sequenceType
                sequenceUuid = body.sequenceUuid
                templateUuid = body.templateUuid
                additionalProperties = body.additionalProperties.toMutableMap()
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

            fun campaignUuid(campaignUuid: String) = campaignUuid(JsonField.of(campaignUuid))

            /**
             * Sets [Builder.campaignUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun campaignUuid(campaignUuid: JsonField<String>) = apply {
                this.campaignUuid = campaignUuid
            }

            fun deleteExistingConditionalSequence(deleteExistingConditionalSequence: Boolean) =
                deleteExistingConditionalSequence(JsonField.of(deleteExistingConditionalSequence))

            /**
             * Sets [Builder.deleteExistingConditionalSequence] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deleteExistingConditionalSequence] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun deleteExistingConditionalSequence(
                deleteExistingConditionalSequence: JsonField<Boolean>
            ) = apply { this.deleteExistingConditionalSequence = deleteExistingConditionalSequence }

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

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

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

            fun sequenceStepDtoList(sequenceStepDtoList: List<SequenceStep>) =
                sequenceStepDtoList(JsonField.of(sequenceStepDtoList))

            /**
             * Sets [Builder.sequenceStepDtoList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceStepDtoList] with a well-typed
             * `List<SequenceStep>` value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun sequenceStepDtoList(sequenceStepDtoList: JsonField<List<SequenceStep>>) = apply {
                this.sequenceStepDtoList = sequenceStepDtoList.map { it.toMutableList() }
            }

            /**
             * Adds a single [SequenceStep] to [Builder.sequenceStepDtoList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSequenceStepDtoList(sequenceStepDtoList: SequenceStep) = apply {
                this.sequenceStepDtoList =
                    (this.sequenceStepDtoList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("sequenceStepDtoList", it).add(sequenceStepDtoList)
                    }
            }

            fun sequenceType(sequenceType: String) = sequenceType(JsonField.of(sequenceType))

            /**
             * Sets [Builder.sequenceType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceType] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sequenceType(sequenceType: JsonField<String>) = apply {
                this.sequenceType = sequenceType
            }

            fun sequenceUuid(sequenceUuid: String) = sequenceUuid(JsonField.of(sequenceUuid))

            /**
             * Sets [Builder.sequenceUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sequenceUuid(sequenceUuid: JsonField<String>) = apply {
                this.sequenceUuid = sequenceUuid
            }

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
                    campaignType,
                    campaignUuid,
                    deleteExistingConditionalSequence,
                    description,
                    name,
                    (sequenceConditionals ?: JsonMissing.of()).map { it.toImmutable() },
                    (sequenceStepDtoList ?: JsonMissing.of()).map { it.toImmutable() },
                    sequenceType,
                    sequenceUuid,
                    templateUuid,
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

            campaignType().ifPresent { it.validate() }
            campaignUuid()
            deleteExistingConditionalSequence()
            description()
            name()
            sequenceConditionals().ifPresent { it.forEach { it.validate() } }
            sequenceStepDtoList().ifPresent { it.forEach { it.validate() } }
            sequenceType()
            sequenceUuid()
            templateUuid()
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
            (campaignType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (campaignUuid.asKnown().isPresent) 1 else 0) +
                (if (deleteExistingConditionalSequence.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (sequenceConditionals.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (sequenceStepDtoList.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (sequenceType.asKnown().isPresent) 1 else 0) +
                (if (sequenceUuid.asKnown().isPresent) 1 else 0) +
                (if (templateUuid.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                campaignType == other.campaignType &&
                campaignUuid == other.campaignUuid &&
                deleteExistingConditionalSequence == other.deleteExistingConditionalSequence &&
                description == other.description &&
                name == other.name &&
                sequenceConditionals == other.sequenceConditionals &&
                sequenceStepDtoList == other.sequenceStepDtoList &&
                sequenceType == other.sequenceType &&
                sequenceUuid == other.sequenceUuid &&
                templateUuid == other.templateUuid &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                campaignType,
                campaignUuid,
                deleteExistingConditionalSequence,
                description,
                name,
                sequenceConditionals,
                sequenceStepDtoList,
                sequenceType,
                sequenceUuid,
                templateUuid,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{campaignType=$campaignType, campaignUuid=$campaignUuid, deleteExistingConditionalSequence=$deleteExistingConditionalSequence, description=$description, name=$name, sequenceConditionals=$sequenceConditionals, sequenceStepDtoList=$sequenceStepDtoList, sequenceType=$sequenceType, sequenceUuid=$sequenceUuid, templateUuid=$templateUuid, additionalProperties=$additionalProperties}"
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

        return other is SaveAddStepsParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(linkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SaveAddStepsParams{linkedinAccountUuid=$linkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
