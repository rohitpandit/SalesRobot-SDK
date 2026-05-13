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
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

/** Create Voice Clone */
class AiVoicePersonalizationCreateVoiceCloneParams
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
    fun audioData(): Optional<String> = body.audioData()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun removeBackgroundNoise(): Optional<Boolean> = body.removeBackgroundNoise()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun voiceName(): Optional<String> = body.voiceName()

    /**
     * Returns the raw JSON value of [audioData].
     *
     * Unlike [audioData], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _audioData(): JsonField<String> = body._audioData()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [removeBackgroundNoise].
     *
     * Unlike [removeBackgroundNoise], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _removeBackgroundNoise(): JsonField<Boolean> = body._removeBackgroundNoise()

    /**
     * Returns the raw JSON value of [voiceName].
     *
     * Unlike [voiceName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _voiceName(): JsonField<String> = body._voiceName()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [AiVoicePersonalizationCreateVoiceCloneParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AiVoicePersonalizationCreateVoiceCloneParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(
            aiVoicePersonalizationCreateVoiceCloneParams:
                AiVoicePersonalizationCreateVoiceCloneParams
        ) = apply {
            linkedinAccountUuid = aiVoicePersonalizationCreateVoiceCloneParams.linkedinAccountUuid
            body = aiVoicePersonalizationCreateVoiceCloneParams.body.toBuilder()
            additionalHeaders =
                aiVoicePersonalizationCreateVoiceCloneParams.additionalHeaders.toBuilder()
            additionalQueryParams =
                aiVoicePersonalizationCreateVoiceCloneParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [audioData]
         * - [description]
         * - [removeBackgroundNoise]
         * - [voiceName]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun audioData(audioData: String) = apply { body.audioData(audioData) }

        /**
         * Sets [Builder.audioData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.audioData] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun audioData(audioData: JsonField<String>) = apply { body.audioData(audioData) }

        fun description(description: String) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        fun removeBackgroundNoise(removeBackgroundNoise: Boolean) = apply {
            body.removeBackgroundNoise(removeBackgroundNoise)
        }

        /**
         * Sets [Builder.removeBackgroundNoise] to an arbitrary JSON value.
         *
         * You should usually call [Builder.removeBackgroundNoise] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun removeBackgroundNoise(removeBackgroundNoise: JsonField<Boolean>) = apply {
            body.removeBackgroundNoise(removeBackgroundNoise)
        }

        fun voiceName(voiceName: String) = apply { body.voiceName(voiceName) }

        /**
         * Sets [Builder.voiceName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun voiceName(voiceName: JsonField<String>) = apply { body.voiceName(voiceName) }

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
         * Returns an immutable instance of [AiVoicePersonalizationCreateVoiceCloneParams].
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
        fun build(): AiVoicePersonalizationCreateVoiceCloneParams =
            AiVoicePersonalizationCreateVoiceCloneParams(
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
        private val audioData: JsonField<String>,
        private val description: JsonField<String>,
        private val removeBackgroundNoise: JsonField<Boolean>,
        private val voiceName: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("audioData")
            @ExcludeMissing
            audioData: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("removeBackgroundNoise")
            @ExcludeMissing
            removeBackgroundNoise: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("voiceName")
            @ExcludeMissing
            voiceName: JsonField<String> = JsonMissing.of(),
        ) : this(audioData, description, removeBackgroundNoise, voiceName, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun audioData(): Optional<String> = audioData.getOptional("audioData")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun removeBackgroundNoise(): Optional<Boolean> =
            removeBackgroundNoise.getOptional("removeBackgroundNoise")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun voiceName(): Optional<String> = voiceName.getOptional("voiceName")

        /**
         * Returns the raw JSON value of [audioData].
         *
         * Unlike [audioData], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audioData") @ExcludeMissing fun _audioData(): JsonField<String> = audioData

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [removeBackgroundNoise].
         *
         * Unlike [removeBackgroundNoise], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("removeBackgroundNoise")
        @ExcludeMissing
        fun _removeBackgroundNoise(): JsonField<Boolean> = removeBackgroundNoise

        /**
         * Returns the raw JSON value of [voiceName].
         *
         * Unlike [voiceName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voiceName") @ExcludeMissing fun _voiceName(): JsonField<String> = voiceName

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

            private var audioData: JsonField<String> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var removeBackgroundNoise: JsonField<Boolean> = JsonMissing.of()
            private var voiceName: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                audioData = body.audioData
                description = body.description
                removeBackgroundNoise = body.removeBackgroundNoise
                voiceName = body.voiceName
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun audioData(audioData: String) = audioData(JsonField.of(audioData))

            /**
             * Sets [Builder.audioData] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audioData] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audioData(audioData: JsonField<String>) = apply { this.audioData = audioData }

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

            fun removeBackgroundNoise(removeBackgroundNoise: Boolean) =
                removeBackgroundNoise(JsonField.of(removeBackgroundNoise))

            /**
             * Sets [Builder.removeBackgroundNoise] to an arbitrary JSON value.
             *
             * You should usually call [Builder.removeBackgroundNoise] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun removeBackgroundNoise(removeBackgroundNoise: JsonField<Boolean>) = apply {
                this.removeBackgroundNoise = removeBackgroundNoise
            }

            fun voiceName(voiceName: String) = voiceName(JsonField.of(voiceName))

            /**
             * Sets [Builder.voiceName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voiceName(voiceName: JsonField<String>) = apply { this.voiceName = voiceName }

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
                    audioData,
                    description,
                    removeBackgroundNoise,
                    voiceName,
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

            audioData()
            description()
            removeBackgroundNoise()
            voiceName()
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
            (if (audioData.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (if (removeBackgroundNoise.asKnown().isPresent) 1 else 0) +
                (if (voiceName.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                audioData == other.audioData &&
                description == other.description &&
                removeBackgroundNoise == other.removeBackgroundNoise &&
                voiceName == other.voiceName &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                audioData,
                description,
                removeBackgroundNoise,
                voiceName,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{audioData=$audioData, description=$description, removeBackgroundNoise=$removeBackgroundNoise, voiceName=$voiceName, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AiVoicePersonalizationCreateVoiceCloneParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(linkedinAccountUuid, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "AiVoicePersonalizationCreateVoiceCloneParams{linkedinAccountUuid=$linkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
