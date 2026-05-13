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
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SequenceCondition
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val condition: JsonField<Condition>,
    private val ordinal: JsonField<Int>,
    private val sequence: JsonField<Sequence>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("condition")
        @ExcludeMissing
        condition: JsonField<Condition> = JsonMissing.of(),
        @JsonProperty("ordinal") @ExcludeMissing ordinal: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("sequence") @ExcludeMissing sequence: JsonField<Sequence> = JsonMissing.of(),
    ) : this(condition, ordinal, sequence, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun condition(): Optional<Condition> = condition.getOptional("condition")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun ordinal(): Optional<Int> = ordinal.getOptional("ordinal")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sequence(): Optional<Sequence> = sequence.getOptional("sequence")

    /**
     * Returns the raw JSON value of [condition].
     *
     * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("condition") @ExcludeMissing fun _condition(): JsonField<Condition> = condition

    /**
     * Returns the raw JSON value of [ordinal].
     *
     * Unlike [ordinal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ordinal") @ExcludeMissing fun _ordinal(): JsonField<Int> = ordinal

    /**
     * Returns the raw JSON value of [sequence].
     *
     * Unlike [sequence], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sequence") @ExcludeMissing fun _sequence(): JsonField<Sequence> = sequence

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

        /** Returns a mutable builder for constructing an instance of [SequenceCondition]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SequenceCondition]. */
    class Builder internal constructor() {

        private var condition: JsonField<Condition> = JsonMissing.of()
        private var ordinal: JsonField<Int> = JsonMissing.of()
        private var sequence: JsonField<Sequence> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sequenceCondition: SequenceCondition) = apply {
            condition = sequenceCondition.condition
            ordinal = sequenceCondition.ordinal
            sequence = sequenceCondition.sequence
            additionalProperties = sequenceCondition.additionalProperties.toMutableMap()
        }

        fun condition(condition: Condition) = condition(JsonField.of(condition))

        /**
         * Sets [Builder.condition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.condition] with a well-typed [Condition] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun condition(condition: JsonField<Condition>) = apply { this.condition = condition }

        fun ordinal(ordinal: Int) = ordinal(JsonField.of(ordinal))

        /**
         * Sets [Builder.ordinal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ordinal] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ordinal(ordinal: JsonField<Int>) = apply { this.ordinal = ordinal }

        fun sequence(sequence: Sequence) = sequence(JsonField.of(sequence))

        /**
         * Sets [Builder.sequence] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequence] with a well-typed [Sequence] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sequence(sequence: JsonField<Sequence>) = apply { this.sequence = sequence }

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
         * Returns an immutable instance of [SequenceCondition].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SequenceCondition =
            SequenceCondition(condition, ordinal, sequence, additionalProperties.toMutableMap())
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
    fun validate(): SequenceCondition = apply {
        if (validated) {
            return@apply
        }

        condition().ifPresent { it.validate() }
        ordinal()
        sequence().ifPresent { it.validate() }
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
        (condition.asKnown().getOrNull()?.validity() ?: 0) +
            (if (ordinal.asKnown().isPresent) 1 else 0) +
            (sequence.asKnown().getOrNull()?.validity() ?: 0)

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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SequenceCondition &&
            condition == other.condition &&
            ordinal == other.ordinal &&
            sequence == other.sequence &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(condition, ordinal, sequence, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SequenceCondition{condition=$condition, ordinal=$ordinal, sequence=$sequence, additionalProperties=$additionalProperties}"
}
