// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sendamessage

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

/** Send Message to a Prospect */
class SendAMessageSendParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun attachmentFileName(): Optional<String> = body.attachmentFileName()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun attachmentUrl(): Optional<String> = body.attachmentUrl()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinAccountUuid(): Optional<String> = body.linkedinAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun messageToSend(): Optional<String> = body.messageToSend()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectUuid(): Optional<String> = body.prospectUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sentTimeSendzilla(): Optional<String> = body.sentTimeSendzilla()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threadId(): Optional<String> = body.threadId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun unipileChatId(): Optional<String> = body.unipileChatId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun unipileSalesNavChatId(): Optional<String> = body.unipileSalesNavChatId()

    /**
     * Returns the raw JSON value of [attachmentFileName].
     *
     * Unlike [attachmentFileName], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _attachmentFileName(): JsonField<String> = body._attachmentFileName()

    /**
     * Returns the raw JSON value of [attachmentUrl].
     *
     * Unlike [attachmentUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _attachmentUrl(): JsonField<String> = body._attachmentUrl()

    /**
     * Returns the raw JSON value of [linkedinAccountUuid].
     *
     * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _linkedinAccountUuid(): JsonField<String> = body._linkedinAccountUuid()

    /**
     * Returns the raw JSON value of [messageToSend].
     *
     * Unlike [messageToSend], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _messageToSend(): JsonField<String> = body._messageToSend()

    /**
     * Returns the raw JSON value of [prospectUuid].
     *
     * Unlike [prospectUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _prospectUuid(): JsonField<String> = body._prospectUuid()

    /**
     * Returns the raw JSON value of [sentTimeSendzilla].
     *
     * Unlike [sentTimeSendzilla], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _sentTimeSendzilla(): JsonField<String> = body._sentTimeSendzilla()

    /**
     * Returns the raw JSON value of [threadId].
     *
     * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _threadId(): JsonField<String> = body._threadId()

    /**
     * Returns the raw JSON value of [unipileChatId].
     *
     * Unlike [unipileChatId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _unipileChatId(): JsonField<String> = body._unipileChatId()

    /**
     * Returns the raw JSON value of [unipileSalesNavChatId].
     *
     * Unlike [unipileSalesNavChatId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _unipileSalesNavChatId(): JsonField<String> = body._unipileSalesNavChatId()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): SendAMessageSendParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [SendAMessageSendParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SendAMessageSendParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sendAMessageSendParams: SendAMessageSendParams) = apply {
            body = sendAMessageSendParams.body.toBuilder()
            additionalHeaders = sendAMessageSendParams.additionalHeaders.toBuilder()
            additionalQueryParams = sendAMessageSendParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [attachmentFileName]
         * - [attachmentUrl]
         * - [linkedinAccountUuid]
         * - [messageToSend]
         * - [prospectUuid]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun attachmentFileName(attachmentFileName: String) = apply {
            body.attachmentFileName(attachmentFileName)
        }

        /**
         * Sets [Builder.attachmentFileName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.attachmentFileName] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun attachmentFileName(attachmentFileName: JsonField<String>) = apply {
            body.attachmentFileName(attachmentFileName)
        }

        fun attachmentUrl(attachmentUrl: String) = apply { body.attachmentUrl(attachmentUrl) }

        /**
         * Sets [Builder.attachmentUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.attachmentUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun attachmentUrl(attachmentUrl: JsonField<String>) = apply {
            body.attachmentUrl(attachmentUrl)
        }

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

        fun messageToSend(messageToSend: String) = apply { body.messageToSend(messageToSend) }

        /**
         * Sets [Builder.messageToSend] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messageToSend] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun messageToSend(messageToSend: JsonField<String>) = apply {
            body.messageToSend(messageToSend)
        }

        fun prospectUuid(prospectUuid: String) = apply { body.prospectUuid(prospectUuid) }

        /**
         * Sets [Builder.prospectUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun prospectUuid(prospectUuid: JsonField<String>) = apply {
            body.prospectUuid(prospectUuid)
        }

        fun sentTimeSendzilla(sentTimeSendzilla: String) = apply {
            body.sentTimeSendzilla(sentTimeSendzilla)
        }

        /**
         * Sets [Builder.sentTimeSendzilla] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentTimeSendzilla] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sentTimeSendzilla(sentTimeSendzilla: JsonField<String>) = apply {
            body.sentTimeSendzilla(sentTimeSendzilla)
        }

        fun threadId(threadId: String) = apply { body.threadId(threadId) }

        /**
         * Sets [Builder.threadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threadId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun threadId(threadId: JsonField<String>) = apply { body.threadId(threadId) }

        fun unipileChatId(unipileChatId: String) = apply { body.unipileChatId(unipileChatId) }

        /**
         * Sets [Builder.unipileChatId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unipileChatId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun unipileChatId(unipileChatId: JsonField<String>) = apply {
            body.unipileChatId(unipileChatId)
        }

        fun unipileSalesNavChatId(unipileSalesNavChatId: String) = apply {
            body.unipileSalesNavChatId(unipileSalesNavChatId)
        }

        /**
         * Sets [Builder.unipileSalesNavChatId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unipileSalesNavChatId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun unipileSalesNavChatId(unipileSalesNavChatId: JsonField<String>) = apply {
            body.unipileSalesNavChatId(unipileSalesNavChatId)
        }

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
         * Returns an immutable instance of [SendAMessageSendParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SendAMessageSendParams =
            SendAMessageSendParams(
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
        private val attachmentFileName: JsonField<String>,
        private val attachmentUrl: JsonField<String>,
        private val linkedinAccountUuid: JsonField<String>,
        private val messageToSend: JsonField<String>,
        private val prospectUuid: JsonField<String>,
        private val sentTimeSendzilla: JsonField<String>,
        private val threadId: JsonField<String>,
        private val unipileChatId: JsonField<String>,
        private val unipileSalesNavChatId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("attachmentFileName")
            @ExcludeMissing
            attachmentFileName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("attachmentUrl")
            @ExcludeMissing
            attachmentUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinAccountUuid")
            @ExcludeMissing
            linkedinAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("messageToSend")
            @ExcludeMissing
            messageToSend: JsonField<String> = JsonMissing.of(),
            @JsonProperty("prospectUuid")
            @ExcludeMissing
            prospectUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sentTimeSendzilla")
            @ExcludeMissing
            sentTimeSendzilla: JsonField<String> = JsonMissing.of(),
            @JsonProperty("threadId")
            @ExcludeMissing
            threadId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("unipileChatId")
            @ExcludeMissing
            unipileChatId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("unipileSalesNavChatId")
            @ExcludeMissing
            unipileSalesNavChatId: JsonField<String> = JsonMissing.of(),
        ) : this(
            attachmentFileName,
            attachmentUrl,
            linkedinAccountUuid,
            messageToSend,
            prospectUuid,
            sentTimeSendzilla,
            threadId,
            unipileChatId,
            unipileSalesNavChatId,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun attachmentFileName(): Optional<String> =
            attachmentFileName.getOptional("attachmentFileName")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun attachmentUrl(): Optional<String> = attachmentUrl.getOptional("attachmentUrl")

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
        fun messageToSend(): Optional<String> = messageToSend.getOptional("messageToSend")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun prospectUuid(): Optional<String> = prospectUuid.getOptional("prospectUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sentTimeSendzilla(): Optional<String> =
            sentTimeSendzilla.getOptional("sentTimeSendzilla")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun threadId(): Optional<String> = threadId.getOptional("threadId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun unipileChatId(): Optional<String> = unipileChatId.getOptional("unipileChatId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun unipileSalesNavChatId(): Optional<String> =
            unipileSalesNavChatId.getOptional("unipileSalesNavChatId")

        /**
         * Returns the raw JSON value of [attachmentFileName].
         *
         * Unlike [attachmentFileName], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("attachmentFileName")
        @ExcludeMissing
        fun _attachmentFileName(): JsonField<String> = attachmentFileName

        /**
         * Returns the raw JSON value of [attachmentUrl].
         *
         * Unlike [attachmentUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("attachmentUrl")
        @ExcludeMissing
        fun _attachmentUrl(): JsonField<String> = attachmentUrl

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
         * Returns the raw JSON value of [messageToSend].
         *
         * Unlike [messageToSend], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("messageToSend")
        @ExcludeMissing
        fun _messageToSend(): JsonField<String> = messageToSend

        /**
         * Returns the raw JSON value of [prospectUuid].
         *
         * Unlike [prospectUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("prospectUuid")
        @ExcludeMissing
        fun _prospectUuid(): JsonField<String> = prospectUuid

        /**
         * Returns the raw JSON value of [sentTimeSendzilla].
         *
         * Unlike [sentTimeSendzilla], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sentTimeSendzilla")
        @ExcludeMissing
        fun _sentTimeSendzilla(): JsonField<String> = sentTimeSendzilla

        /**
         * Returns the raw JSON value of [threadId].
         *
         * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("threadId") @ExcludeMissing fun _threadId(): JsonField<String> = threadId

        /**
         * Returns the raw JSON value of [unipileChatId].
         *
         * Unlike [unipileChatId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("unipileChatId")
        @ExcludeMissing
        fun _unipileChatId(): JsonField<String> = unipileChatId

        /**
         * Returns the raw JSON value of [unipileSalesNavChatId].
         *
         * Unlike [unipileSalesNavChatId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("unipileSalesNavChatId")
        @ExcludeMissing
        fun _unipileSalesNavChatId(): JsonField<String> = unipileSalesNavChatId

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

            private var attachmentFileName: JsonField<String> = JsonMissing.of()
            private var attachmentUrl: JsonField<String> = JsonMissing.of()
            private var linkedinAccountUuid: JsonField<String> = JsonMissing.of()
            private var messageToSend: JsonField<String> = JsonMissing.of()
            private var prospectUuid: JsonField<String> = JsonMissing.of()
            private var sentTimeSendzilla: JsonField<String> = JsonMissing.of()
            private var threadId: JsonField<String> = JsonMissing.of()
            private var unipileChatId: JsonField<String> = JsonMissing.of()
            private var unipileSalesNavChatId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                attachmentFileName = body.attachmentFileName
                attachmentUrl = body.attachmentUrl
                linkedinAccountUuid = body.linkedinAccountUuid
                messageToSend = body.messageToSend
                prospectUuid = body.prospectUuid
                sentTimeSendzilla = body.sentTimeSendzilla
                threadId = body.threadId
                unipileChatId = body.unipileChatId
                unipileSalesNavChatId = body.unipileSalesNavChatId
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun attachmentFileName(attachmentFileName: String) =
                attachmentFileName(JsonField.of(attachmentFileName))

            /**
             * Sets [Builder.attachmentFileName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.attachmentFileName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun attachmentFileName(attachmentFileName: JsonField<String>) = apply {
                this.attachmentFileName = attachmentFileName
            }

            fun attachmentUrl(attachmentUrl: String) = attachmentUrl(JsonField.of(attachmentUrl))

            /**
             * Sets [Builder.attachmentUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.attachmentUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun attachmentUrl(attachmentUrl: JsonField<String>) = apply {
                this.attachmentUrl = attachmentUrl
            }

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

            fun messageToSend(messageToSend: String) = messageToSend(JsonField.of(messageToSend))

            /**
             * Sets [Builder.messageToSend] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messageToSend] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun messageToSend(messageToSend: JsonField<String>) = apply {
                this.messageToSend = messageToSend
            }

            fun prospectUuid(prospectUuid: String) = prospectUuid(JsonField.of(prospectUuid))

            /**
             * Sets [Builder.prospectUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prospectUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun prospectUuid(prospectUuid: JsonField<String>) = apply {
                this.prospectUuid = prospectUuid
            }

            fun sentTimeSendzilla(sentTimeSendzilla: String) =
                sentTimeSendzilla(JsonField.of(sentTimeSendzilla))

            /**
             * Sets [Builder.sentTimeSendzilla] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sentTimeSendzilla] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sentTimeSendzilla(sentTimeSendzilla: JsonField<String>) = apply {
                this.sentTimeSendzilla = sentTimeSendzilla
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

            fun unipileChatId(unipileChatId: String) = unipileChatId(JsonField.of(unipileChatId))

            /**
             * Sets [Builder.unipileChatId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.unipileChatId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun unipileChatId(unipileChatId: JsonField<String>) = apply {
                this.unipileChatId = unipileChatId
            }

            fun unipileSalesNavChatId(unipileSalesNavChatId: String) =
                unipileSalesNavChatId(JsonField.of(unipileSalesNavChatId))

            /**
             * Sets [Builder.unipileSalesNavChatId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.unipileSalesNavChatId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun unipileSalesNavChatId(unipileSalesNavChatId: JsonField<String>) = apply {
                this.unipileSalesNavChatId = unipileSalesNavChatId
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    attachmentFileName,
                    attachmentUrl,
                    linkedinAccountUuid,
                    messageToSend,
                    prospectUuid,
                    sentTimeSendzilla,
                    threadId,
                    unipileChatId,
                    unipileSalesNavChatId,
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

            attachmentFileName()
            attachmentUrl()
            linkedinAccountUuid()
            messageToSend()
            prospectUuid()
            sentTimeSendzilla()
            threadId()
            unipileChatId()
            unipileSalesNavChatId()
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
            (if (attachmentFileName.asKnown().isPresent) 1 else 0) +
                (if (attachmentUrl.asKnown().isPresent) 1 else 0) +
                (if (linkedinAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (messageToSend.asKnown().isPresent) 1 else 0) +
                (if (prospectUuid.asKnown().isPresent) 1 else 0) +
                (if (sentTimeSendzilla.asKnown().isPresent) 1 else 0) +
                (if (threadId.asKnown().isPresent) 1 else 0) +
                (if (unipileChatId.asKnown().isPresent) 1 else 0) +
                (if (unipileSalesNavChatId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                attachmentFileName == other.attachmentFileName &&
                attachmentUrl == other.attachmentUrl &&
                linkedinAccountUuid == other.linkedinAccountUuid &&
                messageToSend == other.messageToSend &&
                prospectUuid == other.prospectUuid &&
                sentTimeSendzilla == other.sentTimeSendzilla &&
                threadId == other.threadId &&
                unipileChatId == other.unipileChatId &&
                unipileSalesNavChatId == other.unipileSalesNavChatId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                attachmentFileName,
                attachmentUrl,
                linkedinAccountUuid,
                messageToSend,
                prospectUuid,
                sentTimeSendzilla,
                threadId,
                unipileChatId,
                unipileSalesNavChatId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{attachmentFileName=$attachmentFileName, attachmentUrl=$attachmentUrl, linkedinAccountUuid=$linkedinAccountUuid, messageToSend=$messageToSend, prospectUuid=$prospectUuid, sentTimeSendzilla=$sentTimeSendzilla, threadId=$threadId, unipileChatId=$unipileChatId, unipileSalesNavChatId=$unipileSalesNavChatId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SendAMessageSendParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SendAMessageSendParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
