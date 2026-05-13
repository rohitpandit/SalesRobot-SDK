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

class Author
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val headline: JsonField<String>,
    private val isCompany: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val profilePictureUrl: JsonField<String>,
    private val publicIdentifier: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("headline") @ExcludeMissing headline: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_company")
        @ExcludeMissing
        isCompany: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("profile_picture_url")
        @ExcludeMissing
        profilePictureUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("public_identifier")
        @ExcludeMissing
        publicIdentifier: JsonField<String> = JsonMissing.of(),
    ) : this(id, headline, isCompany, name, profilePictureUrl, publicIdentifier, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun headline(): Optional<String> = headline.getOptional("headline")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isCompany(): Optional<Boolean> = isCompany.getOptional("is_company")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun profilePictureUrl(): Optional<String> = profilePictureUrl.getOptional("profile_picture_url")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun publicIdentifier(): Optional<String> = publicIdentifier.getOptional("public_identifier")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [headline].
     *
     * Unlike [headline], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("headline") @ExcludeMissing fun _headline(): JsonField<String> = headline

    /**
     * Returns the raw JSON value of [isCompany].
     *
     * Unlike [isCompany], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_company") @ExcludeMissing fun _isCompany(): JsonField<Boolean> = isCompany

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [profilePictureUrl].
     *
     * Unlike [profilePictureUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("profile_picture_url")
    @ExcludeMissing
    fun _profilePictureUrl(): JsonField<String> = profilePictureUrl

    /**
     * Returns the raw JSON value of [publicIdentifier].
     *
     * Unlike [publicIdentifier], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("public_identifier")
    @ExcludeMissing
    fun _publicIdentifier(): JsonField<String> = publicIdentifier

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

        /** Returns a mutable builder for constructing an instance of [Author]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Author]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var headline: JsonField<String> = JsonMissing.of()
        private var isCompany: JsonField<Boolean> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var profilePictureUrl: JsonField<String> = JsonMissing.of()
        private var publicIdentifier: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(author: Author) = apply {
            id = author.id
            headline = author.headline
            isCompany = author.isCompany
            name = author.name
            profilePictureUrl = author.profilePictureUrl
            publicIdentifier = author.publicIdentifier
            additionalProperties = author.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun headline(headline: String) = headline(JsonField.of(headline))

        /**
         * Sets [Builder.headline] to an arbitrary JSON value.
         *
         * You should usually call [Builder.headline] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun headline(headline: JsonField<String>) = apply { this.headline = headline }

        fun isCompany(isCompany: Boolean) = isCompany(JsonField.of(isCompany))

        /**
         * Sets [Builder.isCompany] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isCompany] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isCompany(isCompany: JsonField<Boolean>) = apply { this.isCompany = isCompany }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun profilePictureUrl(profilePictureUrl: String) =
            profilePictureUrl(JsonField.of(profilePictureUrl))

        /**
         * Sets [Builder.profilePictureUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.profilePictureUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun profilePictureUrl(profilePictureUrl: JsonField<String>) = apply {
            this.profilePictureUrl = profilePictureUrl
        }

        fun publicIdentifier(publicIdentifier: String) =
            publicIdentifier(JsonField.of(publicIdentifier))

        /**
         * Sets [Builder.publicIdentifier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.publicIdentifier] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun publicIdentifier(publicIdentifier: JsonField<String>) = apply {
            this.publicIdentifier = publicIdentifier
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
         * Returns an immutable instance of [Author].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): Author =
            Author(
                id,
                headline,
                isCompany,
                name,
                profilePictureUrl,
                publicIdentifier,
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
    fun validate(): Author = apply {
        if (validated) {
            return@apply
        }

        id()
        headline()
        isCompany()
        name()
        profilePictureUrl()
        publicIdentifier()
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
            (if (headline.asKnown().isPresent) 1 else 0) +
            (if (isCompany.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (profilePictureUrl.asKnown().isPresent) 1 else 0) +
            (if (publicIdentifier.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Author &&
            id == other.id &&
            headline == other.headline &&
            isCompany == other.isCompany &&
            name == other.name &&
            profilePictureUrl == other.profilePictureUrl &&
            publicIdentifier == other.publicIdentifier &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            headline,
            isCompany,
            name,
            profilePictureUrl,
            publicIdentifier,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Author{id=$id, headline=$headline, isCompany=$isCompany, name=$name, profilePictureUrl=$profilePictureUrl, publicIdentifier=$publicIdentifier, additionalProperties=$additionalProperties}"
}
