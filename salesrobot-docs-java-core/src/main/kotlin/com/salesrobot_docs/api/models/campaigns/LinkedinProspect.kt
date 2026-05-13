// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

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

class LinkedinProspect
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<Long>,
    private val bulkCampaignUuid: JsonField<String>,
    private val campaignUuid: JsonField<String>,
    private val canBeSentUsingEmail: JsonField<Boolean>,
    private val chatImageUrl: JsonField<String>,
    private val companyDomain: JsonField<String>,
    private val companyName: JsonField<String>,
    private val connectionLevel: JsonField<String>,
    private val contactInfoScraped: JsonField<Boolean>,
    private val createdTime: JsonField<OffsetDateTime>,
    private val currentExecutionStep: JsonField<Int>,
    private val description: JsonField<String>,
    private val firstName: JsonField<String>,
    private val fullName: JsonField<String>,
    private val groupMessageAccepted: JsonField<Boolean>,
    private val hasBeenAddedToAnExecutableSequence: JsonField<Boolean>,
    private val hasBeenScrapped: JsonField<Boolean>,
    private val inMailRejected: JsonField<Boolean>,
    private val inMailSent: JsonField<Boolean>,
    private val isBlackListed: JsonField<Boolean>,
    private val isConnected: JsonField<Boolean>,
    private val isDemoProspect: JsonField<Boolean>,
    private val isEmailReplied: JsonField<Boolean>,
    private val isOpen: JsonField<Boolean>,
    private val isOpportunity: JsonField<Boolean>,
    private val isPremium: JsonField<Boolean>,
    private val isReplied: JsonField<Boolean>,
    private val jobTitle: JsonField<String>,
    private val lastName: JsonField<String>,
    private val linkedinAccountUuid: JsonField<String>,
    private val linkedinEmailId: JsonField<String>,
    private val mappedCustomStringFields: JsonField<String>,
    private val nylasAccountUuid: JsonField<String>,
    private val profilePhoto: JsonField<String>,
    private val profileUrl: JsonField<String>,
    private val prospectUuid: JsonField<String>,
    private val salesNavProfileUrl: JsonField<String>,
    private val secondUniqueLinkedinId: JsonField<String>,
    private val sentUsingEmail: JsonField<Boolean>,
    private val smartleadLeadId: JsonField<String>,
    private val unipileInvitationId: JsonField<String>,
    private val uniqueLinkedinId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("bulkCampaignUuid")
        @ExcludeMissing
        bulkCampaignUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("campaignUUID")
        @ExcludeMissing
        campaignUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("canBeSentUsingEmail")
        @ExcludeMissing
        canBeSentUsingEmail: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("chatImageUrl")
        @ExcludeMissing
        chatImageUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("companyDomain")
        @ExcludeMissing
        companyDomain: JsonField<String> = JsonMissing.of(),
        @JsonProperty("companyName")
        @ExcludeMissing
        companyName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("connectionLevel")
        @ExcludeMissing
        connectionLevel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("contactInfoScraped")
        @ExcludeMissing
        contactInfoScraped: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("createdTime")
        @ExcludeMissing
        createdTime: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("currentExecutionStep")
        @ExcludeMissing
        currentExecutionStep: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("firstName") @ExcludeMissing firstName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("fullName") @ExcludeMissing fullName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("groupMessageAccepted")
        @ExcludeMissing
        groupMessageAccepted: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("hasBeenAddedToAnExecutableSequence")
        @ExcludeMissing
        hasBeenAddedToAnExecutableSequence: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("hasBeenScrapped")
        @ExcludeMissing
        hasBeenScrapped: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inMailRejected")
        @ExcludeMissing
        inMailRejected: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inMailSent")
        @ExcludeMissing
        inMailSent: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isBlackListed")
        @ExcludeMissing
        isBlackListed: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isConnected")
        @ExcludeMissing
        isConnected: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isDemoProspect")
        @ExcludeMissing
        isDemoProspect: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isEmailReplied")
        @ExcludeMissing
        isEmailReplied: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isOpen") @ExcludeMissing isOpen: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isOpportunity")
        @ExcludeMissing
        isOpportunity: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isPremium") @ExcludeMissing isPremium: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("isReplied") @ExcludeMissing isReplied: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("jobTitle") @ExcludeMissing jobTitle: JsonField<String> = JsonMissing.of(),
        @JsonProperty("lastName") @ExcludeMissing lastName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("linkedinAccountUuid")
        @ExcludeMissing
        linkedinAccountUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("linkedinEmailId")
        @ExcludeMissing
        linkedinEmailId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mappedCustomStringFields")
        @ExcludeMissing
        mappedCustomStringFields: JsonField<String> = JsonMissing.of(),
        @JsonProperty("nylasAccountUuid")
        @ExcludeMissing
        nylasAccountUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("profilePhoto")
        @ExcludeMissing
        profilePhoto: JsonField<String> = JsonMissing.of(),
        @JsonProperty("profileUrl")
        @ExcludeMissing
        profileUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("prospectUuid")
        @ExcludeMissing
        prospectUuid: JsonField<String> = JsonMissing.of(),
        @JsonProperty("salesNavProfileUrl")
        @ExcludeMissing
        salesNavProfileUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("secondUniqueLinkedinId")
        @ExcludeMissing
        secondUniqueLinkedinId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sentUsingEmail")
        @ExcludeMissing
        sentUsingEmail: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("smartleadLeadId")
        @ExcludeMissing
        smartleadLeadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("unipileInvitationId")
        @ExcludeMissing
        unipileInvitationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("uniqueLinkedinId")
        @ExcludeMissing
        uniqueLinkedinId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        bulkCampaignUuid,
        campaignUuid,
        canBeSentUsingEmail,
        chatImageUrl,
        companyDomain,
        companyName,
        connectionLevel,
        contactInfoScraped,
        createdTime,
        currentExecutionStep,
        description,
        firstName,
        fullName,
        groupMessageAccepted,
        hasBeenAddedToAnExecutableSequence,
        hasBeenScrapped,
        inMailRejected,
        inMailSent,
        isBlackListed,
        isConnected,
        isDemoProspect,
        isEmailReplied,
        isOpen,
        isOpportunity,
        isPremium,
        isReplied,
        jobTitle,
        lastName,
        linkedinAccountUuid,
        linkedinEmailId,
        mappedCustomStringFields,
        nylasAccountUuid,
        profilePhoto,
        profileUrl,
        prospectUuid,
        salesNavProfileUrl,
        secondUniqueLinkedinId,
        sentUsingEmail,
        smartleadLeadId,
        unipileInvitationId,
        uniqueLinkedinId,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun id(): Optional<Long> = id.getOptional("id")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun bulkCampaignUuid(): Optional<String> = bulkCampaignUuid.getOptional("bulkCampaignUuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignUuid(): Optional<String> = campaignUuid.getOptional("campaignUUID")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun canBeSentUsingEmail(): Optional<Boolean> =
        canBeSentUsingEmail.getOptional("canBeSentUsingEmail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun chatImageUrl(): Optional<String> = chatImageUrl.getOptional("chatImageUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyDomain(): Optional<String> = companyDomain.getOptional("companyDomain")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyName(): Optional<String> = companyName.getOptional("companyName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun connectionLevel(): Optional<String> = connectionLevel.getOptional("connectionLevel")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun contactInfoScraped(): Optional<Boolean> =
        contactInfoScraped.getOptional("contactInfoScraped")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun createdTime(): Optional<OffsetDateTime> = createdTime.getOptional("createdTime")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun currentExecutionStep(): Optional<Int> =
        currentExecutionStep.getOptional("currentExecutionStep")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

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
    fun groupMessageAccepted(): Optional<Boolean> =
        groupMessageAccepted.getOptional("groupMessageAccepted")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun hasBeenAddedToAnExecutableSequence(): Optional<Boolean> =
        hasBeenAddedToAnExecutableSequence.getOptional("hasBeenAddedToAnExecutableSequence")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun hasBeenScrapped(): Optional<Boolean> = hasBeenScrapped.getOptional("hasBeenScrapped")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun inMailRejected(): Optional<Boolean> = inMailRejected.getOptional("inMailRejected")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun inMailSent(): Optional<Boolean> = inMailSent.getOptional("inMailSent")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isBlackListed(): Optional<Boolean> = isBlackListed.getOptional("isBlackListed")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isConnected(): Optional<Boolean> = isConnected.getOptional("isConnected")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isDemoProspect(): Optional<Boolean> = isDemoProspect.getOptional("isDemoProspect")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isEmailReplied(): Optional<Boolean> = isEmailReplied.getOptional("isEmailReplied")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isOpen(): Optional<Boolean> = isOpen.getOptional("isOpen")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isOpportunity(): Optional<Boolean> = isOpportunity.getOptional("isOpportunity")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isPremium(): Optional<Boolean> = isPremium.getOptional("isPremium")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isReplied(): Optional<Boolean> = isReplied.getOptional("isReplied")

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
    fun linkedinAccountUuid(): Optional<String> =
        linkedinAccountUuid.getOptional("linkedinAccountUuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinEmailId(): Optional<String> = linkedinEmailId.getOptional("linkedinEmailId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun mappedCustomStringFields(): Optional<String> =
        mappedCustomStringFields.getOptional("mappedCustomStringFields")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun nylasAccountUuid(): Optional<String> = nylasAccountUuid.getOptional("nylasAccountUuid")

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
    fun prospectUuid(): Optional<String> = prospectUuid.getOptional("prospectUuid")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun salesNavProfileUrl(): Optional<String> =
        salesNavProfileUrl.getOptional("salesNavProfileUrl")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun secondUniqueLinkedinId(): Optional<String> =
        secondUniqueLinkedinId.getOptional("secondUniqueLinkedinId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sentUsingEmail(): Optional<Boolean> = sentUsingEmail.getOptional("sentUsingEmail")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun smartleadLeadId(): Optional<String> = smartleadLeadId.getOptional("smartleadLeadId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun unipileInvitationId(): Optional<String> =
        unipileInvitationId.getOptional("unipileInvitationId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun uniqueLinkedinId(): Optional<String> = uniqueLinkedinId.getOptional("uniqueLinkedinId")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<Long> = id

    /**
     * Returns the raw JSON value of [bulkCampaignUuid].
     *
     * Unlike [bulkCampaignUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("bulkCampaignUuid")
    @ExcludeMissing
    fun _bulkCampaignUuid(): JsonField<String> = bulkCampaignUuid

    /**
     * Returns the raw JSON value of [campaignUuid].
     *
     * Unlike [campaignUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("campaignUUID")
    @ExcludeMissing
    fun _campaignUuid(): JsonField<String> = campaignUuid

    /**
     * Returns the raw JSON value of [canBeSentUsingEmail].
     *
     * Unlike [canBeSentUsingEmail], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("canBeSentUsingEmail")
    @ExcludeMissing
    fun _canBeSentUsingEmail(): JsonField<Boolean> = canBeSentUsingEmail

    /**
     * Returns the raw JSON value of [chatImageUrl].
     *
     * Unlike [chatImageUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("chatImageUrl")
    @ExcludeMissing
    fun _chatImageUrl(): JsonField<String> = chatImageUrl

    /**
     * Returns the raw JSON value of [companyDomain].
     *
     * Unlike [companyDomain], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyDomain")
    @ExcludeMissing
    fun _companyDomain(): JsonField<String> = companyDomain

    /**
     * Returns the raw JSON value of [companyName].
     *
     * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyName") @ExcludeMissing fun _companyName(): JsonField<String> = companyName

    /**
     * Returns the raw JSON value of [connectionLevel].
     *
     * Unlike [connectionLevel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("connectionLevel")
    @ExcludeMissing
    fun _connectionLevel(): JsonField<String> = connectionLevel

    /**
     * Returns the raw JSON value of [contactInfoScraped].
     *
     * Unlike [contactInfoScraped], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("contactInfoScraped")
    @ExcludeMissing
    fun _contactInfoScraped(): JsonField<Boolean> = contactInfoScraped

    /**
     * Returns the raw JSON value of [createdTime].
     *
     * Unlike [createdTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("createdTime")
    @ExcludeMissing
    fun _createdTime(): JsonField<OffsetDateTime> = createdTime

    /**
     * Returns the raw JSON value of [currentExecutionStep].
     *
     * Unlike [currentExecutionStep], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("currentExecutionStep")
    @ExcludeMissing
    fun _currentExecutionStep(): JsonField<Int> = currentExecutionStep

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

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
     * Returns the raw JSON value of [groupMessageAccepted].
     *
     * Unlike [groupMessageAccepted], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("groupMessageAccepted")
    @ExcludeMissing
    fun _groupMessageAccepted(): JsonField<Boolean> = groupMessageAccepted

    /**
     * Returns the raw JSON value of [hasBeenAddedToAnExecutableSequence].
     *
     * Unlike [hasBeenAddedToAnExecutableSequence], this method doesn't throw if the JSON field has
     * an unexpected type.
     */
    @JsonProperty("hasBeenAddedToAnExecutableSequence")
    @ExcludeMissing
    fun _hasBeenAddedToAnExecutableSequence(): JsonField<Boolean> =
        hasBeenAddedToAnExecutableSequence

    /**
     * Returns the raw JSON value of [hasBeenScrapped].
     *
     * Unlike [hasBeenScrapped], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("hasBeenScrapped")
    @ExcludeMissing
    fun _hasBeenScrapped(): JsonField<Boolean> = hasBeenScrapped

    /**
     * Returns the raw JSON value of [inMailRejected].
     *
     * Unlike [inMailRejected], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inMailRejected")
    @ExcludeMissing
    fun _inMailRejected(): JsonField<Boolean> = inMailRejected

    /**
     * Returns the raw JSON value of [inMailSent].
     *
     * Unlike [inMailSent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inMailSent") @ExcludeMissing fun _inMailSent(): JsonField<Boolean> = inMailSent

    /**
     * Returns the raw JSON value of [isBlackListed].
     *
     * Unlike [isBlackListed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isBlackListed")
    @ExcludeMissing
    fun _isBlackListed(): JsonField<Boolean> = isBlackListed

    /**
     * Returns the raw JSON value of [isConnected].
     *
     * Unlike [isConnected], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isConnected")
    @ExcludeMissing
    fun _isConnected(): JsonField<Boolean> = isConnected

    /**
     * Returns the raw JSON value of [isDemoProspect].
     *
     * Unlike [isDemoProspect], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isDemoProspect")
    @ExcludeMissing
    fun _isDemoProspect(): JsonField<Boolean> = isDemoProspect

    /**
     * Returns the raw JSON value of [isEmailReplied].
     *
     * Unlike [isEmailReplied], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isEmailReplied")
    @ExcludeMissing
    fun _isEmailReplied(): JsonField<Boolean> = isEmailReplied

    /**
     * Returns the raw JSON value of [isOpen].
     *
     * Unlike [isOpen], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isOpen") @ExcludeMissing fun _isOpen(): JsonField<Boolean> = isOpen

    /**
     * Returns the raw JSON value of [isOpportunity].
     *
     * Unlike [isOpportunity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isOpportunity")
    @ExcludeMissing
    fun _isOpportunity(): JsonField<Boolean> = isOpportunity

    /**
     * Returns the raw JSON value of [isPremium].
     *
     * Unlike [isPremium], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isPremium") @ExcludeMissing fun _isPremium(): JsonField<Boolean> = isPremium

    /**
     * Returns the raw JSON value of [isReplied].
     *
     * Unlike [isReplied], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("isReplied") @ExcludeMissing fun _isReplied(): JsonField<Boolean> = isReplied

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
     * Returns the raw JSON value of [linkedinAccountUuid].
     *
     * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("linkedinAccountUuid")
    @ExcludeMissing
    fun _linkedinAccountUuid(): JsonField<String> = linkedinAccountUuid

    /**
     * Returns the raw JSON value of [linkedinEmailId].
     *
     * Unlike [linkedinEmailId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("linkedinEmailId")
    @ExcludeMissing
    fun _linkedinEmailId(): JsonField<String> = linkedinEmailId

    /**
     * Returns the raw JSON value of [mappedCustomStringFields].
     *
     * Unlike [mappedCustomStringFields], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("mappedCustomStringFields")
    @ExcludeMissing
    fun _mappedCustomStringFields(): JsonField<String> = mappedCustomStringFields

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
     * Returns the raw JSON value of [prospectUuid].
     *
     * Unlike [prospectUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prospectUuid")
    @ExcludeMissing
    fun _prospectUuid(): JsonField<String> = prospectUuid

    /**
     * Returns the raw JSON value of [salesNavProfileUrl].
     *
     * Unlike [salesNavProfileUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("salesNavProfileUrl")
    @ExcludeMissing
    fun _salesNavProfileUrl(): JsonField<String> = salesNavProfileUrl

    /**
     * Returns the raw JSON value of [secondUniqueLinkedinId].
     *
     * Unlike [secondUniqueLinkedinId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("secondUniqueLinkedinId")
    @ExcludeMissing
    fun _secondUniqueLinkedinId(): JsonField<String> = secondUniqueLinkedinId

    /**
     * Returns the raw JSON value of [sentUsingEmail].
     *
     * Unlike [sentUsingEmail], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sentUsingEmail")
    @ExcludeMissing
    fun _sentUsingEmail(): JsonField<Boolean> = sentUsingEmail

    /**
     * Returns the raw JSON value of [smartleadLeadId].
     *
     * Unlike [smartleadLeadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("smartleadLeadId")
    @ExcludeMissing
    fun _smartleadLeadId(): JsonField<String> = smartleadLeadId

    /**
     * Returns the raw JSON value of [unipileInvitationId].
     *
     * Unlike [unipileInvitationId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("unipileInvitationId")
    @ExcludeMissing
    fun _unipileInvitationId(): JsonField<String> = unipileInvitationId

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

        /** Returns a mutable builder for constructing an instance of [LinkedinProspect]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinProspect]. */
    class Builder internal constructor() {

        private var id: JsonField<Long> = JsonMissing.of()
        private var bulkCampaignUuid: JsonField<String> = JsonMissing.of()
        private var campaignUuid: JsonField<String> = JsonMissing.of()
        private var canBeSentUsingEmail: JsonField<Boolean> = JsonMissing.of()
        private var chatImageUrl: JsonField<String> = JsonMissing.of()
        private var companyDomain: JsonField<String> = JsonMissing.of()
        private var companyName: JsonField<String> = JsonMissing.of()
        private var connectionLevel: JsonField<String> = JsonMissing.of()
        private var contactInfoScraped: JsonField<Boolean> = JsonMissing.of()
        private var createdTime: JsonField<OffsetDateTime> = JsonMissing.of()
        private var currentExecutionStep: JsonField<Int> = JsonMissing.of()
        private var description: JsonField<String> = JsonMissing.of()
        private var firstName: JsonField<String> = JsonMissing.of()
        private var fullName: JsonField<String> = JsonMissing.of()
        private var groupMessageAccepted: JsonField<Boolean> = JsonMissing.of()
        private var hasBeenAddedToAnExecutableSequence: JsonField<Boolean> = JsonMissing.of()
        private var hasBeenScrapped: JsonField<Boolean> = JsonMissing.of()
        private var inMailRejected: JsonField<Boolean> = JsonMissing.of()
        private var inMailSent: JsonField<Boolean> = JsonMissing.of()
        private var isBlackListed: JsonField<Boolean> = JsonMissing.of()
        private var isConnected: JsonField<Boolean> = JsonMissing.of()
        private var isDemoProspect: JsonField<Boolean> = JsonMissing.of()
        private var isEmailReplied: JsonField<Boolean> = JsonMissing.of()
        private var isOpen: JsonField<Boolean> = JsonMissing.of()
        private var isOpportunity: JsonField<Boolean> = JsonMissing.of()
        private var isPremium: JsonField<Boolean> = JsonMissing.of()
        private var isReplied: JsonField<Boolean> = JsonMissing.of()
        private var jobTitle: JsonField<String> = JsonMissing.of()
        private var lastName: JsonField<String> = JsonMissing.of()
        private var linkedinAccountUuid: JsonField<String> = JsonMissing.of()
        private var linkedinEmailId: JsonField<String> = JsonMissing.of()
        private var mappedCustomStringFields: JsonField<String> = JsonMissing.of()
        private var nylasAccountUuid: JsonField<String> = JsonMissing.of()
        private var profilePhoto: JsonField<String> = JsonMissing.of()
        private var profileUrl: JsonField<String> = JsonMissing.of()
        private var prospectUuid: JsonField<String> = JsonMissing.of()
        private var salesNavProfileUrl: JsonField<String> = JsonMissing.of()
        private var secondUniqueLinkedinId: JsonField<String> = JsonMissing.of()
        private var sentUsingEmail: JsonField<Boolean> = JsonMissing.of()
        private var smartleadLeadId: JsonField<String> = JsonMissing.of()
        private var unipileInvitationId: JsonField<String> = JsonMissing.of()
        private var uniqueLinkedinId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(linkedinProspect: LinkedinProspect) = apply {
            id = linkedinProspect.id
            bulkCampaignUuid = linkedinProspect.bulkCampaignUuid
            campaignUuid = linkedinProspect.campaignUuid
            canBeSentUsingEmail = linkedinProspect.canBeSentUsingEmail
            chatImageUrl = linkedinProspect.chatImageUrl
            companyDomain = linkedinProspect.companyDomain
            companyName = linkedinProspect.companyName
            connectionLevel = linkedinProspect.connectionLevel
            contactInfoScraped = linkedinProspect.contactInfoScraped
            createdTime = linkedinProspect.createdTime
            currentExecutionStep = linkedinProspect.currentExecutionStep
            description = linkedinProspect.description
            firstName = linkedinProspect.firstName
            fullName = linkedinProspect.fullName
            groupMessageAccepted = linkedinProspect.groupMessageAccepted
            hasBeenAddedToAnExecutableSequence = linkedinProspect.hasBeenAddedToAnExecutableSequence
            hasBeenScrapped = linkedinProspect.hasBeenScrapped
            inMailRejected = linkedinProspect.inMailRejected
            inMailSent = linkedinProspect.inMailSent
            isBlackListed = linkedinProspect.isBlackListed
            isConnected = linkedinProspect.isConnected
            isDemoProspect = linkedinProspect.isDemoProspect
            isEmailReplied = linkedinProspect.isEmailReplied
            isOpen = linkedinProspect.isOpen
            isOpportunity = linkedinProspect.isOpportunity
            isPremium = linkedinProspect.isPremium
            isReplied = linkedinProspect.isReplied
            jobTitle = linkedinProspect.jobTitle
            lastName = linkedinProspect.lastName
            linkedinAccountUuid = linkedinProspect.linkedinAccountUuid
            linkedinEmailId = linkedinProspect.linkedinEmailId
            mappedCustomStringFields = linkedinProspect.mappedCustomStringFields
            nylasAccountUuid = linkedinProspect.nylasAccountUuid
            profilePhoto = linkedinProspect.profilePhoto
            profileUrl = linkedinProspect.profileUrl
            prospectUuid = linkedinProspect.prospectUuid
            salesNavProfileUrl = linkedinProspect.salesNavProfileUrl
            secondUniqueLinkedinId = linkedinProspect.secondUniqueLinkedinId
            sentUsingEmail = linkedinProspect.sentUsingEmail
            smartleadLeadId = linkedinProspect.smartleadLeadId
            unipileInvitationId = linkedinProspect.unipileInvitationId
            uniqueLinkedinId = linkedinProspect.uniqueLinkedinId
            additionalProperties = linkedinProspect.additionalProperties.toMutableMap()
        }

        fun id(id: Long) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [Long] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<Long>) = apply { this.id = id }

        fun bulkCampaignUuid(bulkCampaignUuid: String) =
            bulkCampaignUuid(JsonField.of(bulkCampaignUuid))

        /**
         * Sets [Builder.bulkCampaignUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bulkCampaignUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun bulkCampaignUuid(bulkCampaignUuid: JsonField<String>) = apply {
            this.bulkCampaignUuid = bulkCampaignUuid
        }

        fun campaignUuid(campaignUuid: String) = campaignUuid(JsonField.of(campaignUuid))

        /**
         * Sets [Builder.campaignUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun campaignUuid(campaignUuid: JsonField<String>) = apply {
            this.campaignUuid = campaignUuid
        }

        fun canBeSentUsingEmail(canBeSentUsingEmail: Boolean) =
            canBeSentUsingEmail(JsonField.of(canBeSentUsingEmail))

        /**
         * Sets [Builder.canBeSentUsingEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.canBeSentUsingEmail] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun canBeSentUsingEmail(canBeSentUsingEmail: JsonField<Boolean>) = apply {
            this.canBeSentUsingEmail = canBeSentUsingEmail
        }

        fun chatImageUrl(chatImageUrl: String) = chatImageUrl(JsonField.of(chatImageUrl))

        /**
         * Sets [Builder.chatImageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.chatImageUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun chatImageUrl(chatImageUrl: JsonField<String>) = apply {
            this.chatImageUrl = chatImageUrl
        }

        fun companyDomain(companyDomain: String) = companyDomain(JsonField.of(companyDomain))

        /**
         * Sets [Builder.companyDomain] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyDomain] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyDomain(companyDomain: JsonField<String>) = apply {
            this.companyDomain = companyDomain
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

        fun connectionLevel(connectionLevel: String) =
            connectionLevel(JsonField.of(connectionLevel))

        /**
         * Sets [Builder.connectionLevel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionLevel] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectionLevel(connectionLevel: JsonField<String>) = apply {
            this.connectionLevel = connectionLevel
        }

        fun contactInfoScraped(contactInfoScraped: Boolean) =
            contactInfoScraped(JsonField.of(contactInfoScraped))

        /**
         * Sets [Builder.contactInfoScraped] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contactInfoScraped] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun contactInfoScraped(contactInfoScraped: JsonField<Boolean>) = apply {
            this.contactInfoScraped = contactInfoScraped
        }

        fun createdTime(createdTime: OffsetDateTime) = createdTime(JsonField.of(createdTime))

        /**
         * Sets [Builder.createdTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdTime(createdTime: JsonField<OffsetDateTime>) = apply {
            this.createdTime = createdTime
        }

        fun currentExecutionStep(currentExecutionStep: Int) =
            currentExecutionStep(JsonField.of(currentExecutionStep))

        /**
         * Sets [Builder.currentExecutionStep] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currentExecutionStep] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun currentExecutionStep(currentExecutionStep: JsonField<Int>) = apply {
            this.currentExecutionStep = currentExecutionStep
        }

        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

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

        fun groupMessageAccepted(groupMessageAccepted: Boolean) =
            groupMessageAccepted(JsonField.of(groupMessageAccepted))

        /**
         * Sets [Builder.groupMessageAccepted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupMessageAccepted] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupMessageAccepted(groupMessageAccepted: JsonField<Boolean>) = apply {
            this.groupMessageAccepted = groupMessageAccepted
        }

        fun hasBeenAddedToAnExecutableSequence(hasBeenAddedToAnExecutableSequence: Boolean) =
            hasBeenAddedToAnExecutableSequence(JsonField.of(hasBeenAddedToAnExecutableSequence))

        /**
         * Sets [Builder.hasBeenAddedToAnExecutableSequence] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasBeenAddedToAnExecutableSequence] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun hasBeenAddedToAnExecutableSequence(
            hasBeenAddedToAnExecutableSequence: JsonField<Boolean>
        ) = apply { this.hasBeenAddedToAnExecutableSequence = hasBeenAddedToAnExecutableSequence }

        fun hasBeenScrapped(hasBeenScrapped: Boolean) =
            hasBeenScrapped(JsonField.of(hasBeenScrapped))

        /**
         * Sets [Builder.hasBeenScrapped] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasBeenScrapped] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun hasBeenScrapped(hasBeenScrapped: JsonField<Boolean>) = apply {
            this.hasBeenScrapped = hasBeenScrapped
        }

        fun inMailRejected(inMailRejected: Boolean) = inMailRejected(JsonField.of(inMailRejected))

        /**
         * Sets [Builder.inMailRejected] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inMailRejected] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inMailRejected(inMailRejected: JsonField<Boolean>) = apply {
            this.inMailRejected = inMailRejected
        }

        fun inMailSent(inMailSent: Boolean) = inMailSent(JsonField.of(inMailSent))

        /**
         * Sets [Builder.inMailSent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inMailSent] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun inMailSent(inMailSent: JsonField<Boolean>) = apply { this.inMailSent = inMailSent }

        fun isBlackListed(isBlackListed: Boolean) = isBlackListed(JsonField.of(isBlackListed))

        /**
         * Sets [Builder.isBlackListed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isBlackListed] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isBlackListed(isBlackListed: JsonField<Boolean>) = apply {
            this.isBlackListed = isBlackListed
        }

        fun isConnected(isConnected: Boolean) = isConnected(JsonField.of(isConnected))

        /**
         * Sets [Builder.isConnected] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isConnected] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isConnected(isConnected: JsonField<Boolean>) = apply { this.isConnected = isConnected }

        fun isDemoProspect(isDemoProspect: Boolean) = isDemoProspect(JsonField.of(isDemoProspect))

        /**
         * Sets [Builder.isDemoProspect] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isDemoProspect] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isDemoProspect(isDemoProspect: JsonField<Boolean>) = apply {
            this.isDemoProspect = isDemoProspect
        }

        fun isEmailReplied(isEmailReplied: Boolean) = isEmailReplied(JsonField.of(isEmailReplied))

        /**
         * Sets [Builder.isEmailReplied] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isEmailReplied] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isEmailReplied(isEmailReplied: JsonField<Boolean>) = apply {
            this.isEmailReplied = isEmailReplied
        }

        fun isOpen(isOpen: Boolean) = isOpen(JsonField.of(isOpen))

        /**
         * Sets [Builder.isOpen] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isOpen] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun isOpen(isOpen: JsonField<Boolean>) = apply { this.isOpen = isOpen }

        fun isOpportunity(isOpportunity: Boolean) = isOpportunity(JsonField.of(isOpportunity))

        /**
         * Sets [Builder.isOpportunity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isOpportunity] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isOpportunity(isOpportunity: JsonField<Boolean>) = apply {
            this.isOpportunity = isOpportunity
        }

        fun isPremium(isPremium: Boolean) = isPremium(JsonField.of(isPremium))

        /**
         * Sets [Builder.isPremium] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPremium] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPremium(isPremium: JsonField<Boolean>) = apply { this.isPremium = isPremium }

        fun isReplied(isReplied: Boolean) = isReplied(JsonField.of(isReplied))

        /**
         * Sets [Builder.isReplied] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isReplied] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isReplied(isReplied: JsonField<Boolean>) = apply { this.isReplied = isReplied }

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

        fun linkedinAccountUuid(linkedinAccountUuid: String) =
            linkedinAccountUuid(JsonField.of(linkedinAccountUuid))

        /**
         * Sets [Builder.linkedinAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.linkedinAccountUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun linkedinAccountUuid(linkedinAccountUuid: JsonField<String>) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun linkedinEmailId(linkedinEmailId: String) =
            linkedinEmailId(JsonField.of(linkedinEmailId))

        /**
         * Sets [Builder.linkedinEmailId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.linkedinEmailId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun linkedinEmailId(linkedinEmailId: JsonField<String>) = apply {
            this.linkedinEmailId = linkedinEmailId
        }

        fun mappedCustomStringFields(mappedCustomStringFields: String) =
            mappedCustomStringFields(JsonField.of(mappedCustomStringFields))

        /**
         * Sets [Builder.mappedCustomStringFields] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mappedCustomStringFields] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun mappedCustomStringFields(mappedCustomStringFields: JsonField<String>) = apply {
            this.mappedCustomStringFields = mappedCustomStringFields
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

        fun prospectUuid(prospectUuid: String) = prospectUuid(JsonField.of(prospectUuid))

        /**
         * Sets [Builder.prospectUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun prospectUuid(prospectUuid: JsonField<String>) = apply {
            this.prospectUuid = prospectUuid
        }

        fun salesNavProfileUrl(salesNavProfileUrl: String) =
            salesNavProfileUrl(JsonField.of(salesNavProfileUrl))

        /**
         * Sets [Builder.salesNavProfileUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.salesNavProfileUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun salesNavProfileUrl(salesNavProfileUrl: JsonField<String>) = apply {
            this.salesNavProfileUrl = salesNavProfileUrl
        }

        fun secondUniqueLinkedinId(secondUniqueLinkedinId: String) =
            secondUniqueLinkedinId(JsonField.of(secondUniqueLinkedinId))

        /**
         * Sets [Builder.secondUniqueLinkedinId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.secondUniqueLinkedinId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun secondUniqueLinkedinId(secondUniqueLinkedinId: JsonField<String>) = apply {
            this.secondUniqueLinkedinId = secondUniqueLinkedinId
        }

        fun sentUsingEmail(sentUsingEmail: Boolean) = sentUsingEmail(JsonField.of(sentUsingEmail))

        /**
         * Sets [Builder.sentUsingEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentUsingEmail] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sentUsingEmail(sentUsingEmail: JsonField<Boolean>) = apply {
            this.sentUsingEmail = sentUsingEmail
        }

        fun smartleadLeadId(smartleadLeadId: String) =
            smartleadLeadId(JsonField.of(smartleadLeadId))

        /**
         * Sets [Builder.smartleadLeadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.smartleadLeadId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun smartleadLeadId(smartleadLeadId: JsonField<String>) = apply {
            this.smartleadLeadId = smartleadLeadId
        }

        fun unipileInvitationId(unipileInvitationId: String) =
            unipileInvitationId(JsonField.of(unipileInvitationId))

        /**
         * Sets [Builder.unipileInvitationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unipileInvitationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun unipileInvitationId(unipileInvitationId: JsonField<String>) = apply {
            this.unipileInvitationId = unipileInvitationId
        }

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
         * Returns an immutable instance of [LinkedinProspect].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinProspect =
            LinkedinProspect(
                id,
                bulkCampaignUuid,
                campaignUuid,
                canBeSentUsingEmail,
                chatImageUrl,
                companyDomain,
                companyName,
                connectionLevel,
                contactInfoScraped,
                createdTime,
                currentExecutionStep,
                description,
                firstName,
                fullName,
                groupMessageAccepted,
                hasBeenAddedToAnExecutableSequence,
                hasBeenScrapped,
                inMailRejected,
                inMailSent,
                isBlackListed,
                isConnected,
                isDemoProspect,
                isEmailReplied,
                isOpen,
                isOpportunity,
                isPremium,
                isReplied,
                jobTitle,
                lastName,
                linkedinAccountUuid,
                linkedinEmailId,
                mappedCustomStringFields,
                nylasAccountUuid,
                profilePhoto,
                profileUrl,
                prospectUuid,
                salesNavProfileUrl,
                secondUniqueLinkedinId,
                sentUsingEmail,
                smartleadLeadId,
                unipileInvitationId,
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
    fun validate(): LinkedinProspect = apply {
        if (validated) {
            return@apply
        }

        id()
        bulkCampaignUuid()
        campaignUuid()
        canBeSentUsingEmail()
        chatImageUrl()
        companyDomain()
        companyName()
        connectionLevel()
        contactInfoScraped()
        createdTime()
        currentExecutionStep()
        description()
        firstName()
        fullName()
        groupMessageAccepted()
        hasBeenAddedToAnExecutableSequence()
        hasBeenScrapped()
        inMailRejected()
        inMailSent()
        isBlackListed()
        isConnected()
        isDemoProspect()
        isEmailReplied()
        isOpen()
        isOpportunity()
        isPremium()
        isReplied()
        jobTitle()
        lastName()
        linkedinAccountUuid()
        linkedinEmailId()
        mappedCustomStringFields()
        nylasAccountUuid()
        profilePhoto()
        profileUrl()
        prospectUuid()
        salesNavProfileUrl()
        secondUniqueLinkedinId()
        sentUsingEmail()
        smartleadLeadId()
        unipileInvitationId()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (bulkCampaignUuid.asKnown().isPresent) 1 else 0) +
            (if (campaignUuid.asKnown().isPresent) 1 else 0) +
            (if (canBeSentUsingEmail.asKnown().isPresent) 1 else 0) +
            (if (chatImageUrl.asKnown().isPresent) 1 else 0) +
            (if (companyDomain.asKnown().isPresent) 1 else 0) +
            (if (companyName.asKnown().isPresent) 1 else 0) +
            (if (connectionLevel.asKnown().isPresent) 1 else 0) +
            (if (contactInfoScraped.asKnown().isPresent) 1 else 0) +
            (if (createdTime.asKnown().isPresent) 1 else 0) +
            (if (currentExecutionStep.asKnown().isPresent) 1 else 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (firstName.asKnown().isPresent) 1 else 0) +
            (if (fullName.asKnown().isPresent) 1 else 0) +
            (if (groupMessageAccepted.asKnown().isPresent) 1 else 0) +
            (if (hasBeenAddedToAnExecutableSequence.asKnown().isPresent) 1 else 0) +
            (if (hasBeenScrapped.asKnown().isPresent) 1 else 0) +
            (if (inMailRejected.asKnown().isPresent) 1 else 0) +
            (if (inMailSent.asKnown().isPresent) 1 else 0) +
            (if (isBlackListed.asKnown().isPresent) 1 else 0) +
            (if (isConnected.asKnown().isPresent) 1 else 0) +
            (if (isDemoProspect.asKnown().isPresent) 1 else 0) +
            (if (isEmailReplied.asKnown().isPresent) 1 else 0) +
            (if (isOpen.asKnown().isPresent) 1 else 0) +
            (if (isOpportunity.asKnown().isPresent) 1 else 0) +
            (if (isPremium.asKnown().isPresent) 1 else 0) +
            (if (isReplied.asKnown().isPresent) 1 else 0) +
            (if (jobTitle.asKnown().isPresent) 1 else 0) +
            (if (lastName.asKnown().isPresent) 1 else 0) +
            (if (linkedinAccountUuid.asKnown().isPresent) 1 else 0) +
            (if (linkedinEmailId.asKnown().isPresent) 1 else 0) +
            (if (mappedCustomStringFields.asKnown().isPresent) 1 else 0) +
            (if (nylasAccountUuid.asKnown().isPresent) 1 else 0) +
            (if (profilePhoto.asKnown().isPresent) 1 else 0) +
            (if (profileUrl.asKnown().isPresent) 1 else 0) +
            (if (prospectUuid.asKnown().isPresent) 1 else 0) +
            (if (salesNavProfileUrl.asKnown().isPresent) 1 else 0) +
            (if (secondUniqueLinkedinId.asKnown().isPresent) 1 else 0) +
            (if (sentUsingEmail.asKnown().isPresent) 1 else 0) +
            (if (smartleadLeadId.asKnown().isPresent) 1 else 0) +
            (if (unipileInvitationId.asKnown().isPresent) 1 else 0) +
            (if (uniqueLinkedinId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinProspect &&
            id == other.id &&
            bulkCampaignUuid == other.bulkCampaignUuid &&
            campaignUuid == other.campaignUuid &&
            canBeSentUsingEmail == other.canBeSentUsingEmail &&
            chatImageUrl == other.chatImageUrl &&
            companyDomain == other.companyDomain &&
            companyName == other.companyName &&
            connectionLevel == other.connectionLevel &&
            contactInfoScraped == other.contactInfoScraped &&
            createdTime == other.createdTime &&
            currentExecutionStep == other.currentExecutionStep &&
            description == other.description &&
            firstName == other.firstName &&
            fullName == other.fullName &&
            groupMessageAccepted == other.groupMessageAccepted &&
            hasBeenAddedToAnExecutableSequence == other.hasBeenAddedToAnExecutableSequence &&
            hasBeenScrapped == other.hasBeenScrapped &&
            inMailRejected == other.inMailRejected &&
            inMailSent == other.inMailSent &&
            isBlackListed == other.isBlackListed &&
            isConnected == other.isConnected &&
            isDemoProspect == other.isDemoProspect &&
            isEmailReplied == other.isEmailReplied &&
            isOpen == other.isOpen &&
            isOpportunity == other.isOpportunity &&
            isPremium == other.isPremium &&
            isReplied == other.isReplied &&
            jobTitle == other.jobTitle &&
            lastName == other.lastName &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            linkedinEmailId == other.linkedinEmailId &&
            mappedCustomStringFields == other.mappedCustomStringFields &&
            nylasAccountUuid == other.nylasAccountUuid &&
            profilePhoto == other.profilePhoto &&
            profileUrl == other.profileUrl &&
            prospectUuid == other.prospectUuid &&
            salesNavProfileUrl == other.salesNavProfileUrl &&
            secondUniqueLinkedinId == other.secondUniqueLinkedinId &&
            sentUsingEmail == other.sentUsingEmail &&
            smartleadLeadId == other.smartleadLeadId &&
            unipileInvitationId == other.unipileInvitationId &&
            uniqueLinkedinId == other.uniqueLinkedinId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            bulkCampaignUuid,
            campaignUuid,
            canBeSentUsingEmail,
            chatImageUrl,
            companyDomain,
            companyName,
            connectionLevel,
            contactInfoScraped,
            createdTime,
            currentExecutionStep,
            description,
            firstName,
            fullName,
            groupMessageAccepted,
            hasBeenAddedToAnExecutableSequence,
            hasBeenScrapped,
            inMailRejected,
            inMailSent,
            isBlackListed,
            isConnected,
            isDemoProspect,
            isEmailReplied,
            isOpen,
            isOpportunity,
            isPremium,
            isReplied,
            jobTitle,
            lastName,
            linkedinAccountUuid,
            linkedinEmailId,
            mappedCustomStringFields,
            nylasAccountUuid,
            profilePhoto,
            profileUrl,
            prospectUuid,
            salesNavProfileUrl,
            secondUniqueLinkedinId,
            sentUsingEmail,
            smartleadLeadId,
            unipileInvitationId,
            uniqueLinkedinId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LinkedinProspect{id=$id, bulkCampaignUuid=$bulkCampaignUuid, campaignUuid=$campaignUuid, canBeSentUsingEmail=$canBeSentUsingEmail, chatImageUrl=$chatImageUrl, companyDomain=$companyDomain, companyName=$companyName, connectionLevel=$connectionLevel, contactInfoScraped=$contactInfoScraped, createdTime=$createdTime, currentExecutionStep=$currentExecutionStep, description=$description, firstName=$firstName, fullName=$fullName, groupMessageAccepted=$groupMessageAccepted, hasBeenAddedToAnExecutableSequence=$hasBeenAddedToAnExecutableSequence, hasBeenScrapped=$hasBeenScrapped, inMailRejected=$inMailRejected, inMailSent=$inMailSent, isBlackListed=$isBlackListed, isConnected=$isConnected, isDemoProspect=$isDemoProspect, isEmailReplied=$isEmailReplied, isOpen=$isOpen, isOpportunity=$isOpportunity, isPremium=$isPremium, isReplied=$isReplied, jobTitle=$jobTitle, lastName=$lastName, linkedinAccountUuid=$linkedinAccountUuid, linkedinEmailId=$linkedinEmailId, mappedCustomStringFields=$mappedCustomStringFields, nylasAccountUuid=$nylasAccountUuid, profilePhoto=$profilePhoto, profileUrl=$profileUrl, prospectUuid=$prospectUuid, salesNavProfileUrl=$salesNavProfileUrl, secondUniqueLinkedinId=$secondUniqueLinkedinId, sentUsingEmail=$sentUsingEmail, smartleadLeadId=$smartleadLeadId, unipileInvitationId=$unipileInvitationId, uniqueLinkedinId=$uniqueLinkedinId, additionalProperties=$additionalProperties}"
}
