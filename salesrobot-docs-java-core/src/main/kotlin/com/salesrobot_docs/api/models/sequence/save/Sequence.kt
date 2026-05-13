// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sequence.save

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

class Sequence
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<Long>,
    private val allSteps: JsonField<List<SequenceStep>>,
    private val isHybrid: JsonField<Boolean>,
    private val markedForDeletion: JsonField<Boolean>,
    private val sequenceSteps: JsonField<List<SequenceStep>>,
    private val uuid: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("allSteps")
        @ExcludeMissing
        allSteps: JsonField<List<SequenceStep>> = JsonMissing.of(),
        @JsonProperty("isHybrid") @ExcludeMissing isHybrid: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("markedForDeletion")
        @ExcludeMissing
        markedForDeletion: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sequenceSteps")
        @ExcludeMissing
        sequenceSteps: JsonField<List<SequenceStep>> = JsonMissing.of(),
        @JsonProperty("uuid") @ExcludeMissing uuid: JsonField<String> = JsonMissing.of(),
    ) : this(id, allSteps, isHybrid, markedForDeletion, sequenceSteps, uuid, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun id(): Optional<Long> = id.getOptional("id")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun allSteps(): Optional<List<SequenceStep>> = allSteps.getOptional("allSteps")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isHybrid(): Optional<Boolean> = isHybrid.getOptional("isHybrid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun markedForDeletion(): Optional<Boolean> = markedForDeletion.getOptional("markedForDeletion")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequenceSteps(): Optional<List<SequenceStep>> = sequenceSteps.getOptional("sequenceSteps")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun uuid(): Optional<String> = uuid.getOptional("uuid")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<Long> = id

    /**
     * Returns the raw JSON value of [allSteps].
     *
     * Unlike [allSteps], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allSteps")
    @ExcludeMissing
    fun _allSteps(): JsonField<List<SequenceStep>> = allSteps

    /**
     * Returns the raw JSON value of [isHybrid].
     *
     * Unlike [isHybrid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isHybrid") @ExcludeMissing fun _isHybrid(): JsonField<Boolean> = isHybrid

    /**
     * Returns the raw JSON value of [markedForDeletion].
     *
     * Unlike [markedForDeletion], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("markedForDeletion")
    @ExcludeMissing
    fun _markedForDeletion(): JsonField<Boolean> = markedForDeletion

    /**
     * Returns the raw JSON value of [sequenceSteps].
     *
     * Unlike [sequenceSteps], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sequenceSteps")
    @ExcludeMissing
    fun _sequenceSteps(): JsonField<List<SequenceStep>> = sequenceSteps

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

        /** Returns a mutable builder for constructing an instance of [Sequence]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Sequence]. */
    class Builder internal constructor() {

        private var id: JsonField<Long> = JsonMissing.of()
        private var allSteps: JsonField<MutableList<SequenceStep>>? = null
        private var isHybrid: JsonField<Boolean> = JsonMissing.of()
        private var markedForDeletion: JsonField<Boolean> = JsonMissing.of()
        private var sequenceSteps: JsonField<MutableList<SequenceStep>>? = null
        private var uuid: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sequence: Sequence) = apply {
            id = sequence.id
            allSteps = sequence.allSteps.map { it.toMutableList() }
            isHybrid = sequence.isHybrid
            markedForDeletion = sequence.markedForDeletion
            sequenceSteps = sequence.sequenceSteps.map { it.toMutableList() }
            uuid = sequence.uuid
            additionalProperties = sequence.additionalProperties.toMutableMap()
        }

        fun id(id: Long) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [Long] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<Long>) = apply { this.id = id }

        fun allSteps(allSteps: List<SequenceStep>) = allSteps(JsonField.of(allSteps))

        /**
         * Sets [Builder.allSteps] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allSteps] with a well-typed `List<SequenceStep>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allSteps(allSteps: JsonField<List<SequenceStep>>) = apply {
            this.allSteps = allSteps.map { it.toMutableList() }
        }

        /**
         * Adds a single [SequenceStep] to [allSteps].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAllStep(allStep: SequenceStep) = apply {
            allSteps =
                (allSteps ?: JsonField.of(mutableListOf())).also {
                    checkKnown("allSteps", it).add(allStep)
                }
        }

        fun isHybrid(isHybrid: Boolean) = isHybrid(JsonField.of(isHybrid))

        /**
         * Sets [Builder.isHybrid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isHybrid] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isHybrid(isHybrid: JsonField<Boolean>) = apply { this.isHybrid = isHybrid }

        fun markedForDeletion(markedForDeletion: Boolean) =
            markedForDeletion(JsonField.of(markedForDeletion))

        /**
         * Sets [Builder.markedForDeletion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.markedForDeletion] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun markedForDeletion(markedForDeletion: JsonField<Boolean>) = apply {
            this.markedForDeletion = markedForDeletion
        }

        fun sequenceSteps(sequenceSteps: List<SequenceStep>) =
            sequenceSteps(JsonField.of(sequenceSteps))

        /**
         * Sets [Builder.sequenceSteps] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceSteps] with a well-typed `List<SequenceStep>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun sequenceSteps(sequenceSteps: JsonField<List<SequenceStep>>) = apply {
            this.sequenceSteps = sequenceSteps.map { it.toMutableList() }
        }

        /**
         * Adds a single [SequenceStep] to [sequenceSteps].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSequenceStep(sequenceStep: SequenceStep) = apply {
            sequenceSteps =
                (sequenceSteps ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sequenceSteps", it).add(sequenceStep)
                }
        }

        fun uuid(uuid: String) = uuid(JsonField.of(uuid))

        /**
         * Sets [Builder.uuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.uuid] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
         * Returns an immutable instance of [Sequence].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): Sequence =
            Sequence(
                id,
                (allSteps ?: JsonMissing.of()).map { it.toImmutable() },
                isHybrid,
                markedForDeletion,
                (sequenceSteps ?: JsonMissing.of()).map { it.toImmutable() },
                uuid,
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
    fun validate(): Sequence = apply {
        if (validated) {
            return@apply
        }

        id()
        allSteps().ifPresent { it.forEach { it.validate() } }
        isHybrid()
        markedForDeletion()
        sequenceSteps().ifPresent { it.forEach { it.validate() } }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (allSteps.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (isHybrid.asKnown().isPresent) 1 else 0) +
            (if (markedForDeletion.asKnown().isPresent) 1 else 0) +
            (sequenceSteps.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (uuid.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Sequence &&
            id == other.id &&
            allSteps == other.allSteps &&
            isHybrid == other.isHybrid &&
            markedForDeletion == other.markedForDeletion &&
            sequenceSteps == other.sequenceSteps &&
            uuid == other.uuid &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            allSteps,
            isHybrid,
            markedForDeletion,
            sequenceSteps,
            uuid,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Sequence{id=$id, allSteps=$allSteps, isHybrid=$isHybrid, markedForDeletion=$markedForDeletion, sequenceSteps=$sequenceSteps, uuid=$uuid, additionalProperties=$additionalProperties}"
}
