// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class AiVoicePersonalizationCreateVoiceCloneResponse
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

        /**
         * Returns a mutable builder for constructing an instance of
         * [AiVoicePersonalizationCreateVoiceCloneResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AiVoicePersonalizationCreateVoiceCloneResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            aiVoicePersonalizationCreateVoiceCloneResponse:
                AiVoicePersonalizationCreateVoiceCloneResponse
        ) = apply {
            data = aiVoicePersonalizationCreateVoiceCloneResponse.data
            message = aiVoicePersonalizationCreateVoiceCloneResponse.message
            success = aiVoicePersonalizationCreateVoiceCloneResponse.success
            additionalProperties =
                aiVoicePersonalizationCreateVoiceCloneResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [AiVoicePersonalizationCreateVoiceCloneResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AiVoicePersonalizationCreateVoiceCloneResponse =
            AiVoicePersonalizationCreateVoiceCloneResponse(
                data,
                message,
                success,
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
    fun validate(): AiVoicePersonalizationCreateVoiceCloneResponse = apply {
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
        private val createdAt: JsonField<OffsetDateTime>,
        private val description: JsonField<String>,
        private val lastUpdated: JsonField<OffsetDateTime>,
        private val requiresVerification: JsonField<Boolean>,
        private val sampleVoiceMessageUrl: JsonField<String>,
        private val status: JsonField<String>,
        private val voiceName: JsonField<String>,
        private val voiceUuid: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("createdAt")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("lastUpdated")
            @ExcludeMissing
            lastUpdated: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("requiresVerification")
            @ExcludeMissing
            requiresVerification: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("sampleVoiceMessageURL")
            @ExcludeMissing
            sampleVoiceMessageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
            @JsonProperty("voiceName")
            @ExcludeMissing
            voiceName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("voiceUuid")
            @ExcludeMissing
            voiceUuid: JsonField<String> = JsonMissing.of(),
        ) : this(
            createdAt,
            description,
            lastUpdated,
            requiresVerification,
            sampleVoiceMessageUrl,
            status,
            voiceName,
            voiceUuid,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("createdAt")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun lastUpdated(): Optional<OffsetDateTime> = lastUpdated.getOptional("lastUpdated")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun requiresVerification(): Optional<Boolean> =
            requiresVerification.getOptional("requiresVerification")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sampleVoiceMessageUrl(): Optional<String> =
            sampleVoiceMessageUrl.getOptional("sampleVoiceMessageURL")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun status(): Optional<String> = status.getOptional("status")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun voiceName(): Optional<String> = voiceName.getOptional("voiceName")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun voiceUuid(): Optional<String> = voiceUuid.getOptional("voiceUuid")

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("createdAt")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [lastUpdated].
         *
         * Unlike [lastUpdated], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("lastUpdated")
        @ExcludeMissing
        fun _lastUpdated(): JsonField<OffsetDateTime> = lastUpdated

        /**
         * Returns the raw JSON value of [requiresVerification].
         *
         * Unlike [requiresVerification], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("requiresVerification")
        @ExcludeMissing
        fun _requiresVerification(): JsonField<Boolean> = requiresVerification

        /**
         * Returns the raw JSON value of [sampleVoiceMessageUrl].
         *
         * Unlike [sampleVoiceMessageUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("sampleVoiceMessageURL")
        @ExcludeMissing
        fun _sampleVoiceMessageUrl(): JsonField<String> = sampleVoiceMessageUrl

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

        /**
         * Returns the raw JSON value of [voiceName].
         *
         * Unlike [voiceName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voiceName") @ExcludeMissing fun _voiceName(): JsonField<String> = voiceName

        /**
         * Returns the raw JSON value of [voiceUuid].
         *
         * Unlike [voiceUuid], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voiceUuid") @ExcludeMissing fun _voiceUuid(): JsonField<String> = voiceUuid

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

            private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var lastUpdated: JsonField<OffsetDateTime> = JsonMissing.of()
            private var requiresVerification: JsonField<Boolean> = JsonMissing.of()
            private var sampleVoiceMessageUrl: JsonField<String> = JsonMissing.of()
            private var status: JsonField<String> = JsonMissing.of()
            private var voiceName: JsonField<String> = JsonMissing.of()
            private var voiceUuid: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                createdAt = data.createdAt
                description = data.description
                lastUpdated = data.lastUpdated
                requiresVerification = data.requiresVerification
                sampleVoiceMessageUrl = data.sampleVoiceMessageUrl
                status = data.status
                voiceName = data.voiceName
                voiceUuid = data.voiceUuid
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            fun lastUpdated(lastUpdated: OffsetDateTime) = lastUpdated(JsonField.of(lastUpdated))

            /**
             * Sets [Builder.lastUpdated] to an arbitrary JSON value.
             *
             * You should usually call [Builder.lastUpdated] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun lastUpdated(lastUpdated: JsonField<OffsetDateTime>) = apply {
                this.lastUpdated = lastUpdated
            }

            fun requiresVerification(requiresVerification: Boolean) =
                requiresVerification(JsonField.of(requiresVerification))

            /**
             * Sets [Builder.requiresVerification] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requiresVerification] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun requiresVerification(requiresVerification: JsonField<Boolean>) = apply {
                this.requiresVerification = requiresVerification
            }

            fun sampleVoiceMessageUrl(sampleVoiceMessageUrl: String) =
                sampleVoiceMessageUrl(JsonField.of(sampleVoiceMessageUrl))

            /**
             * Sets [Builder.sampleVoiceMessageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sampleVoiceMessageUrl] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun sampleVoiceMessageUrl(sampleVoiceMessageUrl: JsonField<String>) = apply {
                this.sampleVoiceMessageUrl = sampleVoiceMessageUrl
            }

            fun status(status: String) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<String>) = apply { this.status = status }

            fun voiceName(voiceName: String) = voiceName(JsonField.of(voiceName))

            /**
             * Sets [Builder.voiceName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voiceName(voiceName: JsonField<String>) = apply { this.voiceName = voiceName }

            fun voiceUuid(voiceUuid: String) = voiceUuid(JsonField.of(voiceUuid))

            /**
             * Sets [Builder.voiceUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceUuid] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voiceUuid(voiceUuid: JsonField<String>) = apply { this.voiceUuid = voiceUuid }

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
                    createdAt,
                    description,
                    lastUpdated,
                    requiresVerification,
                    sampleVoiceMessageUrl,
                    status,
                    voiceName,
                    voiceUuid,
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

            createdAt()
            description()
            lastUpdated()
            requiresVerification()
            sampleVoiceMessageUrl()
            status()
            voiceName()
            voiceUuid()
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
            (if (createdAt.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (if (lastUpdated.asKnown().isPresent) 1 else 0) +
                (if (requiresVerification.asKnown().isPresent) 1 else 0) +
                (if (sampleVoiceMessageUrl.asKnown().isPresent) 1 else 0) +
                (if (status.asKnown().isPresent) 1 else 0) +
                (if (voiceName.asKnown().isPresent) 1 else 0) +
                (if (voiceUuid.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                createdAt == other.createdAt &&
                description == other.description &&
                lastUpdated == other.lastUpdated &&
                requiresVerification == other.requiresVerification &&
                sampleVoiceMessageUrl == other.sampleVoiceMessageUrl &&
                status == other.status &&
                voiceName == other.voiceName &&
                voiceUuid == other.voiceUuid &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                createdAt,
                description,
                lastUpdated,
                requiresVerification,
                sampleVoiceMessageUrl,
                status,
                voiceName,
                voiceUuid,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{createdAt=$createdAt, description=$description, lastUpdated=$lastUpdated, requiresVerification=$requiresVerification, sampleVoiceMessageUrl=$sampleVoiceMessageUrl, status=$status, voiceName=$voiceName, voiceUuid=$voiceUuid, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AiVoicePersonalizationCreateVoiceCloneResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AiVoicePersonalizationCreateVoiceCloneResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
