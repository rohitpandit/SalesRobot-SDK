// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.prospects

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
import com.salesrobot_docs.api.models.sequence.save.SequenceStep
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ProspectGetExecutionDetailsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val message: JsonField<String>,
    private val success: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("success") @ExcludeMissing success: JsonField<Boolean> = JsonMissing.of(),
    ) : this(data, message, success, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun data(): Optional<List<Data>> = data.getOptional("data")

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
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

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

        /**
         * Returns a mutable builder for constructing an instance of
         * [ProspectGetExecutionDetailsResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ProspectGetExecutionDetailsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            prospectGetExecutionDetailsResponse: ProspectGetExecutionDetailsResponse
        ) = apply {
            data = prospectGetExecutionDetailsResponse.data.map { it.toMutableList() }
            message = prospectGetExecutionDetailsResponse.message
            success = prospectGetExecutionDetailsResponse.success
            additionalProperties =
                prospectGetExecutionDetailsResponse.additionalProperties.toMutableMap()
        }

        fun data(data: List<Data>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<Data>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<Data>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [Data] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: Data) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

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
         * Returns an immutable instance of [ProspectGetExecutionDetailsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ProspectGetExecutionDetailsResponse =
            ProspectGetExecutionDetailsResponse(
                (data ?: JsonMissing.of()).map { it.toImmutable() },
                message,
                success,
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
    fun validate(): ProspectGetExecutionDetailsResponse = apply {
        if (validated) {
            return@apply
        }

        data().ifPresent { it.forEach { it.validate() } }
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (message.asKnown().isPresent) 1 else 0) +
            (if (success.asKnown().isPresent) 1 else 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val connected: JsonField<Boolean>,
        private val executableSequenceStepStageActionStatus:
            JsonField<ExecutableSequenceStepStageActionStatus>,
        private val executableSequenceStepStageActionUuid: JsonField<String>,
        private val executionTime: JsonField<OffsetDateTime>,
        private val replied: JsonField<Boolean>,
        private val sequenceStep: JsonField<SequenceStep>,
        private val sequenceStepType: JsonField<SequenceStepType>,
        private val stepOrdinal: JsonField<Int>,
        private val timeZone: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("connected")
            @ExcludeMissing
            connected: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("executableSequenceStepStageActionStatus")
            @ExcludeMissing
            executableSequenceStepStageActionStatus:
                JsonField<ExecutableSequenceStepStageActionStatus> =
                JsonMissing.of(),
            @JsonProperty("executableSequenceStepStageActionUuid")
            @ExcludeMissing
            executableSequenceStepStageActionUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("executionTime")
            @ExcludeMissing
            executionTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("replied") @ExcludeMissing replied: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("sequenceStep")
            @ExcludeMissing
            sequenceStep: JsonField<SequenceStep> = JsonMissing.of(),
            @JsonProperty("sequenceStepType")
            @ExcludeMissing
            sequenceStepType: JsonField<SequenceStepType> = JsonMissing.of(),
            @JsonProperty("stepOrdinal")
            @ExcludeMissing
            stepOrdinal: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("timeZone") @ExcludeMissing timeZone: JsonField<String> = JsonMissing.of(),
        ) : this(
            connected,
            executableSequenceStepStageActionStatus,
            executableSequenceStepStageActionUuid,
            executionTime,
            replied,
            sequenceStep,
            sequenceStepType,
            stepOrdinal,
            timeZone,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun connected(): Optional<Boolean> = connected.getOptional("connected")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun executableSequenceStepStageActionStatus():
            Optional<ExecutableSequenceStepStageActionStatus> =
            executableSequenceStepStageActionStatus.getOptional(
                "executableSequenceStepStageActionStatus"
            )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun executableSequenceStepStageActionUuid(): Optional<String> =
            executableSequenceStepStageActionUuid.getOptional(
                "executableSequenceStepStageActionUuid"
            )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun executionTime(): Optional<OffsetDateTime> = executionTime.getOptional("executionTime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun replied(): Optional<Boolean> = replied.getOptional("replied")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sequenceStep(): Optional<SequenceStep> = sequenceStep.getOptional("sequenceStep")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sequenceStepType(): Optional<SequenceStepType> =
            sequenceStepType.getOptional("sequenceStepType")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun stepOrdinal(): Optional<Int> = stepOrdinal.getOptional("stepOrdinal")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun timeZone(): Optional<String> = timeZone.getOptional("timeZone")

        /**
         * Returns the raw JSON value of [connected].
         *
         * Unlike [connected], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("connected") @ExcludeMissing fun _connected(): JsonField<Boolean> = connected

        /**
         * Returns the raw JSON value of [executableSequenceStepStageActionStatus].
         *
         * Unlike [executableSequenceStepStageActionStatus], this method doesn't throw if the JSON
         * field has an unexpected type.
         */
        @JsonProperty("executableSequenceStepStageActionStatus")
        @ExcludeMissing
        fun _executableSequenceStepStageActionStatus():
            JsonField<ExecutableSequenceStepStageActionStatus> =
            executableSequenceStepStageActionStatus

        /**
         * Returns the raw JSON value of [executableSequenceStepStageActionUuid].
         *
         * Unlike [executableSequenceStepStageActionUuid], this method doesn't throw if the JSON
         * field has an unexpected type.
         */
        @JsonProperty("executableSequenceStepStageActionUuid")
        @ExcludeMissing
        fun _executableSequenceStepStageActionUuid(): JsonField<String> =
            executableSequenceStepStageActionUuid

        /**
         * Returns the raw JSON value of [executionTime].
         *
         * Unlike [executionTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("executionTime")
        @ExcludeMissing
        fun _executionTime(): JsonField<OffsetDateTime> = executionTime

        /**
         * Returns the raw JSON value of [replied].
         *
         * Unlike [replied], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("replied") @ExcludeMissing fun _replied(): JsonField<Boolean> = replied

        /**
         * Returns the raw JSON value of [sequenceStep].
         *
         * Unlike [sequenceStep], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sequenceStep")
        @ExcludeMissing
        fun _sequenceStep(): JsonField<SequenceStep> = sequenceStep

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
         * Returns the raw JSON value of [stepOrdinal].
         *
         * Unlike [stepOrdinal], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stepOrdinal")
        @ExcludeMissing
        fun _stepOrdinal(): JsonField<Int> = stepOrdinal

        /**
         * Returns the raw JSON value of [timeZone].
         *
         * Unlike [timeZone], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("timeZone") @ExcludeMissing fun _timeZone(): JsonField<String> = timeZone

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

            private var connected: JsonField<Boolean> = JsonMissing.of()
            private var executableSequenceStepStageActionStatus:
                JsonField<ExecutableSequenceStepStageActionStatus> =
                JsonMissing.of()
            private var executableSequenceStepStageActionUuid: JsonField<String> = JsonMissing.of()
            private var executionTime: JsonField<OffsetDateTime> = JsonMissing.of()
            private var replied: JsonField<Boolean> = JsonMissing.of()
            private var sequenceStep: JsonField<SequenceStep> = JsonMissing.of()
            private var sequenceStepType: JsonField<SequenceStepType> = JsonMissing.of()
            private var stepOrdinal: JsonField<Int> = JsonMissing.of()
            private var timeZone: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                connected = data.connected
                executableSequenceStepStageActionStatus =
                    data.executableSequenceStepStageActionStatus
                executableSequenceStepStageActionUuid = data.executableSequenceStepStageActionUuid
                executionTime = data.executionTime
                replied = data.replied
                sequenceStep = data.sequenceStep
                sequenceStepType = data.sequenceStepType
                stepOrdinal = data.stepOrdinal
                timeZone = data.timeZone
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun connected(connected: Boolean) = connected(JsonField.of(connected))

            /**
             * Sets [Builder.connected] to an arbitrary JSON value.
             *
             * You should usually call [Builder.connected] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun connected(connected: JsonField<Boolean>) = apply { this.connected = connected }

            fun executableSequenceStepStageActionStatus(
                executableSequenceStepStageActionStatus: ExecutableSequenceStepStageActionStatus
            ) =
                executableSequenceStepStageActionStatus(
                    JsonField.of(executableSequenceStepStageActionStatus)
                )

            /**
             * Sets [Builder.executableSequenceStepStageActionStatus] to an arbitrary JSON value.
             *
             * You should usually call [Builder.executableSequenceStepStageActionStatus] with a
             * well-typed [ExecutableSequenceStepStageActionStatus] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun executableSequenceStepStageActionStatus(
                executableSequenceStepStageActionStatus:
                    JsonField<ExecutableSequenceStepStageActionStatus>
            ) = apply {
                this.executableSequenceStepStageActionStatus =
                    executableSequenceStepStageActionStatus
            }

            fun executableSequenceStepStageActionUuid(
                executableSequenceStepStageActionUuid: String
            ) =
                executableSequenceStepStageActionUuid(
                    JsonField.of(executableSequenceStepStageActionUuid)
                )

            /**
             * Sets [Builder.executableSequenceStepStageActionUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.executableSequenceStepStageActionUuid] with a
             * well-typed [String] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun executableSequenceStepStageActionUuid(
                executableSequenceStepStageActionUuid: JsonField<String>
            ) = apply {
                this.executableSequenceStepStageActionUuid = executableSequenceStepStageActionUuid
            }

            fun executionTime(executionTime: OffsetDateTime) =
                executionTime(JsonField.of(executionTime))

            /**
             * Sets [Builder.executionTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.executionTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun executionTime(executionTime: JsonField<OffsetDateTime>) = apply {
                this.executionTime = executionTime
            }

            fun replied(replied: Boolean) = replied(JsonField.of(replied))

            /**
             * Sets [Builder.replied] to an arbitrary JSON value.
             *
             * You should usually call [Builder.replied] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun replied(replied: JsonField<Boolean>) = apply { this.replied = replied }

            fun sequenceStep(sequenceStep: SequenceStep) = sequenceStep(JsonField.of(sequenceStep))

            /**
             * Sets [Builder.sequenceStep] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceStep] with a well-typed [SequenceStep] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sequenceStep(sequenceStep: JsonField<SequenceStep>) = apply {
                this.sequenceStep = sequenceStep
            }

            fun sequenceStepType(sequenceStepType: SequenceStepType) =
                sequenceStepType(JsonField.of(sequenceStepType))

            /**
             * Sets [Builder.sequenceStepType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sequenceStepType] with a well-typed
             * [SequenceStepType] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun sequenceStepType(sequenceStepType: JsonField<SequenceStepType>) = apply {
                this.sequenceStepType = sequenceStepType
            }

            fun stepOrdinal(stepOrdinal: Int) = stepOrdinal(JsonField.of(stepOrdinal))

            /**
             * Sets [Builder.stepOrdinal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stepOrdinal] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stepOrdinal(stepOrdinal: JsonField<Int>) = apply { this.stepOrdinal = stepOrdinal }

            fun timeZone(timeZone: String) = timeZone(JsonField.of(timeZone))

            /**
             * Sets [Builder.timeZone] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeZone] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeZone(timeZone: JsonField<String>) = apply { this.timeZone = timeZone }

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
                    connected,
                    executableSequenceStepStageActionStatus,
                    executableSequenceStepStageActionUuid,
                    executionTime,
                    replied,
                    sequenceStep,
                    sequenceStepType,
                    stepOrdinal,
                    timeZone,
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

            connected()
            executableSequenceStepStageActionStatus().ifPresent { it.validate() }
            executableSequenceStepStageActionUuid()
            executionTime()
            replied()
            sequenceStep().ifPresent { it.validate() }
            sequenceStepType().ifPresent { it.validate() }
            stepOrdinal()
            timeZone()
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
            (if (connected.asKnown().isPresent) 1 else 0) +
                (executableSequenceStepStageActionStatus.asKnown().getOrNull()?.validity() ?: 0) +
                (if (executableSequenceStepStageActionUuid.asKnown().isPresent) 1 else 0) +
                (if (executionTime.asKnown().isPresent) 1 else 0) +
                (if (replied.asKnown().isPresent) 1 else 0) +
                (sequenceStep.asKnown().getOrNull()?.validity() ?: 0) +
                (sequenceStepType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (stepOrdinal.asKnown().isPresent) 1 else 0) +
                (if (timeZone.asKnown().isPresent) 1 else 0)

        class ExecutableSequenceStepStageActionStatus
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

                @JvmField val FAILED = of("FAILED")

                @JvmField val READY_TO_SEND = of("READY_TO_SEND")

                @JvmField val SENT = of("SENT")

                @JvmField val SUBMITTED_TO_QUEUE = of("SUBMITTED_TO_QUEUE")

                @JvmField val SKIPPED = of("SKIPPED")

                @JvmField val PAUSED = of("PAUSED")

                @JvmField val NOT_READY_TO_SEND = of("NOT_READY_TO_SEND")

                @JvmField val BLOCKED = of("BLOCKED")

                @JvmStatic
                fun of(value: String) = ExecutableSequenceStepStageActionStatus(JsonField.of(value))
            }

            /** An enum containing [ExecutableSequenceStepStageActionStatus]'s known values. */
            enum class Known {
                FAILED,
                READY_TO_SEND,
                SENT,
                SUBMITTED_TO_QUEUE,
                SKIPPED,
                PAUSED,
                NOT_READY_TO_SEND,
                BLOCKED,
            }

            /**
             * An enum containing [ExecutableSequenceStepStageActionStatus]'s known values, as well
             * as an [_UNKNOWN] member.
             *
             * An instance of [ExecutableSequenceStepStageActionStatus] can contain an unknown value
             * in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                FAILED,
                READY_TO_SEND,
                SENT,
                SUBMITTED_TO_QUEUE,
                SKIPPED,
                PAUSED,
                NOT_READY_TO_SEND,
                BLOCKED,
                /**
                 * An enum member indicating that [ExecutableSequenceStepStageActionStatus] was
                 * instantiated with an unknown value.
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
                    FAILED -> Value.FAILED
                    READY_TO_SEND -> Value.READY_TO_SEND
                    SENT -> Value.SENT
                    SUBMITTED_TO_QUEUE -> Value.SUBMITTED_TO_QUEUE
                    SKIPPED -> Value.SKIPPED
                    PAUSED -> Value.PAUSED
                    NOT_READY_TO_SEND -> Value.NOT_READY_TO_SEND
                    BLOCKED -> Value.BLOCKED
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
                    FAILED -> Known.FAILED
                    READY_TO_SEND -> Known.READY_TO_SEND
                    SENT -> Known.SENT
                    SUBMITTED_TO_QUEUE -> Known.SUBMITTED_TO_QUEUE
                    SKIPPED -> Known.SKIPPED
                    PAUSED -> Known.PAUSED
                    NOT_READY_TO_SEND -> Known.NOT_READY_TO_SEND
                    BLOCKED -> Known.BLOCKED
                    else ->
                        throw SalesrobotDocsInvalidDataException(
                            "Unknown ExecutableSequenceStepStageActionStatus: $value"
                        )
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
            fun validate(): ExecutableSequenceStepStageActionStatus = apply {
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

                return other is ExecutableSequenceStepStageActionStatus && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class SequenceStepType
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

                @JvmField val VIEW_PROFILE = of("VIEW_PROFILE")

                @JvmField val SEND_CONNECTION_REQUEST = of("SEND_CONNECTION_REQUEST")

                @JvmField
                val SEND_CONNECTION_REQUEST_BROWSER = of("SEND_CONNECTION_REQUEST_BROWSER")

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
             * An enum containing [SequenceStepType]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [SequenceStepType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
                 * An enum member indicating that [SequenceStepType] was instantiated with an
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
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
                    else ->
                        throw SalesrobotDocsInvalidDataException("Unknown SequenceStepType: $value")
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

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                connected == other.connected &&
                executableSequenceStepStageActionStatus ==
                    other.executableSequenceStepStageActionStatus &&
                executableSequenceStepStageActionUuid ==
                    other.executableSequenceStepStageActionUuid &&
                executionTime == other.executionTime &&
                replied == other.replied &&
                sequenceStep == other.sequenceStep &&
                sequenceStepType == other.sequenceStepType &&
                stepOrdinal == other.stepOrdinal &&
                timeZone == other.timeZone &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                connected,
                executableSequenceStepStageActionStatus,
                executableSequenceStepStageActionUuid,
                executionTime,
                replied,
                sequenceStep,
                sequenceStepType,
                stepOrdinal,
                timeZone,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{connected=$connected, executableSequenceStepStageActionStatus=$executableSequenceStepStageActionStatus, executableSequenceStepStageActionUuid=$executableSequenceStepStageActionUuid, executionTime=$executionTime, replied=$replied, sequenceStep=$sequenceStep, sequenceStepType=$sequenceStepType, stepOrdinal=$stepOrdinal, timeZone=$timeZone, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ProspectGetExecutionDetailsResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ProspectGetExecutionDetailsResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
