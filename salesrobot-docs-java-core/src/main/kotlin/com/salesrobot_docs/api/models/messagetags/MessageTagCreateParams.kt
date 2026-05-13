// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.messagetags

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

/** Tag a Chat */
class MessageTagCreateParams
private constructor(
    private val queryLinkedinAccountUuid: String,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun queryLinkedinAccountUuid(): String = queryLinkedinAccountUuid

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun inboxType(): Optional<String> = body.inboxType()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun bodyLinkedinAccountUuid(): Optional<String> = body.bodyLinkedinAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinProspectUuid(): Optional<String> = body.linkedinProspectUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun nylasAccountUuid(): Optional<String> = body.nylasAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun smartleadAccountId(): Optional<String> = body.smartleadAccountId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun tags(): Optional<List<String>> = body.tags()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threadId(): Optional<String> = body.threadId()

    /**
     * Returns the raw JSON value of [inboxType].
     *
     * Unlike [inboxType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _inboxType(): JsonField<String> = body._inboxType()

    /**
     * Returns the raw JSON value of [bodyLinkedinAccountUuid].
     *
     * Unlike [bodyLinkedinAccountUuid], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _bodyLinkedinAccountUuid(): JsonField<String> = body._bodyLinkedinAccountUuid()

    /**
     * Returns the raw JSON value of [linkedinProspectUuid].
     *
     * Unlike [linkedinProspectUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _linkedinProspectUuid(): JsonField<String> = body._linkedinProspectUuid()

    /**
     * Returns the raw JSON value of [nylasAccountUuid].
     *
     * Unlike [nylasAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _nylasAccountUuid(): JsonField<String> = body._nylasAccountUuid()

    /**
     * Returns the raw JSON value of [smartleadAccountId].
     *
     * Unlike [smartleadAccountId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _smartleadAccountId(): JsonField<String> = body._smartleadAccountId()

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tags(): JsonField<List<String>> = body._tags()

    /**
     * Returns the raw JSON value of [threadId].
     *
     * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _threadId(): JsonField<String> = body._threadId()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MessageTagCreateParams].
         *
         * The following fields are required:
         * ```java
         * .queryLinkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MessageTagCreateParams]. */
    class Builder internal constructor() {

        private var queryLinkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(messageTagCreateParams: MessageTagCreateParams) = apply {
            queryLinkedinAccountUuid = messageTagCreateParams.queryLinkedinAccountUuid
            body = messageTagCreateParams.body.toBuilder()
            additionalHeaders = messageTagCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = messageTagCreateParams.additionalQueryParams.toBuilder()
        }

        fun queryLinkedinAccountUuid(queryLinkedinAccountUuid: String) = apply {
            this.queryLinkedinAccountUuid = queryLinkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [inboxType]
         * - [bodyLinkedinAccountUuid]
         * - [linkedinProspectUuid]
         * - [nylasAccountUuid]
         * - [smartleadAccountId]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun inboxType(inboxType: String) = apply { body.inboxType(inboxType) }

        /**
         * Sets [Builder.inboxType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inboxType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun inboxType(inboxType: JsonField<String>) = apply { body.inboxType(inboxType) }

        fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: String) = apply {
            body.bodyLinkedinAccountUuid(bodyLinkedinAccountUuid)
        }

        /**
         * Sets [Builder.bodyLinkedinAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bodyLinkedinAccountUuid] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: JsonField<String>) = apply {
            body.bodyLinkedinAccountUuid(bodyLinkedinAccountUuid)
        }

        fun linkedinProspectUuid(linkedinProspectUuid: String) = apply {
            body.linkedinProspectUuid(linkedinProspectUuid)
        }

        /**
         * Sets [Builder.linkedinProspectUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.linkedinProspectUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun linkedinProspectUuid(linkedinProspectUuid: JsonField<String>) = apply {
            body.linkedinProspectUuid(linkedinProspectUuid)
        }

        fun nylasAccountUuid(nylasAccountUuid: String) = apply {
            body.nylasAccountUuid(nylasAccountUuid)
        }

        /**
         * Sets [Builder.nylasAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nylasAccountUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun nylasAccountUuid(nylasAccountUuid: JsonField<String>) = apply {
            body.nylasAccountUuid(nylasAccountUuid)
        }

        fun smartleadAccountId(smartleadAccountId: String) = apply {
            body.smartleadAccountId(smartleadAccountId)
        }

        /**
         * Sets [Builder.smartleadAccountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.smartleadAccountId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun smartleadAccountId(smartleadAccountId: JsonField<String>) = apply {
            body.smartleadAccountId(smartleadAccountId)
        }

        fun tags(tags: List<String>) = apply { body.tags(tags) }

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tags(tags: JsonField<List<String>>) = apply { body.tags(tags) }

        /**
         * Adds a single [String] to [tags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTag(tag: String) = apply { body.addTag(tag) }

        fun threadId(threadId: String) = apply { body.threadId(threadId) }

        /**
         * Sets [Builder.threadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threadId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun threadId(threadId: JsonField<String>) = apply { body.threadId(threadId) }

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
         * Returns an immutable instance of [MessageTagCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .queryLinkedinAccountUuid()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MessageTagCreateParams =
            MessageTagCreateParams(
                checkRequired("queryLinkedinAccountUuid", queryLinkedinAccountUuid),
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
                put("linkedinAccountUuid", queryLinkedinAccountUuid)
                putAll(additionalQueryParams)
            }
            .build()

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val inboxType: JsonField<String>,
        private val bodyLinkedinAccountUuid: JsonField<String>,
        private val linkedinProspectUuid: JsonField<String>,
        private val nylasAccountUuid: JsonField<String>,
        private val smartleadAccountId: JsonField<String>,
        private val tags: JsonField<List<String>>,
        private val threadId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("inboxType")
            @ExcludeMissing
            inboxType: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinAccountUuid")
            @ExcludeMissing
            bodyLinkedinAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinProspectUuid")
            @ExcludeMissing
            linkedinProspectUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("nylasAccountUuid")
            @ExcludeMissing
            nylasAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("smartleadAccountId")
            @ExcludeMissing
            smartleadAccountId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tags") @ExcludeMissing tags: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("threadId") @ExcludeMissing threadId: JsonField<String> = JsonMissing.of(),
        ) : this(
            inboxType,
            bodyLinkedinAccountUuid,
            linkedinProspectUuid,
            nylasAccountUuid,
            smartleadAccountId,
            tags,
            threadId,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun inboxType(): Optional<String> = inboxType.getOptional("inboxType")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun bodyLinkedinAccountUuid(): Optional<String> =
            bodyLinkedinAccountUuid.getOptional("linkedinAccountUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun linkedinProspectUuid(): Optional<String> =
            linkedinProspectUuid.getOptional("linkedinProspectUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun nylasAccountUuid(): Optional<String> = nylasAccountUuid.getOptional("nylasAccountUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun smartleadAccountId(): Optional<String> =
            smartleadAccountId.getOptional("smartleadAccountId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun tags(): Optional<List<String>> = tags.getOptional("tags")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun threadId(): Optional<String> = threadId.getOptional("threadId")

        /**
         * Returns the raw JSON value of [inboxType].
         *
         * Unlike [inboxType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("inboxType") @ExcludeMissing fun _inboxType(): JsonField<String> = inboxType

        /**
         * Returns the raw JSON value of [bodyLinkedinAccountUuid].
         *
         * Unlike [bodyLinkedinAccountUuid], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("linkedinAccountUuid")
        @ExcludeMissing
        fun _bodyLinkedinAccountUuid(): JsonField<String> = bodyLinkedinAccountUuid

        /**
         * Returns the raw JSON value of [linkedinProspectUuid].
         *
         * Unlike [linkedinProspectUuid], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("linkedinProspectUuid")
        @ExcludeMissing
        fun _linkedinProspectUuid(): JsonField<String> = linkedinProspectUuid

        /**
         * Returns the raw JSON value of [nylasAccountUuid].
         *
         * Unlike [nylasAccountUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("nylasAccountUuid")
        @ExcludeMissing
        fun _nylasAccountUuid(): JsonField<String> = nylasAccountUuid

        /**
         * Returns the raw JSON value of [smartleadAccountId].
         *
         * Unlike [smartleadAccountId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("smartleadAccountId")
        @ExcludeMissing
        fun _smartleadAccountId(): JsonField<String> = smartleadAccountId

        /**
         * Returns the raw JSON value of [tags].
         *
         * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<List<String>> = tags

        /**
         * Returns the raw JSON value of [threadId].
         *
         * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("threadId") @ExcludeMissing fun _threadId(): JsonField<String> = threadId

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

            private var inboxType: JsonField<String> = JsonMissing.of()
            private var bodyLinkedinAccountUuid: JsonField<String> = JsonMissing.of()
            private var linkedinProspectUuid: JsonField<String> = JsonMissing.of()
            private var nylasAccountUuid: JsonField<String> = JsonMissing.of()
            private var smartleadAccountId: JsonField<String> = JsonMissing.of()
            private var tags: JsonField<MutableList<String>>? = null
            private var threadId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                inboxType = body.inboxType
                bodyLinkedinAccountUuid = body.bodyLinkedinAccountUuid
                linkedinProspectUuid = body.linkedinProspectUuid
                nylasAccountUuid = body.nylasAccountUuid
                smartleadAccountId = body.smartleadAccountId
                tags = body.tags.map { it.toMutableList() }
                threadId = body.threadId
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun inboxType(inboxType: String) = inboxType(JsonField.of(inboxType))

            /**
             * Sets [Builder.inboxType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.inboxType] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun inboxType(inboxType: JsonField<String>) = apply { this.inboxType = inboxType }

            fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: String) =
                bodyLinkedinAccountUuid(JsonField.of(bodyLinkedinAccountUuid))

            /**
             * Sets [Builder.bodyLinkedinAccountUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bodyLinkedinAccountUuid] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun bodyLinkedinAccountUuid(bodyLinkedinAccountUuid: JsonField<String>) = apply {
                this.bodyLinkedinAccountUuid = bodyLinkedinAccountUuid
            }

            fun linkedinProspectUuid(linkedinProspectUuid: String) =
                linkedinProspectUuid(JsonField.of(linkedinProspectUuid))

            /**
             * Sets [Builder.linkedinProspectUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.linkedinProspectUuid] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun linkedinProspectUuid(linkedinProspectUuid: JsonField<String>) = apply {
                this.linkedinProspectUuid = linkedinProspectUuid
            }

            fun nylasAccountUuid(nylasAccountUuid: String) =
                nylasAccountUuid(JsonField.of(nylasAccountUuid))

            /**
             * Sets [Builder.nylasAccountUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nylasAccountUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun nylasAccountUuid(nylasAccountUuid: JsonField<String>) = apply {
                this.nylasAccountUuid = nylasAccountUuid
            }

            fun smartleadAccountId(smartleadAccountId: String) =
                smartleadAccountId(JsonField.of(smartleadAccountId))

            /**
             * Sets [Builder.smartleadAccountId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.smartleadAccountId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun smartleadAccountId(smartleadAccountId: JsonField<String>) = apply {
                this.smartleadAccountId = smartleadAccountId
            }

            fun tags(tags: List<String>) = tags(JsonField.of(tags))

            /**
             * Sets [Builder.tags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tags] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tags(tags: JsonField<List<String>>) = apply {
                this.tags = tags.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [tags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTag(tag: String) = apply {
                tags =
                    (tags ?: JsonField.of(mutableListOf())).also { checkKnown("tags", it).add(tag) }
            }

            fun threadId(threadId: String) = threadId(JsonField.of(threadId))

            /**
             * Sets [Builder.threadId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.threadId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun threadId(threadId: JsonField<String>) = apply { this.threadId = threadId }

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
                    inboxType,
                    bodyLinkedinAccountUuid,
                    linkedinProspectUuid,
                    nylasAccountUuid,
                    smartleadAccountId,
                    (tags ?: JsonMissing.of()).map { it.toImmutable() },
                    threadId,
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

            inboxType()
            bodyLinkedinAccountUuid()
            linkedinProspectUuid()
            nylasAccountUuid()
            smartleadAccountId()
            tags()
            threadId()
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
            (if (inboxType.asKnown().isPresent) 1 else 0) +
                (if (bodyLinkedinAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (linkedinProspectUuid.asKnown().isPresent) 1 else 0) +
                (if (nylasAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (smartleadAccountId.asKnown().isPresent) 1 else 0) +
                (tags.asKnown().getOrNull()?.size ?: 0) +
                (if (threadId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                inboxType == other.inboxType &&
                bodyLinkedinAccountUuid == other.bodyLinkedinAccountUuid &&
                linkedinProspectUuid == other.linkedinProspectUuid &&
                nylasAccountUuid == other.nylasAccountUuid &&
                smartleadAccountId == other.smartleadAccountId &&
                tags == other.tags &&
                threadId == other.threadId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                inboxType,
                bodyLinkedinAccountUuid,
                linkedinProspectUuid,
                nylasAccountUuid,
                smartleadAccountId,
                tags,
                threadId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{inboxType=$inboxType, bodyLinkedinAccountUuid=$bodyLinkedinAccountUuid, linkedinProspectUuid=$linkedinProspectUuid, nylasAccountUuid=$nylasAccountUuid, smartleadAccountId=$smartleadAccountId, tags=$tags, threadId=$threadId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MessageTagCreateParams &&
            queryLinkedinAccountUuid == other.queryLinkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(queryLinkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "MessageTagCreateParams{queryLinkedinAccountUuid=$queryLinkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
