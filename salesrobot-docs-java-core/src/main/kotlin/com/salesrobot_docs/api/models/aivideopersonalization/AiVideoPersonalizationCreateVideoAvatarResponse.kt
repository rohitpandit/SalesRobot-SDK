// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class AiVideoPersonalizationCreateVideoAvatarResponse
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
         * [AiVideoPersonalizationCreateVideoAvatarResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AiVideoPersonalizationCreateVideoAvatarResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            aiVideoPersonalizationCreateVideoAvatarResponse:
                AiVideoPersonalizationCreateVideoAvatarResponse
        ) = apply {
            data = aiVideoPersonalizationCreateVideoAvatarResponse.data
            message = aiVideoPersonalizationCreateVideoAvatarResponse.message
            success = aiVideoPersonalizationCreateVideoAvatarResponse.success
            additionalProperties =
                aiVideoPersonalizationCreateVideoAvatarResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [AiVideoPersonalizationCreateVideoAvatarResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AiVideoPersonalizationCreateVideoAvatarResponse =
            AiVideoPersonalizationCreateVideoAvatarResponse(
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
    fun validate(): AiVideoPersonalizationCreateVideoAvatarResponse = apply {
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
        private val videoAvatarStatus: JsonField<VideoAvatarStatus>,
        private val videoAvatarUuid: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("videoAvatarStatus")
            @ExcludeMissing
            videoAvatarStatus: JsonField<VideoAvatarStatus> = JsonMissing.of(),
            @JsonProperty("videoAvatarUuid")
            @ExcludeMissing
            videoAvatarUuid: JsonField<String> = JsonMissing.of(),
        ) : this(videoAvatarStatus, videoAvatarUuid, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun videoAvatarStatus(): Optional<VideoAvatarStatus> =
            videoAvatarStatus.getOptional("videoAvatarStatus")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun videoAvatarUuid(): Optional<String> = videoAvatarUuid.getOptional("videoAvatarUuid")

        /**
         * Returns the raw JSON value of [videoAvatarStatus].
         *
         * Unlike [videoAvatarStatus], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("videoAvatarStatus")
        @ExcludeMissing
        fun _videoAvatarStatus(): JsonField<VideoAvatarStatus> = videoAvatarStatus

        /**
         * Returns the raw JSON value of [videoAvatarUuid].
         *
         * Unlike [videoAvatarUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("videoAvatarUuid")
        @ExcludeMissing
        fun _videoAvatarUuid(): JsonField<String> = videoAvatarUuid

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

            private var videoAvatarStatus: JsonField<VideoAvatarStatus> = JsonMissing.of()
            private var videoAvatarUuid: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                videoAvatarStatus = data.videoAvatarStatus
                videoAvatarUuid = data.videoAvatarUuid
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun videoAvatarStatus(videoAvatarStatus: VideoAvatarStatus) =
                videoAvatarStatus(JsonField.of(videoAvatarStatus))

            /**
             * Sets [Builder.videoAvatarStatus] to an arbitrary JSON value.
             *
             * You should usually call [Builder.videoAvatarStatus] with a well-typed
             * [VideoAvatarStatus] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun videoAvatarStatus(videoAvatarStatus: JsonField<VideoAvatarStatus>) = apply {
                this.videoAvatarStatus = videoAvatarStatus
            }

            fun videoAvatarUuid(videoAvatarUuid: String) =
                videoAvatarUuid(JsonField.of(videoAvatarUuid))

            /**
             * Sets [Builder.videoAvatarUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.videoAvatarUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun videoAvatarUuid(videoAvatarUuid: JsonField<String>) = apply {
                this.videoAvatarUuid = videoAvatarUuid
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
                Data(videoAvatarStatus, videoAvatarUuid, additionalProperties.toMutableMap())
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

            videoAvatarStatus().ifPresent { it.validate() }
            videoAvatarUuid()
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
            (videoAvatarStatus.asKnown().getOrNull()?.validity() ?: 0) +
                (if (videoAvatarUuid.asKnown().isPresent) 1 else 0)

        class VideoAvatarStatus
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val INITIALIZED = of("INITIALIZED")

                @JvmField val CONVERTING_VIDEO = of("CONVERTING_VIDEO")

                @JvmField val PROCESSING = of("PROCESSING")

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val FAILED = of("FAILED")

                @JvmStatic fun of(value: String) = VideoAvatarStatus(JsonField.of(value))
            }

            /** An enum containing [VideoAvatarStatus]'s known values. */
            enum class Known {
                INITIALIZED,
                CONVERTING_VIDEO,
                PROCESSING,
                ACTIVE,
                FAILED,
            }

            /**
             * An enum containing [VideoAvatarStatus]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [VideoAvatarStatus] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                INITIALIZED,
                CONVERTING_VIDEO,
                PROCESSING,
                ACTIVE,
                FAILED,
                /**
                 * An enum member indicating that [VideoAvatarStatus] was instantiated with an
                 * unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    INITIALIZED -> Value.INITIALIZED
                    CONVERTING_VIDEO -> Value.CONVERTING_VIDEO
                    PROCESSING -> Value.PROCESSING
                    ACTIVE -> Value.ACTIVE
                    FAILED -> Value.FAILED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    INITIALIZED -> Known.INITIALIZED
                    CONVERTING_VIDEO -> Known.CONVERTING_VIDEO
                    PROCESSING -> Known.PROCESSING
                    ACTIVE -> Known.ACTIVE
                    FAILED -> Known.FAILED
                    else ->
                        throw SalesrobotDocsInvalidDataException(
                            "Unknown VideoAvatarStatus: $value"
                        )
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    SalesrobotDocsInvalidDataException("Value is not a String")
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
            fun validate(): VideoAvatarStatus = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is VideoAvatarStatus && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                videoAvatarStatus == other.videoAvatarStatus &&
                videoAvatarUuid == other.videoAvatarUuid &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(videoAvatarStatus, videoAvatarUuid, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{videoAvatarStatus=$videoAvatarStatus, videoAvatarUuid=$videoAvatarUuid, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AiVideoPersonalizationCreateVideoAvatarResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AiVideoPersonalizationCreateVideoAvatarResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
