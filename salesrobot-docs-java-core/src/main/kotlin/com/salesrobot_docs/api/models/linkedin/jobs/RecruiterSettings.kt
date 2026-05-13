// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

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

class RecruiterSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val applyMethod: JsonField<ApplyMethod>,
    private val autoArchiveApplicants: JsonField<AutoArchiveApplicants>,
    private val companyJobId: JsonField<String>,
    private val functions: JsonField<List<String>>,
    private val includePosterInfo: JsonField<Boolean>,
    private val industries: JsonField<List<String>>,
    private val projectId: JsonField<String>,
    private val projectName: JsonField<String>,
    private val sendRejectionNotification: JsonField<Boolean>,
    private val seniority: JsonField<String>,
    private val skills: JsonField<List<String>>,
    private val trackingPixelUrl: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("applyMethod")
        @ExcludeMissing
        applyMethod: JsonField<ApplyMethod> = JsonMissing.of(),
        @JsonProperty("autoArchiveApplicants")
        @ExcludeMissing
        autoArchiveApplicants: JsonField<AutoArchiveApplicants> = JsonMissing.of(),
        @JsonProperty("companyJobId")
        @ExcludeMissing
        companyJobId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("functions")
        @ExcludeMissing
        functions: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("includePosterInfo")
        @ExcludeMissing
        includePosterInfo: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("industries")
        @ExcludeMissing
        industries: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("projectId") @ExcludeMissing projectId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("projectName")
        @ExcludeMissing
        projectName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sendRejectionNotification")
        @ExcludeMissing
        sendRejectionNotification: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("seniority") @ExcludeMissing seniority: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skills") @ExcludeMissing skills: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("trackingPixelUrl")
        @ExcludeMissing
        trackingPixelUrl: JsonField<String> = JsonMissing.of(),
    ) : this(
        applyMethod,
        autoArchiveApplicants,
        companyJobId,
        functions,
        includePosterInfo,
        industries,
        projectId,
        projectName,
        sendRejectionNotification,
        seniority,
        skills,
        trackingPixelUrl,
        mutableMapOf(),
    )

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun applyMethod(): Optional<ApplyMethod> = applyMethod.getOptional("applyMethod")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun autoArchiveApplicants(): Optional<AutoArchiveApplicants> =
        autoArchiveApplicants.getOptional("autoArchiveApplicants")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun companyJobId(): Optional<String> = companyJobId.getOptional("companyJobId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun functions(): Optional<List<String>> = functions.getOptional("functions")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun includePosterInfo(): Optional<Boolean> = includePosterInfo.getOptional("includePosterInfo")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun industries(): Optional<List<String>> = industries.getOptional("industries")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun projectId(): Optional<String> = projectId.getOptional("projectId")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun projectName(): Optional<String> = projectName.getOptional("projectName")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sendRejectionNotification(): Optional<Boolean> =
        sendRejectionNotification.getOptional("sendRejectionNotification")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun seniority(): Optional<String> = seniority.getOptional("seniority")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun skills(): Optional<List<String>> = skills.getOptional("skills")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun trackingPixelUrl(): Optional<String> = trackingPixelUrl.getOptional("trackingPixelUrl")

    /**
     * Returns the raw JSON value of [applyMethod].
     *
     * Unlike [applyMethod], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("applyMethod")
    @ExcludeMissing
    fun _applyMethod(): JsonField<ApplyMethod> = applyMethod

    /**
     * Returns the raw JSON value of [autoArchiveApplicants].
     *
     * Unlike [autoArchiveApplicants], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("autoArchiveApplicants")
    @ExcludeMissing
    fun _autoArchiveApplicants(): JsonField<AutoArchiveApplicants> = autoArchiveApplicants

    /**
     * Returns the raw JSON value of [companyJobId].
     *
     * Unlike [companyJobId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("companyJobId")
    @ExcludeMissing
    fun _companyJobId(): JsonField<String> = companyJobId

    /**
     * Returns the raw JSON value of [functions].
     *
     * Unlike [functions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("functions") @ExcludeMissing fun _functions(): JsonField<List<String>> = functions

    /**
     * Returns the raw JSON value of [includePosterInfo].
     *
     * Unlike [includePosterInfo], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("includePosterInfo")
    @ExcludeMissing
    fun _includePosterInfo(): JsonField<Boolean> = includePosterInfo

    /**
     * Returns the raw JSON value of [industries].
     *
     * Unlike [industries], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("industries")
    @ExcludeMissing
    fun _industries(): JsonField<List<String>> = industries

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("projectId") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

    /**
     * Returns the raw JSON value of [projectName].
     *
     * Unlike [projectName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("projectName") @ExcludeMissing fun _projectName(): JsonField<String> = projectName

    /**
     * Returns the raw JSON value of [sendRejectionNotification].
     *
     * Unlike [sendRejectionNotification], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("sendRejectionNotification")
    @ExcludeMissing
    fun _sendRejectionNotification(): JsonField<Boolean> = sendRejectionNotification

    /**
     * Returns the raw JSON value of [seniority].
     *
     * Unlike [seniority], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("seniority") @ExcludeMissing fun _seniority(): JsonField<String> = seniority

    /**
     * Returns the raw JSON value of [skills].
     *
     * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skills") @ExcludeMissing fun _skills(): JsonField<List<String>> = skills

    /**
     * Returns the raw JSON value of [trackingPixelUrl].
     *
     * Unlike [trackingPixelUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("trackingPixelUrl")
    @ExcludeMissing
    fun _trackingPixelUrl(): JsonField<String> = trackingPixelUrl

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

        /** Returns a mutable builder for constructing an instance of [RecruiterSettings]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RecruiterSettings]. */
    class Builder internal constructor() {

        private var applyMethod: JsonField<ApplyMethod> = JsonMissing.of()
        private var autoArchiveApplicants: JsonField<AutoArchiveApplicants> = JsonMissing.of()
        private var companyJobId: JsonField<String> = JsonMissing.of()
        private var functions: JsonField<MutableList<String>>? = null
        private var includePosterInfo: JsonField<Boolean> = JsonMissing.of()
        private var industries: JsonField<MutableList<String>>? = null
        private var projectId: JsonField<String> = JsonMissing.of()
        private var projectName: JsonField<String> = JsonMissing.of()
        private var sendRejectionNotification: JsonField<Boolean> = JsonMissing.of()
        private var seniority: JsonField<String> = JsonMissing.of()
        private var skills: JsonField<MutableList<String>>? = null
        private var trackingPixelUrl: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(recruiterSettings: RecruiterSettings) = apply {
            applyMethod = recruiterSettings.applyMethod
            autoArchiveApplicants = recruiterSettings.autoArchiveApplicants
            companyJobId = recruiterSettings.companyJobId
            functions = recruiterSettings.functions.map { it.toMutableList() }
            includePosterInfo = recruiterSettings.includePosterInfo
            industries = recruiterSettings.industries.map { it.toMutableList() }
            projectId = recruiterSettings.projectId
            projectName = recruiterSettings.projectName
            sendRejectionNotification = recruiterSettings.sendRejectionNotification
            seniority = recruiterSettings.seniority
            skills = recruiterSettings.skills.map { it.toMutableList() }
            trackingPixelUrl = recruiterSettings.trackingPixelUrl
            additionalProperties = recruiterSettings.additionalProperties.toMutableMap()
        }

        fun applyMethod(applyMethod: ApplyMethod) = applyMethod(JsonField.of(applyMethod))

        /**
         * Sets [Builder.applyMethod] to an arbitrary JSON value.
         *
         * You should usually call [Builder.applyMethod] with a well-typed [ApplyMethod] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun applyMethod(applyMethod: JsonField<ApplyMethod>) = apply {
            this.applyMethod = applyMethod
        }

        fun autoArchiveApplicants(autoArchiveApplicants: AutoArchiveApplicants) =
            autoArchiveApplicants(JsonField.of(autoArchiveApplicants))

        /**
         * Sets [Builder.autoArchiveApplicants] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoArchiveApplicants] with a well-typed
         * [AutoArchiveApplicants] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun autoArchiveApplicants(autoArchiveApplicants: JsonField<AutoArchiveApplicants>) = apply {
            this.autoArchiveApplicants = autoArchiveApplicants
        }

        fun companyJobId(companyJobId: String) = companyJobId(JsonField.of(companyJobId))

        /**
         * Sets [Builder.companyJobId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyJobId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyJobId(companyJobId: JsonField<String>) = apply {
            this.companyJobId = companyJobId
        }

        fun functions(functions: List<String>) = functions(JsonField.of(functions))

        /**
         * Sets [Builder.functions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.functions] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun functions(functions: JsonField<List<String>>) = apply {
            this.functions = functions.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [functions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFunction(function: String) = apply {
            functions =
                (functions ?: JsonField.of(mutableListOf())).also {
                    checkKnown("functions", it).add(function)
                }
        }

        fun includePosterInfo(includePosterInfo: Boolean) =
            includePosterInfo(JsonField.of(includePosterInfo))

        /**
         * Sets [Builder.includePosterInfo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includePosterInfo] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includePosterInfo(includePosterInfo: JsonField<Boolean>) = apply {
            this.includePosterInfo = includePosterInfo
        }

        fun industries(industries: List<String>) = industries(JsonField.of(industries))

        /**
         * Sets [Builder.industries] to an arbitrary JSON value.
         *
         * You should usually call [Builder.industries] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun industries(industries: JsonField<List<String>>) = apply {
            this.industries = industries.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [industries].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIndustry(industry: String) = apply {
            industries =
                (industries ?: JsonField.of(mutableListOf())).also {
                    checkKnown("industries", it).add(industry)
                }
        }

        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

        fun projectName(projectName: String) = projectName(JsonField.of(projectName))

        /**
         * Sets [Builder.projectName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectName(projectName: JsonField<String>) = apply { this.projectName = projectName }

        fun sendRejectionNotification(sendRejectionNotification: Boolean) =
            sendRejectionNotification(JsonField.of(sendRejectionNotification))

        /**
         * Sets [Builder.sendRejectionNotification] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendRejectionNotification] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun sendRejectionNotification(sendRejectionNotification: JsonField<Boolean>) = apply {
            this.sendRejectionNotification = sendRejectionNotification
        }

        fun seniority(seniority: String) = seniority(JsonField.of(seniority))

        /**
         * Sets [Builder.seniority] to an arbitrary JSON value.
         *
         * You should usually call [Builder.seniority] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun seniority(seniority: JsonField<String>) = apply { this.seniority = seniority }

        fun skills(skills: List<String>) = skills(JsonField.of(skills))

        /**
         * Sets [Builder.skills] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skills] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun skills(skills: JsonField<List<String>>) = apply {
            this.skills = skills.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [skills].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSkill(skill: String) = apply {
            skills =
                (skills ?: JsonField.of(mutableListOf())).also {
                    checkKnown("skills", it).add(skill)
                }
        }

        fun trackingPixelUrl(trackingPixelUrl: String) =
            trackingPixelUrl(JsonField.of(trackingPixelUrl))

        /**
         * Sets [Builder.trackingPixelUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.trackingPixelUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun trackingPixelUrl(trackingPixelUrl: JsonField<String>) = apply {
            this.trackingPixelUrl = trackingPixelUrl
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
         * Returns an immutable instance of [RecruiterSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): RecruiterSettings =
            RecruiterSettings(
                applyMethod,
                autoArchiveApplicants,
                companyJobId,
                (functions ?: JsonMissing.of()).map { it.toImmutable() },
                includePosterInfo,
                (industries ?: JsonMissing.of()).map { it.toImmutable() },
                projectId,
                projectName,
                sendRejectionNotification,
                seniority,
                (skills ?: JsonMissing.of()).map { it.toImmutable() },
                trackingPixelUrl,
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
    fun validate(): RecruiterSettings = apply {
        if (validated) {
            return@apply
        }

        applyMethod().ifPresent { it.validate() }
        autoArchiveApplicants().ifPresent { it.validate() }
        companyJobId()
        functions()
        includePosterInfo()
        industries()
        projectId()
        projectName()
        sendRejectionNotification()
        seniority()
        skills()
        trackingPixelUrl()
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
        (applyMethod.asKnown().getOrNull()?.validity() ?: 0) +
            (autoArchiveApplicants.asKnown().getOrNull()?.validity() ?: 0) +
            (if (companyJobId.asKnown().isPresent) 1 else 0) +
            (functions.asKnown().getOrNull()?.size ?: 0) +
            (if (includePosterInfo.asKnown().isPresent) 1 else 0) +
            (industries.asKnown().getOrNull()?.size ?: 0) +
            (if (projectId.asKnown().isPresent) 1 else 0) +
            (if (projectName.asKnown().isPresent) 1 else 0) +
            (if (sendRejectionNotification.asKnown().isPresent) 1 else 0) +
            (if (seniority.asKnown().isPresent) 1 else 0) +
            (skills.asKnown().getOrNull()?.size ?: 0) +
            (if (trackingPixelUrl.asKnown().isPresent) 1 else 0)

    class ApplyMethod
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val notificationEmail: JsonField<String>,
        private val resumeRequired: JsonField<Boolean>,
        private val type: JsonField<String>,
        private val url: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("notificationEmail")
            @ExcludeMissing
            notificationEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("resumeRequired")
            @ExcludeMissing
            resumeRequired: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
        ) : this(notificationEmail, resumeRequired, type, url, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun notificationEmail(): Optional<String> =
            notificationEmail.getOptional("notificationEmail")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun resumeRequired(): Optional<Boolean> = resumeRequired.getOptional("resumeRequired")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun type(): Optional<String> = type.getOptional("type")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun url(): Optional<String> = url.getOptional("url")

        /**
         * Returns the raw JSON value of [notificationEmail].
         *
         * Unlike [notificationEmail], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("notificationEmail")
        @ExcludeMissing
        fun _notificationEmail(): JsonField<String> = notificationEmail

        /**
         * Returns the raw JSON value of [resumeRequired].
         *
         * Unlike [resumeRequired], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("resumeRequired")
        @ExcludeMissing
        fun _resumeRequired(): JsonField<Boolean> = resumeRequired

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

        /**
         * Returns the raw JSON value of [url].
         *
         * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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

            /** Returns a mutable builder for constructing an instance of [ApplyMethod]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ApplyMethod]. */
        class Builder internal constructor() {

            private var notificationEmail: JsonField<String> = JsonMissing.of()
            private var resumeRequired: JsonField<Boolean> = JsonMissing.of()
            private var type: JsonField<String> = JsonMissing.of()
            private var url: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(applyMethod: ApplyMethod) = apply {
                notificationEmail = applyMethod.notificationEmail
                resumeRequired = applyMethod.resumeRequired
                type = applyMethod.type
                url = applyMethod.url
                additionalProperties = applyMethod.additionalProperties.toMutableMap()
            }

            fun notificationEmail(notificationEmail: String) =
                notificationEmail(JsonField.of(notificationEmail))

            /**
             * Sets [Builder.notificationEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.notificationEmail] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun notificationEmail(notificationEmail: JsonField<String>) = apply {
                this.notificationEmail = notificationEmail
            }

            fun resumeRequired(resumeRequired: Boolean) =
                resumeRequired(JsonField.of(resumeRequired))

            /**
             * Sets [Builder.resumeRequired] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resumeRequired] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun resumeRequired(resumeRequired: JsonField<Boolean>) = apply {
                this.resumeRequired = resumeRequired
            }

            fun type(type: String) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<String>) = apply { this.type = type }

            fun url(url: String) = url(JsonField.of(url))

            /**
             * Sets [Builder.url] to an arbitrary JSON value.
             *
             * You should usually call [Builder.url] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun url(url: JsonField<String>) = apply { this.url = url }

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
             * Returns an immutable instance of [ApplyMethod].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ApplyMethod =
                ApplyMethod(
                    notificationEmail,
                    resumeRequired,
                    type,
                    url,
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
        fun validate(): ApplyMethod = apply {
            if (validated) {
                return@apply
            }

            notificationEmail()
            resumeRequired()
            type()
            url()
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
            (if (notificationEmail.asKnown().isPresent) 1 else 0) +
                (if (resumeRequired.asKnown().isPresent) 1 else 0) +
                (if (type.asKnown().isPresent) 1 else 0) +
                (if (url.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ApplyMethod &&
                notificationEmail == other.notificationEmail &&
                resumeRequired == other.resumeRequired &&
                type == other.type &&
                url == other.url &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(notificationEmail, resumeRequired, type, url, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ApplyMethod{notificationEmail=$notificationEmail, resumeRequired=$resumeRequired, type=$type, url=$url, additionalProperties=$additionalProperties}"
    }

    class AutoArchiveApplicants
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val outsideOfCountry: JsonField<Boolean>,
        private val screeningQuestions: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("outsideOfCountry")
            @ExcludeMissing
            outsideOfCountry: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("screeningQuestions")
            @ExcludeMissing
            screeningQuestions: JsonField<Boolean> = JsonMissing.of(),
        ) : this(outsideOfCountry, screeningQuestions, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun outsideOfCountry(): Optional<Boolean> = outsideOfCountry.getOptional("outsideOfCountry")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun screeningQuestions(): Optional<Boolean> =
            screeningQuestions.getOptional("screeningQuestions")

        /**
         * Returns the raw JSON value of [outsideOfCountry].
         *
         * Unlike [outsideOfCountry], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("outsideOfCountry")
        @ExcludeMissing
        fun _outsideOfCountry(): JsonField<Boolean> = outsideOfCountry

        /**
         * Returns the raw JSON value of [screeningQuestions].
         *
         * Unlike [screeningQuestions], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("screeningQuestions")
        @ExcludeMissing
        fun _screeningQuestions(): JsonField<Boolean> = screeningQuestions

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
             * Returns a mutable builder for constructing an instance of [AutoArchiveApplicants].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AutoArchiveApplicants]. */
        class Builder internal constructor() {

            private var outsideOfCountry: JsonField<Boolean> = JsonMissing.of()
            private var screeningQuestions: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(autoArchiveApplicants: AutoArchiveApplicants) = apply {
                outsideOfCountry = autoArchiveApplicants.outsideOfCountry
                screeningQuestions = autoArchiveApplicants.screeningQuestions
                additionalProperties = autoArchiveApplicants.additionalProperties.toMutableMap()
            }

            fun outsideOfCountry(outsideOfCountry: Boolean) =
                outsideOfCountry(JsonField.of(outsideOfCountry))

            /**
             * Sets [Builder.outsideOfCountry] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outsideOfCountry] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outsideOfCountry(outsideOfCountry: JsonField<Boolean>) = apply {
                this.outsideOfCountry = outsideOfCountry
            }

            fun screeningQuestions(screeningQuestions: Boolean) =
                screeningQuestions(JsonField.of(screeningQuestions))

            /**
             * Sets [Builder.screeningQuestions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.screeningQuestions] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun screeningQuestions(screeningQuestions: JsonField<Boolean>) = apply {
                this.screeningQuestions = screeningQuestions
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
             * Returns an immutable instance of [AutoArchiveApplicants].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): AutoArchiveApplicants =
                AutoArchiveApplicants(
                    outsideOfCountry,
                    screeningQuestions,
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
        fun validate(): AutoArchiveApplicants = apply {
            if (validated) {
                return@apply
            }

            outsideOfCountry()
            screeningQuestions()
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
            (if (outsideOfCountry.asKnown().isPresent) 1 else 0) +
                (if (screeningQuestions.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AutoArchiveApplicants &&
                outsideOfCountry == other.outsideOfCountry &&
                screeningQuestions == other.screeningQuestions &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(outsideOfCountry, screeningQuestions, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AutoArchiveApplicants{outsideOfCountry=$outsideOfCountry, screeningQuestions=$screeningQuestions, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RecruiterSettings &&
            applyMethod == other.applyMethod &&
            autoArchiveApplicants == other.autoArchiveApplicants &&
            companyJobId == other.companyJobId &&
            functions == other.functions &&
            includePosterInfo == other.includePosterInfo &&
            industries == other.industries &&
            projectId == other.projectId &&
            projectName == other.projectName &&
            sendRejectionNotification == other.sendRejectionNotification &&
            seniority == other.seniority &&
            skills == other.skills &&
            trackingPixelUrl == other.trackingPixelUrl &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            applyMethod,
            autoArchiveApplicants,
            companyJobId,
            functions,
            includePosterInfo,
            industries,
            projectId,
            projectName,
            sendRejectionNotification,
            seniority,
            skills,
            trackingPixelUrl,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RecruiterSettings{applyMethod=$applyMethod, autoArchiveApplicants=$autoArchiveApplicants, companyJobId=$companyJobId, functions=$functions, includePosterInfo=$includePosterInfo, industries=$industries, projectId=$projectId, projectName=$projectName, sendRejectionNotification=$sendRejectionNotification, seniority=$seniority, skills=$skills, trackingPixelUrl=$trackingPixelUrl, additionalProperties=$additionalProperties}"
}
