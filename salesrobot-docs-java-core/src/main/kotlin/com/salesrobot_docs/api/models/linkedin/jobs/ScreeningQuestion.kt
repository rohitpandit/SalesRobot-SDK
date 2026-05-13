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

class ScreeningQuestion
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val answerType: JsonField<String>,
    private val choices: JsonField<List<String>>,
    private val expectedChoices: JsonField<List<String>>,
    private val maxExpectation: JsonField<Double>,
    private val minExpectation: JsonField<Double>,
    private val mustMatch: JsonField<Boolean>,
    private val position: JsonField<Int>,
    private val question: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("answerType")
        @ExcludeMissing
        answerType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("choices")
        @ExcludeMissing
        choices: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("expectedChoices")
        @ExcludeMissing
        expectedChoices: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("maxExpectation")
        @ExcludeMissing
        maxExpectation: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("minExpectation")
        @ExcludeMissing
        minExpectation: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("mustMatch") @ExcludeMissing mustMatch: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("position") @ExcludeMissing position: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("question") @ExcludeMissing question: JsonField<String> = JsonMissing.of(),
    ) : this(
        answerType,
        choices,
        expectedChoices,
        maxExpectation,
        minExpectation,
        mustMatch,
        position,
        question,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun answerType(): Optional<String> = answerType.getOptional("answerType")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun choices(): Optional<List<String>> = choices.getOptional("choices")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun expectedChoices(): Optional<List<String>> = expectedChoices.getOptional("expectedChoices")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxExpectation(): Optional<Double> = maxExpectation.getOptional("maxExpectation")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun minExpectation(): Optional<Double> = minExpectation.getOptional("minExpectation")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun mustMatch(): Optional<Boolean> = mustMatch.getOptional("mustMatch")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun position(): Optional<Int> = position.getOptional("position")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun question(): Optional<String> = question.getOptional("question")

    /**
     * Returns the raw JSON value of [answerType].
     *
     * Unlike [answerType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("answerType") @ExcludeMissing fun _answerType(): JsonField<String> = answerType

    /**
     * Returns the raw JSON value of [choices].
     *
     * Unlike [choices], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("choices") @ExcludeMissing fun _choices(): JsonField<List<String>> = choices

    /**
     * Returns the raw JSON value of [expectedChoices].
     *
     * Unlike [expectedChoices], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expectedChoices")
    @ExcludeMissing
    fun _expectedChoices(): JsonField<List<String>> = expectedChoices

    /**
     * Returns the raw JSON value of [maxExpectation].
     *
     * Unlike [maxExpectation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("maxExpectation")
    @ExcludeMissing
    fun _maxExpectation(): JsonField<Double> = maxExpectation

    /**
     * Returns the raw JSON value of [minExpectation].
     *
     * Unlike [minExpectation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("minExpectation")
    @ExcludeMissing
    fun _minExpectation(): JsonField<Double> = minExpectation

    /**
     * Returns the raw JSON value of [mustMatch].
     *
     * Unlike [mustMatch], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mustMatch") @ExcludeMissing fun _mustMatch(): JsonField<Boolean> = mustMatch

    /**
     * Returns the raw JSON value of [position].
     *
     * Unlike [position], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("position") @ExcludeMissing fun _position(): JsonField<Int> = position

    /**
     * Returns the raw JSON value of [question].
     *
     * Unlike [question], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("question") @ExcludeMissing fun _question(): JsonField<String> = question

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

        /** Returns a mutable builder for constructing an instance of [ScreeningQuestion]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ScreeningQuestion]. */
    class Builder internal constructor() {

        private var answerType: JsonField<String> = JsonMissing.of()
        private var choices: JsonField<MutableList<String>>? = null
        private var expectedChoices: JsonField<MutableList<String>>? = null
        private var maxExpectation: JsonField<Double> = JsonMissing.of()
        private var minExpectation: JsonField<Double> = JsonMissing.of()
        private var mustMatch: JsonField<Boolean> = JsonMissing.of()
        private var position: JsonField<Int> = JsonMissing.of()
        private var question: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(screeningQuestion: ScreeningQuestion) = apply {
            answerType = screeningQuestion.answerType
            choices = screeningQuestion.choices.map { it.toMutableList() }
            expectedChoices = screeningQuestion.expectedChoices.map { it.toMutableList() }
            maxExpectation = screeningQuestion.maxExpectation
            minExpectation = screeningQuestion.minExpectation
            mustMatch = screeningQuestion.mustMatch
            position = screeningQuestion.position
            question = screeningQuestion.question
            additionalProperties = screeningQuestion.additionalProperties.toMutableMap()
        }

        fun answerType(answerType: String) = answerType(JsonField.of(answerType))

        /**
         * Sets [Builder.answerType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.answerType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun answerType(answerType: JsonField<String>) = apply { this.answerType = answerType }

        fun choices(choices: List<String>) = choices(JsonField.of(choices))

        /**
         * Sets [Builder.choices] to an arbitrary JSON value.
         *
         * You should usually call [Builder.choices] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun choices(choices: JsonField<List<String>>) = apply {
            this.choices = choices.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [choices].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChoice(choice: String) = apply {
            choices =
                (choices ?: JsonField.of(mutableListOf())).also {
                    checkKnown("choices", it).add(choice)
                }
        }

        fun expectedChoices(expectedChoices: List<String>) =
            expectedChoices(JsonField.of(expectedChoices))

        /**
         * Sets [Builder.expectedChoices] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expectedChoices] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expectedChoices(expectedChoices: JsonField<List<String>>) = apply {
            this.expectedChoices = expectedChoices.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [expectedChoices].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExpectedChoice(expectedChoice: String) = apply {
            expectedChoices =
                (expectedChoices ?: JsonField.of(mutableListOf())).also {
                    checkKnown("expectedChoices", it).add(expectedChoice)
                }
        }

        fun maxExpectation(maxExpectation: Double) = maxExpectation(JsonField.of(maxExpectation))

        /**
         * Sets [Builder.maxExpectation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxExpectation] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxExpectation(maxExpectation: JsonField<Double>) = apply {
            this.maxExpectation = maxExpectation
        }

        fun minExpectation(minExpectation: Double) = minExpectation(JsonField.of(minExpectation))

        /**
         * Sets [Builder.minExpectation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minExpectation] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun minExpectation(minExpectation: JsonField<Double>) = apply {
            this.minExpectation = minExpectation
        }

        fun mustMatch(mustMatch: Boolean) = mustMatch(JsonField.of(mustMatch))

        /**
         * Sets [Builder.mustMatch] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mustMatch] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mustMatch(mustMatch: JsonField<Boolean>) = apply { this.mustMatch = mustMatch }

        fun position(position: Int) = position(JsonField.of(position))

        /**
         * Sets [Builder.position] to an arbitrary JSON value.
         *
         * You should usually call [Builder.position] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun position(position: JsonField<Int>) = apply { this.position = position }

        fun question(question: String) = question(JsonField.of(question))

        /**
         * Sets [Builder.question] to an arbitrary JSON value.
         *
         * You should usually call [Builder.question] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun question(question: JsonField<String>) = apply { this.question = question }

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
         * Returns an immutable instance of [ScreeningQuestion].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ScreeningQuestion =
            ScreeningQuestion(
                answerType,
                (choices ?: JsonMissing.of()).map { it.toImmutable() },
                (expectedChoices ?: JsonMissing.of()).map { it.toImmutable() },
                maxExpectation,
                minExpectation,
                mustMatch,
                position,
                question,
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
    fun validate(): ScreeningQuestion = apply {
        if (validated) {
            return@apply
        }

        answerType()
        choices()
        expectedChoices()
        maxExpectation()
        minExpectation()
        mustMatch()
        position()
        question()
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
        (if (answerType.asKnown().isPresent) 1 else 0) +
            (choices.asKnown().getOrNull()?.size ?: 0) +
            (expectedChoices.asKnown().getOrNull()?.size ?: 0) +
            (if (maxExpectation.asKnown().isPresent) 1 else 0) +
            (if (minExpectation.asKnown().isPresent) 1 else 0) +
            (if (mustMatch.asKnown().isPresent) 1 else 0) +
            (if (position.asKnown().isPresent) 1 else 0) +
            (if (question.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ScreeningQuestion &&
            answerType == other.answerType &&
            choices == other.choices &&
            expectedChoices == other.expectedChoices &&
            maxExpectation == other.maxExpectation &&
            minExpectation == other.minExpectation &&
            mustMatch == other.mustMatch &&
            position == other.position &&
            question == other.question &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            answerType,
            choices,
            expectedChoices,
            maxExpectation,
            minExpectation,
            mustMatch,
            position,
            question,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ScreeningQuestion{answerType=$answerType, choices=$choices, expectedChoices=$expectedChoices, maxExpectation=$maxExpectation, minExpectation=$minExpectation, mustMatch=$mustMatch, position=$position, question=$question, additionalProperties=$additionalProperties}"
}
