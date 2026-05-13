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
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class LinkedinRetrieveProfileResponse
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
         * [LinkedinRetrieveProfileResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinRetrieveProfileResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(linkedinRetrieveProfileResponse: LinkedinRetrieveProfileResponse) =
            apply {
                data = linkedinRetrieveProfileResponse.data
                message = linkedinRetrieveProfileResponse.message
                success = linkedinRetrieveProfileResponse.success
                additionalProperties =
                    linkedinRetrieveProfileResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [LinkedinRetrieveProfileResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinRetrieveProfileResponse =
            LinkedinRetrieveProfileResponse(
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
    fun validate(): LinkedinRetrieveProfileResponse = apply {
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
        private val backgroundPictureUrl: JsonField<String>,
        private val birthdate: JsonField<Birthdate>,
        private val connectionsCount: JsonField<Int>,
        private val contactInfo: JsonField<ContactInfo>,
        private val education: JsonField<List<Education>>,
        private val firstName: JsonField<String>,
        private val followerCount: JsonField<Int>,
        private val headline: JsonField<String>,
        private val invitation: JsonField<Invitation>,
        private val isCreator: JsonField<Boolean>,
        private val isInfluencer: JsonField<Boolean>,
        private val isOpenProfile: JsonField<Boolean>,
        private val isPremium: JsonField<Boolean>,
        private val isRelationship: JsonField<Boolean>,
        private val isSelf: JsonField<Boolean>,
        private val lastName: JsonField<String>,
        private val location: JsonField<String>,
        private val memberUrn: JsonField<String>,
        private val networkDistance: JsonField<String>,
        private val object_: JsonField<String>,
        private val primaryLocale: JsonField<PrimaryLocale>,
        private val profilePictureUrl: JsonField<String>,
        private val profilePictureUrlLarge: JsonField<String>,
        private val provider: JsonField<String>,
        private val providerId: JsonField<String>,
        private val publicIdentifier: JsonField<String>,
        private val recommendations: JsonField<Recommendations>,
        private val sharedConnectionsCount: JsonField<Int>,
        private val summary: JsonField<String>,
        private val volunteeringExperience: JsonField<List<VolunteeringExperience>>,
        private val websites: JsonField<List<String>>,
        private val workExperience: JsonField<List<WorkExperience>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("background_picture_url")
            @ExcludeMissing
            backgroundPictureUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("birthdate")
            @ExcludeMissing
            birthdate: JsonField<Birthdate> = JsonMissing.of(),
            @JsonProperty("connections_count")
            @ExcludeMissing
            connectionsCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("contact_info")
            @ExcludeMissing
            contactInfo: JsonField<ContactInfo> = JsonMissing.of(),
            @JsonProperty("education")
            @ExcludeMissing
            education: JsonField<List<Education>> = JsonMissing.of(),
            @JsonProperty("first_name")
            @ExcludeMissing
            firstName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("follower_count")
            @ExcludeMissing
            followerCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("headline")
            @ExcludeMissing
            headline: JsonField<String> = JsonMissing.of(),
            @JsonProperty("invitation")
            @ExcludeMissing
            invitation: JsonField<Invitation> = JsonMissing.of(),
            @JsonProperty("is_creator")
            @ExcludeMissing
            isCreator: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_influencer")
            @ExcludeMissing
            isInfluencer: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_open_profile")
            @ExcludeMissing
            isOpenProfile: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_premium")
            @ExcludeMissing
            isPremium: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_relationship")
            @ExcludeMissing
            isRelationship: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_self") @ExcludeMissing isSelf: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("last_name")
            @ExcludeMissing
            lastName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("location")
            @ExcludeMissing
            location: JsonField<String> = JsonMissing.of(),
            @JsonProperty("member_urn")
            @ExcludeMissing
            memberUrn: JsonField<String> = JsonMissing.of(),
            @JsonProperty("network_distance")
            @ExcludeMissing
            networkDistance: JsonField<String> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonField<String> = JsonMissing.of(),
            @JsonProperty("primary_locale")
            @ExcludeMissing
            primaryLocale: JsonField<PrimaryLocale> = JsonMissing.of(),
            @JsonProperty("profile_picture_url")
            @ExcludeMissing
            profilePictureUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("profile_picture_url_large")
            @ExcludeMissing
            profilePictureUrlLarge: JsonField<String> = JsonMissing.of(),
            @JsonProperty("provider")
            @ExcludeMissing
            provider: JsonField<String> = JsonMissing.of(),
            @JsonProperty("provider_id")
            @ExcludeMissing
            providerId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("public_identifier")
            @ExcludeMissing
            publicIdentifier: JsonField<String> = JsonMissing.of(),
            @JsonProperty("recommendations")
            @ExcludeMissing
            recommendations: JsonField<Recommendations> = JsonMissing.of(),
            @JsonProperty("shared_connections_count")
            @ExcludeMissing
            sharedConnectionsCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("summary") @ExcludeMissing summary: JsonField<String> = JsonMissing.of(),
            @JsonProperty("volunteering_experience")
            @ExcludeMissing
            volunteeringExperience: JsonField<List<VolunteeringExperience>> = JsonMissing.of(),
            @JsonProperty("websites")
            @ExcludeMissing
            websites: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("work_experience")
            @ExcludeMissing
            workExperience: JsonField<List<WorkExperience>> = JsonMissing.of(),
        ) : this(
            backgroundPictureUrl,
            birthdate,
            connectionsCount,
            contactInfo,
            education,
            firstName,
            followerCount,
            headline,
            invitation,
            isCreator,
            isInfluencer,
            isOpenProfile,
            isPremium,
            isRelationship,
            isSelf,
            lastName,
            location,
            memberUrn,
            networkDistance,
            object_,
            primaryLocale,
            profilePictureUrl,
            profilePictureUrlLarge,
            provider,
            providerId,
            publicIdentifier,
            recommendations,
            sharedConnectionsCount,
            summary,
            volunteeringExperience,
            websites,
            workExperience,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun backgroundPictureUrl(): Optional<String> =
            backgroundPictureUrl.getOptional("background_picture_url")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun birthdate(): Optional<Birthdate> = birthdate.getOptional("birthdate")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun connectionsCount(): Optional<Int> = connectionsCount.getOptional("connections_count")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun contactInfo(): Optional<ContactInfo> = contactInfo.getOptional("contact_info")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun education(): Optional<List<Education>> = education.getOptional("education")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun firstName(): Optional<String> = firstName.getOptional("first_name")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun followerCount(): Optional<Int> = followerCount.getOptional("follower_count")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun headline(): Optional<String> = headline.getOptional("headline")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun invitation(): Optional<Invitation> = invitation.getOptional("invitation")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isCreator(): Optional<Boolean> = isCreator.getOptional("is_creator")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isInfluencer(): Optional<Boolean> = isInfluencer.getOptional("is_influencer")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isOpenProfile(): Optional<Boolean> = isOpenProfile.getOptional("is_open_profile")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isPremium(): Optional<Boolean> = isPremium.getOptional("is_premium")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isRelationship(): Optional<Boolean> = isRelationship.getOptional("is_relationship")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isSelf(): Optional<Boolean> = isSelf.getOptional("is_self")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun lastName(): Optional<String> = lastName.getOptional("last_name")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun location(): Optional<String> = location.getOptional("location")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun memberUrn(): Optional<String> = memberUrn.getOptional("member_urn")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun networkDistance(): Optional<String> = networkDistance.getOptional("network_distance")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun object_(): Optional<String> = object_.getOptional("object")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun primaryLocale(): Optional<PrimaryLocale> = primaryLocale.getOptional("primary_locale")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun profilePictureUrl(): Optional<String> =
            profilePictureUrl.getOptional("profile_picture_url")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun profilePictureUrlLarge(): Optional<String> =
            profilePictureUrlLarge.getOptional("profile_picture_url_large")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun provider(): Optional<String> = provider.getOptional("provider")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun providerId(): Optional<String> = providerId.getOptional("provider_id")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun publicIdentifier(): Optional<String> = publicIdentifier.getOptional("public_identifier")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun recommendations(): Optional<Recommendations> =
            recommendations.getOptional("recommendations")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun sharedConnectionsCount(): Optional<Int> =
            sharedConnectionsCount.getOptional("shared_connections_count")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun summary(): Optional<String> = summary.getOptional("summary")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun volunteeringExperience(): Optional<List<VolunteeringExperience>> =
            volunteeringExperience.getOptional("volunteering_experience")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun websites(): Optional<List<String>> = websites.getOptional("websites")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun workExperience(): Optional<List<WorkExperience>> =
            workExperience.getOptional("work_experience")

        /**
         * Returns the raw JSON value of [backgroundPictureUrl].
         *
         * Unlike [backgroundPictureUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("background_picture_url")
        @ExcludeMissing
        fun _backgroundPictureUrl(): JsonField<String> = backgroundPictureUrl

        /**
         * Returns the raw JSON value of [birthdate].
         *
         * Unlike [birthdate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("birthdate")
        @ExcludeMissing
        fun _birthdate(): JsonField<Birthdate> = birthdate

        /**
         * Returns the raw JSON value of [connectionsCount].
         *
         * Unlike [connectionsCount], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("connections_count")
        @ExcludeMissing
        fun _connectionsCount(): JsonField<Int> = connectionsCount

        /**
         * Returns the raw JSON value of [contactInfo].
         *
         * Unlike [contactInfo], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("contact_info")
        @ExcludeMissing
        fun _contactInfo(): JsonField<ContactInfo> = contactInfo

        /**
         * Returns the raw JSON value of [education].
         *
         * Unlike [education], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("education")
        @ExcludeMissing
        fun _education(): JsonField<List<Education>> = education

        /**
         * Returns the raw JSON value of [firstName].
         *
         * Unlike [firstName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("first_name") @ExcludeMissing fun _firstName(): JsonField<String> = firstName

        /**
         * Returns the raw JSON value of [followerCount].
         *
         * Unlike [followerCount], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("follower_count")
        @ExcludeMissing
        fun _followerCount(): JsonField<Int> = followerCount

        /**
         * Returns the raw JSON value of [headline].
         *
         * Unlike [headline], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("headline") @ExcludeMissing fun _headline(): JsonField<String> = headline

        /**
         * Returns the raw JSON value of [invitation].
         *
         * Unlike [invitation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("invitation")
        @ExcludeMissing
        fun _invitation(): JsonField<Invitation> = invitation

        /**
         * Returns the raw JSON value of [isCreator].
         *
         * Unlike [isCreator], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_creator") @ExcludeMissing fun _isCreator(): JsonField<Boolean> = isCreator

        /**
         * Returns the raw JSON value of [isInfluencer].
         *
         * Unlike [isInfluencer], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("is_influencer")
        @ExcludeMissing
        fun _isInfluencer(): JsonField<Boolean> = isInfluencer

        /**
         * Returns the raw JSON value of [isOpenProfile].
         *
         * Unlike [isOpenProfile], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("is_open_profile")
        @ExcludeMissing
        fun _isOpenProfile(): JsonField<Boolean> = isOpenProfile

        /**
         * Returns the raw JSON value of [isPremium].
         *
         * Unlike [isPremium], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_premium") @ExcludeMissing fun _isPremium(): JsonField<Boolean> = isPremium

        /**
         * Returns the raw JSON value of [isRelationship].
         *
         * Unlike [isRelationship], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("is_relationship")
        @ExcludeMissing
        fun _isRelationship(): JsonField<Boolean> = isRelationship

        /**
         * Returns the raw JSON value of [isSelf].
         *
         * Unlike [isSelf], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_self") @ExcludeMissing fun _isSelf(): JsonField<Boolean> = isSelf

        /**
         * Returns the raw JSON value of [lastName].
         *
         * Unlike [lastName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("last_name") @ExcludeMissing fun _lastName(): JsonField<String> = lastName

        /**
         * Returns the raw JSON value of [location].
         *
         * Unlike [location], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("location") @ExcludeMissing fun _location(): JsonField<String> = location

        /**
         * Returns the raw JSON value of [memberUrn].
         *
         * Unlike [memberUrn], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("member_urn") @ExcludeMissing fun _memberUrn(): JsonField<String> = memberUrn

        /**
         * Returns the raw JSON value of [networkDistance].
         *
         * Unlike [networkDistance], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("network_distance")
        @ExcludeMissing
        fun _networkDistance(): JsonField<String> = networkDistance

        /**
         * Returns the raw JSON value of [object_].
         *
         * Unlike [object_], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<String> = object_

        /**
         * Returns the raw JSON value of [primaryLocale].
         *
         * Unlike [primaryLocale], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("primary_locale")
        @ExcludeMissing
        fun _primaryLocale(): JsonField<PrimaryLocale> = primaryLocale

        /**
         * Returns the raw JSON value of [profilePictureUrl].
         *
         * Unlike [profilePictureUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("profile_picture_url")
        @ExcludeMissing
        fun _profilePictureUrl(): JsonField<String> = profilePictureUrl

        /**
         * Returns the raw JSON value of [profilePictureUrlLarge].
         *
         * Unlike [profilePictureUrlLarge], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("profile_picture_url_large")
        @ExcludeMissing
        fun _profilePictureUrlLarge(): JsonField<String> = profilePictureUrlLarge

        /**
         * Returns the raw JSON value of [provider].
         *
         * Unlike [provider], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("provider") @ExcludeMissing fun _provider(): JsonField<String> = provider

        /**
         * Returns the raw JSON value of [providerId].
         *
         * Unlike [providerId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("provider_id")
        @ExcludeMissing
        fun _providerId(): JsonField<String> = providerId

        /**
         * Returns the raw JSON value of [publicIdentifier].
         *
         * Unlike [publicIdentifier], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("public_identifier")
        @ExcludeMissing
        fun _publicIdentifier(): JsonField<String> = publicIdentifier

        /**
         * Returns the raw JSON value of [recommendations].
         *
         * Unlike [recommendations], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("recommendations")
        @ExcludeMissing
        fun _recommendations(): JsonField<Recommendations> = recommendations

        /**
         * Returns the raw JSON value of [sharedConnectionsCount].
         *
         * Unlike [sharedConnectionsCount], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("shared_connections_count")
        @ExcludeMissing
        fun _sharedConnectionsCount(): JsonField<Int> = sharedConnectionsCount

        /**
         * Returns the raw JSON value of [summary].
         *
         * Unlike [summary], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("summary") @ExcludeMissing fun _summary(): JsonField<String> = summary

        /**
         * Returns the raw JSON value of [volunteeringExperience].
         *
         * Unlike [volunteeringExperience], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("volunteering_experience")
        @ExcludeMissing
        fun _volunteeringExperience(): JsonField<List<VolunteeringExperience>> =
            volunteeringExperience

        /**
         * Returns the raw JSON value of [websites].
         *
         * Unlike [websites], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("websites")
        @ExcludeMissing
        fun _websites(): JsonField<List<String>> = websites

        /**
         * Returns the raw JSON value of [workExperience].
         *
         * Unlike [workExperience], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("work_experience")
        @ExcludeMissing
        fun _workExperience(): JsonField<List<WorkExperience>> = workExperience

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

            private var backgroundPictureUrl: JsonField<String> = JsonMissing.of()
            private var birthdate: JsonField<Birthdate> = JsonMissing.of()
            private var connectionsCount: JsonField<Int> = JsonMissing.of()
            private var contactInfo: JsonField<ContactInfo> = JsonMissing.of()
            private var education: JsonField<MutableList<Education>>? = null
            private var firstName: JsonField<String> = JsonMissing.of()
            private var followerCount: JsonField<Int> = JsonMissing.of()
            private var headline: JsonField<String> = JsonMissing.of()
            private var invitation: JsonField<Invitation> = JsonMissing.of()
            private var isCreator: JsonField<Boolean> = JsonMissing.of()
            private var isInfluencer: JsonField<Boolean> = JsonMissing.of()
            private var isOpenProfile: JsonField<Boolean> = JsonMissing.of()
            private var isPremium: JsonField<Boolean> = JsonMissing.of()
            private var isRelationship: JsonField<Boolean> = JsonMissing.of()
            private var isSelf: JsonField<Boolean> = JsonMissing.of()
            private var lastName: JsonField<String> = JsonMissing.of()
            private var location: JsonField<String> = JsonMissing.of()
            private var memberUrn: JsonField<String> = JsonMissing.of()
            private var networkDistance: JsonField<String> = JsonMissing.of()
            private var object_: JsonField<String> = JsonMissing.of()
            private var primaryLocale: JsonField<PrimaryLocale> = JsonMissing.of()
            private var profilePictureUrl: JsonField<String> = JsonMissing.of()
            private var profilePictureUrlLarge: JsonField<String> = JsonMissing.of()
            private var provider: JsonField<String> = JsonMissing.of()
            private var providerId: JsonField<String> = JsonMissing.of()
            private var publicIdentifier: JsonField<String> = JsonMissing.of()
            private var recommendations: JsonField<Recommendations> = JsonMissing.of()
            private var sharedConnectionsCount: JsonField<Int> = JsonMissing.of()
            private var summary: JsonField<String> = JsonMissing.of()
            private var volunteeringExperience: JsonField<MutableList<VolunteeringExperience>>? =
                null
            private var websites: JsonField<MutableList<String>>? = null
            private var workExperience: JsonField<MutableList<WorkExperience>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                backgroundPictureUrl = data.backgroundPictureUrl
                birthdate = data.birthdate
                connectionsCount = data.connectionsCount
                contactInfo = data.contactInfo
                education = data.education.map { it.toMutableList() }
                firstName = data.firstName
                followerCount = data.followerCount
                headline = data.headline
                invitation = data.invitation
                isCreator = data.isCreator
                isInfluencer = data.isInfluencer
                isOpenProfile = data.isOpenProfile
                isPremium = data.isPremium
                isRelationship = data.isRelationship
                isSelf = data.isSelf
                lastName = data.lastName
                location = data.location
                memberUrn = data.memberUrn
                networkDistance = data.networkDistance
                object_ = data.object_
                primaryLocale = data.primaryLocale
                profilePictureUrl = data.profilePictureUrl
                profilePictureUrlLarge = data.profilePictureUrlLarge
                provider = data.provider
                providerId = data.providerId
                publicIdentifier = data.publicIdentifier
                recommendations = data.recommendations
                sharedConnectionsCount = data.sharedConnectionsCount
                summary = data.summary
                volunteeringExperience = data.volunteeringExperience.map { it.toMutableList() }
                websites = data.websites.map { it.toMutableList() }
                workExperience = data.workExperience.map { it.toMutableList() }
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun backgroundPictureUrl(backgroundPictureUrl: String) =
                backgroundPictureUrl(JsonField.of(backgroundPictureUrl))

            /**
             * Sets [Builder.backgroundPictureUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.backgroundPictureUrl] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun backgroundPictureUrl(backgroundPictureUrl: JsonField<String>) = apply {
                this.backgroundPictureUrl = backgroundPictureUrl
            }

            fun birthdate(birthdate: Birthdate) = birthdate(JsonField.of(birthdate))

            /**
             * Sets [Builder.birthdate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.birthdate] with a well-typed [Birthdate] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun birthdate(birthdate: JsonField<Birthdate>) = apply { this.birthdate = birthdate }

            fun connectionsCount(connectionsCount: Int) =
                connectionsCount(JsonField.of(connectionsCount))

            /**
             * Sets [Builder.connectionsCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.connectionsCount] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun connectionsCount(connectionsCount: JsonField<Int>) = apply {
                this.connectionsCount = connectionsCount
            }

            fun contactInfo(contactInfo: ContactInfo) = contactInfo(JsonField.of(contactInfo))

            /**
             * Sets [Builder.contactInfo] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contactInfo] with a well-typed [ContactInfo] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contactInfo(contactInfo: JsonField<ContactInfo>) = apply {
                this.contactInfo = contactInfo
            }

            fun education(education: List<Education>) = education(JsonField.of(education))

            /**
             * Sets [Builder.education] to an arbitrary JSON value.
             *
             * You should usually call [Builder.education] with a well-typed `List<Education>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun education(education: JsonField<List<Education>>) = apply {
                this.education = education.map { it.toMutableList() }
            }

            /**
             * Adds a single [Education] to [Builder.education].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEducation(education: Education) = apply {
                this.education =
                    (this.education ?: JsonField.of(mutableListOf())).also {
                        checkKnown("education", it).add(education)
                    }
            }

            fun firstName(firstName: String) = firstName(JsonField.of(firstName))

            /**
             * Sets [Builder.firstName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.firstName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun firstName(firstName: JsonField<String>) = apply { this.firstName = firstName }

            fun followerCount(followerCount: Int) = followerCount(JsonField.of(followerCount))

            /**
             * Sets [Builder.followerCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.followerCount] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun followerCount(followerCount: JsonField<Int>) = apply {
                this.followerCount = followerCount
            }

            fun headline(headline: String) = headline(JsonField.of(headline))

            /**
             * Sets [Builder.headline] to an arbitrary JSON value.
             *
             * You should usually call [Builder.headline] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun headline(headline: JsonField<String>) = apply { this.headline = headline }

            fun invitation(invitation: Invitation) = invitation(JsonField.of(invitation))

            /**
             * Sets [Builder.invitation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.invitation] with a well-typed [Invitation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun invitation(invitation: JsonField<Invitation>) = apply {
                this.invitation = invitation
            }

            fun isCreator(isCreator: Boolean) = isCreator(JsonField.of(isCreator))

            /**
             * Sets [Builder.isCreator] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isCreator] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isCreator(isCreator: JsonField<Boolean>) = apply { this.isCreator = isCreator }

            fun isInfluencer(isInfluencer: Boolean) = isInfluencer(JsonField.of(isInfluencer))

            /**
             * Sets [Builder.isInfluencer] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isInfluencer] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isInfluencer(isInfluencer: JsonField<Boolean>) = apply {
                this.isInfluencer = isInfluencer
            }

            fun isOpenProfile(isOpenProfile: Boolean) = isOpenProfile(JsonField.of(isOpenProfile))

            /**
             * Sets [Builder.isOpenProfile] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isOpenProfile] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isOpenProfile(isOpenProfile: JsonField<Boolean>) = apply {
                this.isOpenProfile = isOpenProfile
            }

            fun isPremium(isPremium: Boolean) = isPremium(JsonField.of(isPremium))

            /**
             * Sets [Builder.isPremium] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isPremium] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isPremium(isPremium: JsonField<Boolean>) = apply { this.isPremium = isPremium }

            fun isRelationship(isRelationship: Boolean) =
                isRelationship(JsonField.of(isRelationship))

            /**
             * Sets [Builder.isRelationship] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isRelationship] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isRelationship(isRelationship: JsonField<Boolean>) = apply {
                this.isRelationship = isRelationship
            }

            fun isSelf(isSelf: Boolean) = isSelf(JsonField.of(isSelf))

            /**
             * Sets [Builder.isSelf] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isSelf] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isSelf(isSelf: JsonField<Boolean>) = apply { this.isSelf = isSelf }

            fun lastName(lastName: String) = lastName(JsonField.of(lastName))

            /**
             * Sets [Builder.lastName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.lastName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun lastName(lastName: JsonField<String>) = apply { this.lastName = lastName }

            fun location(location: String) = location(JsonField.of(location))

            /**
             * Sets [Builder.location] to an arbitrary JSON value.
             *
             * You should usually call [Builder.location] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun location(location: JsonField<String>) = apply { this.location = location }

            fun memberUrn(memberUrn: String) = memberUrn(JsonField.of(memberUrn))

            /**
             * Sets [Builder.memberUrn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.memberUrn] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun memberUrn(memberUrn: JsonField<String>) = apply { this.memberUrn = memberUrn }

            fun networkDistance(networkDistance: String) =
                networkDistance(JsonField.of(networkDistance))

            /**
             * Sets [Builder.networkDistance] to an arbitrary JSON value.
             *
             * You should usually call [Builder.networkDistance] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun networkDistance(networkDistance: JsonField<String>) = apply {
                this.networkDistance = networkDistance
            }

            fun object_(object_: String) = object_(JsonField.of(object_))

            /**
             * Sets [Builder.object_] to an arbitrary JSON value.
             *
             * You should usually call [Builder.object_] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun object_(object_: JsonField<String>) = apply { this.object_ = object_ }

            fun primaryLocale(primaryLocale: PrimaryLocale) =
                primaryLocale(JsonField.of(primaryLocale))

            /**
             * Sets [Builder.primaryLocale] to an arbitrary JSON value.
             *
             * You should usually call [Builder.primaryLocale] with a well-typed [PrimaryLocale]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun primaryLocale(primaryLocale: JsonField<PrimaryLocale>) = apply {
                this.primaryLocale = primaryLocale
            }

            fun profilePictureUrl(profilePictureUrl: String) =
                profilePictureUrl(JsonField.of(profilePictureUrl))

            /**
             * Sets [Builder.profilePictureUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.profilePictureUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun profilePictureUrl(profilePictureUrl: JsonField<String>) = apply {
                this.profilePictureUrl = profilePictureUrl
            }

            fun profilePictureUrlLarge(profilePictureUrlLarge: String) =
                profilePictureUrlLarge(JsonField.of(profilePictureUrlLarge))

            /**
             * Sets [Builder.profilePictureUrlLarge] to an arbitrary JSON value.
             *
             * You should usually call [Builder.profilePictureUrlLarge] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun profilePictureUrlLarge(profilePictureUrlLarge: JsonField<String>) = apply {
                this.profilePictureUrlLarge = profilePictureUrlLarge
            }

            fun provider(provider: String) = provider(JsonField.of(provider))

            /**
             * Sets [Builder.provider] to an arbitrary JSON value.
             *
             * You should usually call [Builder.provider] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun provider(provider: JsonField<String>) = apply { this.provider = provider }

            fun providerId(providerId: String) = providerId(JsonField.of(providerId))

            /**
             * Sets [Builder.providerId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.providerId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun providerId(providerId: JsonField<String>) = apply { this.providerId = providerId }

            fun publicIdentifier(publicIdentifier: String) =
                publicIdentifier(JsonField.of(publicIdentifier))

            /**
             * Sets [Builder.publicIdentifier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.publicIdentifier] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun publicIdentifier(publicIdentifier: JsonField<String>) = apply {
                this.publicIdentifier = publicIdentifier
            }

            fun recommendations(recommendations: Recommendations) =
                recommendations(JsonField.of(recommendations))

            /**
             * Sets [Builder.recommendations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recommendations] with a well-typed [Recommendations]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun recommendations(recommendations: JsonField<Recommendations>) = apply {
                this.recommendations = recommendations
            }

            fun sharedConnectionsCount(sharedConnectionsCount: Int) =
                sharedConnectionsCount(JsonField.of(sharedConnectionsCount))

            /**
             * Sets [Builder.sharedConnectionsCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sharedConnectionsCount] with a well-typed [Int]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun sharedConnectionsCount(sharedConnectionsCount: JsonField<Int>) = apply {
                this.sharedConnectionsCount = sharedConnectionsCount
            }

            fun summary(summary: String) = summary(JsonField.of(summary))

            /**
             * Sets [Builder.summary] to an arbitrary JSON value.
             *
             * You should usually call [Builder.summary] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun summary(summary: JsonField<String>) = apply { this.summary = summary }

            fun volunteeringExperience(volunteeringExperience: List<VolunteeringExperience>) =
                volunteeringExperience(JsonField.of(volunteeringExperience))

            /**
             * Sets [Builder.volunteeringExperience] to an arbitrary JSON value.
             *
             * You should usually call [Builder.volunteeringExperience] with a well-typed
             * `List<VolunteeringExperience>` value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun volunteeringExperience(
                volunteeringExperience: JsonField<List<VolunteeringExperience>>
            ) = apply {
                this.volunteeringExperience = volunteeringExperience.map { it.toMutableList() }
            }

            /**
             * Adds a single [VolunteeringExperience] to [Builder.volunteeringExperience].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addVolunteeringExperience(volunteeringExperience: VolunteeringExperience) = apply {
                this.volunteeringExperience =
                    (this.volunteeringExperience ?: JsonField.of(mutableListOf())).also {
                        checkKnown("volunteeringExperience", it).add(volunteeringExperience)
                    }
            }

            fun websites(websites: List<String>) = websites(JsonField.of(websites))

            /**
             * Sets [Builder.websites] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websites] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websites(websites: JsonField<List<String>>) = apply {
                this.websites = websites.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [websites].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWebsite(website: String) = apply {
                websites =
                    (websites ?: JsonField.of(mutableListOf())).also {
                        checkKnown("websites", it).add(website)
                    }
            }

            fun workExperience(workExperience: List<WorkExperience>) =
                workExperience(JsonField.of(workExperience))

            /**
             * Sets [Builder.workExperience] to an arbitrary JSON value.
             *
             * You should usually call [Builder.workExperience] with a well-typed
             * `List<WorkExperience>` value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun workExperience(workExperience: JsonField<List<WorkExperience>>) = apply {
                this.workExperience = workExperience.map { it.toMutableList() }
            }

            /**
             * Adds a single [WorkExperience] to [Builder.workExperience].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWorkExperience(workExperience: WorkExperience) = apply {
                this.workExperience =
                    (this.workExperience ?: JsonField.of(mutableListOf())).also {
                        checkKnown("workExperience", it).add(workExperience)
                    }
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
                    backgroundPictureUrl,
                    birthdate,
                    connectionsCount,
                    contactInfo,
                    (education ?: JsonMissing.of()).map { it.toImmutable() },
                    firstName,
                    followerCount,
                    headline,
                    invitation,
                    isCreator,
                    isInfluencer,
                    isOpenProfile,
                    isPremium,
                    isRelationship,
                    isSelf,
                    lastName,
                    location,
                    memberUrn,
                    networkDistance,
                    object_,
                    primaryLocale,
                    profilePictureUrl,
                    profilePictureUrlLarge,
                    provider,
                    providerId,
                    publicIdentifier,
                    recommendations,
                    sharedConnectionsCount,
                    summary,
                    (volunteeringExperience ?: JsonMissing.of()).map { it.toImmutable() },
                    (websites ?: JsonMissing.of()).map { it.toImmutable() },
                    (workExperience ?: JsonMissing.of()).map { it.toImmutable() },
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

            backgroundPictureUrl()
            birthdate().ifPresent { it.validate() }
            connectionsCount()
            contactInfo().ifPresent { it.validate() }
            education().ifPresent { it.forEach { it.validate() } }
            firstName()
            followerCount()
            headline()
            invitation().ifPresent { it.validate() }
            isCreator()
            isInfluencer()
            isOpenProfile()
            isPremium()
            isRelationship()
            isSelf()
            lastName()
            location()
            memberUrn()
            networkDistance()
            object_()
            primaryLocale().ifPresent { it.validate() }
            profilePictureUrl()
            profilePictureUrlLarge()
            provider()
            providerId()
            publicIdentifier()
            recommendations().ifPresent { it.validate() }
            sharedConnectionsCount()
            summary()
            volunteeringExperience().ifPresent { it.forEach { it.validate() } }
            websites()
            workExperience().ifPresent { it.forEach { it.validate() } }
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
            (if (backgroundPictureUrl.asKnown().isPresent) 1 else 0) +
                (birthdate.asKnown().getOrNull()?.validity() ?: 0) +
                (if (connectionsCount.asKnown().isPresent) 1 else 0) +
                (contactInfo.asKnown().getOrNull()?.validity() ?: 0) +
                (education.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (firstName.asKnown().isPresent) 1 else 0) +
                (if (followerCount.asKnown().isPresent) 1 else 0) +
                (if (headline.asKnown().isPresent) 1 else 0) +
                (invitation.asKnown().getOrNull()?.validity() ?: 0) +
                (if (isCreator.asKnown().isPresent) 1 else 0) +
                (if (isInfluencer.asKnown().isPresent) 1 else 0) +
                (if (isOpenProfile.asKnown().isPresent) 1 else 0) +
                (if (isPremium.asKnown().isPresent) 1 else 0) +
                (if (isRelationship.asKnown().isPresent) 1 else 0) +
                (if (isSelf.asKnown().isPresent) 1 else 0) +
                (if (lastName.asKnown().isPresent) 1 else 0) +
                (if (location.asKnown().isPresent) 1 else 0) +
                (if (memberUrn.asKnown().isPresent) 1 else 0) +
                (if (networkDistance.asKnown().isPresent) 1 else 0) +
                (if (object_.asKnown().isPresent) 1 else 0) +
                (primaryLocale.asKnown().getOrNull()?.validity() ?: 0) +
                (if (profilePictureUrl.asKnown().isPresent) 1 else 0) +
                (if (profilePictureUrlLarge.asKnown().isPresent) 1 else 0) +
                (if (provider.asKnown().isPresent) 1 else 0) +
                (if (providerId.asKnown().isPresent) 1 else 0) +
                (if (publicIdentifier.asKnown().isPresent) 1 else 0) +
                (recommendations.asKnown().getOrNull()?.validity() ?: 0) +
                (if (sharedConnectionsCount.asKnown().isPresent) 1 else 0) +
                (if (summary.asKnown().isPresent) 1 else 0) +
                (volunteeringExperience.asKnown().getOrNull()?.sumOf { it.validity().toInt() }
                    ?: 0) +
                (websites.asKnown().getOrNull()?.size ?: 0) +
                (workExperience.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        class Birthdate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val day: JsonField<Int>,
            private val month: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("day") @ExcludeMissing day: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("month") @ExcludeMissing month: JsonField<Int> = JsonMissing.of(),
            ) : this(day, month, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun day(): Optional<Int> = day.getOptional("day")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun month(): Optional<Int> = month.getOptional("month")

            /**
             * Returns the raw JSON value of [day].
             *
             * Unlike [day], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("day") @ExcludeMissing fun _day(): JsonField<Int> = day

            /**
             * Returns the raw JSON value of [month].
             *
             * Unlike [month], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("month") @ExcludeMissing fun _month(): JsonField<Int> = month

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

                /** Returns a mutable builder for constructing an instance of [Birthdate]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Birthdate]. */
            class Builder internal constructor() {

                private var day: JsonField<Int> = JsonMissing.of()
                private var month: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(birthdate: Birthdate) = apply {
                    day = birthdate.day
                    month = birthdate.month
                    additionalProperties = birthdate.additionalProperties.toMutableMap()
                }

                fun day(day: Int) = day(JsonField.of(day))

                /**
                 * Sets [Builder.day] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.day] with a well-typed [Int] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun day(day: JsonField<Int>) = apply { this.day = day }

                fun month(month: Int) = month(JsonField.of(month))

                /**
                 * Sets [Builder.month] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.month] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun month(month: JsonField<Int>) = apply { this.month = month }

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
                 * Returns an immutable instance of [Birthdate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Birthdate = Birthdate(day, month, additionalProperties.toMutableMap())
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
            fun validate(): Birthdate = apply {
                if (validated) {
                    return@apply
                }

                day()
                month()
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
                (if (day.asKnown().isPresent) 1 else 0) + (if (month.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Birthdate &&
                    day == other.day &&
                    month == other.month &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(day, month, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Birthdate{day=$day, month=$month, additionalProperties=$additionalProperties}"
        }

        class ContactInfo
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val addresses: JsonField<List<String>>,
            private val emails: JsonField<List<String>>,
            private val phones: JsonField<List<String>>,
            private val socials: JsonField<List<Social>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("addresses")
                @ExcludeMissing
                addresses: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("emails")
                @ExcludeMissing
                emails: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("phones")
                @ExcludeMissing
                phones: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("socials")
                @ExcludeMissing
                socials: JsonField<List<Social>> = JsonMissing.of(),
            ) : this(addresses, emails, phones, socials, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun addresses(): Optional<List<String>> = addresses.getOptional("addresses")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun emails(): Optional<List<String>> = emails.getOptional("emails")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun phones(): Optional<List<String>> = phones.getOptional("phones")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun socials(): Optional<List<Social>> = socials.getOptional("socials")

            /**
             * Returns the raw JSON value of [addresses].
             *
             * Unlike [addresses], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("addresses")
            @ExcludeMissing
            fun _addresses(): JsonField<List<String>> = addresses

            /**
             * Returns the raw JSON value of [emails].
             *
             * Unlike [emails], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("emails") @ExcludeMissing fun _emails(): JsonField<List<String>> = emails

            /**
             * Returns the raw JSON value of [phones].
             *
             * Unlike [phones], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("phones") @ExcludeMissing fun _phones(): JsonField<List<String>> = phones

            /**
             * Returns the raw JSON value of [socials].
             *
             * Unlike [socials], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("socials")
            @ExcludeMissing
            fun _socials(): JsonField<List<Social>> = socials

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

                /** Returns a mutable builder for constructing an instance of [ContactInfo]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ContactInfo]. */
            class Builder internal constructor() {

                private var addresses: JsonField<MutableList<String>>? = null
                private var emails: JsonField<MutableList<String>>? = null
                private var phones: JsonField<MutableList<String>>? = null
                private var socials: JsonField<MutableList<Social>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(contactInfo: ContactInfo) = apply {
                    addresses = contactInfo.addresses.map { it.toMutableList() }
                    emails = contactInfo.emails.map { it.toMutableList() }
                    phones = contactInfo.phones.map { it.toMutableList() }
                    socials = contactInfo.socials.map { it.toMutableList() }
                    additionalProperties = contactInfo.additionalProperties.toMutableMap()
                }

                fun addresses(addresses: List<String>) = addresses(JsonField.of(addresses))

                /**
                 * Sets [Builder.addresses] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.addresses] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun addresses(addresses: JsonField<List<String>>) = apply {
                    this.addresses = addresses.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [addresses].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAddress(address: String) = apply {
                    addresses =
                        (addresses ?: JsonField.of(mutableListOf())).also {
                            checkKnown("addresses", it).add(address)
                        }
                }

                fun emails(emails: List<String>) = emails(JsonField.of(emails))

                /**
                 * Sets [Builder.emails] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.emails] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun emails(emails: JsonField<List<String>>) = apply {
                    this.emails = emails.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [emails].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addEmail(email: String) = apply {
                    emails =
                        (emails ?: JsonField.of(mutableListOf())).also {
                            checkKnown("emails", it).add(email)
                        }
                }

                fun phones(phones: List<String>) = phones(JsonField.of(phones))

                /**
                 * Sets [Builder.phones] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.phones] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun phones(phones: JsonField<List<String>>) = apply {
                    this.phones = phones.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [phones].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPhone(phone: String) = apply {
                    phones =
                        (phones ?: JsonField.of(mutableListOf())).also {
                            checkKnown("phones", it).add(phone)
                        }
                }

                fun socials(socials: List<Social>) = socials(JsonField.of(socials))

                /**
                 * Sets [Builder.socials] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.socials] with a well-typed `List<Social>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun socials(socials: JsonField<List<Social>>) = apply {
                    this.socials = socials.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Social] to [socials].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSocial(social: Social) = apply {
                    socials =
                        (socials ?: JsonField.of(mutableListOf())).also {
                            checkKnown("socials", it).add(social)
                        }
                }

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
                 * Returns an immutable instance of [ContactInfo].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): ContactInfo =
                    ContactInfo(
                        (addresses ?: JsonMissing.of()).map { it.toImmutable() },
                        (emails ?: JsonMissing.of()).map { it.toImmutable() },
                        (phones ?: JsonMissing.of()).map { it.toImmutable() },
                        (socials ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): ContactInfo = apply {
                if (validated) {
                    return@apply
                }

                addresses()
                emails()
                phones()
                socials().ifPresent { it.forEach { it.validate() } }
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
                (addresses.asKnown().getOrNull()?.size ?: 0) +
                    (emails.asKnown().getOrNull()?.size ?: 0) +
                    (phones.asKnown().getOrNull()?.size ?: 0) +
                    (socials.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

            class Social
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val name: JsonField<String>,
                private val type: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
                ) : this(name, type, mutableMapOf())

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun name(): Optional<String> = name.getOptional("name")

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun type(): Optional<String> = type.getOptional("type")

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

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

                    /** Returns a mutable builder for constructing an instance of [Social]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Social]. */
                class Builder internal constructor() {

                    private var name: JsonField<String> = JsonMissing.of()
                    private var type: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(social: Social) = apply {
                        name = social.name
                        type = social.type
                        additionalProperties = social.additionalProperties.toMutableMap()
                    }

                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    fun type(type: String) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<String>) = apply { this.type = type }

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
                     * Returns an immutable instance of [Social].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Social = Social(name, type, additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SalesrobotDocsInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): Social = apply {
                    if (validated) {
                        return@apply
                    }

                    name()
                    type()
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
                    (if (name.asKnown().isPresent) 1 else 0) +
                        (if (type.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Social &&
                        name == other.name &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(name, type, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Social{name=$name, type=$type, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ContactInfo &&
                    addresses == other.addresses &&
                    emails == other.emails &&
                    phones == other.phones &&
                    socials == other.socials &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(addresses, emails, phones, socials, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ContactInfo{addresses=$addresses, emails=$emails, phones=$phones, socials=$socials, additionalProperties=$additionalProperties}"
        }

        class Education
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val degree: JsonField<String>,
            private val end: JsonField<String>,
            private val school: JsonField<String>,
            private val start: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("degree")
                @ExcludeMissing
                degree: JsonField<String> = JsonMissing.of(),
                @JsonProperty("end") @ExcludeMissing end: JsonField<String> = JsonMissing.of(),
                @JsonProperty("school")
                @ExcludeMissing
                school: JsonField<String> = JsonMissing.of(),
                @JsonProperty("start") @ExcludeMissing start: JsonField<String> = JsonMissing.of(),
            ) : this(degree, end, school, start, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun degree(): Optional<String> = degree.getOptional("degree")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun end(): Optional<String> = end.getOptional("end")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun school(): Optional<String> = school.getOptional("school")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun start(): Optional<String> = start.getOptional("start")

            /**
             * Returns the raw JSON value of [degree].
             *
             * Unlike [degree], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("degree") @ExcludeMissing fun _degree(): JsonField<String> = degree

            /**
             * Returns the raw JSON value of [end].
             *
             * Unlike [end], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("end") @ExcludeMissing fun _end(): JsonField<String> = end

            /**
             * Returns the raw JSON value of [school].
             *
             * Unlike [school], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("school") @ExcludeMissing fun _school(): JsonField<String> = school

            /**
             * Returns the raw JSON value of [start].
             *
             * Unlike [start], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("start") @ExcludeMissing fun _start(): JsonField<String> = start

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

                /** Returns a mutable builder for constructing an instance of [Education]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Education]. */
            class Builder internal constructor() {

                private var degree: JsonField<String> = JsonMissing.of()
                private var end: JsonField<String> = JsonMissing.of()
                private var school: JsonField<String> = JsonMissing.of()
                private var start: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(education: Education) = apply {
                    degree = education.degree
                    end = education.end
                    school = education.school
                    start = education.start
                    additionalProperties = education.additionalProperties.toMutableMap()
                }

                fun degree(degree: String) = degree(JsonField.of(degree))

                /**
                 * Sets [Builder.degree] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.degree] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun degree(degree: JsonField<String>) = apply { this.degree = degree }

                fun end(end: String) = end(JsonField.of(end))

                /**
                 * Sets [Builder.end] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.end] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun end(end: JsonField<String>) = apply { this.end = end }

                fun school(school: String) = school(JsonField.of(school))

                /**
                 * Sets [Builder.school] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.school] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun school(school: JsonField<String>) = apply { this.school = school }

                fun start(start: String) = start(JsonField.of(start))

                /**
                 * Sets [Builder.start] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.start] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun start(start: JsonField<String>) = apply { this.start = start }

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
                 * Returns an immutable instance of [Education].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Education =
                    Education(degree, end, school, start, additionalProperties.toMutableMap())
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
            fun validate(): Education = apply {
                if (validated) {
                    return@apply
                }

                degree()
                end()
                school()
                start()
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
                (if (degree.asKnown().isPresent) 1 else 0) +
                    (if (end.asKnown().isPresent) 1 else 0) +
                    (if (school.asKnown().isPresent) 1 else 0) +
                    (if (start.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Education &&
                    degree == other.degree &&
                    end == other.end &&
                    school == other.school &&
                    start == other.start &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(degree, end, school, start, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Education{degree=$degree, end=$end, school=$school, start=$start, additionalProperties=$additionalProperties}"
        }

        class Invitation
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val status: JsonField<String>,
            private val type: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            ) : this(status, type, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun status(): Optional<String> = status.getOptional("status")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun type(): Optional<String> = type.getOptional("type")

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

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

                /** Returns a mutable builder for constructing an instance of [Invitation]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Invitation]. */
            class Builder internal constructor() {

                private var status: JsonField<String> = JsonMissing.of()
                private var type: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(invitation: Invitation) = apply {
                    status = invitation.status
                    type = invitation.type
                    additionalProperties = invitation.additionalProperties.toMutableMap()
                }

                fun status(status: String) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<String>) = apply { this.status = status }

                fun type(type: String) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<String>) = apply { this.type = type }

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
                 * Returns an immutable instance of [Invitation].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Invitation =
                    Invitation(status, type, additionalProperties.toMutableMap())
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
            fun validate(): Invitation = apply {
                if (validated) {
                    return@apply
                }

                status()
                type()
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
                (if (status.asKnown().isPresent) 1 else 0) +
                    (if (type.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Invitation &&
                    status == other.status &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(status, type, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Invitation{status=$status, type=$type, additionalProperties=$additionalProperties}"
        }

        class PrimaryLocale
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val country: JsonField<String>,
            private val language: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("country")
                @ExcludeMissing
                country: JsonField<String> = JsonMissing.of(),
                @JsonProperty("language")
                @ExcludeMissing
                language: JsonField<String> = JsonMissing.of(),
            ) : this(country, language, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun country(): Optional<String> = country.getOptional("country")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun language(): Optional<String> = language.getOptional("language")

            /**
             * Returns the raw JSON value of [country].
             *
             * Unlike [country], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("country") @ExcludeMissing fun _country(): JsonField<String> = country

            /**
             * Returns the raw JSON value of [language].
             *
             * Unlike [language], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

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

                /** Returns a mutable builder for constructing an instance of [PrimaryLocale]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PrimaryLocale]. */
            class Builder internal constructor() {

                private var country: JsonField<String> = JsonMissing.of()
                private var language: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(primaryLocale: PrimaryLocale) = apply {
                    country = primaryLocale.country
                    language = primaryLocale.language
                    additionalProperties = primaryLocale.additionalProperties.toMutableMap()
                }

                fun country(country: String) = country(JsonField.of(country))

                /**
                 * Sets [Builder.country] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.country] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun country(country: JsonField<String>) = apply { this.country = country }

                fun language(language: String) = language(JsonField.of(language))

                /**
                 * Sets [Builder.language] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.language] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun language(language: JsonField<String>) = apply { this.language = language }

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
                 * Returns an immutable instance of [PrimaryLocale].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): PrimaryLocale =
                    PrimaryLocale(country, language, additionalProperties.toMutableMap())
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
            fun validate(): PrimaryLocale = apply {
                if (validated) {
                    return@apply
                }

                country()
                language()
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
                (if (country.asKnown().isPresent) 1 else 0) +
                    (if (language.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is PrimaryLocale &&
                    country == other.country &&
                    language == other.language &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(country, language, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "PrimaryLocale{country=$country, language=$language, additionalProperties=$additionalProperties}"
        }

        class Recommendations
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val received: JsonField<List<Received>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("received")
                @ExcludeMissing
                received: JsonField<List<Received>> = JsonMissing.of()
            ) : this(received, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun received(): Optional<List<Received>> = received.getOptional("received")

            /**
             * Returns the raw JSON value of [received].
             *
             * Unlike [received], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("received")
            @ExcludeMissing
            fun _received(): JsonField<List<Received>> = received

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

                /** Returns a mutable builder for constructing an instance of [Recommendations]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Recommendations]. */
            class Builder internal constructor() {

                private var received: JsonField<MutableList<Received>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(recommendations: Recommendations) = apply {
                    received = recommendations.received.map { it.toMutableList() }
                    additionalProperties = recommendations.additionalProperties.toMutableMap()
                }

                fun received(received: List<Received>) = received(JsonField.of(received))

                /**
                 * Sets [Builder.received] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.received] with a well-typed `List<Received>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun received(received: JsonField<List<Received>>) = apply {
                    this.received = received.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Received] to [Builder.received].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addReceived(received: Received) = apply {
                    this.received =
                        (this.received ?: JsonField.of(mutableListOf())).also {
                            checkKnown("received", it).add(received)
                        }
                }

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
                 * Returns an immutable instance of [Recommendations].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Recommendations =
                    Recommendations(
                        (received ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): Recommendations = apply {
                if (validated) {
                    return@apply
                }

                received().ifPresent { it.forEach { it.validate() } }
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
                (received.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

            class Received
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val actor: JsonField<Actor>,
                private val name: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("actor")
                    @ExcludeMissing
                    actor: JsonField<Actor> = JsonMissing.of(),
                    @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                ) : this(actor, name, mutableMapOf())

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun actor(): Optional<Actor> = actor.getOptional("actor")

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun name(): Optional<String> = name.getOptional("name")

                /**
                 * Returns the raw JSON value of [actor].
                 *
                 * Unlike [actor], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("actor") @ExcludeMissing fun _actor(): JsonField<Actor> = actor

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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

                    /** Returns a mutable builder for constructing an instance of [Received]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Received]. */
                class Builder internal constructor() {

                    private var actor: JsonField<Actor> = JsonMissing.of()
                    private var name: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(received: Received) = apply {
                        actor = received.actor
                        name = received.name
                        additionalProperties = received.additionalProperties.toMutableMap()
                    }

                    fun actor(actor: Actor) = actor(JsonField.of(actor))

                    /**
                     * Sets [Builder.actor] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.actor] with a well-typed [Actor] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun actor(actor: JsonField<Actor>) = apply { this.actor = actor }

                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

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
                     * Returns an immutable instance of [Received].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Received =
                        Received(actor, name, additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SalesrobotDocsInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): Received = apply {
                    if (validated) {
                        return@apply
                    }

                    actor().ifPresent { it.validate() }
                    name()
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
                    (actor.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (name.asKnown().isPresent) 1 else 0)

                class Actor
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val firstName: JsonField<String>,
                    private val lastName: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("first_name")
                        @ExcludeMissing
                        firstName: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("last_name")
                        @ExcludeMissing
                        lastName: JsonField<String> = JsonMissing.of(),
                    ) : this(firstName, lastName, mutableMapOf())

                    /**
                     * @throws SalesrobotDocsInvalidDataException if the JSON field has an
                     *   unexpected type (e.g. if the server responded with an unexpected value).
                     */
                    fun firstName(): Optional<String> = firstName.getOptional("first_name")

                    /**
                     * @throws SalesrobotDocsInvalidDataException if the JSON field has an
                     *   unexpected type (e.g. if the server responded with an unexpected value).
                     */
                    fun lastName(): Optional<String> = lastName.getOptional("last_name")

                    /**
                     * Returns the raw JSON value of [firstName].
                     *
                     * Unlike [firstName], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("first_name")
                    @ExcludeMissing
                    fun _firstName(): JsonField<String> = firstName

                    /**
                     * Returns the raw JSON value of [lastName].
                     *
                     * Unlike [lastName], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("last_name")
                    @ExcludeMissing
                    fun _lastName(): JsonField<String> = lastName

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

                        /** Returns a mutable builder for constructing an instance of [Actor]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Actor]. */
                    class Builder internal constructor() {

                        private var firstName: JsonField<String> = JsonMissing.of()
                        private var lastName: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(actor: Actor) = apply {
                            firstName = actor.firstName
                            lastName = actor.lastName
                            additionalProperties = actor.additionalProperties.toMutableMap()
                        }

                        fun firstName(firstName: String) = firstName(JsonField.of(firstName))

                        /**
                         * Sets [Builder.firstName] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.firstName] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun firstName(firstName: JsonField<String>) = apply {
                            this.firstName = firstName
                        }

                        fun lastName(lastName: String) = lastName(JsonField.of(lastName))

                        /**
                         * Sets [Builder.lastName] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lastName] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lastName(lastName: JsonField<String>) = apply {
                            this.lastName = lastName
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Actor].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Actor =
                            Actor(firstName, lastName, additionalProperties.toMutableMap())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SalesrobotDocsInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Actor = apply {
                        if (validated) {
                            return@apply
                        }

                        firstName()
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
                        (if (firstName.asKnown().isPresent) 1 else 0) +
                            (if (lastName.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Actor &&
                            firstName == other.firstName &&
                            lastName == other.lastName &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(firstName, lastName, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Actor{firstName=$firstName, lastName=$lastName, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Received &&
                        actor == other.actor &&
                        name == other.name &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(actor, name, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Received{actor=$actor, name=$name, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Recommendations &&
                    received == other.received &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(received, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Recommendations{received=$received, additionalProperties=$additionalProperties}"
        }

        class VolunteeringExperience
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val company: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("company")
                @ExcludeMissing
                company: JsonField<String> = JsonMissing.of()
            ) : this(company, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun company(): Optional<String> = company.getOptional("company")

            /**
             * Returns the raw JSON value of [company].
             *
             * Unlike [company], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("company") @ExcludeMissing fun _company(): JsonField<String> = company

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
                 * [VolunteeringExperience].
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [VolunteeringExperience]. */
            class Builder internal constructor() {

                private var company: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(volunteeringExperience: VolunteeringExperience) = apply {
                    company = volunteeringExperience.company
                    additionalProperties =
                        volunteeringExperience.additionalProperties.toMutableMap()
                }

                fun company(company: String) = company(JsonField.of(company))

                /**
                 * Sets [Builder.company] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.company] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun company(company: JsonField<String>) = apply { this.company = company }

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
                 * Returns an immutable instance of [VolunteeringExperience].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): VolunteeringExperience =
                    VolunteeringExperience(company, additionalProperties.toMutableMap())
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
            fun validate(): VolunteeringExperience = apply {
                if (validated) {
                    return@apply
                }

                company()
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
            @JvmSynthetic internal fun validity(): Int = (if (company.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is VolunteeringExperience &&
                    company == other.company &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(company, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "VolunteeringExperience{company=$company, additionalProperties=$additionalProperties}"
        }

        class WorkExperience
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val company: JsonField<String>,
            private val companyId: JsonField<Long>,
            private val end: JsonField<String>,
            private val location: JsonField<String>,
            private val position: JsonField<String>,
            private val start: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("company")
                @ExcludeMissing
                company: JsonField<String> = JsonMissing.of(),
                @JsonProperty("company_id")
                @ExcludeMissing
                companyId: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("end") @ExcludeMissing end: JsonField<String> = JsonMissing.of(),
                @JsonProperty("location")
                @ExcludeMissing
                location: JsonField<String> = JsonMissing.of(),
                @JsonProperty("position")
                @ExcludeMissing
                position: JsonField<String> = JsonMissing.of(),
                @JsonProperty("start") @ExcludeMissing start: JsonField<String> = JsonMissing.of(),
            ) : this(company, companyId, end, location, position, start, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun company(): Optional<String> = company.getOptional("company")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun companyId(): Optional<Long> = companyId.getOptional("company_id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun end(): Optional<String> = end.getOptional("end")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun location(): Optional<String> = location.getOptional("location")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun position(): Optional<String> = position.getOptional("position")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun start(): Optional<String> = start.getOptional("start")

            /**
             * Returns the raw JSON value of [company].
             *
             * Unlike [company], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("company") @ExcludeMissing fun _company(): JsonField<String> = company

            /**
             * Returns the raw JSON value of [companyId].
             *
             * Unlike [companyId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("company_id")
            @ExcludeMissing
            fun _companyId(): JsonField<Long> = companyId

            /**
             * Returns the raw JSON value of [end].
             *
             * Unlike [end], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("end") @ExcludeMissing fun _end(): JsonField<String> = end

            /**
             * Returns the raw JSON value of [location].
             *
             * Unlike [location], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("location") @ExcludeMissing fun _location(): JsonField<String> = location

            /**
             * Returns the raw JSON value of [position].
             *
             * Unlike [position], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("position") @ExcludeMissing fun _position(): JsonField<String> = position

            /**
             * Returns the raw JSON value of [start].
             *
             * Unlike [start], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("start") @ExcludeMissing fun _start(): JsonField<String> = start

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

                /** Returns a mutable builder for constructing an instance of [WorkExperience]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [WorkExperience]. */
            class Builder internal constructor() {

                private var company: JsonField<String> = JsonMissing.of()
                private var companyId: JsonField<Long> = JsonMissing.of()
                private var end: JsonField<String> = JsonMissing.of()
                private var location: JsonField<String> = JsonMissing.of()
                private var position: JsonField<String> = JsonMissing.of()
                private var start: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(workExperience: WorkExperience) = apply {
                    company = workExperience.company
                    companyId = workExperience.companyId
                    end = workExperience.end
                    location = workExperience.location
                    position = workExperience.position
                    start = workExperience.start
                    additionalProperties = workExperience.additionalProperties.toMutableMap()
                }

                fun company(company: String) = company(JsonField.of(company))

                /**
                 * Sets [Builder.company] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.company] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun company(company: JsonField<String>) = apply { this.company = company }

                fun companyId(companyId: Long) = companyId(JsonField.of(companyId))

                /**
                 * Sets [Builder.companyId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.companyId] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun companyId(companyId: JsonField<Long>) = apply { this.companyId = companyId }

                fun end(end: String) = end(JsonField.of(end))

                /**
                 * Sets [Builder.end] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.end] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun end(end: JsonField<String>) = apply { this.end = end }

                fun location(location: String) = location(JsonField.of(location))

                /**
                 * Sets [Builder.location] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.location] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun location(location: JsonField<String>) = apply { this.location = location }

                fun position(position: String) = position(JsonField.of(position))

                /**
                 * Sets [Builder.position] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.position] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun position(position: JsonField<String>) = apply { this.position = position }

                fun start(start: String) = start(JsonField.of(start))

                /**
                 * Sets [Builder.start] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.start] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun start(start: JsonField<String>) = apply { this.start = start }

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
                 * Returns an immutable instance of [WorkExperience].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): WorkExperience =
                    WorkExperience(
                        company,
                        companyId,
                        end,
                        location,
                        position,
                        start,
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
            fun validate(): WorkExperience = apply {
                if (validated) {
                    return@apply
                }

                company()
                companyId()
                end()
                location()
                position()
                start()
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
                (if (company.asKnown().isPresent) 1 else 0) +
                    (if (companyId.asKnown().isPresent) 1 else 0) +
                    (if (end.asKnown().isPresent) 1 else 0) +
                    (if (location.asKnown().isPresent) 1 else 0) +
                    (if (position.asKnown().isPresent) 1 else 0) +
                    (if (start.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is WorkExperience &&
                    company == other.company &&
                    companyId == other.companyId &&
                    end == other.end &&
                    location == other.location &&
                    position == other.position &&
                    start == other.start &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    company,
                    companyId,
                    end,
                    location,
                    position,
                    start,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "WorkExperience{company=$company, companyId=$companyId, end=$end, location=$location, position=$position, start=$start, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                backgroundPictureUrl == other.backgroundPictureUrl &&
                birthdate == other.birthdate &&
                connectionsCount == other.connectionsCount &&
                contactInfo == other.contactInfo &&
                education == other.education &&
                firstName == other.firstName &&
                followerCount == other.followerCount &&
                headline == other.headline &&
                invitation == other.invitation &&
                isCreator == other.isCreator &&
                isInfluencer == other.isInfluencer &&
                isOpenProfile == other.isOpenProfile &&
                isPremium == other.isPremium &&
                isRelationship == other.isRelationship &&
                isSelf == other.isSelf &&
                lastName == other.lastName &&
                location == other.location &&
                memberUrn == other.memberUrn &&
                networkDistance == other.networkDistance &&
                object_ == other.object_ &&
                primaryLocale == other.primaryLocale &&
                profilePictureUrl == other.profilePictureUrl &&
                profilePictureUrlLarge == other.profilePictureUrlLarge &&
                provider == other.provider &&
                providerId == other.providerId &&
                publicIdentifier == other.publicIdentifier &&
                recommendations == other.recommendations &&
                sharedConnectionsCount == other.sharedConnectionsCount &&
                summary == other.summary &&
                volunteeringExperience == other.volunteeringExperience &&
                websites == other.websites &&
                workExperience == other.workExperience &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                backgroundPictureUrl,
                birthdate,
                connectionsCount,
                contactInfo,
                education,
                firstName,
                followerCount,
                headline,
                invitation,
                isCreator,
                isInfluencer,
                isOpenProfile,
                isPremium,
                isRelationship,
                isSelf,
                lastName,
                location,
                memberUrn,
                networkDistance,
                object_,
                primaryLocale,
                profilePictureUrl,
                profilePictureUrlLarge,
                provider,
                providerId,
                publicIdentifier,
                recommendations,
                sharedConnectionsCount,
                summary,
                volunteeringExperience,
                websites,
                workExperience,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{backgroundPictureUrl=$backgroundPictureUrl, birthdate=$birthdate, connectionsCount=$connectionsCount, contactInfo=$contactInfo, education=$education, firstName=$firstName, followerCount=$followerCount, headline=$headline, invitation=$invitation, isCreator=$isCreator, isInfluencer=$isInfluencer, isOpenProfile=$isOpenProfile, isPremium=$isPremium, isRelationship=$isRelationship, isSelf=$isSelf, lastName=$lastName, location=$location, memberUrn=$memberUrn, networkDistance=$networkDistance, object_=$object_, primaryLocale=$primaryLocale, profilePictureUrl=$profilePictureUrl, profilePictureUrlLarge=$profilePictureUrlLarge, provider=$provider, providerId=$providerId, publicIdentifier=$publicIdentifier, recommendations=$recommendations, sharedConnectionsCount=$sharedConnectionsCount, summary=$summary, volunteeringExperience=$volunteeringExperience, websites=$websites, workExperience=$workExperience, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinRetrieveProfileResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LinkedinRetrieveProfileResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
