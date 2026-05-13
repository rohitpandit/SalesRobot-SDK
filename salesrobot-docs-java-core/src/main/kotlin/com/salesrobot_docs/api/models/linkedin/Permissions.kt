// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

class Permissions
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val canPostComments: JsonField<Boolean>,
    private val canReact: JsonField<Boolean>,
    private val canShare: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("can_post_comments")
        @ExcludeMissing
        canPostComments: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("can_react") @ExcludeMissing canReact: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("can_share") @ExcludeMissing canShare: JsonField<Boolean> = JsonMissing.of(),
    ) : this(canPostComments, canReact, canShare, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun canPostComments(): Optional<Boolean> = canPostComments.getOptional("can_post_comments")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun canReact(): Optional<Boolean> = canReact.getOptional("can_react")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun canShare(): Optional<Boolean> = canShare.getOptional("can_share")

    /**
     * Returns the raw JSON value of [canPostComments].
     *
     * Unlike [canPostComments], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("can_post_comments")
    @ExcludeMissing
    fun _canPostComments(): JsonField<Boolean> = canPostComments

    /**
     * Returns the raw JSON value of [canReact].
     *
     * Unlike [canReact], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("can_react") @ExcludeMissing fun _canReact(): JsonField<Boolean> = canReact

    /**
     * Returns the raw JSON value of [canShare].
     *
     * Unlike [canShare], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("can_share") @ExcludeMissing fun _canShare(): JsonField<Boolean> = canShare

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

        /** Returns a mutable builder for constructing an instance of [Permissions]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Permissions]. */
    class Builder internal constructor() {

        private var canPostComments: JsonField<Boolean> = JsonMissing.of()
        private var canReact: JsonField<Boolean> = JsonMissing.of()
        private var canShare: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(permissions: Permissions) = apply {
            canPostComments = permissions.canPostComments
            canReact = permissions.canReact
            canShare = permissions.canShare
            additionalProperties = permissions.additionalProperties.toMutableMap()
        }

        fun canPostComments(canPostComments: Boolean) =
            canPostComments(JsonField.of(canPostComments))

        /**
         * Sets [Builder.canPostComments] to an arbitrary JSON value.
         *
         * You should usually call [Builder.canPostComments] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun canPostComments(canPostComments: JsonField<Boolean>) = apply {
            this.canPostComments = canPostComments
        }

        fun canReact(canReact: Boolean) = canReact(JsonField.of(canReact))

        /**
         * Sets [Builder.canReact] to an arbitrary JSON value.
         *
         * You should usually call [Builder.canReact] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun canReact(canReact: JsonField<Boolean>) = apply { this.canReact = canReact }

        fun canShare(canShare: Boolean) = canShare(JsonField.of(canShare))

        /**
         * Sets [Builder.canShare] to an arbitrary JSON value.
         *
         * You should usually call [Builder.canShare] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun canShare(canShare: JsonField<Boolean>) = apply { this.canShare = canShare }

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
         * Returns an immutable instance of [Permissions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): Permissions =
            Permissions(canPostComments, canReact, canShare, additionalProperties.toMutableMap())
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
    fun validate(): Permissions = apply {
        if (validated) {
            return@apply
        }

        canPostComments()
        canReact()
        canShare()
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
        (if (canPostComments.asKnown().isPresent) 1 else 0) +
            (if (canReact.asKnown().isPresent) 1 else 0) +
            (if (canShare.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Permissions &&
            canPostComments == other.canPostComments &&
            canReact == other.canReact &&
            canShare == other.canShare &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(canPostComments, canReact, canShare, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Permissions{canPostComments=$canPostComments, canReact=$canReact, canShare=$canShare, additionalProperties=$additionalProperties}"
}
