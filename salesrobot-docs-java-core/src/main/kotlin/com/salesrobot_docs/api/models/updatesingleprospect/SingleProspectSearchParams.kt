// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.updatesingleprospect

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SingleProspectSearchParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val companyName: JsonField<String>,
    private val customMap: JsonField<CustomMap>,
    private val emailId: JsonField<String>,
    private val firstName: JsonField<String>,
    private val fullName: JsonField<String>,
    private val jobTitle: JsonField<String>,
    private val lastName: JsonField<String>,
    private val phoneNo: JsonField<String>,
    private val profilePhoto: JsonField<String>,
    private val profileUrl: JsonField<String>,
    private val salesNavUrl: JsonField<String>,
    private val uniqueLinkedinId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("companyName")
        @ExcludeMissing
        companyName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("customMap")
        @ExcludeMissing
        customMap: JsonField<CustomMap> = JsonMissing.of(),
        @JsonProperty("emailId") @ExcludeMissing emailId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("firstName") @ExcludeMissing firstName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("fullName") @ExcludeMissing fullName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("jobTitle") @ExcludeMissing jobTitle: JsonField<String> = JsonMissing.of(),
        @JsonProperty("lastName") @ExcludeMissing lastName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("phoneNo") @ExcludeMissing phoneNo: JsonField<String> = JsonMissing.of(),
        @JsonProperty("profilePhoto")
        @ExcludeMissing
        profilePhoto: JsonField<String> = JsonMissing.of(),
        @JsonProperty("profileUrl")
        @ExcludeMissing
        profileUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("salesNavUrl")
        @ExcludeMissing
        salesNavUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("uniqueLinkedinId")
        @ExcludeMissing
        uniqueLinkedinId: JsonField<String> = JsonMissing.of(),
    ) : this(
        companyName,
        customMap,
        emailId,
        firstName,
        fullName,
        jobTitle,
        lastName,
        phoneNo,
        profilePhoto,
        profileUrl,
        salesNavUrl,
        uniqueLinkedinId,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyName(): Optional<String> = companyName.getOptional("companyName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customMap(): Optional<CustomMap> = customMap.getOptional("customMap")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailId(): Optional<String> = emailId.getOptional("emailId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun firstName(): Optional<String> = firstName.getOptional("firstName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fullName(): Optional<String> = fullName.getOptional("fullName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun jobTitle(): Optional<String> = jobTitle.getOptional("jobTitle")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun lastName(): Optional<String> = lastName.getOptional("lastName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun phoneNo(): Optional<String> = phoneNo.getOptional("phoneNo")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun profilePhoto(): Optional<String> = profilePhoto.getOptional("profilePhoto")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun profileUrl(): Optional<String> = profileUrl.getOptional("profileUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun salesNavUrl(): Optional<String> = salesNavUrl.getOptional("salesNavUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun uniqueLinkedinId(): Optional<String> = uniqueLinkedinId.getOptional("uniqueLinkedinId")

    /**
     * Returns the raw JSON value of [companyName].
     *
     * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyName") @ExcludeMissing fun _companyName(): JsonField<String> = companyName

    /**
     * Returns the raw JSON value of [customMap].
     *
     * Unlike [customMap], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customMap") @ExcludeMissing fun _customMap(): JsonField<CustomMap> = customMap

    /**
     * Returns the raw JSON value of [emailId].
     *
     * Unlike [emailId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("emailId") @ExcludeMissing fun _emailId(): JsonField<String> = emailId

    /**
     * Returns the raw JSON value of [firstName].
     *
     * Unlike [firstName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("firstName") @ExcludeMissing fun _firstName(): JsonField<String> = firstName

    /**
     * Returns the raw JSON value of [fullName].
     *
     * Unlike [fullName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fullName") @ExcludeMissing fun _fullName(): JsonField<String> = fullName

    /**
     * Returns the raw JSON value of [jobTitle].
     *
     * Unlike [jobTitle], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("jobTitle") @ExcludeMissing fun _jobTitle(): JsonField<String> = jobTitle

    /**
     * Returns the raw JSON value of [lastName].
     *
     * Unlike [lastName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("lastName") @ExcludeMissing fun _lastName(): JsonField<String> = lastName

    /**
     * Returns the raw JSON value of [phoneNo].
     *
     * Unlike [phoneNo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("phoneNo") @ExcludeMissing fun _phoneNo(): JsonField<String> = phoneNo

    /**
     * Returns the raw JSON value of [profilePhoto].
     *
     * Unlike [profilePhoto], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("profilePhoto")
    @ExcludeMissing
    fun _profilePhoto(): JsonField<String> = profilePhoto

    /**
     * Returns the raw JSON value of [profileUrl].
     *
     * Unlike [profileUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("profileUrl") @ExcludeMissing fun _profileUrl(): JsonField<String> = profileUrl

    /**
     * Returns the raw JSON value of [salesNavUrl].
     *
     * Unlike [salesNavUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("salesNavUrl") @ExcludeMissing fun _salesNavUrl(): JsonField<String> = salesNavUrl

    /**
     * Returns the raw JSON value of [uniqueLinkedinId].
     *
     * Unlike [uniqueLinkedinId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("uniqueLinkedinId")
    @ExcludeMissing
    fun _uniqueLinkedinId(): JsonField<String> = uniqueLinkedinId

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
         * Returns a mutable builder for constructing an instance of [SingleProspectSearchParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SingleProspectSearchParams]. */
    class Builder internal constructor() {

        private var companyName: JsonField<String> = JsonMissing.of()
        private var customMap: JsonField<CustomMap> = JsonMissing.of()
        private var emailId: JsonField<String> = JsonMissing.of()
        private var firstName: JsonField<String> = JsonMissing.of()
        private var fullName: JsonField<String> = JsonMissing.of()
        private var jobTitle: JsonField<String> = JsonMissing.of()
        private var lastName: JsonField<String> = JsonMissing.of()
        private var phoneNo: JsonField<String> = JsonMissing.of()
        private var profilePhoto: JsonField<String> = JsonMissing.of()
        private var profileUrl: JsonField<String> = JsonMissing.of()
        private var salesNavUrl: JsonField<String> = JsonMissing.of()
        private var uniqueLinkedinId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(singleProspectSearchParams: SingleProspectSearchParams) = apply {
            companyName = singleProspectSearchParams.companyName
            customMap = singleProspectSearchParams.customMap
            emailId = singleProspectSearchParams.emailId
            firstName = singleProspectSearchParams.firstName
            fullName = singleProspectSearchParams.fullName
            jobTitle = singleProspectSearchParams.jobTitle
            lastName = singleProspectSearchParams.lastName
            phoneNo = singleProspectSearchParams.phoneNo
            profilePhoto = singleProspectSearchParams.profilePhoto
            profileUrl = singleProspectSearchParams.profileUrl
            salesNavUrl = singleProspectSearchParams.salesNavUrl
            uniqueLinkedinId = singleProspectSearchParams.uniqueLinkedinId
            additionalProperties = singleProspectSearchParams.additionalProperties.toMutableMap()
        }

        fun companyName(companyName: String) = companyName(JsonField.of(companyName))

        /**
         * Sets [Builder.companyName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyName(companyName: JsonField<String>) = apply { this.companyName = companyName }

        fun customMap(customMap: CustomMap) = customMap(JsonField.of(customMap))

        /**
         * Sets [Builder.customMap] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customMap] with a well-typed [CustomMap] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun customMap(customMap: JsonField<CustomMap>) = apply { this.customMap = customMap }

        fun emailId(emailId: String) = emailId(JsonField.of(emailId))

        /**
         * Sets [Builder.emailId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun emailId(emailId: JsonField<String>) = apply { this.emailId = emailId }

        fun firstName(firstName: String) = firstName(JsonField.of(firstName))

        /**
         * Sets [Builder.firstName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun firstName(firstName: JsonField<String>) = apply { this.firstName = firstName }

        fun fullName(fullName: String) = fullName(JsonField.of(fullName))

        /**
         * Sets [Builder.fullName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fullName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fullName(fullName: JsonField<String>) = apply { this.fullName = fullName }

        fun jobTitle(jobTitle: String) = jobTitle(JsonField.of(jobTitle))

        /**
         * Sets [Builder.jobTitle] to an arbitrary JSON value.
         *
         * You should usually call [Builder.jobTitle] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun jobTitle(jobTitle: JsonField<String>) = apply { this.jobTitle = jobTitle }

        fun lastName(lastName: String) = lastName(JsonField.of(lastName))

        /**
         * Sets [Builder.lastName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun lastName(lastName: JsonField<String>) = apply { this.lastName = lastName }

        fun phoneNo(phoneNo: String) = phoneNo(JsonField.of(phoneNo))

        /**
         * Sets [Builder.phoneNo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.phoneNo] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun phoneNo(phoneNo: JsonField<String>) = apply { this.phoneNo = phoneNo }

        fun profilePhoto(profilePhoto: String) = profilePhoto(JsonField.of(profilePhoto))

        /**
         * Sets [Builder.profilePhoto] to an arbitrary JSON value.
         *
         * You should usually call [Builder.profilePhoto] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun profilePhoto(profilePhoto: JsonField<String>) = apply {
            this.profilePhoto = profilePhoto
        }

        fun profileUrl(profileUrl: String) = profileUrl(JsonField.of(profileUrl))

        /**
         * Sets [Builder.profileUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.profileUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun profileUrl(profileUrl: JsonField<String>) = apply { this.profileUrl = profileUrl }

        fun salesNavUrl(salesNavUrl: String) = salesNavUrl(JsonField.of(salesNavUrl))

        /**
         * Sets [Builder.salesNavUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.salesNavUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun salesNavUrl(salesNavUrl: JsonField<String>) = apply { this.salesNavUrl = salesNavUrl }

        fun uniqueLinkedinId(uniqueLinkedinId: String) =
            uniqueLinkedinId(JsonField.of(uniqueLinkedinId))

        /**
         * Sets [Builder.uniqueLinkedinId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.uniqueLinkedinId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun uniqueLinkedinId(uniqueLinkedinId: JsonField<String>) = apply {
            this.uniqueLinkedinId = uniqueLinkedinId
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
         * Returns an immutable instance of [SingleProspectSearchParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SingleProspectSearchParams =
            SingleProspectSearchParams(
                companyName,
                customMap,
                emailId,
                firstName,
                fullName,
                jobTitle,
                lastName,
                phoneNo,
                profilePhoto,
                profileUrl,
                salesNavUrl,
                uniqueLinkedinId,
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
    fun validate(): SingleProspectSearchParams = apply {
        if (validated) {
            return@apply
        }

        companyName()
        customMap().ifPresent { it.validate() }
        emailId()
        firstName()
        fullName()
        jobTitle()
        lastName()
        phoneNo()
        profilePhoto()
        profileUrl()
        salesNavUrl()
        uniqueLinkedinId()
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
        (if (companyName.asKnown().isPresent) 1 else 0) +
            (customMap.asKnown().getOrNull()?.validity() ?: 0) +
            (if (emailId.asKnown().isPresent) 1 else 0) +
            (if (firstName.asKnown().isPresent) 1 else 0) +
            (if (fullName.asKnown().isPresent) 1 else 0) +
            (if (jobTitle.asKnown().isPresent) 1 else 0) +
            (if (lastName.asKnown().isPresent) 1 else 0) +
            (if (phoneNo.asKnown().isPresent) 1 else 0) +
            (if (profilePhoto.asKnown().isPresent) 1 else 0) +
            (if (profileUrl.asKnown().isPresent) 1 else 0) +
            (if (salesNavUrl.asKnown().isPresent) 1 else 0) +
            (if (uniqueLinkedinId.asKnown().isPresent) 1 else 0)

    class CustomMap
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [CustomMap]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CustomMap]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(customMap: CustomMap) = apply {
                additionalProperties = customMap.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [CustomMap].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CustomMap = CustomMap(additionalProperties.toImmutable())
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
        fun validate(): CustomMap = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CustomMap && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "CustomMap{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SingleProspectSearchParams &&
            companyName == other.companyName &&
            customMap == other.customMap &&
            emailId == other.emailId &&
            firstName == other.firstName &&
            fullName == other.fullName &&
            jobTitle == other.jobTitle &&
            lastName == other.lastName &&
            phoneNo == other.phoneNo &&
            profilePhoto == other.profilePhoto &&
            profileUrl == other.profileUrl &&
            salesNavUrl == other.salesNavUrl &&
            uniqueLinkedinId == other.uniqueLinkedinId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            companyName,
            customMap,
            emailId,
            firstName,
            fullName,
            jobTitle,
            lastName,
            phoneNo,
            profilePhoto,
            profileUrl,
            salesNavUrl,
            uniqueLinkedinId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SingleProspectSearchParams{companyName=$companyName, customMap=$customMap, emailId=$emailId, firstName=$firstName, fullName=$fullName, jobTitle=$jobTitle, lastName=$lastName, phoneNo=$phoneNo, profilePhoto=$profilePhoto, profileUrl=$profileUrl, salesNavUrl=$salesNavUrl, uniqueLinkedinId=$uniqueLinkedinId, additionalProperties=$additionalProperties}"
}
