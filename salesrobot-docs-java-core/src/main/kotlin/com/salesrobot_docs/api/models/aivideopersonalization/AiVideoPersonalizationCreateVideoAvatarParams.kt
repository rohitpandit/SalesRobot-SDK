// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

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

/** Create Video Avatar */
class AiVideoPersonalizationCreateVideoAvatarParams
private constructor(
    private val description: String,
    private val gender: String,
    private val linkedinAccountUuid: String,
    private val name: String,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun description(): String = description

    fun gender(): String = gender

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun name(): String = name

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun video(): String = body.video()

    /**
     * Returns the raw JSON value of [video].
     *
     * Unlike [video], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _video(): JsonField<String> = body._video()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [AiVideoPersonalizationCreateVideoAvatarParams].
         *
         * The following fields are required:
         * ```java
         * .description()
         * .gender()
         * .linkedinAccountUuid()
         * .name()
         * .video()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AiVideoPersonalizationCreateVideoAvatarParams]. */
    class Builder internal constructor() {

        private var description: String? = null
        private var gender: String? = null
        private var linkedinAccountUuid: String? = null
        private var name: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(
            aiVideoPersonalizationCreateVideoAvatarParams:
                AiVideoPersonalizationCreateVideoAvatarParams
        ) = apply {
            description = aiVideoPersonalizationCreateVideoAvatarParams.description
            gender = aiVideoPersonalizationCreateVideoAvatarParams.gender
            linkedinAccountUuid = aiVideoPersonalizationCreateVideoAvatarParams.linkedinAccountUuid
            name = aiVideoPersonalizationCreateVideoAvatarParams.name
            body = aiVideoPersonalizationCreateVideoAvatarParams.body.toBuilder()
            additionalHeaders =
                aiVideoPersonalizationCreateVideoAvatarParams.additionalHeaders.toBuilder()
            additionalQueryParams =
                aiVideoPersonalizationCreateVideoAvatarParams.additionalQueryParams.toBuilder()
        }

        fun description(description: String) = apply { this.description = description }

        fun gender(gender: String) = apply { this.gender = gender }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun name(name: String) = apply { this.name = name }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [video]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun video(video: String) = apply { body.video(video) }

        /**
         * Sets [Builder.video] to an arbitrary JSON value.
         *
         * You should usually call [Builder.video] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun video(video: JsonField<String>) = apply { body.video(video) }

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
         * Returns an immutable instance of [AiVideoPersonalizationCreateVideoAvatarParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .description()
         * .gender()
         * .linkedinAccountUuid()
         * .name()
         * .video()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AiVideoPersonalizationCreateVideoAvatarParams =
            AiVideoPersonalizationCreateVideoAvatarParams(
                checkRequired("description", description),
                checkRequired("gender", gender),
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                checkRequired("name", name),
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
                put("description", description)
                put("gender", gender)
                put("linkedinAccountUuid", linkedinAccountUuid)
                put("name", name)
                putAll(additionalQueryParams)
            }
            .build()

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val video: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("video") @ExcludeMissing video: JsonField<String> = JsonMissing.of()
        ) : this(video, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun video(): String = video.getRequired("video")

        /**
         * Returns the raw JSON value of [video].
         *
         * Unlike [video], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("video") @ExcludeMissing fun _video(): JsonField<String> = video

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .video()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var video: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                video = body.video
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun video(video: String) = video(JsonField.of(video))

            /**
             * Sets [Builder.video] to an arbitrary JSON value.
             *
             * You should usually call [Builder.video] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun video(video: JsonField<String>) = apply { this.video = video }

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
             *
             * The following fields are required:
             * ```java
             * .video()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(checkRequired("video", video), additionalProperties.toMutableMap())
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

            video()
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
        @JvmSynthetic internal fun validity(): Int = (if (video.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                video == other.video &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(video, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{video=$video, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AiVideoPersonalizationCreateVideoAvatarParams &&
            description == other.description &&
            gender == other.gender &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            name == other.name &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            description,
            gender,
            linkedinAccountUuid,
            name,
            body,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AiVideoPersonalizationCreateVideoAvatarParams{description=$description, gender=$gender, linkedinAccountUuid=$linkedinAccountUuid, name=$name, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
