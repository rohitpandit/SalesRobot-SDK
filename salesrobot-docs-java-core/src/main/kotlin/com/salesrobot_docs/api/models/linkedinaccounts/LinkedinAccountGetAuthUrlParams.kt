// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

/** Get Auth URL */
class LinkedinAccountGetAuthUrlParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun billAccount(): Optional<Boolean> = body.billAccount()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun domain(): Optional<String> = body.domain()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun editAccount(): Optional<Boolean> = body.editAccount()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailId(): Optional<String> = body.emailId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinAccountUuid(): Optional<String> = body.linkedinAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun path(): Optional<String> = body.path()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun timeZone(): Optional<String> = body.timeZone()

    /**
     * Returns the raw JSON value of [billAccount].
     *
     * Unlike [billAccount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billAccount(): JsonField<Boolean> = body._billAccount()

    /**
     * Returns the raw JSON value of [domain].
     *
     * Unlike [domain], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _domain(): JsonField<String> = body._domain()

    /**
     * Returns the raw JSON value of [editAccount].
     *
     * Unlike [editAccount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _editAccount(): JsonField<Boolean> = body._editAccount()

    /**
     * Returns the raw JSON value of [emailId].
     *
     * Unlike [emailId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _emailId(): JsonField<String> = body._emailId()

    /**
     * Returns the raw JSON value of [linkedinAccountUuid].
     *
     * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _linkedinAccountUuid(): JsonField<String> = body._linkedinAccountUuid()

    /**
     * Returns the raw JSON value of [path].
     *
     * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _path(): JsonField<String> = body._path()

    /**
     * Returns the raw JSON value of [timeZone].
     *
     * Unlike [timeZone], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _timeZone(): JsonField<String> = body._timeZone()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): LinkedinAccountGetAuthUrlParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [LinkedinAccountGetAuthUrlParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinAccountGetAuthUrlParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(linkedinAccountGetAuthUrlParams: LinkedinAccountGetAuthUrlParams) =
            apply {
                body = linkedinAccountGetAuthUrlParams.body.toBuilder()
                additionalHeaders = linkedinAccountGetAuthUrlParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    linkedinAccountGetAuthUrlParams.additionalQueryParams.toBuilder()
            }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [billAccount]
         * - [domain]
         * - [editAccount]
         * - [emailId]
         * - [linkedinAccountUuid]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun billAccount(billAccount: Boolean) = apply { body.billAccount(billAccount) }

        /**
         * Sets [Builder.billAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billAccount] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun billAccount(billAccount: JsonField<Boolean>) = apply { body.billAccount(billAccount) }

        fun domain(domain: String) = apply { body.domain(domain) }

        /**
         * Sets [Builder.domain] to an arbitrary JSON value.
         *
         * You should usually call [Builder.domain] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun domain(domain: JsonField<String>) = apply { body.domain(domain) }

        fun editAccount(editAccount: Boolean) = apply { body.editAccount(editAccount) }

        /**
         * Sets [Builder.editAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.editAccount] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun editAccount(editAccount: JsonField<Boolean>) = apply { body.editAccount(editAccount) }

        fun emailId(emailId: String) = apply { body.emailId(emailId) }

        /**
         * Sets [Builder.emailId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun emailId(emailId: JsonField<String>) = apply { body.emailId(emailId) }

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

        fun path(path: String) = apply { body.path(path) }

        /**
         * Sets [Builder.path] to an arbitrary JSON value.
         *
         * You should usually call [Builder.path] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun path(path: JsonField<String>) = apply { body.path(path) }

        fun timeZone(timeZone: String) = apply { body.timeZone(timeZone) }

        /**
         * Sets [Builder.timeZone] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeZone] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun timeZone(timeZone: JsonField<String>) = apply { body.timeZone(timeZone) }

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
         * Returns an immutable instance of [LinkedinAccountGetAuthUrlParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinAccountGetAuthUrlParams =
            LinkedinAccountGetAuthUrlParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val billAccount: JsonField<Boolean>,
        private val domain: JsonField<String>,
        private val editAccount: JsonField<Boolean>,
        private val emailId: JsonField<String>,
        private val linkedinAccountUuid: JsonField<String>,
        private val path: JsonField<String>,
        private val timeZone: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("billAccount")
            @ExcludeMissing
            billAccount: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("domain") @ExcludeMissing domain: JsonField<String> = JsonMissing.of(),
            @JsonProperty("editAccount")
            @ExcludeMissing
            editAccount: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("emailId") @ExcludeMissing emailId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinAccountUuid")
            @ExcludeMissing
            linkedinAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
            @JsonProperty("timeZone") @ExcludeMissing timeZone: JsonField<String> = JsonMissing.of(),
        ) : this(
            billAccount,
            domain,
            editAccount,
            emailId,
            linkedinAccountUuid,
            path,
            timeZone,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun billAccount(): Optional<Boolean> = billAccount.getOptional("billAccount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun domain(): Optional<String> = domain.getOptional("domain")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun editAccount(): Optional<Boolean> = editAccount.getOptional("editAccount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun emailId(): Optional<String> = emailId.getOptional("emailId")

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
        fun path(): Optional<String> = path.getOptional("path")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun timeZone(): Optional<String> = timeZone.getOptional("timeZone")

        /**
         * Returns the raw JSON value of [billAccount].
         *
         * Unlike [billAccount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("billAccount")
        @ExcludeMissing
        fun _billAccount(): JsonField<Boolean> = billAccount

        /**
         * Returns the raw JSON value of [domain].
         *
         * Unlike [domain], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("domain") @ExcludeMissing fun _domain(): JsonField<String> = domain

        /**
         * Returns the raw JSON value of [editAccount].
         *
         * Unlike [editAccount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("editAccount")
        @ExcludeMissing
        fun _editAccount(): JsonField<Boolean> = editAccount

        /**
         * Returns the raw JSON value of [emailId].
         *
         * Unlike [emailId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("emailId") @ExcludeMissing fun _emailId(): JsonField<String> = emailId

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
         * Returns the raw JSON value of [path].
         *
         * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var billAccount: JsonField<Boolean> = JsonMissing.of()
            private var domain: JsonField<String> = JsonMissing.of()
            private var editAccount: JsonField<Boolean> = JsonMissing.of()
            private var emailId: JsonField<String> = JsonMissing.of()
            private var linkedinAccountUuid: JsonField<String> = JsonMissing.of()
            private var path: JsonField<String> = JsonMissing.of()
            private var timeZone: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                billAccount = body.billAccount
                domain = body.domain
                editAccount = body.editAccount
                emailId = body.emailId
                linkedinAccountUuid = body.linkedinAccountUuid
                path = body.path
                timeZone = body.timeZone
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun billAccount(billAccount: Boolean) = billAccount(JsonField.of(billAccount))

            /**
             * Sets [Builder.billAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billAccount] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billAccount(billAccount: JsonField<Boolean>) = apply {
                this.billAccount = billAccount
            }

            fun domain(domain: String) = domain(JsonField.of(domain))

            /**
             * Sets [Builder.domain] to an arbitrary JSON value.
             *
             * You should usually call [Builder.domain] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun domain(domain: JsonField<String>) = apply { this.domain = domain }

            fun editAccount(editAccount: Boolean) = editAccount(JsonField.of(editAccount))

            /**
             * Sets [Builder.editAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.editAccount] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun editAccount(editAccount: JsonField<Boolean>) = apply {
                this.editAccount = editAccount
            }

            fun emailId(emailId: String) = emailId(JsonField.of(emailId))

            /**
             * Sets [Builder.emailId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.emailId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun emailId(emailId: JsonField<String>) = apply { this.emailId = emailId }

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

            fun path(path: String) = path(JsonField.of(path))

            /**
             * Sets [Builder.path] to an arbitrary JSON value.
             *
             * You should usually call [Builder.path] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun path(path: JsonField<String>) = apply { this.path = path }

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    billAccount,
                    domain,
                    editAccount,
                    emailId,
                    linkedinAccountUuid,
                    path,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            billAccount()
            domain()
            editAccount()
            emailId()
            linkedinAccountUuid()
            path()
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
            (if (billAccount.asKnown().isPresent) 1 else 0) +
                (if (domain.asKnown().isPresent) 1 else 0) +
                (if (editAccount.asKnown().isPresent) 1 else 0) +
                (if (emailId.asKnown().isPresent) 1 else 0) +
                (if (linkedinAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (path.asKnown().isPresent) 1 else 0) +
                (if (timeZone.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                billAccount == other.billAccount &&
                domain == other.domain &&
                editAccount == other.editAccount &&
                emailId == other.emailId &&
                linkedinAccountUuid == other.linkedinAccountUuid &&
                path == other.path &&
                timeZone == other.timeZone &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                billAccount,
                domain,
                editAccount,
                emailId,
                linkedinAccountUuid,
                path,
                timeZone,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{billAccount=$billAccount, domain=$domain, editAccount=$editAccount, emailId=$emailId, linkedinAccountUuid=$linkedinAccountUuid, path=$path, timeZone=$timeZone, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinAccountGetAuthUrlParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "LinkedinAccountGetAuthUrlParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
