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
import kotlin.jvm.optionals.getOrNull

class LinkedinSendConnectionRequestResponse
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
         * [LinkedinSendConnectionRequestResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinSendConnectionRequestResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            linkedinSendConnectionRequestResponse: LinkedinSendConnectionRequestResponse
        ) = apply {
            data = linkedinSendConnectionRequestResponse.data
            message = linkedinSendConnectionRequestResponse.message
            success = linkedinSendConnectionRequestResponse.success
            additionalProperties =
                linkedinSendConnectionRequestResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [LinkedinSendConnectionRequestResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinSendConnectionRequestResponse =
            LinkedinSendConnectionRequestResponse(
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
    fun validate(): LinkedinSendConnectionRequestResponse = apply {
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
        private val failureReason: JsonField<String>,
        private val invitationId: JsonField<String>,
        private val profileData: JsonField<ProfileData>,
        private val resolvedMessage: JsonField<String>,
        private val status: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("failureReason")
            @ExcludeMissing
            failureReason: JsonField<String> = JsonMissing.of(),
            @JsonProperty("invitationId")
            @ExcludeMissing
            invitationId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("profileData")
            @ExcludeMissing
            profileData: JsonField<ProfileData> = JsonMissing.of(),
            @JsonProperty("resolvedMessage")
            @ExcludeMissing
            resolvedMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        ) : this(failureReason, invitationId, profileData, resolvedMessage, status, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun failureReason(): Optional<String> = failureReason.getOptional("failureReason")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun invitationId(): Optional<String> = invitationId.getOptional("invitationId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun profileData(): Optional<ProfileData> = profileData.getOptional("profileData")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun resolvedMessage(): Optional<String> = resolvedMessage.getOptional("resolvedMessage")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun status(): Optional<String> = status.getOptional("status")

        /**
         * Returns the raw JSON value of [failureReason].
         *
         * Unlike [failureReason], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("failureReason")
        @ExcludeMissing
        fun _failureReason(): JsonField<String> = failureReason

        /**
         * Returns the raw JSON value of [invitationId].
         *
         * Unlike [invitationId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("invitationId")
        @ExcludeMissing
        fun _invitationId(): JsonField<String> = invitationId

        /**
         * Returns the raw JSON value of [profileData].
         *
         * Unlike [profileData], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("profileData")
        @ExcludeMissing
        fun _profileData(): JsonField<ProfileData> = profileData

        /**
         * Returns the raw JSON value of [resolvedMessage].
         *
         * Unlike [resolvedMessage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("resolvedMessage")
        @ExcludeMissing
        fun _resolvedMessage(): JsonField<String> = resolvedMessage

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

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

            private var failureReason: JsonField<String> = JsonMissing.of()
            private var invitationId: JsonField<String> = JsonMissing.of()
            private var profileData: JsonField<ProfileData> = JsonMissing.of()
            private var resolvedMessage: JsonField<String> = JsonMissing.of()
            private var status: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                failureReason = data.failureReason
                invitationId = data.invitationId
                profileData = data.profileData
                resolvedMessage = data.resolvedMessage
                status = data.status
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun failureReason(failureReason: String) = failureReason(JsonField.of(failureReason))

            /**
             * Sets [Builder.failureReason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.failureReason] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun failureReason(failureReason: JsonField<String>) = apply {
                this.failureReason = failureReason
            }

            fun invitationId(invitationId: String) = invitationId(JsonField.of(invitationId))

            /**
             * Sets [Builder.invitationId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invitationId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun invitationId(invitationId: JsonField<String>) = apply {
                this.invitationId = invitationId
            }

            fun profileData(profileData: ProfileData) = profileData(JsonField.of(profileData))

            /**
             * Sets [Builder.profileData] to an arbitrary JSON value.
             *
             * You should usually call [Builder.profileData] with a well-typed [ProfileData] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun profileData(profileData: JsonField<ProfileData>) = apply {
                this.profileData = profileData
            }

            fun resolvedMessage(resolvedMessage: String) =
                resolvedMessage(JsonField.of(resolvedMessage))

            /**
             * Sets [Builder.resolvedMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resolvedMessage] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun resolvedMessage(resolvedMessage: JsonField<String>) = apply {
                this.resolvedMessage = resolvedMessage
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
                    failureReason,
                    invitationId,
                    profileData,
                    resolvedMessage,
                    status,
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

            failureReason()
            invitationId()
            profileData().ifPresent { it.validate() }
            resolvedMessage()
            status()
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
            (if (failureReason.asKnown().isPresent) 1 else 0) +
                (if (invitationId.asKnown().isPresent) 1 else 0) +
                (profileData.asKnown().getOrNull()?.validity() ?: 0) +
                (if (resolvedMessage.asKnown().isPresent) 1 else 0) +
                (if (status.asKnown().isPresent) 1 else 0)

        class ProfileData
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val connectionLevel: JsonField<String>,
            private val firstName: JsonField<String>,
            private val headline: JsonField<String>,
            private val lastName: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("connectionLevel")
                @ExcludeMissing
                connectionLevel: JsonField<String> = JsonMissing.of(),
                @JsonProperty("firstName")
                @ExcludeMissing
                firstName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("headline")
                @ExcludeMissing
                headline: JsonField<String> = JsonMissing.of(),
                @JsonProperty("lastName")
                @ExcludeMissing
                lastName: JsonField<String> = JsonMissing.of(),
            ) : this(connectionLevel, firstName, headline, lastName, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun connectionLevel(): Optional<String> = connectionLevel.getOptional("connectionLevel")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun firstName(): Optional<String> = firstName.getOptional("firstName")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun headline(): Optional<String> = headline.getOptional("headline")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun lastName(): Optional<String> = lastName.getOptional("lastName")

            /**
             * Returns the raw JSON value of [connectionLevel].
             *
             * Unlike [connectionLevel], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("connectionLevel")
            @ExcludeMissing
            fun _connectionLevel(): JsonField<String> = connectionLevel

            /**
             * Returns the raw JSON value of [firstName].
             *
             * Unlike [firstName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("firstName")
            @ExcludeMissing
            fun _firstName(): JsonField<String> = firstName

            /**
             * Returns the raw JSON value of [headline].
             *
             * Unlike [headline], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("headline") @ExcludeMissing fun _headline(): JsonField<String> = headline

            /**
             * Returns the raw JSON value of [lastName].
             *
             * Unlike [lastName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("lastName") @ExcludeMissing fun _lastName(): JsonField<String> = lastName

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

                /** Returns a mutable builder for constructing an instance of [ProfileData]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ProfileData]. */
            class Builder internal constructor() {

                private var connectionLevel: JsonField<String> = JsonMissing.of()
                private var firstName: JsonField<String> = JsonMissing.of()
                private var headline: JsonField<String> = JsonMissing.of()
                private var lastName: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(profileData: ProfileData) = apply {
                    connectionLevel = profileData.connectionLevel
                    firstName = profileData.firstName
                    headline = profileData.headline
                    lastName = profileData.lastName
                    additionalProperties = profileData.additionalProperties.toMutableMap()
                }

                fun connectionLevel(connectionLevel: String) =
                    connectionLevel(JsonField.of(connectionLevel))

                /**
                 * Sets [Builder.connectionLevel] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.connectionLevel] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun connectionLevel(connectionLevel: JsonField<String>) = apply {
                    this.connectionLevel = connectionLevel
                }

                fun firstName(firstName: String) = firstName(JsonField.of(firstName))

                /**
                 * Sets [Builder.firstName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.firstName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun firstName(firstName: JsonField<String>) = apply { this.firstName = firstName }

                fun headline(headline: String) = headline(JsonField.of(headline))

                /**
                 * Sets [Builder.headline] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.headline] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun headline(headline: JsonField<String>) = apply { this.headline = headline }

                fun lastName(lastName: String) = lastName(JsonField.of(lastName))

                /**
                 * Sets [Builder.lastName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lastName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun lastName(lastName: JsonField<String>) = apply { this.lastName = lastName }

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
                 * Returns an immutable instance of [ProfileData].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): ProfileData =
                    ProfileData(
                        connectionLevel,
                        firstName,
                        headline,
                        lastName,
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
            fun validate(): ProfileData = apply {
                if (validated) {
                    return@apply
                }

                connectionLevel()
                firstName()
                headline()
                lastName()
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
                (if (connectionLevel.asKnown().isPresent) 1 else 0) +
                    (if (firstName.asKnown().isPresent) 1 else 0) +
                    (if (headline.asKnown().isPresent) 1 else 0) +
                    (if (lastName.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ProfileData &&
                    connectionLevel == other.connectionLevel &&
                    firstName == other.firstName &&
                    headline == other.headline &&
                    lastName == other.lastName &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(connectionLevel, firstName, headline, lastName, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ProfileData{connectionLevel=$connectionLevel, firstName=$firstName, headline=$headline, lastName=$lastName, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                failureReason == other.failureReason &&
                invitationId == other.invitationId &&
                profileData == other.profileData &&
                resolvedMessage == other.resolvedMessage &&
                status == other.status &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                failureReason,
                invitationId,
                profileData,
                resolvedMessage,
                status,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{failureReason=$failureReason, invitationId=$invitationId, profileData=$profileData, resolvedMessage=$resolvedMessage, status=$status, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinSendConnectionRequestResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LinkedinSendConnectionRequestResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
