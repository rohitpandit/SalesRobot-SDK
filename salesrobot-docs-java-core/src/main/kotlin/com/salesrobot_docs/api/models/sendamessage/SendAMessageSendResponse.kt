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
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SendAMessageSendResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<Data>,
    private val message: JsonField<String>,
    private val success: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("success") @ExcludeMissing success: JsonField<Boolean> = JsonMissing.of(),
    ) : this(data, message, success, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun data(): Optional<Data> = data.getOptional("data")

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
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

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

        /** Returns a mutable builder for constructing an instance of [SendAMessageSendResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SendAMessageSendResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sendAMessageSendResponse: SendAMessageSendResponse) = apply {
            data = sendAMessageSendResponse.data
            message = sendAMessageSendResponse.message
            success = sendAMessageSendResponse.success
            additionalProperties = sendAMessageSendResponse.additionalProperties.toMutableMap()
        }

        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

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
         * Returns an immutable instance of [SendAMessageSendResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SendAMessageSendResponse =
            SendAMessageSendResponse(data, message, success, additionalProperties.toMutableMap())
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
    fun validate(): SendAMessageSendResponse = apply {
        if (validated) {
            return@apply
        }

        data().ifPresent { it.validate() }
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
        (data.asKnown().getOrNull()?.validity() ?: 0) +
            (if (message.asKnown().isPresent) 1 else 0) +
            (if (success.asKnown().isPresent) 1 else 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<Long>,
        private val attachment: JsonField<List<Attachment>>,
        private val messageFailed: JsonField<Boolean>,
        private val messageId: JsonField<String>,
        private val messageOrdinal: JsonField<Int>,
        private val messageSentByMe: JsonField<Boolean>,
        private val messageText: JsonField<String>,
        private val sender: JsonField<String>,
        private val sendingMessage: JsonField<Boolean>,
        private val sentDateTime: JsonField<OffsetDateTime>,
        private val sentTime: JsonField<String>,
        private val sentTimeSendzilla: JsonField<OffsetDateTime>,
        private val subjectText: JsonField<String>,
        private val timeHeader: JsonField<String>,
        private val uuid: JsonField<String>,
        private val videoMessageUrl: JsonField<String>,
        private val voiceMessageUrl: JsonField<String>,
        private val webHookSent: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("attachment")
            @ExcludeMissing
            attachment: JsonField<List<Attachment>> = JsonMissing.of(),
            @JsonProperty("messageFailed")
            @ExcludeMissing
            messageFailed: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("messageId")
            @ExcludeMissing
            messageId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("messageOrdinal")
            @ExcludeMissing
            messageOrdinal: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("messageSentByMe")
            @ExcludeMissing
            messageSentByMe: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("messageText")
            @ExcludeMissing
            messageText: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sender") @ExcludeMissing sender: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sendingMessage")
            @ExcludeMissing
            sendingMessage: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("sentDateTime")
            @ExcludeMissing
            sentDateTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("sentTime")
            @ExcludeMissing
            sentTime: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sentTimeSendzilla")
            @ExcludeMissing
            sentTimeSendzilla: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("subjectText")
            @ExcludeMissing
            subjectText: JsonField<String> = JsonMissing.of(),
            @JsonProperty("timeHeader")
            @ExcludeMissing
            timeHeader: JsonField<String> = JsonMissing.of(),
            @JsonProperty("uuid") @ExcludeMissing uuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("videoMessageURL")
            @ExcludeMissing
            videoMessageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("voiceMessageURL")
            @ExcludeMissing
            voiceMessageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webHookSent")
            @ExcludeMissing
            webHookSent: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            id,
            attachment,
            messageFailed,
            messageId,
            messageOrdinal,
            messageSentByMe,
            messageText,
            sender,
            sendingMessage,
            sentDateTime,
            sentTime,
            sentTimeSendzilla,
            subjectText,
            timeHeader,
            uuid,
            videoMessageUrl,
            voiceMessageUrl,
            webHookSent,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun id(): Optional<Long> = id.getOptional("id")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun attachment(): Optional<List<Attachment>> = attachment.getOptional("attachment")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun messageFailed(): Optional<Boolean> = messageFailed.getOptional("messageFailed")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun messageId(): Optional<String> = messageId.getOptional("messageId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun messageOrdinal(): Optional<Int> = messageOrdinal.getOptional("messageOrdinal")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun messageSentByMe(): Optional<Boolean> = messageSentByMe.getOptional("messageSentByMe")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun messageText(): Optional<String> = messageText.getOptional("messageText")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sender(): Optional<String> = sender.getOptional("sender")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sendingMessage(): Optional<Boolean> = sendingMessage.getOptional("sendingMessage")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sentDateTime(): Optional<OffsetDateTime> = sentDateTime.getOptional("sentDateTime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sentTime(): Optional<String> = sentTime.getOptional("sentTime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sentTimeSendzilla(): Optional<OffsetDateTime> =
            sentTimeSendzilla.getOptional("sentTimeSendzilla")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun subjectText(): Optional<String> = subjectText.getOptional("subjectText")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun timeHeader(): Optional<String> = timeHeader.getOptional("timeHeader")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun uuid(): Optional<String> = uuid.getOptional("uuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun videoMessageUrl(): Optional<String> = videoMessageUrl.getOptional("videoMessageURL")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun voiceMessageUrl(): Optional<String> = voiceMessageUrl.getOptional("voiceMessageURL")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun webHookSent(): Optional<Boolean> = webHookSent.getOptional("webHookSent")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<Long> = id

        /**
         * Returns the raw JSON value of [attachment].
         *
         * Unlike [attachment], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("attachment")
        @ExcludeMissing
        fun _attachment(): JsonField<List<Attachment>> = attachment

        /**
         * Returns the raw JSON value of [messageFailed].
         *
         * Unlike [messageFailed], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("messageFailed")
        @ExcludeMissing
        fun _messageFailed(): JsonField<Boolean> = messageFailed

        /**
         * Returns the raw JSON value of [messageId].
         *
         * Unlike [messageId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("messageId") @ExcludeMissing fun _messageId(): JsonField<String> = messageId

        /**
         * Returns the raw JSON value of [messageOrdinal].
         *
         * Unlike [messageOrdinal], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("messageOrdinal")
        @ExcludeMissing
        fun _messageOrdinal(): JsonField<Int> = messageOrdinal

        /**
         * Returns the raw JSON value of [messageSentByMe].
         *
         * Unlike [messageSentByMe], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("messageSentByMe")
        @ExcludeMissing
        fun _messageSentByMe(): JsonField<Boolean> = messageSentByMe

        /**
         * Returns the raw JSON value of [messageText].
         *
         * Unlike [messageText], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("messageText")
        @ExcludeMissing
        fun _messageText(): JsonField<String> = messageText

        /**
         * Returns the raw JSON value of [sender].
         *
         * Unlike [sender], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sender") @ExcludeMissing fun _sender(): JsonField<String> = sender

        /**
         * Returns the raw JSON value of [sendingMessage].
         *
         * Unlike [sendingMessage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sendingMessage")
        @ExcludeMissing
        fun _sendingMessage(): JsonField<Boolean> = sendingMessage

        /**
         * Returns the raw JSON value of [sentDateTime].
         *
         * Unlike [sentDateTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sentDateTime")
        @ExcludeMissing
        fun _sentDateTime(): JsonField<OffsetDateTime> = sentDateTime

        /**
         * Returns the raw JSON value of [sentTime].
         *
         * Unlike [sentTime], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sentTime") @ExcludeMissing fun _sentTime(): JsonField<String> = sentTime

        /**
         * Returns the raw JSON value of [sentTimeSendzilla].
         *
         * Unlike [sentTimeSendzilla], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sentTimeSendzilla")
        @ExcludeMissing
        fun _sentTimeSendzilla(): JsonField<OffsetDateTime> = sentTimeSendzilla

        /**
         * Returns the raw JSON value of [subjectText].
         *
         * Unlike [subjectText], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("subjectText")
        @ExcludeMissing
        fun _subjectText(): JsonField<String> = subjectText

        /**
         * Returns the raw JSON value of [timeHeader].
         *
         * Unlike [timeHeader], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("timeHeader")
        @ExcludeMissing
        fun _timeHeader(): JsonField<String> = timeHeader

        /**
         * Returns the raw JSON value of [uuid].
         *
         * Unlike [uuid], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("uuid") @ExcludeMissing fun _uuid(): JsonField<String> = uuid

        /**
         * Returns the raw JSON value of [videoMessageUrl].
         *
         * Unlike [videoMessageUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("videoMessageURL")
        @ExcludeMissing
        fun _videoMessageUrl(): JsonField<String> = videoMessageUrl

        /**
         * Returns the raw JSON value of [voiceMessageUrl].
         *
         * Unlike [voiceMessageUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("voiceMessageURL")
        @ExcludeMissing
        fun _voiceMessageUrl(): JsonField<String> = voiceMessageUrl

        /**
         * Returns the raw JSON value of [webHookSent].
         *
         * Unlike [webHookSent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("webHookSent")
        @ExcludeMissing
        fun _webHookSent(): JsonField<Boolean> = webHookSent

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

            private var id: JsonField<Long> = JsonMissing.of()
            private var attachment: JsonField<MutableList<Attachment>>? = null
            private var messageFailed: JsonField<Boolean> = JsonMissing.of()
            private var messageId: JsonField<String> = JsonMissing.of()
            private var messageOrdinal: JsonField<Int> = JsonMissing.of()
            private var messageSentByMe: JsonField<Boolean> = JsonMissing.of()
            private var messageText: JsonField<String> = JsonMissing.of()
            private var sender: JsonField<String> = JsonMissing.of()
            private var sendingMessage: JsonField<Boolean> = JsonMissing.of()
            private var sentDateTime: JsonField<OffsetDateTime> = JsonMissing.of()
            private var sentTime: JsonField<String> = JsonMissing.of()
            private var sentTimeSendzilla: JsonField<OffsetDateTime> = JsonMissing.of()
            private var subjectText: JsonField<String> = JsonMissing.of()
            private var timeHeader: JsonField<String> = JsonMissing.of()
            private var uuid: JsonField<String> = JsonMissing.of()
            private var videoMessageUrl: JsonField<String> = JsonMissing.of()
            private var voiceMessageUrl: JsonField<String> = JsonMissing.of()
            private var webHookSent: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                id = data.id
                attachment = data.attachment.map { it.toMutableList() }
                messageFailed = data.messageFailed
                messageId = data.messageId
                messageOrdinal = data.messageOrdinal
                messageSentByMe = data.messageSentByMe
                messageText = data.messageText
                sender = data.sender
                sendingMessage = data.sendingMessage
                sentDateTime = data.sentDateTime
                sentTime = data.sentTime
                sentTimeSendzilla = data.sentTimeSendzilla
                subjectText = data.subjectText
                timeHeader = data.timeHeader
                uuid = data.uuid
                videoMessageUrl = data.videoMessageUrl
                voiceMessageUrl = data.voiceMessageUrl
                webHookSent = data.webHookSent
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun id(id: Long) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<Long>) = apply { this.id = id }

            fun attachment(attachment: List<Attachment>) = attachment(JsonField.of(attachment))

            /**
             * Sets [Builder.attachment] to an arbitrary JSON value.
             *
             * You should usually call [Builder.attachment] with a well-typed `List<Attachment>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun attachment(attachment: JsonField<List<Attachment>>) = apply {
                this.attachment = attachment.map { it.toMutableList() }
            }

            /**
             * Adds a single [Attachment] to [Builder.attachment].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAttachment(attachment: Attachment) = apply {
                this.attachment =
                    (this.attachment ?: JsonField.of(mutableListOf())).also {
                        checkKnown("attachment", it).add(attachment)
                    }
            }

            fun messageFailed(messageFailed: Boolean) = messageFailed(JsonField.of(messageFailed))

            /**
             * Sets [Builder.messageFailed] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messageFailed] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun messageFailed(messageFailed: JsonField<Boolean>) = apply {
                this.messageFailed = messageFailed
            }

            fun messageId(messageId: String) = messageId(JsonField.of(messageId))

            /**
             * Sets [Builder.messageId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messageId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun messageId(messageId: JsonField<String>) = apply { this.messageId = messageId }

            fun messageOrdinal(messageOrdinal: Int) = messageOrdinal(JsonField.of(messageOrdinal))

            /**
             * Sets [Builder.messageOrdinal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messageOrdinal] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun messageOrdinal(messageOrdinal: JsonField<Int>) = apply {
                this.messageOrdinal = messageOrdinal
            }

            fun messageSentByMe(messageSentByMe: Boolean) =
                messageSentByMe(JsonField.of(messageSentByMe))

            /**
             * Sets [Builder.messageSentByMe] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messageSentByMe] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun messageSentByMe(messageSentByMe: JsonField<Boolean>) = apply {
                this.messageSentByMe = messageSentByMe
            }

            fun messageText(messageText: String) = messageText(JsonField.of(messageText))

            /**
             * Sets [Builder.messageText] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messageText] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun messageText(messageText: JsonField<String>) = apply {
                this.messageText = messageText
            }

            fun sender(sender: String) = sender(JsonField.of(sender))

            /**
             * Sets [Builder.sender] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sender] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sender(sender: JsonField<String>) = apply { this.sender = sender }

            fun sendingMessage(sendingMessage: Boolean) =
                sendingMessage(JsonField.of(sendingMessage))

            /**
             * Sets [Builder.sendingMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sendingMessage] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sendingMessage(sendingMessage: JsonField<Boolean>) = apply {
                this.sendingMessage = sendingMessage
            }

            fun sentDateTime(sentDateTime: OffsetDateTime) =
                sentDateTime(JsonField.of(sentDateTime))

            /**
             * Sets [Builder.sentDateTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sentDateTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun sentDateTime(sentDateTime: JsonField<OffsetDateTime>) = apply {
                this.sentDateTime = sentDateTime
            }

            fun sentTime(sentTime: String) = sentTime(JsonField.of(sentTime))

            /**
             * Sets [Builder.sentTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sentTime] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sentTime(sentTime: JsonField<String>) = apply { this.sentTime = sentTime }

            fun sentTimeSendzilla(sentTimeSendzilla: OffsetDateTime) =
                sentTimeSendzilla(JsonField.of(sentTimeSendzilla))

            /**
             * Sets [Builder.sentTimeSendzilla] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sentTimeSendzilla] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun sentTimeSendzilla(sentTimeSendzilla: JsonField<OffsetDateTime>) = apply {
                this.sentTimeSendzilla = sentTimeSendzilla
            }

            fun subjectText(subjectText: String) = subjectText(JsonField.of(subjectText))

            /**
             * Sets [Builder.subjectText] to an arbitrary JSON value.
             *
             * You should usually call [Builder.subjectText] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun subjectText(subjectText: JsonField<String>) = apply {
                this.subjectText = subjectText
            }

            fun timeHeader(timeHeader: String) = timeHeader(JsonField.of(timeHeader))

            /**
             * Sets [Builder.timeHeader] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeHeader] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeHeader(timeHeader: JsonField<String>) = apply { this.timeHeader = timeHeader }

            fun uuid(uuid: String) = uuid(JsonField.of(uuid))

            /**
             * Sets [Builder.uuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.uuid] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun uuid(uuid: JsonField<String>) = apply { this.uuid = uuid }

            fun videoMessageUrl(videoMessageUrl: String) =
                videoMessageUrl(JsonField.of(videoMessageUrl))

            /**
             * Sets [Builder.videoMessageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.videoMessageUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun videoMessageUrl(videoMessageUrl: JsonField<String>) = apply {
                this.videoMessageUrl = videoMessageUrl
            }

            fun voiceMessageUrl(voiceMessageUrl: String) =
                voiceMessageUrl(JsonField.of(voiceMessageUrl))

            /**
             * Sets [Builder.voiceMessageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceMessageUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voiceMessageUrl(voiceMessageUrl: JsonField<String>) = apply {
                this.voiceMessageUrl = voiceMessageUrl
            }

            fun webHookSent(webHookSent: Boolean) = webHookSent(JsonField.of(webHookSent))

            /**
             * Sets [Builder.webHookSent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webHookSent] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun webHookSent(webHookSent: JsonField<Boolean>) = apply {
                this.webHookSent = webHookSent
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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Data =
                Data(
                    id,
                    (attachment ?: JsonMissing.of()).map { it.toImmutable() },
                    messageFailed,
                    messageId,
                    messageOrdinal,
                    messageSentByMe,
                    messageText,
                    sender,
                    sendingMessage,
                    sentDateTime,
                    sentTime,
                    sentTimeSendzilla,
                    subjectText,
                    timeHeader,
                    uuid,
                    videoMessageUrl,
                    voiceMessageUrl,
                    webHookSent,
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

            id()
            attachment().ifPresent { it.forEach { it.validate() } }
            messageFailed()
            messageId()
            messageOrdinal()
            messageSentByMe()
            messageText()
            sender()
            sendingMessage()
            sentDateTime()
            sentTime()
            sentTimeSendzilla()
            subjectText()
            timeHeader()
            uuid()
            videoMessageUrl()
            voiceMessageUrl()
            webHookSent()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (attachment.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (messageFailed.asKnown().isPresent) 1 else 0) +
                (if (messageId.asKnown().isPresent) 1 else 0) +
                (if (messageOrdinal.asKnown().isPresent) 1 else 0) +
                (if (messageSentByMe.asKnown().isPresent) 1 else 0) +
                (if (messageText.asKnown().isPresent) 1 else 0) +
                (if (sender.asKnown().isPresent) 1 else 0) +
                (if (sendingMessage.asKnown().isPresent) 1 else 0) +
                (if (sentDateTime.asKnown().isPresent) 1 else 0) +
                (if (sentTime.asKnown().isPresent) 1 else 0) +
                (if (sentTimeSendzilla.asKnown().isPresent) 1 else 0) +
                (if (subjectText.asKnown().isPresent) 1 else 0) +
                (if (timeHeader.asKnown().isPresent) 1 else 0) +
                (if (uuid.asKnown().isPresent) 1 else 0) +
                (if (videoMessageUrl.asKnown().isPresent) 1 else 0) +
                (if (voiceMessageUrl.asKnown().isPresent) 1 else 0) +
                (if (webHookSent.asKnown().isPresent) 1 else 0)

        class Attachment
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val duration: JsonField<Long>,
            private val fileName: JsonField<String>,
            private val fileSize: JsonField<Long>,
            private val type: JsonField<String>,
            private val unavailable: JsonField<Boolean>,
            private val url: JsonField<String>,
            private val voiceNote: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("duration")
                @ExcludeMissing
                duration: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("file_name")
                @ExcludeMissing
                fileName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("file_size")
                @ExcludeMissing
                fileSize: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
                @JsonProperty("unavailable")
                @ExcludeMissing
                unavailable: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
                @JsonProperty("voice_note")
                @ExcludeMissing
                voiceNote: JsonField<Boolean> = JsonMissing.of(),
            ) : this(
                id,
                duration,
                fileName,
                fileSize,
                type,
                unavailable,
                url,
                voiceNote,
                mutableMapOf(),
            )

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun duration(): Optional<Long> = duration.getOptional("duration")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fileName(): Optional<String> = fileName.getOptional("file_name")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fileSize(): Optional<Long> = fileSize.getOptional("file_size")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun type(): Optional<String> = type.getOptional("type")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun unavailable(): Optional<Boolean> = unavailable.getOptional("unavailable")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun url(): Optional<String> = url.getOptional("url")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun voiceNote(): Optional<Boolean> = voiceNote.getOptional("voice_note")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [duration].
             *
             * Unlike [duration], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("duration") @ExcludeMissing fun _duration(): JsonField<Long> = duration

            /**
             * Returns the raw JSON value of [fileName].
             *
             * Unlike [fileName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("file_name") @ExcludeMissing fun _fileName(): JsonField<String> = fileName

            /**
             * Returns the raw JSON value of [fileSize].
             *
             * Unlike [fileSize], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("file_size") @ExcludeMissing fun _fileSize(): JsonField<Long> = fileSize

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

            /**
             * Returns the raw JSON value of [unavailable].
             *
             * Unlike [unavailable], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("unavailable")
            @ExcludeMissing
            fun _unavailable(): JsonField<Boolean> = unavailable

            /**
             * Returns the raw JSON value of [url].
             *
             * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

            /**
             * Returns the raw JSON value of [voiceNote].
             *
             * Unlike [voiceNote], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("voice_note")
            @ExcludeMissing
            fun _voiceNote(): JsonField<Boolean> = voiceNote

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

                /** Returns a mutable builder for constructing an instance of [Attachment]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Attachment]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var duration: JsonField<Long> = JsonMissing.of()
                private var fileName: JsonField<String> = JsonMissing.of()
                private var fileSize: JsonField<Long> = JsonMissing.of()
                private var type: JsonField<String> = JsonMissing.of()
                private var unavailable: JsonField<Boolean> = JsonMissing.of()
                private var url: JsonField<String> = JsonMissing.of()
                private var voiceNote: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(attachment: Attachment) = apply {
                    id = attachment.id
                    duration = attachment.duration
                    fileName = attachment.fileName
                    fileSize = attachment.fileSize
                    type = attachment.type
                    unavailable = attachment.unavailable
                    url = attachment.url
                    voiceNote = attachment.voiceNote
                    additionalProperties = attachment.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun duration(duration: Long) = duration(JsonField.of(duration))

                /**
                 * Sets [Builder.duration] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.duration] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun duration(duration: JsonField<Long>) = apply { this.duration = duration }

                fun fileName(fileName: String) = fileName(JsonField.of(fileName))

                /**
                 * Sets [Builder.fileName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fileName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fileName(fileName: JsonField<String>) = apply { this.fileName = fileName }

                fun fileSize(fileSize: Long) = fileSize(JsonField.of(fileSize))

                /**
                 * Sets [Builder.fileSize] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fileSize] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fileSize(fileSize: JsonField<Long>) = apply { this.fileSize = fileSize }

                fun type(type: String) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<String>) = apply { this.type = type }

                fun unavailable(unavailable: Boolean) = unavailable(JsonField.of(unavailable))

                /**
                 * Sets [Builder.unavailable] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.unavailable] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun unavailable(unavailable: JsonField<Boolean>) = apply {
                    this.unavailable = unavailable
                }

                fun url(url: String) = url(JsonField.of(url))

                /**
                 * Sets [Builder.url] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.url] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun url(url: JsonField<String>) = apply { this.url = url }

                fun voiceNote(voiceNote: Boolean) = voiceNote(JsonField.of(voiceNote))

                /**
                 * Sets [Builder.voiceNote] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.voiceNote] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun voiceNote(voiceNote: JsonField<Boolean>) = apply { this.voiceNote = voiceNote }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Attachment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Attachment =
                    Attachment(
                        id,
                        duration,
                        fileName,
                        fileSize,
                        type,
                        unavailable,
                        url,
                        voiceNote,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): Attachment = apply {
                if (validated) {
                    return@apply
                }

                id()
                duration()
                fileName()
                fileSize()
                type()
                unavailable()
                url()
                voiceNote()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (duration.asKnown().isPresent) 1 else 0) +
                    (if (fileName.asKnown().isPresent) 1 else 0) +
                    (if (fileSize.asKnown().isPresent) 1 else 0) +
                    (if (type.asKnown().isPresent) 1 else 0) +
                    (if (unavailable.asKnown().isPresent) 1 else 0) +
                    (if (url.asKnown().isPresent) 1 else 0) +
                    (if (voiceNote.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Attachment &&
                    id == other.id &&
                    duration == other.duration &&
                    fileName == other.fileName &&
                    fileSize == other.fileSize &&
                    type == other.type &&
                    unavailable == other.unavailable &&
                    url == other.url &&
                    voiceNote == other.voiceNote &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    duration,
                    fileName,
                    fileSize,
                    type,
                    unavailable,
                    url,
                    voiceNote,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Attachment{id=$id, duration=$duration, fileName=$fileName, fileSize=$fileSize, type=$type, unavailable=$unavailable, url=$url, voiceNote=$voiceNote, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                id == other.id &&
                attachment == other.attachment &&
                messageFailed == other.messageFailed &&
                messageId == other.messageId &&
                messageOrdinal == other.messageOrdinal &&
                messageSentByMe == other.messageSentByMe &&
                messageText == other.messageText &&
                sender == other.sender &&
                sendingMessage == other.sendingMessage &&
                sentDateTime == other.sentDateTime &&
                sentTime == other.sentTime &&
                sentTimeSendzilla == other.sentTimeSendzilla &&
                subjectText == other.subjectText &&
                timeHeader == other.timeHeader &&
                uuid == other.uuid &&
                videoMessageUrl == other.videoMessageUrl &&
                voiceMessageUrl == other.voiceMessageUrl &&
                webHookSent == other.webHookSent &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                attachment,
                messageFailed,
                messageId,
                messageOrdinal,
                messageSentByMe,
                messageText,
                sender,
                sendingMessage,
                sentDateTime,
                sentTime,
                sentTimeSendzilla,
                subjectText,
                timeHeader,
                uuid,
                videoMessageUrl,
                voiceMessageUrl,
                webHookSent,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{id=$id, attachment=$attachment, messageFailed=$messageFailed, messageId=$messageId, messageOrdinal=$messageOrdinal, messageSentByMe=$messageSentByMe, messageText=$messageText, sender=$sender, sendingMessage=$sendingMessage, sentDateTime=$sentDateTime, sentTime=$sentTime, sentTimeSendzilla=$sentTimeSendzilla, subjectText=$subjectText, timeHeader=$timeHeader, uuid=$uuid, videoMessageUrl=$videoMessageUrl, voiceMessageUrl=$voiceMessageUrl, webHookSent=$webHookSent, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SendAMessageSendResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SendAMessageSendResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
