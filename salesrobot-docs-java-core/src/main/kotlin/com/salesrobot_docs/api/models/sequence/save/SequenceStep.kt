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
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SequenceStep
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<Long>,
    private val condition: JsonField<Condition>,
    private val effectiveChannel: JsonField<EffectiveChannel>,
    private val emailThreadGroupId: JsonField<String>,
    private val emailThreadMode: JsonField<String>,
    private val embeddedImageUrl: JsonField<String>,
    private val eventUrl: JsonField<String>,
    private val hasConditional: JsonField<Boolean>,
    private val hoursDelay: JsonField<Int>,
    private val isDeleted: JsonField<Boolean>,
    private val maxPostAgeInDays: JsonField<Int>,
    private val multiVariateMails: JsonField<List<MultiVariateMail>>,
    private val sequenceStepType: JsonField<SequenceStepType>,
    private val stepChannel: JsonField<StepChannel>,
    private val stepLevelSentCount: JsonField<Int>,
    private val stepLevelSuccessCount: JsonField<Int>,
    private val stepOrdinal: JsonField<Int>,
    private val uploadedFile: JsonField<String>,
    private val uuid: JsonField<String>,
    private val videoMessageTemplate: JsonField<String>,
    private val videoMessageUrl: JsonField<String>,
    private val voiceMessageTemplate: JsonField<String>,
    private val voiceMessageUrl: JsonField<String>,
    private val writeDynamicCompliment: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("condition")
        @ExcludeMissing
        condition: JsonField<Condition> = JsonMissing.of(),
        @JsonProperty("effectiveChannel")
        @ExcludeMissing
        effectiveChannel: JsonField<EffectiveChannel> = JsonMissing.of(),
        @JsonProperty("emailThreadGroupId")
        @ExcludeMissing
        emailThreadGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("emailThreadMode")
        @ExcludeMissing
        emailThreadMode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("embeddedImageUrl")
        @ExcludeMissing
        embeddedImageUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("eventUrl") @ExcludeMissing eventUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("hasConditional")
        @ExcludeMissing
        hasConditional: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("hoursDelay") @ExcludeMissing hoursDelay: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("isDeleted") @ExcludeMissing isDeleted: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("maxPostAgeInDays")
        @ExcludeMissing
        maxPostAgeInDays: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("multiVariateMails")
        @ExcludeMissing
        multiVariateMails: JsonField<List<MultiVariateMail>> = JsonMissing.of(),
        @JsonProperty("sequenceStepType")
        @ExcludeMissing
        sequenceStepType: JsonField<SequenceStepType> = JsonMissing.of(),
        @JsonProperty("stepChannel")
        @ExcludeMissing
        stepChannel: JsonField<StepChannel> = JsonMissing.of(),
        @JsonProperty("stepLevelSentCount")
        @ExcludeMissing
        stepLevelSentCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("stepLevelSuccessCount")
        @ExcludeMissing
        stepLevelSuccessCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("stepOrdinal") @ExcludeMissing stepOrdinal: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("uploadedFile")
        @ExcludeMissing
        uploadedFile: JsonField<String> = JsonMissing.of(),
        @JsonProperty("uuid") @ExcludeMissing uuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("videoMessageTemplate")
        @ExcludeMissing
        videoMessageTemplate: JsonField<String> = JsonMissing.of(),
        @JsonProperty("videoMessageURL")
        @ExcludeMissing
        videoMessageUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("voiceMessageTemplate")
        @ExcludeMissing
        voiceMessageTemplate: JsonField<String> = JsonMissing.of(),
        @JsonProperty("voiceMessageURL")
        @ExcludeMissing
        voiceMessageUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("writeDynamicCompliment")
        @ExcludeMissing
        writeDynamicCompliment: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        id,
        condition,
        effectiveChannel,
        emailThreadGroupId,
        emailThreadMode,
        embeddedImageUrl,
        eventUrl,
        hasConditional,
        hoursDelay,
        isDeleted,
        maxPostAgeInDays,
        multiVariateMails,
        sequenceStepType,
        stepChannel,
        stepLevelSentCount,
        stepLevelSuccessCount,
        stepOrdinal,
        uploadedFile,
        uuid,
        videoMessageTemplate,
        videoMessageUrl,
        voiceMessageTemplate,
        voiceMessageUrl,
        writeDynamicCompliment,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun id(): Optional<Long> = id.getOptional("id")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun condition(): Optional<Condition> = condition.getOptional("condition")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun effectiveChannel(): Optional<EffectiveChannel> =
        effectiveChannel.getOptional("effectiveChannel")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailThreadGroupId(): Optional<String> =
        emailThreadGroupId.getOptional("emailThreadGroupId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailThreadMode(): Optional<String> = emailThreadMode.getOptional("emailThreadMode")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun embeddedImageUrl(): Optional<String> = embeddedImageUrl.getOptional("embeddedImageUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun eventUrl(): Optional<String> = eventUrl.getOptional("eventUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun hasConditional(): Optional<Boolean> = hasConditional.getOptional("hasConditional")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun hoursDelay(): Optional<Int> = hoursDelay.getOptional("hoursDelay")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isDeleted(): Optional<Boolean> = isDeleted.getOptional("isDeleted")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxPostAgeInDays(): Optional<Int> = maxPostAgeInDays.getOptional("maxPostAgeInDays")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun multiVariateMails(): Optional<List<MultiVariateMail>> =
        multiVariateMails.getOptional("multiVariateMails")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceStepType(): Optional<SequenceStepType> =
        sequenceStepType.getOptional("sequenceStepType")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun stepChannel(): Optional<StepChannel> = stepChannel.getOptional("stepChannel")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun stepLevelSentCount(): Optional<Int> = stepLevelSentCount.getOptional("stepLevelSentCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun stepLevelSuccessCount(): Optional<Int> =
        stepLevelSuccessCount.getOptional("stepLevelSuccessCount")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun stepOrdinal(): Optional<Int> = stepOrdinal.getOptional("stepOrdinal")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun uploadedFile(): Optional<String> = uploadedFile.getOptional("uploadedFile")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun uuid(): Optional<String> = uuid.getOptional("uuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun videoMessageTemplate(): Optional<String> =
        videoMessageTemplate.getOptional("videoMessageTemplate")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun videoMessageUrl(): Optional<String> = videoMessageUrl.getOptional("videoMessageURL")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun voiceMessageTemplate(): Optional<String> =
        voiceMessageTemplate.getOptional("voiceMessageTemplate")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun voiceMessageUrl(): Optional<String> = voiceMessageUrl.getOptional("voiceMessageURL")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun writeDynamicCompliment(): Optional<Boolean> =
        writeDynamicCompliment.getOptional("writeDynamicCompliment")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<Long> = id

    /**
     * Returns the raw JSON value of [condition].
     *
     * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("condition") @ExcludeMissing fun _condition(): JsonField<Condition> = condition

    /**
     * Returns the raw JSON value of [effectiveChannel].
     *
     * Unlike [effectiveChannel], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("effectiveChannel")
    @ExcludeMissing
    fun _effectiveChannel(): JsonField<EffectiveChannel> = effectiveChannel

    /**
     * Returns the raw JSON value of [emailThreadGroupId].
     *
     * Unlike [emailThreadGroupId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emailThreadGroupId")
    @ExcludeMissing
    fun _emailThreadGroupId(): JsonField<String> = emailThreadGroupId

    /**
     * Returns the raw JSON value of [emailThreadMode].
     *
     * Unlike [emailThreadMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("emailThreadMode")
    @ExcludeMissing
    fun _emailThreadMode(): JsonField<String> = emailThreadMode

    /**
     * Returns the raw JSON value of [embeddedImageUrl].
     *
     * Unlike [embeddedImageUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("embeddedImageUrl")
    @ExcludeMissing
    fun _embeddedImageUrl(): JsonField<String> = embeddedImageUrl

    /**
     * Returns the raw JSON value of [eventUrl].
     *
     * Unlike [eventUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("eventUrl") @ExcludeMissing fun _eventUrl(): JsonField<String> = eventUrl

    /**
     * Returns the raw JSON value of [hasConditional].
     *
     * Unlike [hasConditional], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("hasConditional")
    @ExcludeMissing
    fun _hasConditional(): JsonField<Boolean> = hasConditional

    /**
     * Returns the raw JSON value of [hoursDelay].
     *
     * Unlike [hoursDelay], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("hoursDelay") @ExcludeMissing fun _hoursDelay(): JsonField<Int> = hoursDelay

    /**
     * Returns the raw JSON value of [isDeleted].
     *
     * Unlike [isDeleted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isDeleted") @ExcludeMissing fun _isDeleted(): JsonField<Boolean> = isDeleted

    /**
     * Returns the raw JSON value of [maxPostAgeInDays].
     *
     * Unlike [maxPostAgeInDays], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("maxPostAgeInDays")
    @ExcludeMissing
    fun _maxPostAgeInDays(): JsonField<Int> = maxPostAgeInDays

    /**
     * Returns the raw JSON value of [multiVariateMails].
     *
     * Unlike [multiVariateMails], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("multiVariateMails")
    @ExcludeMissing
    fun _multiVariateMails(): JsonField<List<MultiVariateMail>> = multiVariateMails

    /**
     * Returns the raw JSON value of [sequenceStepType].
     *
     * Unlike [sequenceStepType], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("sequenceStepType")
    @ExcludeMissing
    fun _sequenceStepType(): JsonField<SequenceStepType> = sequenceStepType

    /**
     * Returns the raw JSON value of [stepChannel].
     *
     * Unlike [stepChannel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stepChannel")
    @ExcludeMissing
    fun _stepChannel(): JsonField<StepChannel> = stepChannel

    /**
     * Returns the raw JSON value of [stepLevelSentCount].
     *
     * Unlike [stepLevelSentCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("stepLevelSentCount")
    @ExcludeMissing
    fun _stepLevelSentCount(): JsonField<Int> = stepLevelSentCount

    /**
     * Returns the raw JSON value of [stepLevelSuccessCount].
     *
     * Unlike [stepLevelSuccessCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("stepLevelSuccessCount")
    @ExcludeMissing
    fun _stepLevelSuccessCount(): JsonField<Int> = stepLevelSuccessCount

    /**
     * Returns the raw JSON value of [stepOrdinal].
     *
     * Unlike [stepOrdinal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stepOrdinal") @ExcludeMissing fun _stepOrdinal(): JsonField<Int> = stepOrdinal

    /**
     * Returns the raw JSON value of [uploadedFile].
     *
     * Unlike [uploadedFile], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("uploadedFile")
    @ExcludeMissing
    fun _uploadedFile(): JsonField<String> = uploadedFile

    /**
     * Returns the raw JSON value of [uuid].
     *
     * Unlike [uuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("uuid") @ExcludeMissing fun _uuid(): JsonField<String> = uuid

    /**
     * Returns the raw JSON value of [videoMessageTemplate].
     *
     * Unlike [videoMessageTemplate], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("videoMessageTemplate")
    @ExcludeMissing
    fun _videoMessageTemplate(): JsonField<String> = videoMessageTemplate

    /**
     * Returns the raw JSON value of [videoMessageUrl].
     *
     * Unlike [videoMessageUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("videoMessageURL")
    @ExcludeMissing
    fun _videoMessageUrl(): JsonField<String> = videoMessageUrl

    /**
     * Returns the raw JSON value of [voiceMessageTemplate].
     *
     * Unlike [voiceMessageTemplate], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("voiceMessageTemplate")
    @ExcludeMissing
    fun _voiceMessageTemplate(): JsonField<String> = voiceMessageTemplate

    /**
     * Returns the raw JSON value of [voiceMessageUrl].
     *
     * Unlike [voiceMessageUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("voiceMessageURL")
    @ExcludeMissing
    fun _voiceMessageUrl(): JsonField<String> = voiceMessageUrl

    /**
     * Returns the raw JSON value of [writeDynamicCompliment].
     *
     * Unlike [writeDynamicCompliment], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("writeDynamicCompliment")
    @ExcludeMissing
    fun _writeDynamicCompliment(): JsonField<Boolean> = writeDynamicCompliment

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

        /** Returns a mutable builder for constructing an instance of [SequenceStep]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SequenceStep]. */
    class Builder internal constructor() {

        private var id: JsonField<Long> = JsonMissing.of()
        private var condition: JsonField<Condition> = JsonMissing.of()
        private var effectiveChannel: JsonField<EffectiveChannel> = JsonMissing.of()
        private var emailThreadGroupId: JsonField<String> = JsonMissing.of()
        private var emailThreadMode: JsonField<String> = JsonMissing.of()
        private var embeddedImageUrl: JsonField<String> = JsonMissing.of()
        private var eventUrl: JsonField<String> = JsonMissing.of()
        private var hasConditional: JsonField<Boolean> = JsonMissing.of()
        private var hoursDelay: JsonField<Int> = JsonMissing.of()
        private var isDeleted: JsonField<Boolean> = JsonMissing.of()
        private var maxPostAgeInDays: JsonField<Int> = JsonMissing.of()
        private var multiVariateMails: JsonField<MutableList<MultiVariateMail>>? = null
        private var sequenceStepType: JsonField<SequenceStepType> = JsonMissing.of()
        private var stepChannel: JsonField<StepChannel> = JsonMissing.of()
        private var stepLevelSentCount: JsonField<Int> = JsonMissing.of()
        private var stepLevelSuccessCount: JsonField<Int> = JsonMissing.of()
        private var stepOrdinal: JsonField<Int> = JsonMissing.of()
        private var uploadedFile: JsonField<String> = JsonMissing.of()
        private var uuid: JsonField<String> = JsonMissing.of()
        private var videoMessageTemplate: JsonField<String> = JsonMissing.of()
        private var videoMessageUrl: JsonField<String> = JsonMissing.of()
        private var voiceMessageTemplate: JsonField<String> = JsonMissing.of()
        private var voiceMessageUrl: JsonField<String> = JsonMissing.of()
        private var writeDynamicCompliment: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sequenceStep: SequenceStep) = apply {
            id = sequenceStep.id
            condition = sequenceStep.condition
            effectiveChannel = sequenceStep.effectiveChannel
            emailThreadGroupId = sequenceStep.emailThreadGroupId
            emailThreadMode = sequenceStep.emailThreadMode
            embeddedImageUrl = sequenceStep.embeddedImageUrl
            eventUrl = sequenceStep.eventUrl
            hasConditional = sequenceStep.hasConditional
            hoursDelay = sequenceStep.hoursDelay
            isDeleted = sequenceStep.isDeleted
            maxPostAgeInDays = sequenceStep.maxPostAgeInDays
            multiVariateMails = sequenceStep.multiVariateMails.map { it.toMutableList() }
            sequenceStepType = sequenceStep.sequenceStepType
            stepChannel = sequenceStep.stepChannel
            stepLevelSentCount = sequenceStep.stepLevelSentCount
            stepLevelSuccessCount = sequenceStep.stepLevelSuccessCount
            stepOrdinal = sequenceStep.stepOrdinal
            uploadedFile = sequenceStep.uploadedFile
            uuid = sequenceStep.uuid
            videoMessageTemplate = sequenceStep.videoMessageTemplate
            videoMessageUrl = sequenceStep.videoMessageUrl
            voiceMessageTemplate = sequenceStep.voiceMessageTemplate
            voiceMessageUrl = sequenceStep.voiceMessageUrl
            writeDynamicCompliment = sequenceStep.writeDynamicCompliment
            additionalProperties = sequenceStep.additionalProperties.toMutableMap()
        }

        fun id(id: Long) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [Long] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<Long>) = apply { this.id = id }

        fun condition(condition: Condition) = condition(JsonField.of(condition))

        /**
         * Sets [Builder.condition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.condition] with a well-typed [Condition] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun condition(condition: JsonField<Condition>) = apply { this.condition = condition }

        fun effectiveChannel(effectiveChannel: EffectiveChannel) =
            effectiveChannel(JsonField.of(effectiveChannel))

        /**
         * Sets [Builder.effectiveChannel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.effectiveChannel] with a well-typed [EffectiveChannel]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun effectiveChannel(effectiveChannel: JsonField<EffectiveChannel>) = apply {
            this.effectiveChannel = effectiveChannel
        }

        fun emailThreadGroupId(emailThreadGroupId: String) =
            emailThreadGroupId(JsonField.of(emailThreadGroupId))

        /**
         * Sets [Builder.emailThreadGroupId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailThreadGroupId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emailThreadGroupId(emailThreadGroupId: JsonField<String>) = apply {
            this.emailThreadGroupId = emailThreadGroupId
        }

        fun emailThreadMode(emailThreadMode: String) =
            emailThreadMode(JsonField.of(emailThreadMode))

        /**
         * Sets [Builder.emailThreadMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailThreadMode] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emailThreadMode(emailThreadMode: JsonField<String>) = apply {
            this.emailThreadMode = emailThreadMode
        }

        fun embeddedImageUrl(embeddedImageUrl: String) =
            embeddedImageUrl(JsonField.of(embeddedImageUrl))

        /**
         * Sets [Builder.embeddedImageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.embeddedImageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun embeddedImageUrl(embeddedImageUrl: JsonField<String>) = apply {
            this.embeddedImageUrl = embeddedImageUrl
        }

        fun eventUrl(eventUrl: String) = eventUrl(JsonField.of(eventUrl))

        /**
         * Sets [Builder.eventUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventUrl] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun eventUrl(eventUrl: JsonField<String>) = apply { this.eventUrl = eventUrl }

        fun hasConditional(hasConditional: Boolean) = hasConditional(JsonField.of(hasConditional))

        /**
         * Sets [Builder.hasConditional] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasConditional] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun hasConditional(hasConditional: JsonField<Boolean>) = apply {
            this.hasConditional = hasConditional
        }

        fun hoursDelay(hoursDelay: Int) = hoursDelay(JsonField.of(hoursDelay))

        /**
         * Sets [Builder.hoursDelay] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hoursDelay] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun hoursDelay(hoursDelay: JsonField<Int>) = apply { this.hoursDelay = hoursDelay }

        fun isDeleted(isDeleted: Boolean) = isDeleted(JsonField.of(isDeleted))

        /**
         * Sets [Builder.isDeleted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isDeleted] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isDeleted(isDeleted: JsonField<Boolean>) = apply { this.isDeleted = isDeleted }

        fun maxPostAgeInDays(maxPostAgeInDays: Int) =
            maxPostAgeInDays(JsonField.of(maxPostAgeInDays))

        /**
         * Sets [Builder.maxPostAgeInDays] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxPostAgeInDays] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxPostAgeInDays(maxPostAgeInDays: JsonField<Int>) = apply {
            this.maxPostAgeInDays = maxPostAgeInDays
        }

        fun multiVariateMails(multiVariateMails: List<MultiVariateMail>) =
            multiVariateMails(JsonField.of(multiVariateMails))

        /**
         * Sets [Builder.multiVariateMails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiVariateMails] with a well-typed
         * `List<MultiVariateMail>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun multiVariateMails(multiVariateMails: JsonField<List<MultiVariateMail>>) = apply {
            this.multiVariateMails = multiVariateMails.map { it.toMutableList() }
        }

        /**
         * Adds a single [MultiVariateMail] to [multiVariateMails].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMultiVariateMail(multiVariateMail: MultiVariateMail) = apply {
            multiVariateMails =
                (multiVariateMails ?: JsonField.of(mutableListOf())).also {
                    checkKnown("multiVariateMails", it).add(multiVariateMail)
                }
        }

        fun sequenceStepType(sequenceStepType: SequenceStepType) =
            sequenceStepType(JsonField.of(sequenceStepType))

        /**
         * Sets [Builder.sequenceStepType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceStepType] with a well-typed [SequenceStepType]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun sequenceStepType(sequenceStepType: JsonField<SequenceStepType>) = apply {
            this.sequenceStepType = sequenceStepType
        }

        fun stepChannel(stepChannel: StepChannel) = stepChannel(JsonField.of(stepChannel))

        /**
         * Sets [Builder.stepChannel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stepChannel] with a well-typed [StepChannel] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stepChannel(stepChannel: JsonField<StepChannel>) = apply {
            this.stepChannel = stepChannel
        }

        fun stepLevelSentCount(stepLevelSentCount: Int) =
            stepLevelSentCount(JsonField.of(stepLevelSentCount))

        /**
         * Sets [Builder.stepLevelSentCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stepLevelSentCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stepLevelSentCount(stepLevelSentCount: JsonField<Int>) = apply {
            this.stepLevelSentCount = stepLevelSentCount
        }

        fun stepLevelSuccessCount(stepLevelSuccessCount: Int) =
            stepLevelSuccessCount(JsonField.of(stepLevelSuccessCount))

        /**
         * Sets [Builder.stepLevelSuccessCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stepLevelSuccessCount] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stepLevelSuccessCount(stepLevelSuccessCount: JsonField<Int>) = apply {
            this.stepLevelSuccessCount = stepLevelSuccessCount
        }

        fun stepOrdinal(stepOrdinal: Int) = stepOrdinal(JsonField.of(stepOrdinal))

        /**
         * Sets [Builder.stepOrdinal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stepOrdinal] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun stepOrdinal(stepOrdinal: JsonField<Int>) = apply { this.stepOrdinal = stepOrdinal }

        fun uploadedFile(uploadedFile: String) = uploadedFile(JsonField.of(uploadedFile))

        /**
         * Sets [Builder.uploadedFile] to an arbitrary JSON value.
         *
         * You should usually call [Builder.uploadedFile] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun uploadedFile(uploadedFile: JsonField<String>) = apply {
            this.uploadedFile = uploadedFile
        }

        fun uuid(uuid: String) = uuid(JsonField.of(uuid))

        /**
         * Sets [Builder.uuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.uuid] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun uuid(uuid: JsonField<String>) = apply { this.uuid = uuid }

        fun videoMessageTemplate(videoMessageTemplate: String) =
            videoMessageTemplate(JsonField.of(videoMessageTemplate))

        /**
         * Sets [Builder.videoMessageTemplate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.videoMessageTemplate] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun videoMessageTemplate(videoMessageTemplate: JsonField<String>) = apply {
            this.videoMessageTemplate = videoMessageTemplate
        }

        fun videoMessageUrl(videoMessageUrl: String) =
            videoMessageUrl(JsonField.of(videoMessageUrl))

        /**
         * Sets [Builder.videoMessageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.videoMessageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun videoMessageUrl(videoMessageUrl: JsonField<String>) = apply {
            this.videoMessageUrl = videoMessageUrl
        }

        fun voiceMessageTemplate(voiceMessageTemplate: String) =
            voiceMessageTemplate(JsonField.of(voiceMessageTemplate))

        /**
         * Sets [Builder.voiceMessageTemplate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceMessageTemplate] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun voiceMessageTemplate(voiceMessageTemplate: JsonField<String>) = apply {
            this.voiceMessageTemplate = voiceMessageTemplate
        }

        fun voiceMessageUrl(voiceMessageUrl: String) =
            voiceMessageUrl(JsonField.of(voiceMessageUrl))

        /**
         * Sets [Builder.voiceMessageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceMessageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun voiceMessageUrl(voiceMessageUrl: JsonField<String>) = apply {
            this.voiceMessageUrl = voiceMessageUrl
        }

        fun writeDynamicCompliment(writeDynamicCompliment: Boolean) =
            writeDynamicCompliment(JsonField.of(writeDynamicCompliment))

        /**
         * Sets [Builder.writeDynamicCompliment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.writeDynamicCompliment] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun writeDynamicCompliment(writeDynamicCompliment: JsonField<Boolean>) = apply {
            this.writeDynamicCompliment = writeDynamicCompliment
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
         * Returns an immutable instance of [SequenceStep].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SequenceStep =
            SequenceStep(
                id,
                condition,
                effectiveChannel,
                emailThreadGroupId,
                emailThreadMode,
                embeddedImageUrl,
                eventUrl,
                hasConditional,
                hoursDelay,
                isDeleted,
                maxPostAgeInDays,
                (multiVariateMails ?: JsonMissing.of()).map { it.toImmutable() },
                sequenceStepType,
                stepChannel,
                stepLevelSentCount,
                stepLevelSuccessCount,
                stepOrdinal,
                uploadedFile,
                uuid,
                videoMessageTemplate,
                videoMessageUrl,
                voiceMessageTemplate,
                voiceMessageUrl,
                writeDynamicCompliment,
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
    fun validate(): SequenceStep = apply {
        if (validated) {
            return@apply
        }

        id()
        condition().ifPresent { it.validate() }
        effectiveChannel().ifPresent { it.validate() }
        emailThreadGroupId()
        emailThreadMode()
        embeddedImageUrl()
        eventUrl()
        hasConditional()
        hoursDelay()
        isDeleted()
        maxPostAgeInDays()
        multiVariateMails().ifPresent { it.forEach { it.validate() } }
        sequenceStepType().ifPresent { it.validate() }
        stepChannel().ifPresent { it.validate() }
        stepLevelSentCount()
        stepLevelSuccessCount()
        stepOrdinal()
        uploadedFile()
        uuid()
        videoMessageTemplate()
        videoMessageUrl()
        voiceMessageTemplate()
        voiceMessageUrl()
        writeDynamicCompliment()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (condition.asKnown().getOrNull()?.validity() ?: 0) +
            (effectiveChannel.asKnown().getOrNull()?.validity() ?: 0) +
            (if (emailThreadGroupId.asKnown().isPresent) 1 else 0) +
            (if (emailThreadMode.asKnown().isPresent) 1 else 0) +
            (if (embeddedImageUrl.asKnown().isPresent) 1 else 0) +
            (if (eventUrl.asKnown().isPresent) 1 else 0) +
            (if (hasConditional.asKnown().isPresent) 1 else 0) +
            (if (hoursDelay.asKnown().isPresent) 1 else 0) +
            (if (isDeleted.asKnown().isPresent) 1 else 0) +
            (if (maxPostAgeInDays.asKnown().isPresent) 1 else 0) +
            (multiVariateMails.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (sequenceStepType.asKnown().getOrNull()?.validity() ?: 0) +
            (stepChannel.asKnown().getOrNull()?.validity() ?: 0) +
            (if (stepLevelSentCount.asKnown().isPresent) 1 else 0) +
            (if (stepLevelSuccessCount.asKnown().isPresent) 1 else 0) +
            (if (stepOrdinal.asKnown().isPresent) 1 else 0) +
            (if (uploadedFile.asKnown().isPresent) 1 else 0) +
            (if (uuid.asKnown().isPresent) 1 else 0) +
            (if (videoMessageTemplate.asKnown().isPresent) 1 else 0) +
            (if (videoMessageUrl.asKnown().isPresent) 1 else 0) +
            (if (voiceMessageTemplate.asKnown().isPresent) 1 else 0) +
            (if (voiceMessageUrl.asKnown().isPresent) 1 else 0) +
            (if (writeDynamicCompliment.asKnown().isPresent) 1 else 0)

    class Condition @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val CONNECTION_ACCEPTANCE = of("CONNECTION_ACCEPTANCE")

            @JvmStatic fun of(value: String) = Condition(JsonField.of(value))
        }

        /** An enum containing [Condition]'s known values. */
        enum class Known {
            CONNECTION_ACCEPTANCE
        }

        /**
         * An enum containing [Condition]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Condition] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CONNECTION_ACCEPTANCE,
            /**
             * An enum member indicating that [Condition] was instantiated with an unknown value.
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
                CONNECTION_ACCEPTANCE -> Value.CONNECTION_ACCEPTANCE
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
                CONNECTION_ACCEPTANCE -> Known.CONNECTION_ACCEPTANCE
                else -> throw SalesrobotDocsInvalidDataException("Unknown Condition: $value")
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
        fun validate(): Condition = apply {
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

            return other is Condition && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class EffectiveChannel @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val LINKEDIN = of("LINKEDIN")

            @JvmField val EMAIL = of("EMAIL")

            @JvmStatic fun of(value: String) = EffectiveChannel(JsonField.of(value))
        }

        /** An enum containing [EffectiveChannel]'s known values. */
        enum class Known {
            LINKEDIN,
            EMAIL,
        }

        /**
         * An enum containing [EffectiveChannel]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EffectiveChannel] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LINKEDIN,
            EMAIL,
            /**
             * An enum member indicating that [EffectiveChannel] was instantiated with an unknown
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
                LINKEDIN -> Value.LINKEDIN
                EMAIL -> Value.EMAIL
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
                LINKEDIN -> Known.LINKEDIN
                EMAIL -> Known.EMAIL
                else -> throw SalesrobotDocsInvalidDataException("Unknown EffectiveChannel: $value")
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
        fun validate(): EffectiveChannel = apply {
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

            return other is EffectiveChannel && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class MultiVariateMail
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<Long>,
        private val abTestVariantSentCount: JsonField<Int>,
        private val abTestVariantSuccessCount: JsonField<Int>,
        private val aiVariableId: JsonField<Long>,
        private val aiVariableIds: JsonField<List<Long>>,
        private val aiVariableName: JsonField<String>,
        private val aiVariableNames: JsonField<List<String>>,
        private val body: JsonField<String>,
        private val inMailVariant: JsonField<Boolean>,
        private val mappedAiVariableIds: JsonField<String>,
        private val mappedAiVariableNames: JsonField<String>,
        private val mergeComplete: JsonField<Boolean>,
        private val ordinal: JsonField<Int>,
        private val smartCommentVariableId: JsonField<Long>,
        private val smartCommentVariableName: JsonField<String>,
        private val subject: JsonField<String>,
        private val uuid: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("abTestVariantSentCount")
            @ExcludeMissing
            abTestVariantSentCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("abTestVariantSuccessCount")
            @ExcludeMissing
            abTestVariantSuccessCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("aiVariableId")
            @ExcludeMissing
            aiVariableId: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("aiVariableIds")
            @ExcludeMissing
            aiVariableIds: JsonField<List<Long>> = JsonMissing.of(),
            @JsonProperty("aiVariableName")
            @ExcludeMissing
            aiVariableName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("aiVariableNames")
            @ExcludeMissing
            aiVariableNames: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("body") @ExcludeMissing body: JsonField<String> = JsonMissing.of(),
            @JsonProperty("inMailVariant")
            @ExcludeMissing
            inMailVariant: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("mappedAiVariableIds")
            @ExcludeMissing
            mappedAiVariableIds: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mappedAiVariableNames")
            @ExcludeMissing
            mappedAiVariableNames: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mergeComplete")
            @ExcludeMissing
            mergeComplete: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("ordinal") @ExcludeMissing ordinal: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("smartCommentVariableId")
            @ExcludeMissing
            smartCommentVariableId: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("smartCommentVariableName")
            @ExcludeMissing
            smartCommentVariableName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("subject") @ExcludeMissing subject: JsonField<String> = JsonMissing.of(),
            @JsonProperty("uuid") @ExcludeMissing uuid: JsonField<String> = JsonMissing.of(),
        ) : this(
            id,
            abTestVariantSentCount,
            abTestVariantSuccessCount,
            aiVariableId,
            aiVariableIds,
            aiVariableName,
            aiVariableNames,
            body,
            inMailVariant,
            mappedAiVariableIds,
            mappedAiVariableNames,
            mergeComplete,
            ordinal,
            smartCommentVariableId,
            smartCommentVariableName,
            subject,
            uuid,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun id(): Optional<Long> = id.getOptional("id")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun abTestVariantSentCount(): Optional<Int> =
            abTestVariantSentCount.getOptional("abTestVariantSentCount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun abTestVariantSuccessCount(): Optional<Int> =
            abTestVariantSuccessCount.getOptional("abTestVariantSuccessCount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun aiVariableId(): Optional<Long> = aiVariableId.getOptional("aiVariableId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun aiVariableIds(): Optional<List<Long>> = aiVariableIds.getOptional("aiVariableIds")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun aiVariableName(): Optional<String> = aiVariableName.getOptional("aiVariableName")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun aiVariableNames(): Optional<List<String>> =
            aiVariableNames.getOptional("aiVariableNames")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun body(): Optional<String> = body.getOptional("body")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun inMailVariant(): Optional<Boolean> = inMailVariant.getOptional("inMailVariant")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun mappedAiVariableIds(): Optional<String> =
            mappedAiVariableIds.getOptional("mappedAiVariableIds")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun mappedAiVariableNames(): Optional<String> =
            mappedAiVariableNames.getOptional("mappedAiVariableNames")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun mergeComplete(): Optional<Boolean> = mergeComplete.getOptional("mergeComplete")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun ordinal(): Optional<Int> = ordinal.getOptional("ordinal")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun smartCommentVariableId(): Optional<Long> =
            smartCommentVariableId.getOptional("smartCommentVariableId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun smartCommentVariableName(): Optional<String> =
            smartCommentVariableName.getOptional("smartCommentVariableName")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun subject(): Optional<String> = subject.getOptional("subject")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun uuid(): Optional<String> = uuid.getOptional("uuid")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<Long> = id

        /**
         * Returns the raw JSON value of [abTestVariantSentCount].
         *
         * Unlike [abTestVariantSentCount], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("abTestVariantSentCount")
        @ExcludeMissing
        fun _abTestVariantSentCount(): JsonField<Int> = abTestVariantSentCount

        /**
         * Returns the raw JSON value of [abTestVariantSuccessCount].
         *
         * Unlike [abTestVariantSuccessCount], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("abTestVariantSuccessCount")
        @ExcludeMissing
        fun _abTestVariantSuccessCount(): JsonField<Int> = abTestVariantSuccessCount

        /**
         * Returns the raw JSON value of [aiVariableId].
         *
         * Unlike [aiVariableId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("aiVariableId")
        @ExcludeMissing
        fun _aiVariableId(): JsonField<Long> = aiVariableId

        /**
         * Returns the raw JSON value of [aiVariableIds].
         *
         * Unlike [aiVariableIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("aiVariableIds")
        @ExcludeMissing
        fun _aiVariableIds(): JsonField<List<Long>> = aiVariableIds

        /**
         * Returns the raw JSON value of [aiVariableName].
         *
         * Unlike [aiVariableName], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("aiVariableName")
        @ExcludeMissing
        fun _aiVariableName(): JsonField<String> = aiVariableName

        /**
         * Returns the raw JSON value of [aiVariableNames].
         *
         * Unlike [aiVariableNames], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("aiVariableNames")
        @ExcludeMissing
        fun _aiVariableNames(): JsonField<List<String>> = aiVariableNames

        /**
         * Returns the raw JSON value of [body].
         *
         * Unlike [body], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

        /**
         * Returns the raw JSON value of [inMailVariant].
         *
         * Unlike [inMailVariant], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("inMailVariant")
        @ExcludeMissing
        fun _inMailVariant(): JsonField<Boolean> = inMailVariant

        /**
         * Returns the raw JSON value of [mappedAiVariableIds].
         *
         * Unlike [mappedAiVariableIds], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("mappedAiVariableIds")
        @ExcludeMissing
        fun _mappedAiVariableIds(): JsonField<String> = mappedAiVariableIds

        /**
         * Returns the raw JSON value of [mappedAiVariableNames].
         *
         * Unlike [mappedAiVariableNames], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("mappedAiVariableNames")
        @ExcludeMissing
        fun _mappedAiVariableNames(): JsonField<String> = mappedAiVariableNames

        /**
         * Returns the raw JSON value of [mergeComplete].
         *
         * Unlike [mergeComplete], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("mergeComplete")
        @ExcludeMissing
        fun _mergeComplete(): JsonField<Boolean> = mergeComplete

        /**
         * Returns the raw JSON value of [ordinal].
         *
         * Unlike [ordinal], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ordinal") @ExcludeMissing fun _ordinal(): JsonField<Int> = ordinal

        /**
         * Returns the raw JSON value of [smartCommentVariableId].
         *
         * Unlike [smartCommentVariableId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("smartCommentVariableId")
        @ExcludeMissing
        fun _smartCommentVariableId(): JsonField<Long> = smartCommentVariableId

        /**
         * Returns the raw JSON value of [smartCommentVariableName].
         *
         * Unlike [smartCommentVariableName], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("smartCommentVariableName")
        @ExcludeMissing
        fun _smartCommentVariableName(): JsonField<String> = smartCommentVariableName

        /**
         * Returns the raw JSON value of [subject].
         *
         * Unlike [subject], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("subject") @ExcludeMissing fun _subject(): JsonField<String> = subject

        /**
         * Returns the raw JSON value of [uuid].
         *
         * Unlike [uuid], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("uuid") @ExcludeMissing fun _uuid(): JsonField<String> = uuid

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

            /** Returns a mutable builder for constructing an instance of [MultiVariateMail]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [MultiVariateMail]. */
        class Builder internal constructor() {

            private var id: JsonField<Long> = JsonMissing.of()
            private var abTestVariantSentCount: JsonField<Int> = JsonMissing.of()
            private var abTestVariantSuccessCount: JsonField<Int> = JsonMissing.of()
            private var aiVariableId: JsonField<Long> = JsonMissing.of()
            private var aiVariableIds: JsonField<MutableList<Long>>? = null
            private var aiVariableName: JsonField<String> = JsonMissing.of()
            private var aiVariableNames: JsonField<MutableList<String>>? = null
            private var body: JsonField<String> = JsonMissing.of()
            private var inMailVariant: JsonField<Boolean> = JsonMissing.of()
            private var mappedAiVariableIds: JsonField<String> = JsonMissing.of()
            private var mappedAiVariableNames: JsonField<String> = JsonMissing.of()
            private var mergeComplete: JsonField<Boolean> = JsonMissing.of()
            private var ordinal: JsonField<Int> = JsonMissing.of()
            private var smartCommentVariableId: JsonField<Long> = JsonMissing.of()
            private var smartCommentVariableName: JsonField<String> = JsonMissing.of()
            private var subject: JsonField<String> = JsonMissing.of()
            private var uuid: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(multiVariateMail: MultiVariateMail) = apply {
                id = multiVariateMail.id
                abTestVariantSentCount = multiVariateMail.abTestVariantSentCount
                abTestVariantSuccessCount = multiVariateMail.abTestVariantSuccessCount
                aiVariableId = multiVariateMail.aiVariableId
                aiVariableIds = multiVariateMail.aiVariableIds.map { it.toMutableList() }
                aiVariableName = multiVariateMail.aiVariableName
                aiVariableNames = multiVariateMail.aiVariableNames.map { it.toMutableList() }
                body = multiVariateMail.body
                inMailVariant = multiVariateMail.inMailVariant
                mappedAiVariableIds = multiVariateMail.mappedAiVariableIds
                mappedAiVariableNames = multiVariateMail.mappedAiVariableNames
                mergeComplete = multiVariateMail.mergeComplete
                ordinal = multiVariateMail.ordinal
                smartCommentVariableId = multiVariateMail.smartCommentVariableId
                smartCommentVariableName = multiVariateMail.smartCommentVariableName
                subject = multiVariateMail.subject
                uuid = multiVariateMail.uuid
                additionalProperties = multiVariateMail.additionalProperties.toMutableMap()
            }

            fun id(id: Long) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<Long>) = apply { this.id = id }

            fun abTestVariantSentCount(abTestVariantSentCount: Int) =
                abTestVariantSentCount(JsonField.of(abTestVariantSentCount))

            /**
             * Sets [Builder.abTestVariantSentCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.abTestVariantSentCount] with a well-typed [Int]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun abTestVariantSentCount(abTestVariantSentCount: JsonField<Int>) = apply {
                this.abTestVariantSentCount = abTestVariantSentCount
            }

            fun abTestVariantSuccessCount(abTestVariantSuccessCount: Int) =
                abTestVariantSuccessCount(JsonField.of(abTestVariantSuccessCount))

            /**
             * Sets [Builder.abTestVariantSuccessCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.abTestVariantSuccessCount] with a well-typed [Int]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun abTestVariantSuccessCount(abTestVariantSuccessCount: JsonField<Int>) = apply {
                this.abTestVariantSuccessCount = abTestVariantSuccessCount
            }

            fun aiVariableId(aiVariableId: Long) = aiVariableId(JsonField.of(aiVariableId))

            /**
             * Sets [Builder.aiVariableId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aiVariableId] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun aiVariableId(aiVariableId: JsonField<Long>) = apply {
                this.aiVariableId = aiVariableId
            }

            fun aiVariableIds(aiVariableIds: List<Long>) =
                aiVariableIds(JsonField.of(aiVariableIds))

            /**
             * Sets [Builder.aiVariableIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aiVariableIds] with a well-typed `List<Long>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun aiVariableIds(aiVariableIds: JsonField<List<Long>>) = apply {
                this.aiVariableIds = aiVariableIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [aiVariableIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAiVariableId(aiVariableId: Long) = apply {
                aiVariableIds =
                    (aiVariableIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("aiVariableIds", it).add(aiVariableId)
                    }
            }

            fun aiVariableName(aiVariableName: String) =
                aiVariableName(JsonField.of(aiVariableName))

            /**
             * Sets [Builder.aiVariableName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aiVariableName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun aiVariableName(aiVariableName: JsonField<String>) = apply {
                this.aiVariableName = aiVariableName
            }

            fun aiVariableNames(aiVariableNames: List<String>) =
                aiVariableNames(JsonField.of(aiVariableNames))

            /**
             * Sets [Builder.aiVariableNames] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aiVariableNames] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun aiVariableNames(aiVariableNames: JsonField<List<String>>) = apply {
                this.aiVariableNames = aiVariableNames.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [aiVariableNames].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAiVariableName(aiVariableName: String) = apply {
                aiVariableNames =
                    (aiVariableNames ?: JsonField.of(mutableListOf())).also {
                        checkKnown("aiVariableNames", it).add(aiVariableName)
                    }
            }

            fun body(body: String) = body(JsonField.of(body))

            /**
             * Sets [Builder.body] to an arbitrary JSON value.
             *
             * You should usually call [Builder.body] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun body(body: JsonField<String>) = apply { this.body = body }

            fun inMailVariant(inMailVariant: Boolean) = inMailVariant(JsonField.of(inMailVariant))

            /**
             * Sets [Builder.inMailVariant] to an arbitrary JSON value.
             *
             * You should usually call [Builder.inMailVariant] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun inMailVariant(inMailVariant: JsonField<Boolean>) = apply {
                this.inMailVariant = inMailVariant
            }

            fun mappedAiVariableIds(mappedAiVariableIds: String) =
                mappedAiVariableIds(JsonField.of(mappedAiVariableIds))

            /**
             * Sets [Builder.mappedAiVariableIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mappedAiVariableIds] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun mappedAiVariableIds(mappedAiVariableIds: JsonField<String>) = apply {
                this.mappedAiVariableIds = mappedAiVariableIds
            }

            fun mappedAiVariableNames(mappedAiVariableNames: String) =
                mappedAiVariableNames(JsonField.of(mappedAiVariableNames))

            /**
             * Sets [Builder.mappedAiVariableNames] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mappedAiVariableNames] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun mappedAiVariableNames(mappedAiVariableNames: JsonField<String>) = apply {
                this.mappedAiVariableNames = mappedAiVariableNames
            }

            fun mergeComplete(mergeComplete: Boolean) = mergeComplete(JsonField.of(mergeComplete))

            /**
             * Sets [Builder.mergeComplete] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mergeComplete] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mergeComplete(mergeComplete: JsonField<Boolean>) = apply {
                this.mergeComplete = mergeComplete
            }

            fun ordinal(ordinal: Int) = ordinal(JsonField.of(ordinal))

            /**
             * Sets [Builder.ordinal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ordinal] with a well-typed [Int] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun ordinal(ordinal: JsonField<Int>) = apply { this.ordinal = ordinal }

            fun smartCommentVariableId(smartCommentVariableId: Long) =
                smartCommentVariableId(JsonField.of(smartCommentVariableId))

            /**
             * Sets [Builder.smartCommentVariableId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.smartCommentVariableId] with a well-typed [Long]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun smartCommentVariableId(smartCommentVariableId: JsonField<Long>) = apply {
                this.smartCommentVariableId = smartCommentVariableId
            }

            fun smartCommentVariableName(smartCommentVariableName: String) =
                smartCommentVariableName(JsonField.of(smartCommentVariableName))

            /**
             * Sets [Builder.smartCommentVariableName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.smartCommentVariableName] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun smartCommentVariableName(smartCommentVariableName: JsonField<String>) = apply {
                this.smartCommentVariableName = smartCommentVariableName
            }

            fun subject(subject: String) = subject(JsonField.of(subject))

            /**
             * Sets [Builder.subject] to an arbitrary JSON value.
             *
             * You should usually call [Builder.subject] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun subject(subject: JsonField<String>) = apply { this.subject = subject }

            fun uuid(uuid: String) = uuid(JsonField.of(uuid))

            /**
             * Sets [Builder.uuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.uuid] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun uuid(uuid: JsonField<String>) = apply { this.uuid = uuid }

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
             * Returns an immutable instance of [MultiVariateMail].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): MultiVariateMail =
                MultiVariateMail(
                    id,
                    abTestVariantSentCount,
                    abTestVariantSuccessCount,
                    aiVariableId,
                    (aiVariableIds ?: JsonMissing.of()).map { it.toImmutable() },
                    aiVariableName,
                    (aiVariableNames ?: JsonMissing.of()).map { it.toImmutable() },
                    body,
                    inMailVariant,
                    mappedAiVariableIds,
                    mappedAiVariableNames,
                    mergeComplete,
                    ordinal,
                    smartCommentVariableId,
                    smartCommentVariableName,
                    subject,
                    uuid,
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
        fun validate(): MultiVariateMail = apply {
            if (validated) {
                return@apply
            }

            id()
            abTestVariantSentCount()
            abTestVariantSuccessCount()
            aiVariableId()
            aiVariableIds()
            aiVariableName()
            aiVariableNames()
            body()
            inMailVariant()
            mappedAiVariableIds()
            mappedAiVariableNames()
            mergeComplete()
            ordinal()
            smartCommentVariableId()
            smartCommentVariableName()
            subject()
            uuid()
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
                (if (abTestVariantSentCount.asKnown().isPresent) 1 else 0) +
                (if (abTestVariantSuccessCount.asKnown().isPresent) 1 else 0) +
                (if (aiVariableId.asKnown().isPresent) 1 else 0) +
                (aiVariableIds.asKnown().getOrNull()?.size ?: 0) +
                (if (aiVariableName.asKnown().isPresent) 1 else 0) +
                (aiVariableNames.asKnown().getOrNull()?.size ?: 0) +
                (if (body.asKnown().isPresent) 1 else 0) +
                (if (inMailVariant.asKnown().isPresent) 1 else 0) +
                (if (mappedAiVariableIds.asKnown().isPresent) 1 else 0) +
                (if (mappedAiVariableNames.asKnown().isPresent) 1 else 0) +
                (if (mergeComplete.asKnown().isPresent) 1 else 0) +
                (if (ordinal.asKnown().isPresent) 1 else 0) +
                (if (smartCommentVariableId.asKnown().isPresent) 1 else 0) +
                (if (smartCommentVariableName.asKnown().isPresent) 1 else 0) +
                (if (subject.asKnown().isPresent) 1 else 0) +
                (if (uuid.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is MultiVariateMail &&
                id == other.id &&
                abTestVariantSentCount == other.abTestVariantSentCount &&
                abTestVariantSuccessCount == other.abTestVariantSuccessCount &&
                aiVariableId == other.aiVariableId &&
                aiVariableIds == other.aiVariableIds &&
                aiVariableName == other.aiVariableName &&
                aiVariableNames == other.aiVariableNames &&
                body == other.body &&
                inMailVariant == other.inMailVariant &&
                mappedAiVariableIds == other.mappedAiVariableIds &&
                mappedAiVariableNames == other.mappedAiVariableNames &&
                mergeComplete == other.mergeComplete &&
                ordinal == other.ordinal &&
                smartCommentVariableId == other.smartCommentVariableId &&
                smartCommentVariableName == other.smartCommentVariableName &&
                subject == other.subject &&
                uuid == other.uuid &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                abTestVariantSentCount,
                abTestVariantSuccessCount,
                aiVariableId,
                aiVariableIds,
                aiVariableName,
                aiVariableNames,
                body,
                inMailVariant,
                mappedAiVariableIds,
                mappedAiVariableNames,
                mergeComplete,
                ordinal,
                smartCommentVariableId,
                smartCommentVariableName,
                subject,
                uuid,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "MultiVariateMail{id=$id, abTestVariantSentCount=$abTestVariantSentCount, abTestVariantSuccessCount=$abTestVariantSuccessCount, aiVariableId=$aiVariableId, aiVariableIds=$aiVariableIds, aiVariableName=$aiVariableName, aiVariableNames=$aiVariableNames, body=$body, inMailVariant=$inMailVariant, mappedAiVariableIds=$mappedAiVariableIds, mappedAiVariableNames=$mappedAiVariableNames, mergeComplete=$mergeComplete, ordinal=$ordinal, smartCommentVariableId=$smartCommentVariableId, smartCommentVariableName=$smartCommentVariableName, subject=$subject, uuid=$uuid, additionalProperties=$additionalProperties}"
    }

    class SequenceStepType @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val VIEW_PROFILE = of("VIEW_PROFILE")

            @JvmField val SEND_CONNECTION_REQUEST = of("SEND_CONNECTION_REQUEST")

            @JvmField val SEND_CONNECTION_REQUEST_BROWSER = of("SEND_CONNECTION_REQUEST_BROWSER")

            @JvmField val SEND_CONNECTION_USING_EMAIL = of("SEND_CONNECTION_USING_EMAIL")

            @JvmField val SEND_MESSAGE = of("SEND_MESSAGE")

            @JvmField val SEND_VOICE_MESSAGE = of("SEND_VOICE_MESSAGE")

            @JvmField val SEND_VIDEO_MESSAGE = of("SEND_VIDEO_MESSAGE")

            @JvmField val FOLLOW = of("FOLLOW")

            @JvmField val ENDORSE = of("ENDORSE")

            @JvmField val LIKE_POST = of("LIKE_POST")

            @JvmField val LIKE_AND_COMMENT = of("LIKE_AND_COMMENT")

            @JvmField val SEND_MESSAGE_IN_MAIL = of("SEND_MESSAGE_IN_MAIL")

            @JvmField val SEND_EMAIL = of("SEND_EMAIL")

            @JvmField val SEND_MESSAGE_USING_GROUP = of("SEND_MESSAGE_USING_GROUP")

            @JvmField val SEND_MESSAGE_USING_EVENT = of("SEND_MESSAGE_USING_EVENT")

            @JvmField val WITHDRAW_CONNECTION_REQUEST = of("WITHDRAW_CONNECTION_REQUEST")

            @JvmField val INVITE_TO_EVENT = of("INVITE_TO_EVENT")

            @JvmStatic fun of(value: String) = SequenceStepType(JsonField.of(value))
        }

        /** An enum containing [SequenceStepType]'s known values. */
        enum class Known {
            VIEW_PROFILE,
            SEND_CONNECTION_REQUEST,
            SEND_CONNECTION_REQUEST_BROWSER,
            SEND_CONNECTION_USING_EMAIL,
            SEND_MESSAGE,
            SEND_VOICE_MESSAGE,
            SEND_VIDEO_MESSAGE,
            FOLLOW,
            ENDORSE,
            LIKE_POST,
            LIKE_AND_COMMENT,
            SEND_MESSAGE_IN_MAIL,
            SEND_EMAIL,
            SEND_MESSAGE_USING_GROUP,
            SEND_MESSAGE_USING_EVENT,
            WITHDRAW_CONNECTION_REQUEST,
            INVITE_TO_EVENT,
        }

        /**
         * An enum containing [SequenceStepType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SequenceStepType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            VIEW_PROFILE,
            SEND_CONNECTION_REQUEST,
            SEND_CONNECTION_REQUEST_BROWSER,
            SEND_CONNECTION_USING_EMAIL,
            SEND_MESSAGE,
            SEND_VOICE_MESSAGE,
            SEND_VIDEO_MESSAGE,
            FOLLOW,
            ENDORSE,
            LIKE_POST,
            LIKE_AND_COMMENT,
            SEND_MESSAGE_IN_MAIL,
            SEND_EMAIL,
            SEND_MESSAGE_USING_GROUP,
            SEND_MESSAGE_USING_EVENT,
            WITHDRAW_CONNECTION_REQUEST,
            INVITE_TO_EVENT,
            /**
             * An enum member indicating that [SequenceStepType] was instantiated with an unknown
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
                VIEW_PROFILE -> Value.VIEW_PROFILE
                SEND_CONNECTION_REQUEST -> Value.SEND_CONNECTION_REQUEST
                SEND_CONNECTION_REQUEST_BROWSER -> Value.SEND_CONNECTION_REQUEST_BROWSER
                SEND_CONNECTION_USING_EMAIL -> Value.SEND_CONNECTION_USING_EMAIL
                SEND_MESSAGE -> Value.SEND_MESSAGE
                SEND_VOICE_MESSAGE -> Value.SEND_VOICE_MESSAGE
                SEND_VIDEO_MESSAGE -> Value.SEND_VIDEO_MESSAGE
                FOLLOW -> Value.FOLLOW
                ENDORSE -> Value.ENDORSE
                LIKE_POST -> Value.LIKE_POST
                LIKE_AND_COMMENT -> Value.LIKE_AND_COMMENT
                SEND_MESSAGE_IN_MAIL -> Value.SEND_MESSAGE_IN_MAIL
                SEND_EMAIL -> Value.SEND_EMAIL
                SEND_MESSAGE_USING_GROUP -> Value.SEND_MESSAGE_USING_GROUP
                SEND_MESSAGE_USING_EVENT -> Value.SEND_MESSAGE_USING_EVENT
                WITHDRAW_CONNECTION_REQUEST -> Value.WITHDRAW_CONNECTION_REQUEST
                INVITE_TO_EVENT -> Value.INVITE_TO_EVENT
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
                VIEW_PROFILE -> Known.VIEW_PROFILE
                SEND_CONNECTION_REQUEST -> Known.SEND_CONNECTION_REQUEST
                SEND_CONNECTION_REQUEST_BROWSER -> Known.SEND_CONNECTION_REQUEST_BROWSER
                SEND_CONNECTION_USING_EMAIL -> Known.SEND_CONNECTION_USING_EMAIL
                SEND_MESSAGE -> Known.SEND_MESSAGE
                SEND_VOICE_MESSAGE -> Known.SEND_VOICE_MESSAGE
                SEND_VIDEO_MESSAGE -> Known.SEND_VIDEO_MESSAGE
                FOLLOW -> Known.FOLLOW
                ENDORSE -> Known.ENDORSE
                LIKE_POST -> Known.LIKE_POST
                LIKE_AND_COMMENT -> Known.LIKE_AND_COMMENT
                SEND_MESSAGE_IN_MAIL -> Known.SEND_MESSAGE_IN_MAIL
                SEND_EMAIL -> Known.SEND_EMAIL
                SEND_MESSAGE_USING_GROUP -> Known.SEND_MESSAGE_USING_GROUP
                SEND_MESSAGE_USING_EVENT -> Known.SEND_MESSAGE_USING_EVENT
                WITHDRAW_CONNECTION_REQUEST -> Known.WITHDRAW_CONNECTION_REQUEST
                INVITE_TO_EVENT -> Known.INVITE_TO_EVENT
                else -> throw SalesrobotDocsInvalidDataException("Unknown SequenceStepType: $value")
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
        fun validate(): SequenceStepType = apply {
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

            return other is SequenceStepType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class StepChannel @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val LINKEDIN = of("LINKEDIN")

            @JvmField val EMAIL = of("EMAIL")

            @JvmStatic fun of(value: String) = StepChannel(JsonField.of(value))
        }

        /** An enum containing [StepChannel]'s known values. */
        enum class Known {
            LINKEDIN,
            EMAIL,
        }

        /**
         * An enum containing [StepChannel]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [StepChannel] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LINKEDIN,
            EMAIL,
            /**
             * An enum member indicating that [StepChannel] was instantiated with an unknown value.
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
                LINKEDIN -> Value.LINKEDIN
                EMAIL -> Value.EMAIL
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
                LINKEDIN -> Known.LINKEDIN
                EMAIL -> Known.EMAIL
                else -> throw SalesrobotDocsInvalidDataException("Unknown StepChannel: $value")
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
        fun validate(): StepChannel = apply {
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

            return other is StepChannel && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SequenceStep &&
            id == other.id &&
            condition == other.condition &&
            effectiveChannel == other.effectiveChannel &&
            emailThreadGroupId == other.emailThreadGroupId &&
            emailThreadMode == other.emailThreadMode &&
            embeddedImageUrl == other.embeddedImageUrl &&
            eventUrl == other.eventUrl &&
            hasConditional == other.hasConditional &&
            hoursDelay == other.hoursDelay &&
            isDeleted == other.isDeleted &&
            maxPostAgeInDays == other.maxPostAgeInDays &&
            multiVariateMails == other.multiVariateMails &&
            sequenceStepType == other.sequenceStepType &&
            stepChannel == other.stepChannel &&
            stepLevelSentCount == other.stepLevelSentCount &&
            stepLevelSuccessCount == other.stepLevelSuccessCount &&
            stepOrdinal == other.stepOrdinal &&
            uploadedFile == other.uploadedFile &&
            uuid == other.uuid &&
            videoMessageTemplate == other.videoMessageTemplate &&
            videoMessageUrl == other.videoMessageUrl &&
            voiceMessageTemplate == other.voiceMessageTemplate &&
            voiceMessageUrl == other.voiceMessageUrl &&
            writeDynamicCompliment == other.writeDynamicCompliment &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            condition,
            effectiveChannel,
            emailThreadGroupId,
            emailThreadMode,
            embeddedImageUrl,
            eventUrl,
            hasConditional,
            hoursDelay,
            isDeleted,
            maxPostAgeInDays,
            multiVariateMails,
            sequenceStepType,
            stepChannel,
            stepLevelSentCount,
            stepLevelSuccessCount,
            stepOrdinal,
            uploadedFile,
            uuid,
            videoMessageTemplate,
            videoMessageUrl,
            voiceMessageTemplate,
            voiceMessageUrl,
            writeDynamicCompliment,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SequenceStep{id=$id, condition=$condition, effectiveChannel=$effectiveChannel, emailThreadGroupId=$emailThreadGroupId, emailThreadMode=$emailThreadMode, embeddedImageUrl=$embeddedImageUrl, eventUrl=$eventUrl, hasConditional=$hasConditional, hoursDelay=$hoursDelay, isDeleted=$isDeleted, maxPostAgeInDays=$maxPostAgeInDays, multiVariateMails=$multiVariateMails, sequenceStepType=$sequenceStepType, stepChannel=$stepChannel, stepLevelSentCount=$stepLevelSentCount, stepLevelSuccessCount=$stepLevelSuccessCount, stepOrdinal=$stepOrdinal, uploadedFile=$uploadedFile, uuid=$uuid, videoMessageTemplate=$videoMessageTemplate, videoMessageUrl=$videoMessageUrl, voiceMessageTemplate=$voiceMessageTemplate, voiceMessageUrl=$voiceMessageUrl, writeDynamicCompliment=$writeDynamicCompliment, additionalProperties=$additionalProperties}"
}
