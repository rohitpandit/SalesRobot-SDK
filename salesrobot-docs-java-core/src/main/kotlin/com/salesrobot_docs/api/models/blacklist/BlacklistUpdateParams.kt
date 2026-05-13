// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.blacklist

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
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

/** Blacklist Update */
class BlacklistUpdateParams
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
    fun companyNames(): Optional<List<String>> = body.companyNames()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emails(): Optional<List<String>> = body.emails()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun profileUrls(): Optional<List<String>> = body.profileUrls()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun removedEmails(): Optional<List<String>> = body.removedEmails()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun tag(): Optional<String> = body.tag()

    /**
     * Returns the raw JSON value of [companyNames].
     *
     * Unlike [companyNames], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _companyNames(): JsonField<List<String>> = body._companyNames()

    /**
     * Returns the raw JSON value of [emails].
     *
     * Unlike [emails], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _emails(): JsonField<List<String>> = body._emails()

    /**
     * Returns the raw JSON value of [profileUrls].
     *
     * Unlike [profileUrls], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _profileUrls(): JsonField<List<String>> = body._profileUrls()

    /**
     * Returns the raw JSON value of [removedEmails].
     *
     * Unlike [removedEmails], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _removedEmails(): JsonField<List<String>> = body._removedEmails()

    /**
     * Returns the raw JSON value of [tag].
     *
     * Unlike [tag], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tag(): JsonField<String> = body._tag()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BlacklistUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BlacklistUpdateParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(blacklistUpdateParams: BlacklistUpdateParams) = apply {
            linkedinAccountUuid = blacklistUpdateParams.linkedinAccountUuid
            body = blacklistUpdateParams.body.toBuilder()
            additionalHeaders = blacklistUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = blacklistUpdateParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [companyNames]
         * - [emails]
         * - [profileUrls]
         * - [removedEmails]
         * - [tag]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun companyNames(companyNames: List<String>) = apply { body.companyNames(companyNames) }

        /**
         * Sets [Builder.companyNames] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyNames] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun companyNames(companyNames: JsonField<List<String>>) = apply {
            body.companyNames(companyNames)
        }

        /**
         * Adds a single [String] to [companyNames].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCompanyName(companyName: String) = apply { body.addCompanyName(companyName) }

        fun emails(emails: List<String>) = apply { body.emails(emails) }

        /**
         * Sets [Builder.emails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emails] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun emails(emails: JsonField<List<String>>) = apply { body.emails(emails) }

        /**
         * Adds a single [String] to [emails].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEmail(email: String) = apply { body.addEmail(email) }

        fun profileUrls(profileUrls: List<String>) = apply { body.profileUrls(profileUrls) }

        /**
         * Sets [Builder.profileUrls] to an arbitrary JSON value.
         *
         * You should usually call [Builder.profileUrls] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun profileUrls(profileUrls: JsonField<List<String>>) = apply {
            body.profileUrls(profileUrls)
        }

        /**
         * Adds a single [String] to [profileUrls].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProfileUrl(profileUrl: String) = apply { body.addProfileUrl(profileUrl) }

        fun removedEmails(removedEmails: List<String>) = apply { body.removedEmails(removedEmails) }

        /**
         * Sets [Builder.removedEmails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.removedEmails] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun removedEmails(removedEmails: JsonField<List<String>>) = apply {
            body.removedEmails(removedEmails)
        }

        /**
         * Adds a single [String] to [removedEmails].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRemovedEmail(removedEmail: String) = apply { body.addRemovedEmail(removedEmail) }

        fun tag(tag: String) = apply { body.tag(tag) }

        /**
         * Sets [Builder.tag] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tag] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tag(tag: JsonField<String>) = apply { body.tag(tag) }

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
         * Returns an immutable instance of [BlacklistUpdateParams].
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
        fun build(): BlacklistUpdateParams =
            BlacklistUpdateParams(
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
        private val companyNames: JsonField<List<String>>,
        private val emails: JsonField<List<String>>,
        private val profileUrls: JsonField<List<String>>,
        private val removedEmails: JsonField<List<String>>,
        private val tag: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("companyNames")
            @ExcludeMissing
            companyNames: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("emails")
            @ExcludeMissing
            emails: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("profileUrls")
            @ExcludeMissing
            profileUrls: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("removedEmails")
            @ExcludeMissing
            removedEmails: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("tag") @ExcludeMissing tag: JsonField<String> = JsonMissing.of(),
        ) : this(companyNames, emails, profileUrls, removedEmails, tag, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun companyNames(): Optional<List<String>> = companyNames.getOptional("companyNames")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun emails(): Optional<List<String>> = emails.getOptional("emails")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun profileUrls(): Optional<List<String>> = profileUrls.getOptional("profileUrls")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun removedEmails(): Optional<List<String>> = removedEmails.getOptional("removedEmails")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun tag(): Optional<String> = tag.getOptional("tag")

        /**
         * Returns the raw JSON value of [companyNames].
         *
         * Unlike [companyNames], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("companyNames")
        @ExcludeMissing
        fun _companyNames(): JsonField<List<String>> = companyNames

        /**
         * Returns the raw JSON value of [emails].
         *
         * Unlike [emails], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("emails") @ExcludeMissing fun _emails(): JsonField<List<String>> = emails

        /**
         * Returns the raw JSON value of [profileUrls].
         *
         * Unlike [profileUrls], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("profileUrls")
        @ExcludeMissing
        fun _profileUrls(): JsonField<List<String>> = profileUrls

        /**
         * Returns the raw JSON value of [removedEmails].
         *
         * Unlike [removedEmails], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("removedEmails")
        @ExcludeMissing
        fun _removedEmails(): JsonField<List<String>> = removedEmails

        /**
         * Returns the raw JSON value of [tag].
         *
         * Unlike [tag], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tag") @ExcludeMissing fun _tag(): JsonField<String> = tag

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

            private var companyNames: JsonField<MutableList<String>>? = null
            private var emails: JsonField<MutableList<String>>? = null
            private var profileUrls: JsonField<MutableList<String>>? = null
            private var removedEmails: JsonField<MutableList<String>>? = null
            private var tag: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                companyNames = body.companyNames.map { it.toMutableList() }
                emails = body.emails.map { it.toMutableList() }
                profileUrls = body.profileUrls.map { it.toMutableList() }
                removedEmails = body.removedEmails.map { it.toMutableList() }
                tag = body.tag
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun companyNames(companyNames: List<String>) = companyNames(JsonField.of(companyNames))

            /**
             * Sets [Builder.companyNames] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyNames] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyNames(companyNames: JsonField<List<String>>) = apply {
                this.companyNames = companyNames.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [companyNames].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCompanyName(companyName: String) = apply {
                companyNames =
                    (companyNames ?: JsonField.of(mutableListOf())).also {
                        checkKnown("companyNames", it).add(companyName)
                    }
            }

            fun emails(emails: List<String>) = emails(JsonField.of(emails))

            /**
             * Sets [Builder.emails] to an arbitrary JSON value.
             *
             * You should usually call [Builder.emails] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun emails(emails: JsonField<List<String>>) = apply {
                this.emails = emails.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [emails].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEmail(email: String) = apply {
                emails =
                    (emails ?: JsonField.of(mutableListOf())).also {
                        checkKnown("emails", it).add(email)
                    }
            }

            fun profileUrls(profileUrls: List<String>) = profileUrls(JsonField.of(profileUrls))

            /**
             * Sets [Builder.profileUrls] to an arbitrary JSON value.
             *
             * You should usually call [Builder.profileUrls] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun profileUrls(profileUrls: JsonField<List<String>>) = apply {
                this.profileUrls = profileUrls.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [profileUrls].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProfileUrl(profileUrl: String) = apply {
                profileUrls =
                    (profileUrls ?: JsonField.of(mutableListOf())).also {
                        checkKnown("profileUrls", it).add(profileUrl)
                    }
            }

            fun removedEmails(removedEmails: List<String>) =
                removedEmails(JsonField.of(removedEmails))

            /**
             * Sets [Builder.removedEmails] to an arbitrary JSON value.
             *
             * You should usually call [Builder.removedEmails] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun removedEmails(removedEmails: JsonField<List<String>>) = apply {
                this.removedEmails = removedEmails.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [removedEmails].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRemovedEmail(removedEmail: String) = apply {
                removedEmails =
                    (removedEmails ?: JsonField.of(mutableListOf())).also {
                        checkKnown("removedEmails", it).add(removedEmail)
                    }
            }

            fun tag(tag: String) = tag(JsonField.of(tag))

            /**
             * Sets [Builder.tag] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tag] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tag(tag: JsonField<String>) = apply { this.tag = tag }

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
                    (companyNames ?: JsonMissing.of()).map { it.toImmutable() },
                    (emails ?: JsonMissing.of()).map { it.toImmutable() },
                    (profileUrls ?: JsonMissing.of()).map { it.toImmutable() },
                    (removedEmails ?: JsonMissing.of()).map { it.toImmutable() },
                    tag,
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

            companyNames()
            emails()
            profileUrls()
            removedEmails()
            tag()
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
            (companyNames.asKnown().getOrNull()?.size ?: 0) +
                (emails.asKnown().getOrNull()?.size ?: 0) +
                (profileUrls.asKnown().getOrNull()?.size ?: 0) +
                (removedEmails.asKnown().getOrNull()?.size ?: 0) +
                (if (tag.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                companyNames == other.companyNames &&
                emails == other.emails &&
                profileUrls == other.profileUrls &&
                removedEmails == other.removedEmails &&
                tag == other.tag &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                companyNames,
                emails,
                profileUrls,
                removedEmails,
                tag,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{companyNames=$companyNames, emails=$emails, profileUrls=$profileUrls, removedEmails=$removedEmails, tag=$tag, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BlacklistUpdateParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(linkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BlacklistUpdateParams{linkedinAccountUuid=$linkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
